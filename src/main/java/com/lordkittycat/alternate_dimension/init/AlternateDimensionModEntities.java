/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.lordkittycat.alternate_dimension.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import com.lordkittycat.alternate_dimension.entity.*;
import com.lordkittycat.alternate_dimension.AlternateDimensionMod;

@EventBusSubscriber
public class AlternateDimensionModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, AlternateDimensionMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<PlusProjectileEntity>> PLUS_PROJECTILE = register("plus_projectile",
			EntityType.Builder.<PlusProjectileEntity>of(PlusProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<BeetleEntity>> BEETLE = register("beetle",
			EntityType.Builder.<BeetleEntity>of(BeetleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.4f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<VarProjectileEntity>> VAR_PROJECTILE = register("var_projectile",
			EntityType.Builder.<VarProjectileEntity>of(VarProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<WaiterEntity>> WAITER = register("waiter",
			EntityType.Builder.<WaiterEntity>of(WaiterEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FriendlyBeetleEntity>> FRIENDLY_BEETLE = register("friendly_beetle",
			EntityType.Builder.<FriendlyBeetleEntity>of(FriendlyBeetleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<BreadstickProjectileEntity>> BREADSTICK_PROJECTILE = register("breadstick_projectile",
			EntityType.Builder.<BreadstickProjectileEntity>of(BreadstickProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ChefEntity>> CHEF = register("chef",
			EntityType.Builder.<ChefEntity>of(ChefEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<RedGummyBearEntity>> RED_GUMMY_BEAR = register("red_gummy_bear",
			EntityType.Builder.<RedGummyBearEntity>of(RedGummyBearEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1.2f, 1.2f));
	public static final DeferredHolder<EntityType<?>, EntityType<BlueGummyBearEntity>> BLUE_GUMMY_BEAR = register("blue_gummy_bear",
			EntityType.Builder.<BlueGummyBearEntity>of(BlueGummyBearEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1.2f, 1.2f));
	public static final DeferredHolder<EntityType<?>, EntityType<GreenGummyBearMobEntity>> GREEN_GUMMY_BEAR_MOB = register("green_gummy_bear_mob",
			EntityType.Builder.<GreenGummyBearMobEntity>of(GreenGummyBearMobEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1.2f, 1.2f));
	public static final DeferredHolder<EntityType<?>, EntityType<ElfEntity>> ELF = register("elf", EntityType.Builder.<ElfEntity>of(ElfEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkyTurtleEntity>> SKY_TURTLE = register("sky_turtle",
			EntityType.Builder.<SkyTurtleEntity>of(SkyTurtleEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(1f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<CorruptedElfEntity>> CORRUPTED_ELF = register("corrupted_elf",
			EntityType.Builder.<CorruptedElfEntity>of(CorruptedElfEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<NSquaredProjectileEntity>> N_SQUARED_PROJECTILE = register("n_squared_projectile",
			EntityType.Builder.<NSquaredProjectileEntity>of(NSquaredProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<DarkWolfEntity>> DARK_WOLF = register("dark_wolf",
			EntityType.Builder.<DarkWolfEntity>of(DarkWolfEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 0.9f));
	public static final DeferredHolder<EntityType<?>, EntityType<GingerbreadWarriorEntity>> GINGERBREAD_WARRIOR = register("gingerbread_warrior",
			EntityType.Builder.<GingerbreadWarriorEntity>of(GingerbreadWarriorEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.9f));
	public static final DeferredHolder<EntityType<?>, EntityType<LifeSpiritEntity>> LIFE_SPIRIT = register("life_spirit",
			EntityType.Builder.<LifeSpiritEntity>of(LifeSpiritEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FireSpiritEntity>> FIRE_SPIRIT = register("fire_spirit",
			EntityType.Builder.<FireSpiritEntity>of(FireSpiritEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<IceSpiritEntity>> ICE_SPIRIT = register("ice_spirit",
			EntityType.Builder.<IceSpiritEntity>of(IceSpiritEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CandySpiritEntity>> CANDY_SPIRIT = register("candy_spirit",
			EntityType.Builder.<CandySpiritEntity>of(CandySpiritEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MeteoroidEntity>> METEOROID = register("meteoroid",
			EntityType.Builder.<MeteoroidEntity>of(MeteoroidEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(5f, 5f));
	public static final DeferredHolder<EntityType<?>, EntityType<AzureBoatEntity>> AZURE_BOAT = register("azure_boat",
			EntityType.Builder.<AzureBoatEntity>of(AzureBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<AzureChestBoatEntity>> AZURE_CHEST_BOAT = register("azure_chest_boat",
			EntityType.Builder.<AzureChestBoatEntity>of(AzureChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<ScorchedBoatEntity>> SCORCHED_BOAT = register("scorched_boat",
			EntityType.Builder.<ScorchedBoatEntity>of(ScorchedBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<ScorchedChestBoatEntity>> SCORCHED_CHEST_BOAT = register("scorched_chest_boat",
			EntityType.Builder.<ScorchedChestBoatEntity>of(ScorchedChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<RedwoodBoatEntity>> REDWOOD_BOAT = register("redwood_boat",
			EntityType.Builder.<RedwoodBoatEntity>of(RedwoodBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<RedwoodChestBoatEntity>> REDWOOD_CHEST_BOAT = register("redwood_chest_boat",
			EntityType.Builder.<RedwoodChestBoatEntity>of(RedwoodChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<ShroomiteEntity>> SHROOMITE = register("shroomite",
			EntityType.Builder.<ShroomiteEntity>of(ShroomiteEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<BeetleBruteEntity>> BEETLE_BRUTE = register("beetle_brute",
			EntityType.Builder.<BeetleBruteEntity>of(BeetleBruteEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.4f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<BeetleChaserEntity>> BEETLE_CHASER = register("beetle_chaser",
			EntityType.Builder.<BeetleChaserEntity>of(BeetleChaserEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.notInPeaceful().sized(0.4f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<HallowedOneEntity>> HALLOWED_ONE = register("hallowed_one",
			EntityType.Builder.<HallowedOneEntity>of(HallowedOneEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PineBoatEntity>> PINE_BOAT = register("pine_boat",
			EntityType.Builder.<PineBoatEntity>of(PineBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<PineChestBoatEntity>> PINE_CHEST_BOAT = register("pine_chest_boat",
			EntityType.Builder.<PineChestBoatEntity>of(PineChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<BeetleQueenEntity>> BEETLE_QUEEN = register("beetle_queen",
			EntityType.Builder.<BeetleQueenEntity>of(BeetleQueenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.4f, 0.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<GreenwoodBoatEntity>> GREENWOOD_BOAT = register("greenwood_boat",
			EntityType.Builder.<GreenwoodBoatEntity>of(GreenwoodBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<GreenwoodChestBoatEntity>> GREENWOOD_CHEST_BOAT = register("greenwood_chest_boat",
			EntityType.Builder.<GreenwoodChestBoatEntity>of(GreenwoodChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<CandyflossBoatEntity>> CANDYFLOSS_BOAT = register("candyfloss_boat",
			EntityType.Builder.<CandyflossBoatEntity>of(CandyflossBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<CandyflossChestBoatEntity>> CANDYFLOSS_CHEST_BOAT = register("candyfloss_chest_boat",
			EntityType.Builder.<CandyflossChestBoatEntity>of(CandyflossChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<SporeSpreaderEntity>> SPORE_SPREADER = register("spore_spreader",
			EntityType.Builder.<SporeSpreaderEntity>of(SporeSpreaderEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.9f, 1.2f));
	public static final DeferredHolder<EntityType<?>, EntityType<WillowBoatEntity>> WILLOW_BOAT = register("willow_boat",
			EntityType.Builder.<WillowBoatEntity>of(WillowBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<WillowChestBoatEntity>> WILLOW_CHEST_BOAT = register("willow_chest_boat",
			EntityType.Builder.<WillowChestBoatEntity>of(WillowChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<AxiomorphEntity>> AXIOMORPH = register("axiomorph",
			EntityType.Builder.<AxiomorphEntity>of(AxiomorphEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BrimwoodBoatEntity>> BRIMWOOD_BOAT = register("brimwood_boat",
			EntityType.Builder.<BrimwoodBoatEntity>of(BrimwoodBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<BrimwoodChestBoatEntity>> BRIMWOOD_CHEST_BOAT = register("brimwood_chest_boat",
			EntityType.Builder.<BrimwoodChestBoatEntity>of(BrimwoodChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<SolarBoatEntity>> SOLAR_BOAT = register("solar_boat",
			EntityType.Builder.<SolarBoatEntity>of(SolarBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<SolarChestBoatEntity>> SOLAR_CHEST_BOAT = register("solar_chest_boat",
			EntityType.Builder.<SolarChestBoatEntity>of(SolarChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<ArminioniteEntity>> ARMINIONITE = register("arminionite",
			EntityType.Builder.<ArminioniteEntity>of(ArminioniteEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PuffEntity>> PUFF = register("puff",
			EntityType.Builder.<PuffEntity>of(PuffEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<MimicEntity>> MIMIC = register("mimic",
			EntityType.Builder.<MimicEntity>of(MimicEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<BeholderEntity>> BEHOLDER = register("beholder",
			EntityType.Builder.<BeholderEntity>of(BeholderEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EquationiteEntity>> EQUATIONITE = register("equationite",
			EntityType.Builder.<EquationiteEntity>of(EquationiteEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EquationiteEntityProjectile>> EQUATIONITE_PROJECTILE = register("projectile_equationite",
			EntityType.Builder.<EquationiteEntityProjectile>of(EquationiteEntityProjectile::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, registryname))));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		BeetleEntity.init(event);
		WaiterEntity.init(event);
		FriendlyBeetleEntity.init(event);
		ChefEntity.init(event);
		RedGummyBearEntity.init(event);
		BlueGummyBearEntity.init(event);
		GreenGummyBearMobEntity.init(event);
		ElfEntity.init(event);
		SkyTurtleEntity.init(event);
		CorruptedElfEntity.init(event);
		DarkWolfEntity.init(event);
		GingerbreadWarriorEntity.init(event);
		LifeSpiritEntity.init(event);
		FireSpiritEntity.init(event);
		IceSpiritEntity.init(event);
		CandySpiritEntity.init(event);
		MeteoroidEntity.init(event);
		ShroomiteEntity.init(event);
		BeetleBruteEntity.init(event);
		BeetleChaserEntity.init(event);
		HallowedOneEntity.init(event);
		BeetleQueenEntity.init(event);
		SporeSpreaderEntity.init(event);
		AxiomorphEntity.init(event);
		ArminioniteEntity.init(event);
		PuffEntity.init(event);
		MimicEntity.init(event);
		BeholderEntity.init(event);
		EquationiteEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(BEETLE.get(), BeetleEntity.createAttributes().build());
		event.put(WAITER.get(), WaiterEntity.createAttributes().build());
		event.put(FRIENDLY_BEETLE.get(), FriendlyBeetleEntity.createAttributes().build());
		event.put(CHEF.get(), ChefEntity.createAttributes().build());
		event.put(RED_GUMMY_BEAR.get(), RedGummyBearEntity.createAttributes().build());
		event.put(BLUE_GUMMY_BEAR.get(), BlueGummyBearEntity.createAttributes().build());
		event.put(GREEN_GUMMY_BEAR_MOB.get(), GreenGummyBearMobEntity.createAttributes().build());
		event.put(ELF.get(), ElfEntity.createAttributes().build());
		event.put(SKY_TURTLE.get(), SkyTurtleEntity.createAttributes().build());
		event.put(CORRUPTED_ELF.get(), CorruptedElfEntity.createAttributes().build());
		event.put(DARK_WOLF.get(), DarkWolfEntity.createAttributes().build());
		event.put(GINGERBREAD_WARRIOR.get(), GingerbreadWarriorEntity.createAttributes().build());
		event.put(LIFE_SPIRIT.get(), LifeSpiritEntity.createAttributes().build());
		event.put(FIRE_SPIRIT.get(), FireSpiritEntity.createAttributes().build());
		event.put(ICE_SPIRIT.get(), IceSpiritEntity.createAttributes().build());
		event.put(CANDY_SPIRIT.get(), CandySpiritEntity.createAttributes().build());
		event.put(METEOROID.get(), MeteoroidEntity.createAttributes().build());
		event.put(SHROOMITE.get(), ShroomiteEntity.createAttributes().build());
		event.put(BEETLE_BRUTE.get(), BeetleBruteEntity.createAttributes().build());
		event.put(BEETLE_CHASER.get(), BeetleChaserEntity.createAttributes().build());
		event.put(HALLOWED_ONE.get(), HallowedOneEntity.createAttributes().build());
		event.put(BEETLE_QUEEN.get(), BeetleQueenEntity.createAttributes().build());
		event.put(SPORE_SPREADER.get(), SporeSpreaderEntity.createAttributes().build());
		event.put(AXIOMORPH.get(), AxiomorphEntity.createAttributes().build());
		event.put(ARMINIONITE.get(), ArminioniteEntity.createAttributes().build());
		event.put(PUFF.get(), PuffEntity.createAttributes().build());
		event.put(MIMIC.get(), MimicEntity.createAttributes().build());
		event.put(BEHOLDER.get(), BeholderEntity.createAttributes().build());
		event.put(EQUATIONITE.get(), EquationiteEntity.createAttributes().build());
	}
}