package com.lordkittycat.alternate_dimension.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.server.level.ServerLevel;

import com.lordkittycat.alternate_dimension.init.AlternateDimensionModBlocks;

public class TheDirtBlockDropsProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((new Vec3(x, y, z)).equals((new Vec3(0, 128, 0)))) {
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(AlternateDimensionModBlocks.THE_DIRT_BLOCK.get()));
				entityToSpawn.setPickUpDelay(10);
				_level.addFreshEntity(entityToSpawn);
			}
		}
	}
}