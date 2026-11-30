package com.lordkittycat.alternate_dimension.procedures;

import net.minecraft.world.entity.Entity;

public class ReducePuffSnipCooldownProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getPersistentData().getDoubleOr("snip_cooldown", 0) > 0) {
			entity.getPersistentData().putDouble("snip_cooldown", (entity.getPersistentData().getDoubleOr("snip_cooldown", 0) - 1));
		}
	}
}