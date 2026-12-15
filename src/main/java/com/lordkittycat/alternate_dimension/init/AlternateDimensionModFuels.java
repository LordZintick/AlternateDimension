/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.lordkittycat.alternate_dimension.init;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class AlternateDimensionModFuels {
	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(AlternateDimensionModItems.URANIUM_INGOT.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("alternate_dimension", "fuel/uranium_extension")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(AlternateDimensionModItems.RAW_URANIUM.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("alternate_dimension", "fuel/raw_uranium_extension")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(AlternateDimensionModItems.PYROLITE_CHUNK.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("alternate_dimension", "fuel/pyrolite_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
	}
}