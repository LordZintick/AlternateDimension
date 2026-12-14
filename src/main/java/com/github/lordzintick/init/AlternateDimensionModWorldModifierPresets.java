package com.github.lordzintick.init;

import com.github.lordzintick.util.CraftingPattern;
import com.github.lordzintick.world.WorldFeature;
import com.github.lordzintick.world.WorldModifier;
import com.github.lordzintick.world.WorldModifierPreset;
import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class AlternateDimensionModWorldModifierPresets {
    private static final DeferredRegister<WorldModifierPreset> PRESETS = DeferredRegister.create(AlternateDimensionModRegistries.WORLD_MODIFIER_PRESETS, AlternateDimensionMod.MODID);
    private static final Supplier<Ingredient> DIMSH = () -> Ingredient.of(AlternateDimensionModItems.DIMENSIONAL_SHARD);

    public static final Supplier<WorldModifierPreset> DEFAULT_TERRAIN = register("default_terrain", AlternateDimensionModWorldFeatures.DEFAULT_TERRAIN, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.RICH_DIRT)
    ));

    public static final Supplier<WorldModifierPreset> FLOATING_ISLANDS_TERRAIN = register("floating_islands_terrain", AlternateDimensionModWorldFeatures.FLOATING_ISLANDS_TERRAIN, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.CLOUD_BLOCK)
    ));

    public static final Supplier<WorldModifierPreset> CAVES_TERRAIN = register("caves_terrain", AlternateDimensionModWorldFeatures.CAVES_TERRAIN, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.COBBOLITE)
    ));


    public static final Supplier<WorldModifierPreset> DEFAULT_BIOME = register("default_biome", AlternateDimensionModWorldFeatures.DEFAULT_BIOME, () -> CraftingPattern.star(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.RICH_DIRT)
    ));


    public static final Supplier<WorldModifierPreset> AZURE_TREES = register("azure_trees", AlternateDimensionModWorldFeatures.AZURE_TREES, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.AZURE_LOG)
    ));

    public static final Supplier<WorldModifierPreset> WILLOW_TREES = register("willow_trees", AlternateDimensionModWorldFeatures.WILLOW_TREES, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.WILLOW_LOG)
    ));

    public static final Supplier<WorldModifierPreset> LUSH_TREES = register("lush_trees", AlternateDimensionModWorldFeatures.LUSH_TREES, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.PLANT_STEM)
    ));

    public static final Supplier<WorldModifierPreset> PINE_TREES = register("pine_trees", AlternateDimensionModWorldFeatures.PINE_TREES, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.PINE_LOG)
    ));

    public static final Supplier<WorldModifierPreset> REDWOOD_TREES = register("redwood_trees", AlternateDimensionModWorldFeatures.REDWOOD_TREES, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.REDWOOD_LOG)
    ));

    public static final Supplier<WorldModifierPreset> SOLAR_TREES = register("solar_trees", AlternateDimensionModWorldFeatures.SOLAR_TREES, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.SOLAR_LOG)
    ));

    public static final Supplier<WorldModifierPreset> ELDERBERRY_BUSHES = register("elderberry_bushes", AlternateDimensionModWorldFeatures.ELDERBERRY_BUSHES, () -> CraftingPattern.ring(
            DIMSH.get(), Ingredient.of(AlternateDimensionModItems.ELDERBERRY)
    ));


    public static final Supplier<WorldModifierPreset> PUFFS = register("puffs", AlternateDimensionModWorldFeatures.PUFFS, () ->
            CraftingPattern.merge(
                    CraftingPattern.star(DIMSH.get(), Ingredient.of(AlternateDimensionModItems.STRONG_THREAD)),
                    CraftingPattern.diamond(DIMSH.get(), Ingredient.of(AlternateDimensionModItems.CLOTH))
            ));


    private static Supplier<WorldModifierPreset> register(String name, Holder<WorldFeature> feature, Supplier<CraftingPattern> pattern) {
        return PRESETS.register(name, () -> new WorldModifierPreset(new WorldModifier(HolderSet.direct(feature)), pattern));
    }

    public static void register(IEventBus eventBus) {
        PRESETS.register(eventBus);
    }
}
