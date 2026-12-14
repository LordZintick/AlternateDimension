package com.github.lordzintick.init;

import com.github.lordzintick.item.ranged.ItemProjectile;
import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class AlternateDimensionCustomEntities {
    private static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(AlternateDimensionMod.MODID);

    public static final Supplier<EntityType<ItemProjectile>> ITEM_PROJ = ENTITIES.registerEntityType("item_projectile",
            ItemProjectile::new, MobCategory.MISC);

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}
