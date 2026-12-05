package com.github.lordzintick.world;

import com.github.lordzintick.util.WeightedMobSpawnData;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.EitherCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public record WorldFeature(Either<Holder<PlacedFeature>, WeightedMobSpawnData> feature) {
    public static final Codec<WorldFeature> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.either(PlacedFeature.CODEC, WeightedMobSpawnData.CODEC).fieldOf("feature").forGetter(WorldFeature::feature)
    ).apply(instance, WorldFeature::new));
}
