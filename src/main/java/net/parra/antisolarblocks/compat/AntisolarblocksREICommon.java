
package net.parra.antisolarblocks.compat;

import me.shedaniel.rei.api.common.display.DisplaySerializerRegistry;
import me.shedaniel.rei.api.common.plugins.REICommonPlugin;
import me.shedaniel.rei.api.common.registry.display.ServerDisplayRegistry;
import net.minecraft.util.Identifier;
import net.parra.antisolarblocks.AntisolarBlocks;
import net.parra.antisolarblocks.recipe.custom.PotteryKilnRecipe;
import net.parra.antisolarblocks.recipe.ModRecipeTypes;

public class AntisolarblocksREICommon implements REICommonPlugin {

    @Override
    public void registerDisplays(ServerDisplayRegistry registry) {
        registry.beginRecipeFiller(PotteryKilnRecipe.class)
                .filterType(ModRecipeTypes.POTTERY_KILN)
                .fill(recipeEntry ->
                        new PotteryKilnDisplay(recipeEntry.value())
                );
    }

    @Override
    public void registerDisplaySerializer(DisplaySerializerRegistry registry) {
        registry.register(
                Identifier.of(AntisolarBlocks.MOD_ID, "pottery_kiln"),
                PotteryKilnDisplay.SERIALIZER
        );
    }
}
