package com.github.lordzintick.world;

import com.lordkittycat.alternate_dimension.init.AlternateDimensionModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.util.DeferredSoundType;

import java.util.Optional;

public class SubworldPortalBlock extends Block implements EntityBlock {
	public SubworldPortalBlock(Properties properties) {
		super(properties.mapColor(MapColor.COLOR_PURPLE)
				.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.glass.break")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.glass.step")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.enderman.teleport")), () -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.glass.hit")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.glass.fall"))))
				.strength(-1, 3600000).noCollision().pushReaction(PushReaction.BLOCK));
	}

	public static void createPortal(Level level, BlockPos pos, ResourceKey<Level> target, Optional<BlockPos> targetPos) {
		level.setBlock(pos, AlternateDimensionModBlocks.SUBWORLD_PORTAL.get().defaultBlockState(), Block.UPDATE_ALL);

		if (level.getBlockEntity(pos) instanceof SubworldPortalBlockEntity be) {
			be.linkedWorld = target;
			be.linkedPos = targetPos;
			be.setChanged();
		}
	}

	public static void createPortal(Level level, BlockPos pos, ResourceKey<Level> target) {
		createPortal(level, pos, target, Optional.empty());
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state, boolean includeData, Player entity) {
		return new ItemStack(Blocks.AIR);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new SubworldPortalBlockEntity(pos, state);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level rawLevel, BlockPos pos, Player player, BlockHitResult hitResult) {
		if (!(rawLevel instanceof ServerLevel level) || !(player instanceof ServerPlayer serverPlayer)) return InteractionResult.PASS;

		if (level.getBlockEntity(pos) instanceof SubworldPortalBlockEntity be) {
			if (be.linkedWorld != null) {
				ServerLevel dest = level.getServer().getLevel(be.linkedWorld);

				if (dest != null) {
					SubworldManager.sendPlayerToSubworld(serverPlayer, dest, be.linkedPos, Optional.of(pos));
					return InteractionResult.SUCCESS;
				}
			}
		}
		return InteractionResult.PASS;
	}
}