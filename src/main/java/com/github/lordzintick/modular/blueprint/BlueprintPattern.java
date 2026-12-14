package com.github.lordzintick.modular.blueprint;

import com.github.lordzintick.util.CraftingPattern;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Map;

public record BlueprintPattern(
        CraftingPattern craftingPattern,
        int materialCost
) {
    public static final Codec<BlueprintPattern> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            CraftingPattern.MAP_CODEC.forGetter(BlueprintPattern::craftingPattern),
            Codec.INT.optionalFieldOf("material_cost", 1).forGetter(BlueprintPattern::materialCost)
    ).apply(instance, BlueprintPattern::new));

    public boolean matches(CraftingInput input) {
        return craftingPattern.matches(input);
    }

    public List<String> pattern() {return craftingPattern.pattern();}
    public Map<String, Ingredient> key() {return craftingPattern.key();}
}
