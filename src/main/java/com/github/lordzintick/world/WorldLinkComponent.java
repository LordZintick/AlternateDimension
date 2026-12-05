package com.github.lordzintick.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Optional;

public record WorldLinkComponent(List<WorldFeature> features, Optional<ResourceKey<Level>> linkedWorld) {
    public static final Codec<WorldLinkComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            WorldFeature.CODEC.listOf().fieldOf("features").forGetter(WorldLinkComponent::features),
            ResourceKey.codec(Registries.DIMENSION).optionalFieldOf("linked_world").forGetter(WorldLinkComponent::linkedWorld)
    ).apply(instance, WorldLinkComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, WorldLinkComponent> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public void createPortal(ServerLevel level, BlockPos pos) {
        if (!level.getBlockState(pos).is(Blocks.AIR)) return;


    }
}
