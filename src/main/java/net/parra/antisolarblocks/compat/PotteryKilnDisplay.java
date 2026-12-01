
package net.parra.antisolarblocks.compat;

import com.mojang.serialization.MapCodec;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.DisplaySerializer;
import me.shedaniel.rei.api.common.display.basic.BasicDisplay;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.World;

import java.util.List;
import net.parra.antisolarblocks.recipe.custom.PotteryKilnRecipe;

public class PotteryKilnDisplay extends BasicDisplay {

    public PotteryKilnDisplay(
            List<EntryIngredient> inputs,
            List<EntryIngredient> outputs
    ) {
        super(inputs, outputs);
    }

    public PotteryKilnDisplay(PotteryKilnRecipe recipe) {
        super(
                EntryIngredients.ofIngredients(recipe.getIngredientsList()),
                List.of(
                        EntryIngredients.ofItemStacks(
                                List.of(recipe.getResultStack())
                        )
                )
        );
    }

    public PotteryKilnDisplay(ShapelessCraftingRecipeDisplay recipe) {
        super(
                EntryIngredients.ofSlotDisplays(recipe.ingredients()),
                List.of(
                        EntryIngredients.ofSlotDisplay(recipe.result())
                )
        );
    }

    public static final MapCodec<PotteryKilnDisplay> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    instance.group(
                            EntryIngredient.codec()
                                    .listOf()
                                    .fieldOf("inputs")
                                    .forGetter(PotteryKilnDisplay::getInputEntries),

                            EntryIngredient.codec()
                                    .listOf()
                                    .fieldOf("outputs")
                                    .forGetter(PotteryKilnDisplay::getOutputEntries)
                    ).apply(instance, PotteryKilnDisplay::new)
            );

    public static final PacketCodec<RegistryByteBuf, PotteryKilnDisplay> PACKET_CODEC =
            PacketCodec.tuple(
                    EntryIngredient.streamCodec()
                            .collect(PacketCodecs.toList()),
                    PotteryKilnDisplay::getInputEntries,

                    EntryIngredient.streamCodec()
                            .collect(PacketCodecs.toList()),
                    PotteryKilnDisplay::getOutputEntries,

                    PotteryKilnDisplay::new
            );

    public static final DisplaySerializer<PotteryKilnDisplay> SERIALIZER =
            DisplaySerializer.of(CODEC, PACKET_CODEC);

    @Override
    public DisplaySerializer<PotteryKilnDisplay> getSerializer() {
        return SERIALIZER;
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return PotteryKilnCategory.POTTERY_KILN;
    }
}
