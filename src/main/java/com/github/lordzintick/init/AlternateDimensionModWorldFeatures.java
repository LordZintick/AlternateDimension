package com.github.lordzintick.init;

import com.github.lordzintick.util.WeightedMobSpawnData;
import com.github.lordzintick.world.WorldFeature;
import com.github.lordzintick.world.WorldTransformer;
import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModEntities;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AlternateDimensionModWorldFeatures {
    private static final DeferredRegister<WorldFeature> FEATURES = DeferredRegister.create(AlternateDimensionModRegistries.WORLD_FEATURES, AlternateDimensionMod.MODID);

    public static final Holder<WorldFeature> DEFAULT_TERRAIN = registerW("default_terrain", "subworld_default");
    public static final Holder<WorldFeature> FLOATING_ISLANDS_TERRAIN = registerW("floating_islands_terrain", "subworld_floating_islands");
    public static final Holder<WorldFeature> CAVES_TERRAIN = registerW("caves_terrain", "subworld_caves");

    public static final Holder<WorldFeature> DEFAULT_BIOME = registerB("default_biome", "subworld_default");

    public static final Holder<WorldFeature> AZURE_TREES = registerF("azure_trees", "azure_tree");
    public static final Holder<WorldFeature> WILLOW_TREES = registerF("willow_trees", "willow_tree");
    public static final Holder<WorldFeature> LUSH_TREES = registerF("lush_trees", "lush_forest_tree");
    public static final Holder<WorldFeature> PINE_TREES = registerF("pine_trees", "highlands_tree");
    public static final Holder<WorldFeature> REDWOOD_TREES = registerF("redwood_trees", "redwood_tree");
    public static final Holder<WorldFeature> SOLAR_TREES = registerF("solar_trees", "solar_tree");
    public static final Holder<WorldFeature> ELDERBERRY_BUSHES = registerF("elderberry_bushes", "bush_feature");

    public static final Holder<WorldFeature> PUFFS = registerM("puffs", AlternateDimensionModEntities.PUFF, 1, 4, 100, MobCategory.CREATURE);


    private static DeferredHolder<WorldFeature, WorldFeature> registerF(String name, String featureName) {
        return FEATURES.register(name, () -> new WorldFeature("feature.alternate_dimension." + name, (WorldTransformer.Feature) (_, _) ->
                ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, featureName))));
    }

    private static DeferredHolder<WorldFeature, WorldFeature> registerM(String name, Holder<EntityType<?>> mob, int minCount, int maxCount, int weight, MobCategory category) {
        return FEATURES.register(name, () -> new WorldFeature("feature.alternate_dimension." + name, (WorldTransformer.Mob) (_, _) ->
                new WeightedMobSpawnData(new MobSpawnSettings.SpawnerData(mob.value(), minCount, maxCount), weight, category)));
    }

    private static DeferredHolder<WorldFeature, WorldFeature> registerB(String name, String biomeName) {
        return FEATURES.register(name, () -> new WorldFeature("feature.alternate_dimension." + name, (WorldTransformer.Biome) (_, _) ->
                ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, biomeName))));
    }

    private static DeferredHolder<WorldFeature, WorldFeature> registerW(String name, String noiseSettingsName) {
        return FEATURES.register(name, () -> new WorldFeature("feature.alternate_dimension." + name, (WorldTransformer.World) (_, _) ->
                ResourceKey.create(Registries.NOISE_SETTINGS, Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, noiseSettingsName))));
    }

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}
