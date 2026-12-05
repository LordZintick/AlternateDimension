package com.github.lordzintick.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;

public record WeightedMobSpawnData(MobSpawnSettings.SpawnerData spawnerData, int weight, MobCategory category) {
    public static final Codec<WeightedMobSpawnData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            MobSpawnSettings.SpawnerData.CODEC.fieldOf("spawner_data").forGetter(WeightedMobSpawnData::spawnerData),
            Codec.INT.fieldOf("weight").forGetter(WeightedMobSpawnData::weight),
            MobCategory.CODEC.fieldOf("category").forGetter(WeightedMobSpawnData::category)
    ).apply(instance, WeightedMobSpawnData::new));
}
