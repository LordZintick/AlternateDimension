package com.github.lordzintick.world;

import com.github.lordzintick.util.WeightedMobSpawnData;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.MobCategory;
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
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SubworldChunkGenerator extends NoiseBasedChunkGenerator {
    public static final MapCodec<SubworldChunkGenerator> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BiomeSource.CODEC.fieldOf("biome_source").forGetter(ChunkGenerator::getBiomeSource),
            NoiseGeneratorSettings.CODEC.fieldOf("settings").forGetter(NoiseBasedChunkGenerator::generatorSettings),
            WorldModifier.CODEC.listOf().fieldOf("modifiers").forGetter(gen -> gen.modifiers)
    ).apply(instance, SubworldChunkGenerator::new));

    public final List<WorldModifier> modifiers;

    public SubworldChunkGenerator(BiomeSource biomeSource, Holder<NoiseGeneratorSettings> settings, List<WorldModifier> modifiers) {
        super(biomeSource, settings);
        this.modifiers = modifiers;
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        return CODEC;
    }

    public List<Either<Holder<PlacedFeature>, WeightedMobSpawnData>> getFeatures() {
        return modifiers.stream()
                .flatMap(mod -> mod.features().stream())
                .map(WorldFeature::feature)
                .toList();
    }

    @Override
    public void applyBiomeDecoration(WorldGenLevel level, ChunkAccess chunk, StructureManager structureManager) {
        super.applyBiomeDecoration(level, chunk, structureManager);

        ChunkPos pos = chunk.getPos();
        BlockPos origin = pos.getWorldPosition();
        WorldgenRandom random = new WorldgenRandom(new XoroshiroRandomSource(RandomSupport.generateUniqueSeed()));

        long seed = random.setDecorationSeed(level.getSeed(), origin.getX(), origin.getZ());

        var features = getFeatures();

        for (var ref = new Object() {
            int i = 0;
        }; ref.i < features.size(); ref.i++) {
            var either = features.get(ref.i);
            either.ifLeft(feature -> {
                random.setFeatureSeed(seed, ref.i, GenerationStep.Decoration.TOP_LAYER_MODIFICATION.ordinal());

                feature.value().placeWithBiomeCheck(level, this, random, origin);
            });
        }
    }

    @Override
    public WeightedList<MobSpawnSettings.SpawnerData> getMobsAt(Holder<Biome> biome, StructureManager structureManager, MobCategory mobCategory, BlockPos pos) {
        WeightedList.Builder<MobSpawnSettings.SpawnerData> builder = new WeightedList.Builder<>();

        getFeatures().stream()
                .filter(either -> either.map(_ -> false, data -> data.category().equals(mobCategory)))
                .forEach(either -> either.ifRight(spawn -> builder.add(spawn.spawnerData(), spawn.weight())));

        return builder.build();
    }
}
