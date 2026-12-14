package com.github.lordzintick.world;

import com.github.lordzintick.init.AlternateDimensionModComponents;
import com.github.lordzintick.init.AlternateDimensionModRegistries;
import com.github.lordzintick.world.SubworldPortalBlock;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Optional;

public record WorldLinkComponent(HolderSet<WorldFeature> features, Optional<ResourceKey<Level>> linkedWorld) {
    public static final Codec<WorldLinkComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            RegistryCodecs.homogeneousList(AlternateDimensionModRegistries.WORLD_FEATURES_KEY).fieldOf("features").forGetter(WorldLinkComponent::features),
            ResourceKey.codec(Registries.DIMENSION).optionalFieldOf("linked_world").forGetter(WorldLinkComponent::linkedWorld)
    ).apply(instance, WorldLinkComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, WorldLinkComponent> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public boolean tryCreateLinkedPortal(ServerLevel level, BlockPos pos) {
        if (!level.isEmptyBlock(pos)) return false;
        if (linkedWorld.isEmpty()) return false;

        SubworldPortalBlock.createPortal(level, pos, linkedWorld.get());
        return true;
    }

    public WorldLinkComponent setLinkedWorld(ItemStack stack, ResourceKey<Level> linkedWorld) {
        WorldLinkComponent newComp = new WorldLinkComponent(this.features, Optional.of(linkedWorld));
        stack.set(AlternateDimensionModComponents.WORLD_LINK, newComp);
        return newComp;
    }
}
