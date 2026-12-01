package net.parra.antisolarblocks.compat;

import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.registry.screen.ScreenRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.recipe.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.parra.antisolarblocks.AntisolarBlocks;
import net.parra.antisolarblocks.block.ModBlocks;
import net.parra.antisolarblocks.screen.custom.PotteryKilnScreen;
import net.parra.antisolarblocks.recipe.custom.PotteryKilnRecipe;
import net.parra.antisolarblocks.recipe.ModRecipeTypes;

public class AntisolarblocksREIClient implements REIClientPlugin {

    @Override
    public void registerCategories(CategoryRegistry registry) {

        registry.add(new PotteryKilnCategory());

        registry.addWorkstations(
                PotteryKilnCategory.POTTERY_KILN,
                EntryStacks.of(ModBlocks.POTTERY_KILN)
        );
    }

    @Override
    public void registerDisplays(DisplayRegistry registry) {
        AntisolarBlocks.LOGGER.info("REI: registerDisplays called");

        registry.beginRecipeFiller(ShapelessCraftingRecipeDisplay.class)
                .filter(display -> {
                    AntisolarBlocks.LOGGER.info(
                            "REI: Candidate display received"
                    );

                    AntisolarBlocks.LOGGER.info(
                            "REI: Crafting station = "
                                    + display.craftingStation()
                    );

                    AntisolarBlocks.LOGGER.info(
                            "REI: Station class = "
                                    + display.craftingStation().getClass().getName()
                    );

                    return true;
                })
                .fill((display, recipeId) -> {
                    AntisolarBlocks.LOGGER.info(
                            "REI: Filler invoked for " + recipeId
                    );

                    return new PotteryKilnDisplay(display);
                });
    }


@Override
    public void registerScreens (ScreenRegistry registry){
        registry.registerClickArea(screen -> new Rectangle(((screen.width - 176) / 2) + 78,
                        ((screen.height - 166) / 2) + 30, 20, 25), PotteryKilnScreen.class,
                PotteryKilnCategory.POTTERY_KILN);
    }
}
