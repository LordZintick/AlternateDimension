package com.github.lordzintick.world;

import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModBlocks;
import net.commoble.infiniverse.api.InfiniverseAPI;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

public class SubworldManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(SubworldManager.class);
    public static final ResourceKey<NoiseGeneratorSettings> SUBWORLD_NOISE_SETTINGS = ResourceKey.create(Registries.NOISE_SETTINGS,
            Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "subworld_default"));
    public static final ResourceKey<Biome> SUBWORLD_BIOME = ResourceKey.create(Registries.BIOME,
            Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "subworld"));

    public static ResourceKey<Level> createNewSubworldKey() {
        String uniqueName = "subworld_" + UUID.randomUUID().toString().substring(0, 8);
        return ResourceKey.create(
                Registries.DIMENSION,
                Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, uniqueName)
        );
    }

    public static void createSubworld(MinecraftServer server, WorldLinkComponent from) {
        if (from.linkedWorld().isEmpty()) return;
        LOGGER.info("Creating subworld \"{}\"", from.linkedWorld().get().identifier().getPath());

        InfiniverseAPI.get().getOrCreateLevel(
                server,
                from.linkedWorld().get(),
                () -> buildLevelStem(server, from.features().stream().map(Holder::value).toList())
        );
    }

    private static LevelStem buildLevelStem(MinecraftServer server, List<WorldFeature> features) {
        RegistryAccess registries = server.registryAccess();
        Registry<Biome> BIOMES = registries
                .lookupOrThrow(Registries.BIOME);

        Holder<DimensionType> dimensionType = registries
                .lookupOrThrow(Registries.DIMENSION_TYPE)
                .getOrThrow(BuiltinDimensionTypes.OVERWORLD);

        List<Holder<Biome>> biomes = new ArrayList<>();

        features.stream()
                .map(WorldFeature::transformer)
                .forEach(t -> {
                    if (t instanceof WorldTransformer.Biome b) {
                        biomes.add(BIOMES.getOrThrow(b.transform(null, new WorldTransformer.Biome.Context(registries))));
                    }
                });

        if (biomes.isEmpty()) {
            throw new RuntimeException("Biomes cannot be empty! Something went wrong in the validation process!");
        }

        BiomeSource biomeSource = new CheckerboardColumnBiomeSource(
                HolderSet.direct(biomes), 2
        );

        Optional<? extends WorldTransformer<?, ?, ?>> transformer = features.stream()
                .map(WorldFeature::transformer)
                .filter(t -> t instanceof WorldTransformer.World)
                .findFirst();
        ResourceKey<NoiseGeneratorSettings> noiseSettingsKey = transformer.isPresent() ?
                ((WorldTransformer.World) transformer.get())
                        .transform(null, new WorldTransformer.World.Context(registries)) :
                null;
        if (noiseSettingsKey == null) throw new RuntimeException("A dimension must have noise settings! Something went wrong in the validation process!");

        Holder<NoiseGeneratorSettings> noiseSettings = registries
                .lookupOrThrow(Registries.NOISE_SETTINGS)
                .getOrThrow(noiseSettingsKey);

        ChunkGenerator generator = new SubworldChunkGenerator(biomeSource, noiseSettings, features);

        LOGGER.info("Built level stem!");
        return new LevelStem(dimensionType, generator);
    }

    public static void sendPlayerToSubworld(ServerPlayer player, ServerLevel targetLevel, Optional<BlockPos> targetPos, Optional<BlockPos> backPos) {
        AtomicReference<BlockPos> spawnPos = new AtomicReference<>(new BlockPos(0, 121, 0));
        targetPos.ifPresent(spawnPos::set);

        if (targetLevel.dimension().identifier().getPath().contains("subworld")) {
            for (int y = 0; y < 3; y++) {
                for (int x = -2; x <= 2; x++) {
                    for (int z = -2; z <= 2; z++) {
                        targetLevel.setBlock(
                                new BlockPos(x, 120 + y, z),
                                y == 0 ? AlternateDimensionModBlocks.RICH_DIRT.get().defaultBlockState() : Blocks.AIR.defaultBlockState(),
                                Block.UPDATE_ALL
                        );
                    }
                }
            }

            SubworldPortalBlock.createPortal(targetLevel, spawnPos.get().above(), player.level().dimension(), backPos);
        }

        player.level().playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS);
        LOGGER.info("Transferring player \"{}\" to world \"{}\"", player.getPlainTextName(), targetLevel.dimension().identifier().getPath());
        teleportPlayerToDimension(player, targetLevel, Vec3.atCenterOf(spawnPos.get()));
    }

    public static void destroySubworld(MinecraftServer server, ResourceKey<Level> levelKey) {
        ServerLevel mineLevel = server.getLevel(levelKey);
        if (mineLevel == null) return;

        ServerLevel overworld = server.overworld();
        BlockPos overworldSpawn = overworld.getRespawnData().pos();

        for (ServerPlayer player : List.copyOf(mineLevel.players())) {
            teleportPlayerToDimension(player, overworld, Vec3.atCenterOf(overworldSpawn));
        }

        InfiniverseAPI.get().markDimensionForUnregistration(server, levelKey);
    }

    private static void teleportPlayerToDimension(ServerPlayer player, ServerLevel targetLevel, Vec3 targetPos) {
        if (player.level() == targetLevel) {
            LOGGER.warn("Player \"{}\" is already in \"{}\"!", player.getPlainTextName(), targetLevel.dimension().identifier().getPath());
            return;
        }

        TeleportTransition transition = new TeleportTransition(
                targetLevel,
                targetPos,
                Vec3.ZERO,
                player.getYRot(),
                player.getXRot(),
                TeleportTransition.PLAY_PORTAL_SOUND
        );

        player.teleport(transition);
    }
}
