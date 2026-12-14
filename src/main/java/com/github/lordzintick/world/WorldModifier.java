package com.github.lordzintick.world;

import com.github.lordzintick.init.AlternateDimensionModRegistries;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;

public record WorldModifier(HolderSet<WorldFeature> features) {
    public static final Codec<WorldModifier> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            RegistryCodecs.homogeneousList(AlternateDimensionModRegistries.WORLD_FEATURES_KEY).fieldOf("features").forGetter(WorldModifier::features)
    ).apply(instance, WorldModifier::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, WorldModifier> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);
}
