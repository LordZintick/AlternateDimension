package com.github.lordzintick.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record ToolTierComponent(int tier) {
    public static final Codec<ToolTierComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("tier").forGetter(ToolTierComponent::tier)
    ).apply(instance, ToolTierComponent::new));

    public static final StreamCodec<ByteBuf, ToolTierComponent> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);

    public void updateToolComponent(ItemStack stack, RegistryAccess registries) {
        Tool old = stack.get(DataComponents.TOOL);
        if (old == null) old = new Tool(List.of(), 1f, 1, true);

        List<Tool.Rule> rules = new ArrayList<>(old.rules());
        rules.removeIf(rule -> rule.correctForDrops().isPresent() && !rule.correctForDrops().get());
        rules.add(new Tool.Rule(registries.lookupOrThrow(Registries.BLOCK)
                .getOrThrow(getIncorrectTag()), Optional.empty(), Optional.of(false)));

        stack.set(DataComponents.TOOL, new Tool(rules, old.defaultMiningSpeed(), old.damagePerBlock(), old.canDestroyBlocksInCreative()));
    }

    public TagKey<Block> getIncorrectTag() {
        return switch (tier) {
            case 1 -> BlockTags.INCORRECT_FOR_WOODEN_TOOL;
            case 2 -> BlockTags.INCORRECT_FOR_STONE_TOOL;
            case 3 -> BlockTags.INCORRECT_FOR_COPPER_TOOL;
            case 4 -> BlockTags.INCORRECT_FOR_GOLD_TOOL;
            case 5 -> BlockTags.INCORRECT_FOR_IRON_TOOL;
            case 7 -> BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
            default -> BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
        };
    }

    public String getName() {
        return "tool_tier.alternate_dimension." + tier;
    }
}
