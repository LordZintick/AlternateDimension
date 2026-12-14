package com.github.lordzintick.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.crafting.CompoundIngredient;
import org.jspecify.annotations.NonNull;

import java.util.*;

public record CraftingPattern(
        List<String> pattern,
        Map<String, Ingredient> key
) {
    public static final MapCodec<CraftingPattern> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.STRING.listOf().fieldOf("pattern").forGetter(CraftingPattern::pattern),
            Codec.unboundedMap(Codec.STRING, Ingredient.CODEC).fieldOf("key").forGetter(CraftingPattern::key)
    ).apply(instance, CraftingPattern::new));

    public static final Codec<CraftingPattern> CODEC = MAP_CODEC.codec();

    public static CraftingPattern ring(Ingredient center, Ingredient ring) {
        return new CraftingPattern(List.of(
                "rrr",
                "rcr",
                "rrr"
        ), Map.of(
                "r", ring,
                "c", center
        ));
    }

    public static CraftingPattern center(Ingredient ing) {
        return new CraftingPattern(List.of(
                "   ",
                " c ",
                "   "
        ), Map.of(
                "c", ing
        ));
    }

    public static CraftingPattern row(Ingredient ing) {
        return new CraftingPattern(List.of(
                "   ",
                "iii",
                "   "
        ), Map.of(
                "i", ing
        ));
    }
    public static CraftingPattern column(Ingredient ing) {
        return new CraftingPattern(List.of(
                " i ",
                " i ",
                " i "
        ), Map.of(
                "i", ing
        ));
    }

    public static CraftingPattern star(Ingredient center, Ingredient points) {
        return new CraftingPattern(List.of(
                "p p",
                " c ",
                "p p"
        ), Map.of(
                "p", points,
                "c", center
        ));
    }

    public static CraftingPattern diamond(Ingredient center, Ingredient points) {
        return new CraftingPattern(List.of(
                " p ",
                "pcp",
                " p "
        ), Map.of(
                "p", points,
                "c", center
        ));
    }

    public static CraftingPattern merge(CraftingPattern first, CraftingPattern second) {
        if (first.pattern.size() != second.pattern.size()) throw new IllegalArgumentException("Cannot merge differently-sized patterns");
        HashMap<String, Ingredient> keyMap = new HashMap<>(first.key);
        Set<Map.Entry<String, Ingredient>> entries = new HashSet<>(first.key.entrySet());
        entries.addAll(second.key.entrySet());

        entries.forEach(e -> {
            if (keyMap.containsKey(e.getKey())) {
                keyMap.put(e.getKey(), CompoundIngredient.of(e.getValue(), keyMap.get(e.getKey())));
            }
        });

        ArrayList<String> pattern = mergePatterns(first, second);

        return new CraftingPattern(pattern, keyMap);
    }

    private static @NonNull ArrayList<String> mergePatterns(CraftingPattern first, CraftingPattern second) {
        ArrayList<String> pattern = new ArrayList<>(3);
        for (int i = 0; i < 3; i++) {
            StringBuilder builder = new StringBuilder(first.pattern.get(i));
            String overlayRow = second.pattern.get(i);
            int length = Math.min(builder.length(), overlayRow.length());

            for (int j = 0; j < length; j++) {
                char c = overlayRow.charAt(j);
                if (c != ' ') {
                    builder.setCharAt(j, c);
                }

                pattern.add(builder.toString());
            }
        }
        return pattern;
    }

    public boolean matches(CraftingInput input) {
        return matches(input, pattern, key);
    }

    public static boolean matches(CraftingInput input, List<String> pattern, Map<String, Ingredient> key) {
        if (pattern.isEmpty()) return false;

        int minRow = pattern.size(), maxRow = -1;
        int minCol = Integer.MAX_VALUE, maxCol = -1;

        for (int r = 0; r < pattern.size(); r++) {
            String row = pattern.get(r);
            for (int c = 0; c < row.length(); c++) {
                if (row.charAt(c) != ' ') {
                    minRow = Math.min(minRow, r);
                    maxRow = Math.max(maxRow, r);
                    minCol = Math.min(minCol, c);
                    maxCol = Math.max(maxCol, c);
                }
            }
        }

        if (maxRow < minRow || maxCol < minCol) return false;

        int trimmedHeight = (maxRow - minRow) + 1;
        int trimmedWidth = (maxCol - minCol) + 1;

        if (input.width() != trimmedWidth || input.height() != trimmedHeight) {
            return false;
        }

        for (int y = 0; y < trimmedHeight; y++) {
            String row = pattern.get(minRow + y);
            for (int x = 0; x < trimmedWidth; x++) {
                int colIdx = minCol + x;
                char symbol = colIdx < row.length() ? row.charAt(colIdx) : ' ';
                ItemStack stack = input.getItem(x, y);

                if (symbol == ' ') {
                    if (!stack.isEmpty()) return false;
                } else {
                    Ingredient ing = key.get(String.valueOf(symbol));
                    if (ing == null || !ing.test(stack)) return false;
                }
            }
        }
        return true;
    }

    private boolean matchesAtOffset(CraftingInput input, int offsetX, int offsetY, int patWidth, int patHeight) {
        for (int y = 0; y < input.height(); y++) {
            for (int x = 0; x < input.width(); x++) {
                ItemStack stack = input.getItem(x, y);
                int patX = x - offsetX;
                int patY = y - offsetY;

                if (patX >= 0 && patX < patWidth && patY >= 0 && patY < patHeight) {
                    char symbol = pattern.get(patY).charAt(patX);
                    if (symbol == ' ') {
                        if (!stack.isEmpty()) return false;
                    } else {
                        Ingredient ing = key.get(String.valueOf(symbol));
                        if (ing == null || !ing.test(stack)) return false;
                    }
                } else if (!stack.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }
}
