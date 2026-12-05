package com.github.lordzintick.world;

import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import net.commoble.infiniverse.api.InfiniverseAPI;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public class SubworldManager {
    public static ResourceKey<Level> createNewSubworldKey() {
        String uniqueName = "subworld_" + UUID.randomUUID().toString().substring(0, 8);
        return ResourceKey.create(
                Registries.DIMENSION,
                Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, uniqueName)
        );
    }

    public static ServerLevel createSubworld(MinecraftServer server, ResourceKey<Level> levelKey, List<WorldModifier> modifiers) {
        return InfiniverseAPI.get().getOrCreateLevel(
                server,
                levelKey,
                () -> buildLevelStem(server, modifiers)
        );
    }

    private static LevelStem buildLevelStem(MinecraftServer server, List<WorldModifier> modifiers) {
        RegistryAccess registries = server.registryAccess();

        Holder<DimensionType> dimensionType = registries
                .lookupOrThrow(Registries.DIMENSION_TYPE)
                .getOrThrow(BuiltinDimensionTypes.OVERWORLD);

        BiomeSource biomeSource = new FixedBiomeSource(
                registries.lookupOrThrow(Registries.BIOME).getOrThrow(Biomes.PLAINS)
        );

        Holder<NoiseGeneratorSettings> noiseSettings = registries
                .lookupOrThrow(Registries.NOISE_SETTINGS)
                .getOrThrow(NoiseGeneratorSettings.OVERWORLD);

        ChunkGenerator generator = new SubworldChunkGenerator(biomeSource, noiseSettings, modifiers);

        return new LevelStem(dimensionType, generator);
    }

    public static void sendPlayerToSubworld(ServerPlayer player, ServerLevel targetLevel) {
        BlockPos spawnPos = new BlockPos(0, 100, 0);

        player.teleportTo(
                targetLevel,
                spawnPos.getX() + 0.5,
                spawnPos.getY(),
                spawnPos.getZ() + 0.5,
                Set.of(),
                player.getYRot(),
                player.getXRot(),
                true
        );
    }

    public static void destroySubworld(MinecraftServer server, ResourceKey<Level> levelKey) {
        ServerLevel mineLevel = server.getLevel(levelKey);
        if (mineLevel == null) return;

        ServerLevel overworld = server.overworld();
        BlockPos overworldSpawn = overworld.getRespawnData().pos();

        for (ServerPlayer player : List.copyOf(mineLevel.players())) {
            player.teleportTo(
                    overworld,
                    overworldSpawn.getX() + 0.5,
                    overworldSpawn.getY(),
                    overworldSpawn.getZ() + 0.5,
                    Set.of(),
                    player.getYRot(),
                    player.getXRot(),
                    true
            );
        }

        InfiniverseAPI.get().markDimensionForUnregistration(server, levelKey);
    }
}
