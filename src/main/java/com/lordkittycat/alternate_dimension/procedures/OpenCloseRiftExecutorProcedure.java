package com.lordkittycat.alternate_dimension.procedures;

import com.github.lordzintick.world.RiftGeneratorActionPayload;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public class OpenCloseRiftExecutorProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		BlockPos pos = BlockPos.containing(x, y, z);

		if (!world.isClientSide()) return;

		ClientPacketDistributor.sendToServer(new RiftGeneratorActionPayload(RiftGeneratorActionPayload.Action.TOGGLE_RIFT, pos));
	}
}