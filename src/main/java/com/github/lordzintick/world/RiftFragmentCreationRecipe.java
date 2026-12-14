package com.github.lordzintick.world;

import com.github.lordzintick.init.AlternateDimensionModComponents;
import com.github.lordzintick.init.AlternateDimensionModRecipeSerializers;
import com.github.lordzintick.init.AlternateDimensionModRegistries;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class RiftFragmentCreationRecipe extends CustomRecipe {
    private static final RiftFragmentCreationRecipe INSTANCE = new RiftFragmentCreationRecipe();
    public static final MapCodec<RiftFragmentCreationRecipe> MAP_CODEC = MapCodec.unit(INSTANCE);
    public static final StreamCodec<RegistryFriendlyByteBuf, RiftFragmentCreationRecipe> STREAM_CODEC = StreamCodec.unit(INSTANCE);
    private RegistryAccess registryAccess;

    @Override
    public boolean matches(CraftingInput craftingInput, Level level) {
        registryAccess = level.registryAccess();
        return findMatchingPreset(craftingInput).isPresent();
    }

    @Override
    public ItemStack assemble(CraftingInput craftingInput) {
        Optional<WorldModifierPreset> preset = findMatchingPreset(craftingInput);
        return preset.map(WorldModifierPreset::getFragment).orElse(ItemStack.EMPTY);
    }

    private static Optional<WorldModifierPreset> findMatchingPreset(CraftingInput input) {
        Registry<WorldModifierPreset> registry = AlternateDimensionModRegistries.WORLD_MODIFIER_PRESETS;

        return registry.listElements()
                .map(Holder::value)
                .filter(preset -> preset.pattern().get().matches(input))
                .findFirst();
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return AlternateDimensionModRecipeSerializers.RIFT_FRAGMENT_CREATION.get();
    }
}
