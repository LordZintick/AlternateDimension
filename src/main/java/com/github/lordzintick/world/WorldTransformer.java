package com.github.lordzintick.world;

import com.github.lordzintick.util.WeightedMobSpawnData;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public interface WorldTransformer<R, T, C> {
    R transform(T t, C context);

    interface UnaryTransformer<T, C> extends WorldTransformer<T, T, C> {}
    interface ConsumerTransformer<T, C> extends WorldTransformer<Void, Consumer<T>, C> {}
    interface SupplierTransformer<T, C> extends WorldTransformer<T, Void, C> {}

    @FunctionalInterface
    interface World extends SupplierTransformer<ResourceKey<NoiseGeneratorSettings>, World.Context> {
        record Context(RegistryAccess registries) {}
    }
    @FunctionalInterface
    interface Biome extends SupplierTransformer<ResourceKey<net.minecraft.world.level.biome.Biome>, Biome.Context> {
        record Context(RegistryAccess registries) {}
    }
    @FunctionalInterface
    interface Feature extends SupplierTransformer<ResourceKey<PlacedFeature>, Feature.Context> {
        record Context(RegistryAccess registries) {}
    }
    @FunctionalInterface
    interface Mob extends SupplierTransformer<WeightedMobSpawnData, Mob.Context> {
        record Context() {}
    }
}
