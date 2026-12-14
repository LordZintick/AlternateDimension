package com.lordkittycat.alternate_dimension.item;

import com.github.lordzintick.init.AlternateDimensionModComponents;
import com.github.lordzintick.world.WorldFeature;
import com.github.lordzintick.world.WorldLinkComponent;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class SubworldLinkItem extends Item {
	public SubworldLinkItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(1));
	}

	public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
		return slotChanged && !oldStack.equals(newStack);
	}

	@Override
	public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag tooltipFlag) {
		WorldLinkComponent link = itemStack.get(AlternateDimensionModComponents.WORLD_LINK);

		if (link != null) {
			if (link.linkedWorld().isPresent()) {
				tooltip.accept(Component.translatable("tooltip.alternate_dimension.linked_world", link.linkedWorld().get().identifier().getPath().split("_")[1])
						.withStyle(ChatFormatting.DARK_PURPLE));
			} else {
				tooltip.accept(Component.translatable("tooltip.alternate_dimension.no_linked_world")
						.withStyle(ChatFormatting.DARK_PURPLE));
			}

			tooltip.accept(Component.translatable("tooltip.alternate_dimension.world_features")
					.withStyle(ChatFormatting.GRAY));
			link.features().stream()
					.map(Holder::value)
					.map(WorldFeature::name)
					.forEach(key -> tooltip.accept(Component.literal(" - ")
							.append(Component.translatable(key)).withStyle(ChatFormatting.GRAY)));
		}
	}

	@Override
	public boolean isFoil(ItemStack itemStack) {
		return super.isFoil(itemStack) || itemStack.has(AlternateDimensionModComponents.WORLD_LINK);
	}
}