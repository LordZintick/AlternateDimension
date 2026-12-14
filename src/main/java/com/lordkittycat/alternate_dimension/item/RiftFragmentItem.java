package com.lordkittycat.alternate_dimension.item;

import com.github.lordzintick.init.AlternateDimensionModComponents;
import com.github.lordzintick.world.WorldModifier;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class RiftFragmentItem extends Item {
	public RiftFragmentItem(Item.Properties properties) {
		super(properties);
	}

	public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
		return slotChanged && !oldStack.equals(newStack);
	}

	@Override
	public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag tooltipFlag) {
		WorldModifier mod = itemStack.get(AlternateDimensionModComponents.WORLD_MODIFIER);

		if (mod != null) {
			mod.features().forEach(feature -> tooltip.accept(Component.translatable("tooltip.alternate_dimension.world_modifier")
					.append(Component.translatable(feature.value().name())).withStyle(ChatFormatting.DARK_PURPLE)));
		}
	}

	@Override
	public boolean isFoil(ItemStack itemStack) {
		return super.isFoil(itemStack) || itemStack.has(AlternateDimensionModComponents.WORLD_MODIFIER);
	}
}