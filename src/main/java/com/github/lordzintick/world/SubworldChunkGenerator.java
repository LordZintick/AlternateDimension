package com.github.lordzintick.world;

import com.github.lordzintick.init.AlternateDimensionModRegistries;
import com.github.lordzintick.util.WeightedMobSpawnData;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Mth;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class SubworldChunkGenerator extends NoiseBasedChunkGenerator {
    private static final Logger LOGGER = LoggerFactory.getLogger(SubworldChunkGenerator.class);

    public static final MapCodec<SubworldChunkGenerator> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BiomeSource.CODEC.fieldOf("biome_source").forGetter(ChunkGenerator::getBiomeSource),
            NoiseGeneratorSettings.CODEC.fieldOf("settings").forGetter(NoiseBasedChunkGenerator::generatorSettings),
            AlternateDimensionModRegistries.WORLD_FEATURES.byNameCodec().listOf().fieldOf("features").forGetter(gen -> gen.features)
    ).apply(instance, SubworldChunkGenerator::new));

    public final List<WorldFeature> features;

    public SubworldChunkGenerator(BiomeSource biomeSource, Holder<NoiseGeneratorSettings> settings, List<WorldFeature> features) {
        super(biomeSource, settings);
        this.features = features;
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        return CODEC;
    }

    public Stream<? extends WorldTransformer<?, ?, ?>> getTransformers() {
        return features.stream()
                .map(WorldFeature::transformer);
    }

    @Override
    public void applyBiomeDecoration(WorldGenLevel level, ChunkAccess chunk, StructureManager structureManager) {
        super.applyBiomeDecoration(level, chunk, structureManager);
        RegistryAccess registries = level.registryAccess();
        Registry<PlacedFeature> PLACED_FEATURES = registries.lookupOrThrow(Registries.PLACED_FEATURE);

        ChunkPos pos = chunk.getPos();
        BlockPos origin = pos.getWorldPosition();
        WorldgenRandom random = new WorldgenRandom(new XoroshiroRandomSource(RandomSupport.generateUniqueSeed()));

        long seed = random.setDecorationSeed(level.getSeed(), origin.getX(), origin.getZ());

        var features = getTransformers()
                .filter(t -> t instanceof WorldTransformer.Feature)
                .toList();

        for (int i = 0; i < features.size(); i++) {
            WorldTransformer.Feature feature = (WorldTransformer.Feature) features.get(i);

            random.setFeatureSeed(seed, i, GenerationStep.Decoration.TOP_LAYER_MODIFICATION.ordinal());
            Holder<PlacedFeature> holder = PLACED_FEATURES.getOrThrow(feature.transform(null, new WorldTransformer.Feature.Context(level.registryAccess())));

            holder.value().place(level, this, random, origin);
        }
    }
    
    private WeightedList<MobSpawnSettings.SpawnerData> getMobList(MobCategory category) {
        WeightedList.Builder<MobSpawnSettings.SpawnerData> builder = new WeightedList.Builder<>();

        getTransformers()
                .filter(t -> t instanceof WorldTransformer.Mob)
                .forEach(t -> {
                    WeightedMobSpawnData data = ((WorldTransformer.Mob) t).transform(null, new WorldTransformer.Mob.Context());
                    if (category == null | data.category().equals(category)) {
                        builder.add(data.spawnerData(), data.weight());
                    }
                });

        return builder.build();
    }

    @Override
    public WeightedList<MobSpawnSettings.SpawnerData> getMobsAt(Holder<Biome> biome, StructureManager structureManager, MobCategory mobCategory, BlockPos pos) {
        return getMobList(mobCategory);
    }

    @Override
    public void spawnOriginalMobs(WorldGenRegion level) {
        ChunkPos chunkPos = level.getCenter();
        Holder<Biome> biome = level.getBiome(chunkPos.getWorldPosition().atY(level.getMaxY()));
        WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(RandomSupport.generateUniqueSeed()));
        random.setDecorationSeed(level.getSeed(), chunkPos.getMinBlockX(), chunkPos.getMinBlockZ());

        WeightedList<MobSpawnSettings.SpawnerData> spawnerList = getMobList(null);
        if (spawnerList.isEmpty()) {
            return;
        }

        float spawnProbability = biome.value().getMobSettings().getCreatureProbability();

        while (random.nextFloat() < spawnProbability) {
            Optional<MobSpawnSettings.SpawnerData> selected = spawnerList.getRandom(random);
            if (selected.isEmpty()) {
                continue;
            }

            MobSpawnSettings.SpawnerData spawnerData = selected.get();
            int packSize = spawnerData.minCount() + random.nextInt(1 + spawnerData.maxCount() - spawnerData.minCount());

            int x = chunkPos.getMinBlockX() + random.nextInt(16);
            int z = chunkPos.getMinBlockZ() + random.nextInt(16);

            for (int i = 0; i < packSize; i++) {
                int mobX = Math.clamp(x + random.nextInt(-5, 5), chunkPos.getMinBlockX(), chunkPos.getMaxBlockX());
                int mobZ = Math.clamp(z + random.nextInt(-5, 5), chunkPos.getMinBlockZ(), chunkPos.getMaxBlockZ());
                BlockPos pos = new BlockPos(mobX, level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, mobX, mobZ), mobZ);

                Entity entity = spawnerData.type().create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);
                if (entity != null) {
                    entity.snapTo(Vec3.atCenterOf(pos));
                    level.addFreshEntityWithPassengers(entity);
                }
            }
        }
    }
}
