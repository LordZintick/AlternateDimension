package com.lordkittycat.alternate_dimension.block;

import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.client.color.block.BlockTintSources;

import java.util.List;

import com.lordkittycat.alternate_dimension.init.AlternateDimensionModBlocks;

public class RedwoodLeavesBlock extends TintedParticleLeavesBlock {
	public RedwoodLeavesBlock(BlockBehaviour.Properties properties) {
		super(0f, properties.sound(SoundType.GRASS).strength(0.2f).noOcclusion().pushReaction(PushReaction.POPPED).isRedstoneConductor((bs, br, bp) -> false).ignitedByLava().isSuffocating((bs, br, bp) -> false)
				.isViewBlocking((bs, br, bp, aabb) -> false));
	}

	public static void blockColorLoad(RegisterColorHandlersEvent.BlockTintSources event) {
		event.getBlockColors().register(List.of(BlockTintSources.foliage()), AlternateDimensionModBlocks.REDWOOD_LEAVES.get());
	}
}