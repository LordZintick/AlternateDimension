package com.lordkittycat.alternate_dimension.procedures;

import com.github.lordzintick.init.AlternateDimensionModComponents;
import com.github.lordzintick.world.RiftGeneratorActionPayload;
import com.github.lordzintick.world.WorldFeature;
import com.github.lordzintick.world.WorldLinkComponent;
import com.github.lordzintick.world.WorldModifier;
import com.lordkittycat.alternate_dimension.block.entity.RiftGeneratorBlockEntity;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import java.util.ArrayList;
import java.util.Optional;

public class CreateLinkExecutorProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		BlockPos pos = BlockPos.containing(x, y, z);

		if (!world.isClientSide()) return;

		ClientPacketDistributor.sendToServer(new RiftGeneratorActionPayload(RiftGeneratorActionPayload.Action.CREATE_LINK, pos));
	}
}