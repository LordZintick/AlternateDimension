package com.github.lordzintick.world;

import com.github.lordzintick.init.AlternateDimensionModComponents;
import com.github.lordzintick.util.CraftingPattern;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;
import java.util.function.Supplier;

public record WorldModifierPreset(WorldModifier modifier, Supplier<CraftingPattern> pattern) {
    public ItemStack getFragment() {
        ItemStack frag = AlternateDimensionModItems.RIFT_FRAGMENT.toStack();
        frag.set(AlternateDimensionModComponents.WORLD_MODIFIER, modifier);
        return frag;
    }
}
