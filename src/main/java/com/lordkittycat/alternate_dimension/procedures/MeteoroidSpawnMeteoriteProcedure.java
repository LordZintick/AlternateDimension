package com.lordkittycat.alternate_dimension.procedures;

import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

public class MeteoroidSpawnMeteoriteProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, (y + 2), z, 5, Level.ExplosionInteraction.MOB);
		if (world instanceof ServerLevel _serverworld) {
			StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("alternate_dimension", "meteorite_nocrater"));
			if (template != null) {
				template.placeInWorld(_serverworld, BlockPos.containing(x - 2, y - 2, z - 2), BlockPos.containing(x - 2, y - 2, z - 2),
						new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.getRandom())).setMirror(Mirror.values()[_serverworld.getRandom().nextInt(2)]).setIgnoreEntities(false), _serverworld.getRandom(), 3);
			}
		}
		if (!entity.level().isClientSide())
			entity.discard();
		if (world instanceof ServerLevel _level)
			_level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 200, 3, 3, 3, 0);
	}
}