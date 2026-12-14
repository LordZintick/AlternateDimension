package com.github.lordzintick.world;

import com.lordkittycat.alternate_dimension.init.AlternateDimensionModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class SubworldPortalBlockEntity extends BlockEntity {
	public ResourceKey<Level> linkedWorld;
	public Optional<BlockPos> linkedPos;

	public SubworldPortalBlockEntity(BlockPos position, BlockState state) {
		super(AlternateDimensionModBlockEntities.SUBWORLD_PORTAL.get(), position, state);
	}

	@Override
	public void loadAdditional(ValueInput valueInput) {
		super.loadAdditional(valueInput);
		this.linkedWorld = valueInput.read("linked_world", Level.RESOURCE_KEY_CODEC).orElse(null);
		this.linkedPos = valueInput.read("linked_pos", BlockPos.CODEC);
	}

	@Override
	public void saveAdditional(ValueOutput valueOutput) {
		super.saveAdditional(valueOutput);
		valueOutput.storeNullable("linked_world", Level.RESOURCE_KEY_CODEC, this.linkedWorld);
		valueOutput.storeNullable("linked_pos", BlockPos.CODEC, this.linkedPos.orElse(null));
	}
}