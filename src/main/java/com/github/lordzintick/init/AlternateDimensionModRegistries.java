package com.github.lordzintick.init;

import com.github.lordzintick.modular.parts.GearArchetype;
import com.github.lordzintick.modular.parts.GearMaterial;
import com.github.lordzintick.modular.parts.GearPartType;
import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.NewDatapackRegistryEvent;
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

    @SubscribeEvent
    public static void registerDatapackRegistries(NewDatapackRegistryEvent event) {
        event.reloadableRegistry(MATERIAL_KEY, GearMaterial.CODEC);
        event.reloadableRegistry(PART_TYPE_KEY, GearPartType.CODEC);
        event.reloadableRegistry(ARCHETYPE_KEY, GearArchetype.CODEC);
    }

    @SubscribeEvent
    public static void registerNormalRegistries(NewRegistryEvent event) {
    }
}
