package net.parra.antisolarblocks.entity.custom;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.RecipeInput;

public record PotteryKilnInput(ItemStack[] stacks) implements RecipeInput {

    public PotteryKilnInput {
        if (stacks == null || stacks.length != 6) {
            throw new IllegalArgumentException(
                    "Pottery kiln requires exactly 6 input slots"
            );
        }
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        if (slot < 0 || slot >= stacks.length) {
            throw new IndexOutOfBoundsException("Invalid kiln slot: " + slot);
        }

        return stacks[slot];
    }

    @Override
    public int size() {
        return 6;
    }

    public int getSize() {
        return stacks.length;
    }
}