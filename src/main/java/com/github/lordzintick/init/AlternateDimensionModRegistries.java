package com.github.lordzintick.init;

import com.github.lordzintick.modular.parts.GearArchetype;
import com.github.lordzintick.modular.parts.GearMaterial;
import com.github.lordzintick.modular.parts.GearPartType;
import com.github.lordzintick.world.WorldFeature;
import com.github.lordzintick.world.WorldModifierPreset;
import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

@EventBusSubscriber(modid = AlternateDimensionMod.MODID)
public class AlternateDimensionModRegistries {
    public static final ResourceKey<Registry<GearMaterial>> MATERIAL_KEY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "gear_material"));
    public static final ResourceKey<Registry<GearPartType>> PART_TYPE_KEY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "gear_part_type"));
    public static final ResourceKey<Registry<GearArchetype>> ARCHETYPE_KEY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "gear_archetype"));


    public static final ResourceKey<Registry<WorldModifierPreset>> WORLD_MODIFIER_PRESET_KEY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "world_modifier_preset"));
    public static final Registry<WorldModifierPreset> WORLD_MODIFIER_PRESETS = new RegistryBuilder<>(WORLD_MODIFIER_PRESET_KEY).create();
    public static final ResourceKey<Registry<WorldFeature>> WORLD_FEATURES_KEY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "world_features"));
    public static final Registry<WorldFeature> WORLD_FEATURES = new RegistryBuilder<>(WORLD_FEATURES_KEY).create();

    @SubscribeEvent
    public static void registerDatapackRegistries(DataPackRegistryEvent.NewRegistry event) {
        event.dataPackRegistry(MATERIAL_KEY, GearMaterial.CODEC, GearMaterial.CODEC);
        event.dataPackRegistry(PART_TYPE_KEY, GearPartType.CODEC, GearPartType.CODEC);
        event.dataPackRegistry(ARCHETYPE_KEY, GearArchetype.CODEC, GearArchetype.CODEC);
    }

    @SubscribeEvent
    public static void registerNormalRegistries(NewRegistryEvent event) {
        event.register(WORLD_MODIFIER_PRESETS);
        event.register(WORLD_FEATURES);
    }
}
