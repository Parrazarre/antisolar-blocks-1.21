package net.parra.antisolarblocks.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;
import net.parra.antisolarblocks.AntisolarBlocks;
import net.parra.antisolarblocks.block.ModBlocks;
import net.parra.antisolarblocks.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {

                createShaped(RecipeCategory.MISC, ModBlocks.POTTERY_KILN, 1)
                        .input('C', ModItems.COBBLE)
                        .input('R', ModItemTagProvider.ModTags.Items.KILN_CRAFT)
                        .pattern("CC")
                        .pattern("RR")
                        .pattern("RR")
                        .criterion(hasItem(ModItems.COBBLE), conditionsFromItem(ModItems.COBBLE))
                        .offerTo(exporter);

                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ACACIA_PLANKS, Blocks.ACACIA_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BAMBOO_PLANKS, Blocks.BAMBOO_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BIRCH_PLANKS, Blocks.BIRCH_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CHERRY_PLANKS, Blocks.CHERRY_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CRIMSON_PLANKS, Blocks.CRIMSON_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_JUNGLE_PLANKS, Blocks.JUNGLE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MANGROVE_PLANKS, Blocks.MANGROVE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_OAK_PLANKS, Blocks.OAK_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DARK_OAK_PLANKS, Blocks.DARK_OAK_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SPRUCE_PLANKS, Blocks.SPRUCE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WARPED_PLANKS, Blocks.WARPED_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SUGAR_MAPLE_PLANKS, ModBlocks.SUGAR_MAPLE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WHITE_PINE_PLANKS, ModBlocks.WHITE_PINE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_YEW_PLANKS, ModBlocks.YEW_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PEAR_PLANKS, ModBlocks.PEAR_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MUSA_PLANKS, ModBlocks.MUSA_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ORANGE_PLANKS, ModBlocks.ORANGE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROWAN_PLANKS, ModBlocks.ROWAN_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLUE_MAHOE_PLANKS, ModBlocks.BLUE_MAHOE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_MANGO_PLANKS, ModBlocks.MANGO_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ANDESITE, Blocks.ANDESITE_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ANDESITE_BRICKS, ModBlocks.ANDESITE_BRICK_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BLUESCHIST, ModBlocks.BLUESCHIST_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_JADE, ModBlocks.JADE_BLOCK_SLAB);
                offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GREENSCHIST, ModBlocks.GREENSCHIST_SLAB);

                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANDESITE_BRICKS, Blocks.POLISHED_ANDESITE);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE, Blocks.DRIPSTONE_BLOCK);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICKS, ModBlocks.POLISHED_DRIPSTONE);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_TILES, ModBlocks.DRIPSTONE_BRICKS);

                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANCIENT_CLAY, ModItems.ANCIENT_CLAY_BALL);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANCIENT_BRICKS, ModItems.ANCIENT_BRICK);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLESTONE_BRICKS, ModItems.COBBLE_BRICK);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TUFFACIOUS_CLAY, ModItems.TUFFACIOUS_CLAY_BALL);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.KAOLINITE_CLAY, ModItems.KAOLINITE_CLAY_CHUNK);
                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.KAOLINITE_BRICKS, ModItems.KAOLINITE_BRICK);

                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.COBBLE,RecipeCategory.MISC, Blocks.COBBLESTONE);
                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.JADE,RecipeCategory.MISC, ModBlocks.JADE_BLOCK);
                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.ROSE_QUARTZ,RecipeCategory.MISC, ModBlocks.RAW_ROSE_QUARTZ);
                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.CHAROITE,RecipeCategory.MISC, ModBlocks.CHAROITE_BLOCK);
                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.HIMALAYAN_SALT,RecipeCategory.MISC, ModBlocks.KHEWRA_SALT_BLOCK);
                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.SALT,RecipeCategory.MISC, ModBlocks.SALT_BLOCK);
                offerReversibleCompactingRecipes(RecipeCategory.FOOD, ModItems.PEAR,RecipeCategory.MISC, ModBlocks.GIANT_PEAR);
                offerReversibleCompactingRecipes(RecipeCategory.FOOD, ModItems.BANANA,RecipeCategory.MISC, ModBlocks.BANANA_BUNCH);

                offerBarkBlockRecipe( ModBlocks.SUGAR_MAPLE_WOOD, ModBlocks.SUGAR_MAPLE_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD, ModBlocks.STRIPPED_SUGAR_MAPLE_LOG);
                offerPlanksRecipe( ModBlocks.SUGAR_MAPLE_PLANKS, ModItemTagProvider.ModTags.Items.SUGAR_MAPLE_LOGS, 4);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SUGAR_MAPLE_SLAB, ModBlocks.SUGAR_MAPLE_PLANKS);
                createShaped(RecipeCategory.MISC, ModBlocks.SUGAR_MAPLE_STAIRS, 4)
                        .input('T', ModBlocks.SUGAR_MAPLE_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SUGAR_MAPLE_PLANKS), conditionsFromItem(ModBlocks.SUGAR_MAPLE_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.SUGAR_MAPLE_FENCE, Ingredient.ofItems(ModBlocks.SUGAR_MAPLE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.SUGAR_MAPLE_PLANKS), conditionsFromItem(ModBlocks.SUGAR_MAPLE_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.SUGAR_MAPLE_FENCE_GATE, Ingredient.ofItems(ModBlocks.SUGAR_MAPLE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.SUGAR_MAPLE_PLANKS), conditionsFromItem(ModBlocks.SUGAR_MAPLE_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.SUGAR_MAPLE_DOOR, Ingredient.ofItems(ModBlocks.SUGAR_MAPLE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.SUGAR_MAPLE_PLANKS), conditionsFromItem(ModBlocks.SUGAR_MAPLE_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.SUGAR_MAPLE_TRAPDOOR, Ingredient.ofItems(ModBlocks.SUGAR_MAPLE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.SUGAR_MAPLE_PLANKS), conditionsFromItem(ModBlocks.SUGAR_MAPLE_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.SUGAR_MAPLE_PRESSURE_PLATE, ModBlocks.SUGAR_MAPLE_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.SUGAR_MAPLE_BUTTON)
                        .input(ModBlocks.SUGAR_MAPLE_PLANKS)
                        .criterion(hasItem(ModBlocks.SUGAR_MAPLE_PLANKS), conditionsFromItem(ModBlocks.SUGAR_MAPLE_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.WHITE_PINE_WOOD, ModBlocks.WHITE_PINE_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_WHITE_PINE_WOOD, ModBlocks.STRIPPED_WHITE_PINE_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_PINE_SLAB, ModBlocks.WHITE_PINE_PLANKS);
                offerPlanksRecipe( ModBlocks.WHITE_PINE_PLANKS, ModItemTagProvider.ModTags.Items.WHITE_PINE_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_PINE_STAIRS, 4)
                        .input('T', ModBlocks.WHITE_PINE_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.WHITE_PINE_PLANKS), conditionsFromItem(ModBlocks.WHITE_PINE_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.WHITE_PINE_FENCE, Ingredient.ofItems(ModBlocks.WHITE_PINE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.WHITE_PINE_PLANKS), conditionsFromItem(ModBlocks.WHITE_PINE_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.WHITE_PINE_FENCE_GATE, Ingredient.ofItems(ModBlocks.WHITE_PINE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.WHITE_PINE_PLANKS), conditionsFromItem(ModBlocks.WHITE_PINE_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.WHITE_PINE_DOOR, Ingredient.ofItems(ModBlocks.WHITE_PINE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.WHITE_PINE_PLANKS), conditionsFromItem(ModBlocks.WHITE_PINE_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.WHITE_PINE_TRAPDOOR, Ingredient.ofItems(ModBlocks.WHITE_PINE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.WHITE_PINE_PLANKS), conditionsFromItem(ModBlocks.WHITE_PINE_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.WHITE_PINE_PRESSURE_PLATE, ModBlocks.WHITE_PINE_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.WHITE_PINE_BUTTON)
                        .input(ModBlocks.WHITE_PINE_PLANKS)
                        .criterion(hasItem(ModBlocks.WHITE_PINE_PLANKS), conditionsFromItem(ModBlocks.WHITE_PINE_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.YEW_WOOD, ModBlocks.YEW_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_YEW_WOOD, ModBlocks.STRIPPED_YEW_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YEW_SLAB, ModBlocks.YEW_PLANKS);
                offerPlanksRecipe( ModBlocks.YEW_PLANKS, ModItemTagProvider.ModTags.Items.YEW_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.YEW_STAIRS, 4)
                        .input('T', ModBlocks.YEW_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.YEW_PLANKS), conditionsFromItem(ModBlocks.YEW_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.YEW_FENCE, Ingredient.ofItems(ModBlocks.YEW_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.YEW_PLANKS), conditionsFromItem(ModBlocks.YEW_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.YEW_FENCE_GATE, Ingredient.ofItems(ModBlocks.YEW_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.YEW_PLANKS), conditionsFromItem(ModBlocks.YEW_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.YEW_DOOR, Ingredient.ofItems(ModBlocks.YEW_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.YEW_PLANKS), conditionsFromItem(ModBlocks.YEW_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.YEW_TRAPDOOR, Ingredient.ofItems(ModBlocks.YEW_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.YEW_PLANKS), conditionsFromItem(ModBlocks.YEW_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.YEW_PRESSURE_PLATE, ModBlocks.YEW_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.YEW_BUTTON)
                        .input(ModBlocks.YEW_PLANKS)
                        .criterion(hasItem(ModBlocks.YEW_PLANKS), conditionsFromItem(ModBlocks.YEW_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.PEAR_WOOD, ModBlocks.PEAR_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_PEAR_WOOD, ModBlocks.STRIPPED_PEAR_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PEAR_SLAB, ModBlocks.PEAR_PLANKS);
                offerPlanksRecipe( ModBlocks.PEAR_PLANKS, ModItemTagProvider.ModTags.Items.PEAR_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.PEAR_STAIRS, 4)
                        .input('T', ModBlocks.PEAR_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PEAR_PLANKS), conditionsFromItem(ModBlocks.PEAR_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.PEAR_FENCE, Ingredient.ofItems(ModBlocks.PEAR_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.PEAR_PLANKS), conditionsFromItem(ModBlocks.PEAR_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.PEAR_FENCE_GATE, Ingredient.ofItems(ModBlocks.PEAR_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.PEAR_PLANKS), conditionsFromItem(ModBlocks.PEAR_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.PEAR_DOOR, Ingredient.ofItems(ModBlocks.PEAR_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.PEAR_PLANKS), conditionsFromItem(ModBlocks.PEAR_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.PEAR_TRAPDOOR, Ingredient.ofItems(ModBlocks.PEAR_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.PEAR_PLANKS), conditionsFromItem(ModBlocks.PEAR_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.PEAR_PRESSURE_PLATE, ModBlocks.PEAR_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.PEAR_BUTTON)
                        .input(ModBlocks.PEAR_PLANKS)
                        .criterion(hasItem(ModBlocks.PEAR_PLANKS), conditionsFromItem(ModBlocks.PEAR_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.MUSA_WOOD, ModBlocks.MUSA_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_MUSA_WOOD, ModBlocks.STRIPPED_MUSA_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MUSA_SLAB, ModBlocks.MUSA_PLANKS);
                offerPlanksRecipe( ModBlocks.MUSA_PLANKS, ModItemTagProvider.ModTags.Items.MUSA_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.MUSA_STAIRS, 4)
                        .input('T', ModBlocks.MUSA_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MUSA_PLANKS), conditionsFromItem(ModBlocks.MUSA_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.MUSA_FENCE, Ingredient.ofItems(ModBlocks.MUSA_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MUSA_PLANKS), conditionsFromItem(ModBlocks.MUSA_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.MUSA_FENCE_GATE, Ingredient.ofItems(ModBlocks.MUSA_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MUSA_PLANKS), conditionsFromItem(ModBlocks.MUSA_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.MUSA_DOOR, Ingredient.ofItems(ModBlocks.MUSA_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MUSA_PLANKS), conditionsFromItem(ModBlocks.MUSA_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.MUSA_TRAPDOOR, Ingredient.ofItems(ModBlocks.MUSA_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MUSA_PLANKS), conditionsFromItem(ModBlocks.MUSA_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.MUSA_PRESSURE_PLATE, ModBlocks.MUSA_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.MUSA_BUTTON)
                        .input(ModBlocks.MUSA_PLANKS)
                        .criterion(hasItem(ModBlocks.MUSA_PLANKS), conditionsFromItem(ModBlocks.MUSA_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.ORANGE_WOOD, ModBlocks.ORANGE_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_ORANGE_WOOD, ModBlocks.STRIPPED_ORANGE_LOG);
                offerBarkBlockRecipe( ModBlocks.LICHENOUS_ORANGE_WOOD, ModBlocks.LICHENOUS_ORANGE_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_SLAB, ModBlocks.ORANGE_PLANKS);
                offerPlanksRecipe( ModBlocks.ORANGE_PLANKS, ModItemTagProvider.ModTags.Items.ORANGE_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.ORANGE_STAIRS, 4)
                        .input('T', ModBlocks.ORANGE_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORANGE_PLANKS), conditionsFromItem(ModBlocks.ORANGE_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.ORANGE_FENCE, Ingredient.ofItems(ModBlocks.ORANGE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ORANGE_PLANKS), conditionsFromItem(ModBlocks.ORANGE_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.ORANGE_FENCE_GATE, Ingredient.ofItems(ModBlocks.ORANGE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ORANGE_PLANKS), conditionsFromItem(ModBlocks.ORANGE_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.ORANGE_DOOR, Ingredient.ofItems(ModBlocks.ORANGE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ORANGE_PLANKS), conditionsFromItem(ModBlocks.ORANGE_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.ORANGE_TRAPDOOR, Ingredient.ofItems(ModBlocks.ORANGE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ORANGE_PLANKS), conditionsFromItem(ModBlocks.ORANGE_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.ORANGE_PRESSURE_PLATE, ModBlocks.ORANGE_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.ORANGE_BUTTON)
                        .input(ModBlocks.ORANGE_PLANKS)
                        .criterion(hasItem(ModBlocks.ORANGE_PLANKS), conditionsFromItem(ModBlocks.ORANGE_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.ROWAN_WOOD, ModBlocks.ROWAN_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_ROWAN_WOOD, ModBlocks.STRIPPED_ROWAN_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROWAN_SLAB, ModBlocks.ROWAN_PLANKS);
                offerPlanksRecipe( ModBlocks.ROWAN_PLANKS, ModItemTagProvider.ModTags.Items.ROWAN_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.ROWAN_STAIRS, 4)
                        .input('T', ModBlocks.ROWAN_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ROWAN_PLANKS), conditionsFromItem(ModBlocks.ROWAN_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.ROWAN_FENCE, Ingredient.ofItems(ModBlocks.ROWAN_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ROWAN_PLANKS), conditionsFromItem(ModBlocks.ROWAN_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.ROWAN_FENCE_GATE, Ingredient.ofItems(ModBlocks.ROWAN_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ROWAN_PLANKS), conditionsFromItem(ModBlocks.ROWAN_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.ROWAN_DOOR, Ingredient.ofItems(ModBlocks.ROWAN_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ROWAN_PLANKS), conditionsFromItem(ModBlocks.ROWAN_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.ROWAN_TRAPDOOR, Ingredient.ofItems(ModBlocks.ROWAN_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.ROWAN_PLANKS), conditionsFromItem(ModBlocks.ROWAN_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.ROWAN_PRESSURE_PLATE, ModBlocks.ROWAN_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.ROWAN_BUTTON)
                        .input(ModBlocks.ROWAN_PLANKS)
                        .criterion(hasItem(ModBlocks.ROWAN_PLANKS), conditionsFromItem(ModBlocks.ROWAN_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.BLUE_MAHOE_WOOD, ModBlocks.BLUE_MAHOE_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_BLUE_MAHOE_WOOD, ModBlocks.STRIPPED_BLUE_MAHOE_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_MAHOE_SLAB, ModBlocks.BLUE_MAHOE_PLANKS);
                offerPlanksRecipe( ModBlocks.BLUE_MAHOE_PLANKS, ModItemTagProvider.ModTags.Items.BLUE_MAHOE_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.BLUE_MAHOE_STAIRS, 4)
                        .input('T', ModBlocks.BLUE_MAHOE_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLUE_MAHOE_PLANKS), conditionsFromItem(ModBlocks.BLUE_MAHOE_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.BLUE_MAHOE_FENCE, Ingredient.ofItems(ModBlocks.BLUE_MAHOE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.BLUE_MAHOE_PLANKS), conditionsFromItem(ModBlocks.BLUE_MAHOE_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.BLUE_MAHOE_FENCE_GATE, Ingredient.ofItems(ModBlocks.BLUE_MAHOE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.BLUE_MAHOE_PLANKS), conditionsFromItem(ModBlocks.BLUE_MAHOE_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.BLUE_MAHOE_DOOR, Ingredient.ofItems(ModBlocks.BLUE_MAHOE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.BLUE_MAHOE_PLANKS), conditionsFromItem(ModBlocks.BLUE_MAHOE_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.BLUE_MAHOE_TRAPDOOR, Ingredient.ofItems(ModBlocks.BLUE_MAHOE_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.BLUE_MAHOE_PLANKS), conditionsFromItem(ModBlocks.BLUE_MAHOE_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.BLUE_MAHOE_PRESSURE_PLATE, ModBlocks.BLUE_MAHOE_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.BLUE_MAHOE_BUTTON)
                        .input(ModBlocks.BLUE_MAHOE_PLANKS)
                        .criterion(hasItem(ModBlocks.BLUE_MAHOE_PLANKS), conditionsFromItem(ModBlocks.BLUE_MAHOE_PLANKS))
                        .offerTo(exporter);

                offerBarkBlockRecipe( ModBlocks.MANGO_WOOD, ModBlocks.MANGO_LOG);
                offerBarkBlockRecipe( ModBlocks.STRIPPED_MANGO_WOOD, ModBlocks.STRIPPED_MANGO_LOG);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MANGO_SLAB, ModBlocks.MANGO_PLANKS);
                offerPlanksRecipe( ModBlocks.MANGO_PLANKS, ModItemTagProvider.ModTags.Items.MANGO_LOGS, 4);
                createShaped(RecipeCategory.MISC, ModBlocks.MANGO_STAIRS, 4)
                        .input('T', ModBlocks.MANGO_PLANKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MANGO_PLANKS), conditionsFromItem(ModBlocks.MANGO_PLANKS))
                        .offerTo(exporter);
                createFenceRecipe(ModBlocks.MANGO_FENCE, Ingredient.ofItems(ModBlocks.MANGO_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MANGO_PLANKS), conditionsFromItem(ModBlocks.MANGO_PLANKS))
                        .offerTo(exporter);
                createFenceGateRecipe(ModBlocks.MANGO_FENCE_GATE, Ingredient.ofItems(ModBlocks.MANGO_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MANGO_PLANKS), conditionsFromItem(ModBlocks.MANGO_PLANKS))
                        .offerTo(exporter);
                createDoorRecipe(ModBlocks.MANGO_DOOR, Ingredient.ofItems(ModBlocks.MANGO_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MANGO_PLANKS), conditionsFromItem(ModBlocks.MANGO_PLANKS))
                        .offerTo(exporter);
                createTrapdoorRecipe(ModBlocks.MANGO_TRAPDOOR, Ingredient.ofItems(ModBlocks.MANGO_PLANKS.asItem()))
                        .criterion(hasItem(ModBlocks.MANGO_PLANKS), conditionsFromItem(ModBlocks.MANGO_PLANKS))
                        .offerTo(exporter);
                offerPressurePlateRecipe( ModBlocks.MANGO_PRESSURE_PLATE, ModBlocks.MANGO_PLANKS);
                createShapeless(RecipeCategory.REDSTONE, ModBlocks.MANGO_BUTTON)
                        .input(ModBlocks.MANGO_PLANKS)
                        .criterion(hasItem(ModBlocks.MANGO_PLANKS), conditionsFromItem(ModBlocks.MANGO_PLANKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROUGH_COBBLESTONE_BRICK_SLAB, ModBlocks.ROUGH_COBBLESTONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ROUGH_COBBLESTONE_BRICK_STAIRS, ModBlocks.ROUGH_COBBLESTONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ROUGH_COBBLESTONE_BRICK_SLAB, ModBlocks.ROUGH_COBBLESTONE_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ROUGH_COBBLESTONE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ROUGH_COBBLESTONE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ROUGH_COBBLESTONE_BRICKS), conditionsFromItem(ModBlocks.PUMICE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLESTONE_BRICK_SLAB, ModBlocks.COBBLESTONE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.COBBLESTONE_BRICK_WALL, ModBlocks.COBBLESTONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.COBBLESTONE_BRICK_STAIRS, ModBlocks.COBBLESTONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.COBBLESTONE_BRICK_SLAB, ModBlocks.COBBLESTONE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.COBBLESTONE_BRICK_WALL, ModBlocks.COBBLESTONE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.COBBLESTONE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.COBBLESTONE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.COBBLESTONE_BRICKS), conditionsFromItem(ModBlocks.COBBLESTONE_BRICKS))
                        .offerTo(exporter);

                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_CLAY_ROOF_TILES, Blocks.BLACK_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_CLAY_ROOF_TILES, Blocks.BLACK_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_CLAY_ROOF_TILE_SLAB, ModBlocks.BLACK_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_CLAY_ROOF_TILE_STAIRS, ModBlocks.BLACK_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_CLAY_ROOF_TILE_SLAB, ModBlocks.BLACK_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BLACK_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.BLACK_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLACK_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.BLACK_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_CLAY_ROOF_TILES, Blocks.GRAY_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_CLAY_ROOF_TILES, Blocks.GRAY_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_CLAY_ROOF_TILE_SLAB, ModBlocks.GRAY_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_CLAY_ROOF_TILE_STAIRS, ModBlocks.GRAY_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_CLAY_ROOF_TILE_SLAB, ModBlocks.GRAY_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GRAY_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.GRAY_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GRAY_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.GRAY_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES, Blocks.LIGHT_GRAY_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES, Blocks.LIGHT_GRAY_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_SLAB, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_STAIRS, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_SLAB, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_CLAY_ROOF_TILES, Blocks.WHITE_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_CLAY_ROOF_TILES, Blocks.WHITE_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_CLAY_ROOF_TILE_SLAB, ModBlocks.WHITE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_CLAY_ROOF_TILE_STAIRS, ModBlocks.WHITE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_CLAY_ROOF_TILE_SLAB, ModBlocks.WHITE_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.WHITE_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.WHITE_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.WHITE_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_CLAY_ROOF_TILES, Blocks.PINK_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_CLAY_ROOF_TILES, Blocks.PINK_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_CLAY_ROOF_TILE_SLAB, ModBlocks.PINK_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_CLAY_ROOF_TILE_STAIRS, ModBlocks.PINK_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_CLAY_ROOF_TILE_SLAB, ModBlocks.PINK_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PINK_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.PINK_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PINK_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.PINK_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_CLAY_ROOF_TILES, Blocks.MAGENTA_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_CLAY_ROOF_TILES, Blocks.MAGENTA_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_CLAY_ROOF_TILE_SLAB, ModBlocks.MAGENTA_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_CLAY_ROOF_TILE_STAIRS, ModBlocks.MAGENTA_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_CLAY_ROOF_TILE_SLAB, ModBlocks.MAGENTA_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.MAGENTA_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.MAGENTA_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MAGENTA_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.MAGENTA_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_CLAY_ROOF_TILES, Blocks.PURPLE_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_CLAY_ROOF_TILES, Blocks.PURPLE_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_CLAY_ROOF_TILE_SLAB, ModBlocks.PURPLE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_CLAY_ROOF_TILE_STAIRS, ModBlocks.PURPLE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_CLAY_ROOF_TILE_SLAB, ModBlocks.PURPLE_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PURPLE_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.PURPLE_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PURPLE_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.PURPLE_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_CLAY_ROOF_TILES, Blocks.BLUE_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_CLAY_ROOF_TILES, Blocks.BLUE_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_CLAY_ROOF_TILE_SLAB, ModBlocks.BLUE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_CLAY_ROOF_TILE_STAIRS, ModBlocks.BLUE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_CLAY_ROOF_TILE_SLAB, ModBlocks.BLUE_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BLUE_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.BLUE_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLUE_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.BLUE_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES, Blocks.LIGHT_BLUE_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES, Blocks.LIGHT_BLUE_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_SLAB, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_STAIRS, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_SLAB, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_CLAY_ROOF_TILES, Blocks.CYAN_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_CLAY_ROOF_TILES, Blocks.CYAN_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_CLAY_ROOF_TILE_SLAB, ModBlocks.CYAN_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_CLAY_ROOF_TILE_STAIRS, ModBlocks.CYAN_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_CLAY_ROOF_TILE_SLAB, ModBlocks.CYAN_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.CYAN_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.CYAN_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.CYAN_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.CYAN_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_CLAY_ROOF_TILES, Blocks.GREEN_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_CLAY_ROOF_TILES, Blocks.GREEN_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_CLAY_ROOF_TILE_SLAB, ModBlocks.GREEN_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_CLAY_ROOF_TILE_STAIRS, ModBlocks.GREEN_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_CLAY_ROOF_TILE_SLAB, ModBlocks.GREEN_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GREEN_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.GREEN_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GREEN_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.GREEN_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_CLAY_ROOF_TILES, Blocks.LIME_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_CLAY_ROOF_TILES, Blocks.LIME_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_CLAY_ROOF_TILE_SLAB, ModBlocks.LIME_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_CLAY_ROOF_TILE_STAIRS, ModBlocks.LIME_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_CLAY_ROOF_TILE_SLAB, ModBlocks.LIME_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIME_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.LIME_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIME_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.LIME_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_CLAY_ROOF_TILES, Blocks.YELLOW_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_CLAY_ROOF_TILES, Blocks.YELLOW_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_CLAY_ROOF_TILE_SLAB, ModBlocks.YELLOW_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_CLAY_ROOF_TILE_STAIRS, ModBlocks.YELLOW_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_CLAY_ROOF_TILE_SLAB, ModBlocks.YELLOW_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.YELLOW_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.YELLOW_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.YELLOW_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.YELLOW_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_CLAY_ROOF_TILES, Blocks.ORANGE_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_CLAY_ROOF_TILES, Blocks.ORANGE_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_CLAY_ROOF_TILE_SLAB, ModBlocks.ORANGE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_CLAY_ROOF_TILE_STAIRS, ModBlocks.ORANGE_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_CLAY_ROOF_TILE_SLAB, ModBlocks.ORANGE_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ORANGE_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.ORANGE_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORANGE_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.ORANGE_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_CLAY_ROOF_TILES, Blocks.RED_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_CLAY_ROOF_TILES, Blocks.RED_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_CLAY_ROOF_TILE_SLAB, ModBlocks.RED_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_CLAY_ROOF_TILE_STAIRS, ModBlocks.RED_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_CLAY_ROOF_TILE_SLAB, ModBlocks.RED_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RED_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.RED_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RED_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.RED_CLAY_ROOF_TILES))
                        .offerTo(exporter);
                offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_CLAY_ROOF_TILES, Blocks.BROWN_TERRACOTTA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_CLAY_ROOF_TILES, Blocks.BROWN_TERRACOTTA);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_CLAY_ROOF_TILE_SLAB, ModBlocks.BROWN_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_CLAY_ROOF_TILE_STAIRS, ModBlocks.BROWN_CLAY_ROOF_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_CLAY_ROOF_TILE_SLAB, ModBlocks.BROWN_CLAY_ROOF_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BROWN_CLAY_ROOF_TILE_STAIRS, 4)
                        .input('T', ModBlocks.BROWN_CLAY_ROOF_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BROWN_CLAY_ROOF_TILES), conditionsFromItem(ModBlocks.BROWN_CLAY_ROOF_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PERIDOTITE_SLAB, ModBlocks.PERIDOTITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_WALL, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_STAIRS, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_SLAB, ModBlocks.PERIDOTITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_WALL, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_BRICKS, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_BRICK_STAIRS, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_BRICK_SLAB, ModBlocks.PERIDOTITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PERIDOTITE, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PERIDOTITE_STAIRS, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PERIDOTITE_SLAB, ModBlocks.PERIDOTITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_TILES, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_TILE_STAIRS, ModBlocks.PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_TILE_SLAB, ModBlocks.PERIDOTITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PERIDOTITE_STAIRS, 4)
                        .input('T', ModBlocks.PERIDOTITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PERIDOTITE), conditionsFromItem(ModBlocks.PERIDOTITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PERIDOTITE_BRICK_SLAB, ModBlocks.PERIDOTITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_BRICK_STAIRS, ModBlocks.PERIDOTITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_BRICK_SLAB, ModBlocks.PERIDOTITE_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PERIDOTITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PERIDOTITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PERIDOTITE_BRICKS), conditionsFromItem(ModBlocks.PERIDOTITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PERIDOTITE_SLAB, ModBlocks.POLISHED_PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PERIDOTITE_STAIRS, ModBlocks.POLISHED_PERIDOTITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PERIDOTITE_SLAB, ModBlocks.POLISHED_PERIDOTITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_PERIDOTITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_PERIDOTITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_PERIDOTITE), conditionsFromItem(ModBlocks.POLISHED_PERIDOTITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PERIDOTITE_TILE_SLAB, ModBlocks.PERIDOTITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_TILE_STAIRS, ModBlocks.PERIDOTITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_TILE_SLAB, ModBlocks.PERIDOTITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PERIDOTITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.PERIDOTITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PERIDOTITE_TILES), conditionsFromItem(ModBlocks.PERIDOTITE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHERT_SLAB, ModBlocks.CHERT);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.CHERT_WALL, ModBlocks.CHERT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHERT_STAIRS, ModBlocks.CHERT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHERT_SLAB, ModBlocks.CHERT, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHERT_WALL, ModBlocks.CHERT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT, ModBlocks.CHERT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_STAIRS, ModBlocks.CHERT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_SLAB, ModBlocks.CHERT, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_WALL, ModBlocks.CHERT);
                createShaped(RecipeCategory.MISC, ModBlocks.CHERT_STAIRS, 4)
                        .input('T', ModBlocks.CHERT)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.CHERT), conditionsFromItem(ModBlocks.CHERT))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CHERT_SLAB, ModBlocks.POLISHED_CHERT);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_WALL, ModBlocks.POLISHED_CHERT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_STAIRS, ModBlocks.POLISHED_CHERT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_SLAB, ModBlocks.POLISHED_CHERT, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_WALL, ModBlocks.POLISHED_CHERT);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_CHERT_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_CHERT)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_CHERT), conditionsFromItem(ModBlocks.POLISHED_CHERT))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICKS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_STAIRS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_SLAB, ModBlocks.GNEISS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_WALL, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_POLISHED_GNEISS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_POLISHED_GNEISS_STAIRS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_POLISHED_GNEISS_SLAB, ModBlocks.GNEISS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICKS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_STAIRS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_SLAB, ModBlocks.GNEISS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_WALL, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_POLISHED_GNEISS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_POLISHED_GNEISS_STAIRS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_POLISHED_GNEISS_SLAB, ModBlocks.GNEISS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICKS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_STAIRS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_SLAB, ModBlocks.GNEISS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_WALL, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_POLISHED_GNEISS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_POLISHED_GNEISS_STAIRS, ModBlocks.GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_POLISHED_GNEISS_SLAB, ModBlocks.GNEISS, 2);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GNEISS_BRICK_SLAB, ModBlocks.DARK_GNEISS_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_WALL, ModBlocks.DARK_GNEISS_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_STAIRS, ModBlocks.DARK_GNEISS_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_SLAB, ModBlocks.DARK_GNEISS_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_WALL, ModBlocks.DARK_GNEISS_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.DARK_GNEISS_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.DARK_GNEISS_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.DARK_GNEISS_BRICKS), conditionsFromItem(ModBlocks.DARK_GNEISS_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GNEISS_BRICK_SLAB, ModBlocks.LIGHT_GNEISS_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_WALL, ModBlocks.LIGHT_GNEISS_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_STAIRS, ModBlocks.LIGHT_GNEISS_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_SLAB, ModBlocks.LIGHT_GNEISS_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_WALL, ModBlocks.LIGHT_GNEISS_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_GNEISS_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_GNEISS_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_GNEISS_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GNEISS_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_GNEISS_BRICK_SLAB, ModBlocks.PINK_GNEISS_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_WALL, ModBlocks.PINK_GNEISS_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_STAIRS, ModBlocks.PINK_GNEISS_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_SLAB, ModBlocks.PINK_GNEISS_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_WALL, ModBlocks.PINK_GNEISS_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.PINK_GNEISS_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PINK_GNEISS_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PINK_GNEISS_BRICKS), conditionsFromItem(ModBlocks.PINK_GNEISS_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_POLISHED_GNEISS_SLAB, ModBlocks.DARK_POLISHED_GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_POLISHED_GNEISS_STAIRS, ModBlocks.DARK_POLISHED_GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DARK_POLISHED_GNEISS_SLAB, ModBlocks.DARK_POLISHED_GNEISS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.DARK_POLISHED_GNEISS_STAIRS, 4)
                        .input('T', ModBlocks.DARK_POLISHED_GNEISS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.DARK_POLISHED_GNEISS), conditionsFromItem(ModBlocks.DARK_POLISHED_GNEISS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_POLISHED_GNEISS_SLAB, ModBlocks.LIGHT_POLISHED_GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_POLISHED_GNEISS_STAIRS, ModBlocks.LIGHT_POLISHED_GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_POLISHED_GNEISS_SLAB, ModBlocks.LIGHT_POLISHED_GNEISS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_POLISHED_GNEISS_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_POLISHED_GNEISS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_POLISHED_GNEISS), conditionsFromItem(ModBlocks.LIGHT_POLISHED_GNEISS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_POLISHED_GNEISS_SLAB, ModBlocks.PINK_POLISHED_GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_POLISHED_GNEISS_STAIRS, ModBlocks.PINK_POLISHED_GNEISS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_POLISHED_GNEISS_SLAB, ModBlocks.PINK_POLISHED_GNEISS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PINK_POLISHED_GNEISS_STAIRS, 4)
                        .input('T', ModBlocks.PINK_POLISHED_GNEISS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PINK_POLISHED_GNEISS), conditionsFromItem(ModBlocks.PINK_POLISHED_GNEISS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GYPSUM_ALABASTER_SLAB, ModBlocks.GYPSUM_ALABASTER);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.GYPSUM_ALABASTER_WALL, ModBlocks.GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GYPSUM_ALABASTER_STAIRS, ModBlocks.GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GYPSUM_ALABASTER_SLAB, ModBlocks.GYPSUM_ALABASTER, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GYPSUM_ALABASTER_WALL, ModBlocks.GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GYPSUM_ALABASTER, ModBlocks.GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GYPSUM_ALABASTER_STAIRS, ModBlocks.GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GYPSUM_ALABASTER_SLAB, ModBlocks.GYPSUM_ALABASTER, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_GYPSUM_ALABASTER, ModBlocks.GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_GYPSUM_ALABASTER_STAIRS, ModBlocks.GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_GYPSUM_ALABASTER_SLAB, ModBlocks.GYPSUM_ALABASTER, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GYPSUM_ALABASTER_STAIRS, 4)
                        .input('T', ModBlocks.GYPSUM_ALABASTER)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GYPSUM_ALABASTER), conditionsFromItem(ModBlocks.GYPSUM_ALABASTER))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GYPSUM_ALABASTER_SLAB, ModBlocks.POLISHED_GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GYPSUM_ALABASTER_STAIRS, ModBlocks.POLISHED_GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GYPSUM_ALABASTER_SLAB, ModBlocks.POLISHED_GYPSUM_ALABASTER, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_GYPSUM_ALABASTER_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_GYPSUM_ALABASTER)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_GYPSUM_ALABASTER), conditionsFromItem(ModBlocks.POLISHED_GYPSUM_ALABASTER))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GYPSUM_ALABASTER_SLAB, ModBlocks.SMOOTH_GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_GYPSUM_ALABASTER_STAIRS, ModBlocks.SMOOTH_GYPSUM_ALABASTER);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_GYPSUM_ALABASTER_SLAB, ModBlocks.SMOOTH_GYPSUM_ALABASTER, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.SMOOTH_GYPSUM_ALABASTER_STAIRS, 4)
                        .input('T', ModBlocks.SMOOTH_GYPSUM_ALABASTER)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SMOOTH_GYPSUM_ALABASTER), conditionsFromItem(ModBlocks.SMOOTH_GYPSUM_ALABASTER))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_STAIRS, Blocks.ANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_SLAB, Blocks.ANDESITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_WALL, Blocks.ANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHISELED_ANDESITE, Blocks.ANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHISELED_ANDESITE_BRICKS, Blocks.ANDESITE);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANDESITE_BRICK_SLAB, ModBlocks.ANDESITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_WALL, ModBlocks.ANDESITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHISELED_ANDESITE_BRICKS, ModBlocks.ANDESITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_STAIRS, ModBlocks.ANDESITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_SLAB, ModBlocks.ANDESITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_WALL, ModBlocks.ANDESITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.ANDESITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ANDESITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ANDESITE_BRICKS), conditionsFromItem(ModBlocks.ANDESITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUESCHIST_SLAB, ModBlocks.BLUESCHIST);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.BLUESCHIST_WALL, ModBlocks.BLUESCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUESCHIST_STAIRS, ModBlocks.BLUESCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUESCHIST_SLAB, ModBlocks.BLUESCHIST, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUESCHIST_WALL, ModBlocks.BLUESCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BLUESCHIST, ModBlocks.BLUESCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BLUESCHIST_STAIRS, ModBlocks.BLUESCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BLUESCHIST_SLAB, ModBlocks.BLUESCHIST, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHISELED_BLUESCHIST, ModBlocks.BLUESCHIST);
                createShaped(RecipeCategory.MISC, ModBlocks.BLUESCHIST_STAIRS, 4)
                        .input('T', ModBlocks.BLUESCHIST)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLUESCHIST), conditionsFromItem(ModBlocks.BLUESCHIST))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BLUESCHIST_SLAB, ModBlocks.POLISHED_BLUESCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BLUESCHIST_STAIRS, ModBlocks.POLISHED_BLUESCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BLUESCHIST_SLAB, ModBlocks.POLISHED_BLUESCHIST, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_BLUESCHIST_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_BLUESCHIST)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_BLUESCHIST), conditionsFromItem(ModBlocks.POLISHED_BLUESCHIST))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.OLIVINE_SLAB, ModBlocks.OLIVINE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_WALL, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_STAIRS, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_SLAB, ModBlocks.OLIVINE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_WALL, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OLIVINE, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OLIVINE_STAIRS, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OLIVINE_SLAB, ModBlocks.OLIVINE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_TILES, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_TILE_STAIRS, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_TILE_SLAB, ModBlocks.OLIVINE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILES, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILE_STAIRS, ModBlocks.OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILE_SLAB, ModBlocks.OLIVINE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.OLIVINE_STAIRS, 4)
                        .input('T', ModBlocks.OLIVINE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.OLIVINE), conditionsFromItem(ModBlocks.OLIVINE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OLIVINE_SLAB, ModBlocks.POLISHED_OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OLIVINE_STAIRS, ModBlocks.POLISHED_OLIVINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OLIVINE_SLAB, ModBlocks.POLISHED_OLIVINE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_OLIVINE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_OLIVINE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_OLIVINE), conditionsFromItem(ModBlocks.POLISHED_OLIVINE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.OLIVINE_TILE_SLAB, ModBlocks.OLIVINE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_TILE_STAIRS, ModBlocks.OLIVINE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OLIVINE_TILE_SLAB, ModBlocks.OLIVINE_TILES, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILES, ModBlocks.OLIVINE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILE_STAIRS, ModBlocks.OLIVINE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILE_SLAB, ModBlocks.OLIVINE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.OLIVINE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.OLIVINE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.OLIVINE_TILES), conditionsFromItem(ModBlocks.OLIVINE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMALL_OLIVINE_TILE_SLAB, ModBlocks.SMALL_OLIVINE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILE_STAIRS, ModBlocks.SMALL_OLIVINE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILE_SLAB, ModBlocks.SMALL_OLIVINE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.SMALL_OLIVINE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.SMALL_OLIVINE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SMALL_OLIVINE_TILES), conditionsFromItem(ModBlocks.SMALL_OLIVINE_TILES))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_POTASSIUM_FELDSPAR, ModBlocks.POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_POTASSIUM_FELDSPAR_STAIRS, ModBlocks.POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_POTASSIUM_FELDSPAR_SLAB, ModBlocks.POTASSIUM_FELDSPAR, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICKS, ModBlocks.POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_STAIRS, ModBlocks.POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_SLAB, ModBlocks.POTASSIUM_FELDSPAR, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_WALL, ModBlocks.POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_TILES, ModBlocks.POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_TILE_STAIRS, ModBlocks.POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_TILE_SLAB, ModBlocks.POTASSIUM_FELDSPAR, 2);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POTASSIUM_FELDSPAR_SLAB, ModBlocks.POLISHED_POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_POTASSIUM_FELDSPAR_STAIRS, ModBlocks.POLISHED_POTASSIUM_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_POTASSIUM_FELDSPAR_SLAB, ModBlocks.POLISHED_POTASSIUM_FELDSPAR, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_POTASSIUM_FELDSPAR_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_POTASSIUM_FELDSPAR)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_POTASSIUM_FELDSPAR), conditionsFromItem(ModBlocks.POLISHED_POTASSIUM_FELDSPAR))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POTASSIUM_FELDSPAR_BRICK_SLAB, ModBlocks.POTASSIUM_FELDSPAR_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_WALL, ModBlocks.POTASSIUM_FELDSPAR_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_STAIRS, ModBlocks.POTASSIUM_FELDSPAR_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_SLAB, ModBlocks.POTASSIUM_FELDSPAR_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_WALL, ModBlocks.POTASSIUM_FELDSPAR_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.POTASSIUM_FELDSPAR_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POTASSIUM_FELDSPAR_BRICKS), conditionsFromItem(ModBlocks.POTASSIUM_FELDSPAR_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POTASSIUM_FELDSPAR_TILE_SLAB, ModBlocks.POTASSIUM_FELDSPAR_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_TILE_STAIRS, ModBlocks.POTASSIUM_FELDSPAR_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_TILE_SLAB, ModBlocks.POTASSIUM_FELDSPAR_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POTASSIUM_FELDSPAR_TILE_STAIRS, 4)
                        .input('T', ModBlocks.POTASSIUM_FELDSPAR_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POTASSIUM_FELDSPAR_TILES), conditionsFromItem(ModBlocks.POTASSIUM_FELDSPAR_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.HARZBURGITE_SLAB, ModBlocks.HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_STAIRS, ModBlocks.HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_SLAB, ModBlocks.HARZBURGITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HARZBURGITE, ModBlocks.HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HARZBURGITE_STAIRS, ModBlocks.HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HARZBURGITE_SLAB, ModBlocks.HARZBURGITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICKS, ModBlocks.HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_STAIRS, ModBlocks.HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_SLAB, ModBlocks.HARZBURGITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_WALL, ModBlocks.HARZBURGITE);
                createShaped(RecipeCategory.MISC, ModBlocks.HARZBURGITE_STAIRS, 4)
                        .input('T', ModBlocks.HARZBURGITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.HARZBURGITE), conditionsFromItem(ModBlocks.HARZBURGITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_HARZBURGITE_SLAB, ModBlocks.POLISHED_HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HARZBURGITE_STAIRS, ModBlocks.POLISHED_HARZBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HARZBURGITE_SLAB, ModBlocks.POLISHED_HARZBURGITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_HARZBURGITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_HARZBURGITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_HARZBURGITE), conditionsFromItem(ModBlocks.POLISHED_HARZBURGITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.HARZBURGITE_BRICK_SLAB, ModBlocks.HARZBURGITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_WALL, ModBlocks.HARZBURGITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_STAIRS, ModBlocks.HARZBURGITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_SLAB, ModBlocks.HARZBURGITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_WALL, ModBlocks.HARZBURGITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.HARZBURGITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.HARZBURGITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.HARZBURGITE_BRICKS), conditionsFromItem(ModBlocks.HARZBURGITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORTHOPYROXENE_SLAB, ModBlocks.ORTHOPYROXENE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_WALL, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_STAIRS, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_SLAB, ModBlocks.ORTHOPYROXENE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_WALL, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOPYROXENE, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOPYROXENE_STAIRS, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOPYROXENE_SLAB, ModBlocks.ORTHOPYROXENE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_ORTHOPYROXENE, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_ORTHOPYROXENE_STAIRS, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_ORTHOPYROXENE_SLAB, ModBlocks.ORTHOPYROXENE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICKS, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_STAIRS, ModBlocks.ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_SLAB, ModBlocks.ORTHOPYROXENE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_WALL, ModBlocks.ORTHOPYROXENE);
                createShaped(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_STAIRS, 4)
                        .input('T', ModBlocks.ORTHOPYROXENE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORTHOPYROXENE), conditionsFromItem(ModBlocks.ORTHOPYROXENE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ORTHOPYROXENE_SLAB, ModBlocks.POLISHED_ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOPYROXENE_STAIRS, ModBlocks.POLISHED_ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOPYROXENE_SLAB, ModBlocks.POLISHED_ORTHOPYROXENE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOPYROXENE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_ORTHOPYROXENE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_ORTHOPYROXENE), conditionsFromItem(ModBlocks.POLISHED_ORTHOPYROXENE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ORTHOPYROXENE_SLAB, ModBlocks.SMOOTH_ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_ORTHOPYROXENE_STAIRS, ModBlocks.SMOOTH_ORTHOPYROXENE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_ORTHOPYROXENE_SLAB, ModBlocks.SMOOTH_ORTHOPYROXENE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.SMOOTH_ORTHOPYROXENE_STAIRS, 4)
                        .input('T', ModBlocks.SMOOTH_ORTHOPYROXENE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SMOOTH_ORTHOPYROXENE), conditionsFromItem(ModBlocks.SMOOTH_ORTHOPYROXENE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORTHOPYROXENE_BRICK_SLAB, ModBlocks.ORTHOPYROXENE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_WALL, ModBlocks.ORTHOPYROXENE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_STAIRS, ModBlocks.ORTHOPYROXENE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_SLAB, ModBlocks.ORTHOPYROXENE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_WALL, ModBlocks.ORTHOPYROXENE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.ORTHOPYROXENE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ORTHOPYROXENE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORTHOPYROXENE_BRICKS), conditionsFromItem(ModBlocks.ORTHOPYROXENE_BRICKS))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DRIPSTONE, Blocks.DRIPSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DRIPSTONE_STAIRS, Blocks.DRIPSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DRIPSTONE_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_TILES, Blocks.DRIPSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_TILE_STAIRS, Blocks.DRIPSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_TILE_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICKS, Blocks.DRIPSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_STAIRS, Blocks.DRIPSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_WALL, Blocks.DRIPSTONE_BLOCK);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.POLISHED_DRIPSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DRIPSTONE_STAIRS, ModBlocks.POLISHED_DRIPSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.POLISHED_DRIPSTONE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_DRIPSTONE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_DRIPSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_DRIPSTONE), conditionsFromItem(ModBlocks.POLISHED_DRIPSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_TILE_SLAB, ModBlocks.DRIPSTONE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_TILE_STAIRS, ModBlocks.DRIPSTONE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_TILE_SLAB, ModBlocks.DRIPSTONE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.DRIPSTONE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.DRIPSTONE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.DRIPSTONE_TILES), conditionsFromItem(ModBlocks.DRIPSTONE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_SLAB, ModBlocks.DRIPSTONE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_WALL, ModBlocks.DRIPSTONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_STAIRS, ModBlocks.DRIPSTONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_SLAB, ModBlocks.DRIPSTONE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_WALL, ModBlocks.DRIPSTONE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.DRIPSTONE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.DRIPSTONE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.DRIPSTONE_BRICKS), conditionsFromItem(ModBlocks.DRIPSTONE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ALBITE_FELDSPAR_SLAB, ModBlocks.ALBITE_FELDSPAR);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_WALL, ModBlocks.ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_STAIRS, ModBlocks.ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_SLAB, ModBlocks.ALBITE_FELDSPAR, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_WALL, ModBlocks.ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ALBITE_FELDSPAR, ModBlocks.ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ALBITE_FELDSPAR_STAIRS, ModBlocks.ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ALBITE_FELDSPAR_SLAB, ModBlocks.ALBITE_FELDSPAR, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_TILES, ModBlocks.ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_TILE_STAIRS, ModBlocks.ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_TILE_SLAB, ModBlocks.ALBITE_FELDSPAR, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_STAIRS, 4)
                        .input('T', ModBlocks.ALBITE_FELDSPAR)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ALBITE_FELDSPAR), conditionsFromItem(ModBlocks.ALBITE_FELDSPAR))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ALBITE_FELDSPAR_SLAB, ModBlocks.POLISHED_ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ALBITE_FELDSPAR_STAIRS, ModBlocks.POLISHED_ALBITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ALBITE_FELDSPAR_SLAB, ModBlocks.POLISHED_ALBITE_FELDSPAR, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_ALBITE_FELDSPAR_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_ALBITE_FELDSPAR)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_ALBITE_FELDSPAR), conditionsFromItem(ModBlocks.POLISHED_ALBITE_FELDSPAR))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ALBITE_FELDSPAR_TILE_SLAB, ModBlocks.ALBITE_FELDSPAR_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_TILE_STAIRS, ModBlocks.ALBITE_FELDSPAR_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_TILE_SLAB, ModBlocks.ALBITE_FELDSPAR_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ALBITE_FELDSPAR_TILE_STAIRS, 4)
                        .input('T', ModBlocks.ALBITE_FELDSPAR_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ALBITE_FELDSPAR_TILES), conditionsFromItem(ModBlocks.ALBITE_FELDSPAR_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.JADE_BLOCK_SLAB, ModBlocks.JADE_BLOCK);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.JADE_BLOCK_WALL, ModBlocks.JADE_BLOCK);
                offerSmelting( List.of(ModBlocks.JADE_TILES),RecipeCategory.MISC, ModBlocks.CRACKED_JADE_TILES, 5f,200, "cracked_jade_tiles");
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_BLOCK_STAIRS, ModBlocks.JADE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_BLOCK_SLAB, ModBlocks.JADE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_BLOCK_WALL, ModBlocks.JADE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_JADE, ModBlocks.JADE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_JADE_STAIRS, ModBlocks.JADE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_JADE_SLAB, ModBlocks.JADE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_TILES, ModBlocks.JADE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_TILE_STAIRS, ModBlocks.JADE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_TILE_SLAB, ModBlocks.JADE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHISELED_JADE, ModBlocks.JADE_BLOCK);
                createShaped(RecipeCategory.MISC, ModBlocks.JADE_BLOCK_STAIRS, 4)
                        .input('T', ModBlocks.JADE_BLOCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.JADE_BLOCK), conditionsFromItem(ModBlocks.JADE_BLOCK))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_JADE_SLAB, ModBlocks.POLISHED_JADE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_JADE_STAIRS, ModBlocks.POLISHED_JADE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_JADE_SLAB, ModBlocks.POLISHED_JADE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_JADE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_JADE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_JADE), conditionsFromItem(ModBlocks.POLISHED_JADE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.JADE_TILE_SLAB, ModBlocks.JADE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_TILE_STAIRS, ModBlocks.JADE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.JADE_TILE_SLAB, ModBlocks.JADE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.JADE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.JADE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.JADE_TILES), conditionsFromItem(ModBlocks.JADE_TILES))
                        .offerTo(exporter);


                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ANORTHITE_FELDSPAR, ModBlocks.ANORTHITE_FELDSPAR,8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ANORTHITE_FELDSPAR_STAIRS, ModBlocks.ANORTHITE_FELDSPAR,8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ANORTHITE_FELDSPAR_SLAB, ModBlocks.ANORTHITE_FELDSPAR, 16);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICKS, ModBlocks.ANORTHITE_FELDSPAR,8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_STAIRS, ModBlocks.ANORTHITE_FELDSPAR,8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_SLAB, ModBlocks.ANORTHITE_FELDSPAR, 16);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_WALL, ModBlocks.ANORTHITE_FELDSPAR,8);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ANORTHITE_FELDSPAR_SLAB, ModBlocks.POLISHED_ANORTHITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ANORTHITE_FELDSPAR_STAIRS, ModBlocks.POLISHED_ANORTHITE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ANORTHITE_FELDSPAR_SLAB, ModBlocks.POLISHED_ANORTHITE_FELDSPAR, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_ANORTHITE_FELDSPAR_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_ANORTHITE_FELDSPAR)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_ANORTHITE_FELDSPAR), conditionsFromItem(ModBlocks.POLISHED_ANORTHITE_FELDSPAR))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANORTHITE_FELDSPAR_BRICK_SLAB, ModBlocks.ANORTHITE_FELDSPAR_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_WALL, ModBlocks.ANORTHITE_FELDSPAR_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_STAIRS, ModBlocks.ANORTHITE_FELDSPAR_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_SLAB, ModBlocks.ANORTHITE_FELDSPAR_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_WALL, ModBlocks.ANORTHITE_FELDSPAR_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ANORTHITE_FELDSPAR_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ANORTHITE_FELDSPAR_BRICKS), conditionsFromItem(ModBlocks.ANORTHITE_FELDSPAR_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_SLAB, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_WALL, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_STAIRS, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_SLAB, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_WALL, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS), conditionsFromItem(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TEPHRITE_SLAB, ModBlocks.TEPHRITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TEPHRITE_STAIRS, ModBlocks.TEPHRITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TEPHRITE_SLAB, ModBlocks.TEPHRITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE, ModBlocks.TEPHRITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_STAIRS, ModBlocks.TEPHRITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_SLAB, ModBlocks.TEPHRITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_WALL, ModBlocks.TEPHRITE);
                createShaped(RecipeCategory.MISC, ModBlocks.TEPHRITE_STAIRS, 4)
                        .input('T', ModBlocks.TEPHRITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.TEPHRITE), conditionsFromItem(ModBlocks.TEPHRITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TEPHRITE_SLAB, ModBlocks.POLISHED_TEPHRITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_WALL, ModBlocks.POLISHED_TEPHRITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_STAIRS, ModBlocks.POLISHED_TEPHRITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_SLAB, ModBlocks.POLISHED_TEPHRITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_WALL, ModBlocks.POLISHED_TEPHRITE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_TEPHRITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_TEPHRITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_TEPHRITE), conditionsFromItem(ModBlocks.POLISHED_TEPHRITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ARKOSE_SLAB, ModBlocks.ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_STAIRS, ModBlocks.ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_SLAB, ModBlocks.ARKOSE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICKS, ModBlocks.ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_STAIRS, ModBlocks.ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_SLAB, ModBlocks.ARKOSE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_WALL, ModBlocks.ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ARKOSE, ModBlocks.ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ARKOSE_STAIRS, ModBlocks.ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ARKOSE_SLAB, ModBlocks.ARKOSE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ARKOSE_STAIRS, 4)
                        .input('T', ModBlocks.ARKOSE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ARKOSE), conditionsFromItem(ModBlocks.ARKOSE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ARKOSE_BRICK_SLAB, ModBlocks.ARKOSE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_WALL, ModBlocks.ARKOSE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_STAIRS, ModBlocks.ARKOSE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_SLAB, ModBlocks.ARKOSE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_WALL, ModBlocks.ARKOSE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.ARKOSE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ARKOSE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ARKOSE_BRICKS), conditionsFromItem(ModBlocks.ARKOSE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ARKOSE_SLAB, ModBlocks.POLISHED_ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ARKOSE_STAIRS, ModBlocks.POLISHED_ARKOSE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ARKOSE_SLAB, ModBlocks.POLISHED_ARKOSE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_ARKOSE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_ARKOSE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_ARKOSE), conditionsFromItem(ModBlocks.POLISHED_ARKOSE))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_SODALITE, ModBlocks.SODALITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_SODALITE_STAIRS, ModBlocks.SODALITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_SODALITE_SLAB, ModBlocks.SODALITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICKS, ModBlocks.SODALITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_STAIRS, ModBlocks.SODALITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_SLAB, ModBlocks.SODALITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_WALL, ModBlocks.SODALITE);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SODALITE_SLAB, ModBlocks.POLISHED_SODALITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_SODALITE_STAIRS, ModBlocks.POLISHED_SODALITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_SODALITE_SLAB, ModBlocks.POLISHED_SODALITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_SODALITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_SODALITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_SODALITE), conditionsFromItem(ModBlocks.POLISHED_SODALITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SODALITE_BRICK_SLAB, ModBlocks.SODALITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_WALL, ModBlocks.SODALITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_STAIRS, ModBlocks.SODALITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_SLAB, ModBlocks.SODALITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_WALL, ModBlocks.SODALITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.SODALITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.SODALITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SODALITE_BRICKS), conditionsFromItem(ModBlocks.SODALITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PEGMATITE_SLAB, ModBlocks.PEGMATITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_WALL, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_STAIRS, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_SLAB, ModBlocks.PEGMATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_WALL, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PEGMATITE, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PEGMATITE_STAIRS, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PEGMATITE_SLAB, ModBlocks.PEGMATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_BRICKS, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_BRICK_STAIRS, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_BRICK_SLAB, ModBlocks.PEGMATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_TILES, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_TILE_STAIRS, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_TILE_SLAB, ModBlocks.PEGMATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICKS, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_STAIRS, ModBlocks.PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_SLAB, ModBlocks.PEGMATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_WALL, ModBlocks.PEGMATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.PEGMATITE_STAIRS, 4)
                        .input('T', ModBlocks.PEGMATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PEGMATITE), conditionsFromItem(ModBlocks.PEGMATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PEGMATITE_SLAB, ModBlocks.POLISHED_PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PEGMATITE_STAIRS, ModBlocks.POLISHED_PEGMATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PEGMATITE_SLAB, ModBlocks.POLISHED_PEGMATITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_PEGMATITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_PEGMATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_PEGMATITE), conditionsFromItem(ModBlocks.POLISHED_PEGMATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PEGMATITE_BRICK_SLAB, ModBlocks.PEGMATITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_BRICK_STAIRS, ModBlocks.PEGMATITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_BRICK_SLAB, ModBlocks.PEGMATITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICKS, ModBlocks.PEGMATITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_STAIRS, ModBlocks.PEGMATITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_SLAB, ModBlocks.PEGMATITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_WALL, ModBlocks.PEGMATITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.PEGMATITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PEGMATITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PEGMATITE_BRICKS), conditionsFromItem(ModBlocks.PEGMATITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PEGMATITE_TILE_SLAB, ModBlocks.PEGMATITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_TILE_STAIRS, ModBlocks.PEGMATITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PEGMATITE_TILE_SLAB, ModBlocks.PEGMATITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PEGMATITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.PEGMATITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PEGMATITE_TILES), conditionsFromItem(ModBlocks.PEGMATITE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMALL_PEGMATITE_BRICK_SLAB, ModBlocks.SMALL_PEGMATITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_WALL, ModBlocks.SMALL_PEGMATITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_STAIRS, ModBlocks.SMALL_PEGMATITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_SLAB, ModBlocks.SMALL_PEGMATITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_WALL, ModBlocks.SMALL_PEGMATITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.SMALL_PEGMATITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.SMALL_PEGMATITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SMALL_PEGMATITE_BRICKS), conditionsFromItem(ModBlocks.SMALL_PEGMATITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.THULITE_SLAB, ModBlocks.THULITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.THULITE_WALL, ModBlocks.THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_STAIRS, ModBlocks.THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_SLAB, ModBlocks.THULITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_WALL, ModBlocks.THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_THULITE, ModBlocks.THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_THULITE_STAIRS, ModBlocks.THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_THULITE_SLAB, ModBlocks.THULITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_BRICKS, ModBlocks.THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_BRICK_STAIRS, ModBlocks.THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_BRICK_SLAB, ModBlocks.THULITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.THULITE_STAIRS, 4)
                        .input('T', ModBlocks.THULITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.THULITE), conditionsFromItem(ModBlocks.THULITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_THULITE_SLAB, ModBlocks.POLISHED_THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_THULITE_STAIRS, ModBlocks.POLISHED_THULITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_THULITE_SLAB, ModBlocks.POLISHED_THULITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_THULITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_THULITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_THULITE), conditionsFromItem(ModBlocks.POLISHED_THULITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.THULITE_BRICK_SLAB, ModBlocks.THULITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_BRICK_STAIRS, ModBlocks.THULITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.THULITE_BRICK_SLAB, ModBlocks.THULITE_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.THULITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.THULITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.THULITE_BRICKS), conditionsFromItem(ModBlocks.THULITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAPAKIVI_SLAB, ModBlocks.RAPAKIVI);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_WALL, ModBlocks.RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_STAIRS, ModBlocks.RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_SLAB, ModBlocks.RAPAKIVI, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_WALL, ModBlocks.RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RAPAKIVI, ModBlocks.RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RAPAKIVI_STAIRS, ModBlocks.RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RAPAKIVI_SLAB, ModBlocks.RAPAKIVI, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_BRICKS, ModBlocks.RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_BRICK_STAIRS, ModBlocks.RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_BRICK_SLAB, ModBlocks.RAPAKIVI, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RAPAKIVI_STAIRS, 4)
                        .input('T', ModBlocks.RAPAKIVI)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RAPAKIVI), conditionsFromItem(ModBlocks.RAPAKIVI))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_RAPAKIVI_SLAB, ModBlocks.POLISHED_RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RAPAKIVI_STAIRS, ModBlocks.POLISHED_RAPAKIVI);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RAPAKIVI_SLAB, ModBlocks.POLISHED_RAPAKIVI, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_RAPAKIVI_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_RAPAKIVI)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_RAPAKIVI), conditionsFromItem(ModBlocks.POLISHED_RAPAKIVI))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAPAKIVI_BRICK_SLAB, ModBlocks.RAPAKIVI_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_BRICK_STAIRS, ModBlocks.RAPAKIVI_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAPAKIVI_BRICK_SLAB, ModBlocks.RAPAKIVI_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RAPAKIVI_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.RAPAKIVI_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RAPAKIVI_BRICKS), conditionsFromItem(ModBlocks.RAPAKIVI_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_ROSE_QUARTZ_SLAB, ModBlocks.RAW_ROSE_QUARTZ);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.RAW_ROSE_QUARTZ_WALL, ModBlocks.RAW_ROSE_QUARTZ);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_ROSE_QUARTZ_STAIRS, ModBlocks.RAW_ROSE_QUARTZ);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_ROSE_QUARTZ_SLAB, ModBlocks.RAW_ROSE_QUARTZ, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_ROSE_QUARTZ_WALL, ModBlocks.RAW_ROSE_QUARTZ);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ROSE_QUARTZ, ModBlocks.RAW_ROSE_QUARTZ);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ROSE_QUARTZ_STAIRS, ModBlocks.RAW_ROSE_QUARTZ);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ROSE_QUARTZ_SLAB, ModBlocks.RAW_ROSE_QUARTZ, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RAW_ROSE_QUARTZ_STAIRS, 4)
                        .input('T', ModBlocks.RAW_ROSE_QUARTZ)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RAW_ROSE_QUARTZ), conditionsFromItem(ModBlocks.RAW_ROSE_QUARTZ))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROSE_QUARTZ_SLAB, ModBlocks.POLISHED_ROSE_QUARTZ);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ROSE_QUARTZ_STAIRS, ModBlocks.POLISHED_ROSE_QUARTZ);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ROSE_QUARTZ_SLAB, ModBlocks.POLISHED_ROSE_QUARTZ, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_ROSE_QUARTZ_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_ROSE_QUARTZ)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_ROSE_QUARTZ), conditionsFromItem(ModBlocks.POLISHED_ROSE_QUARTZ))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LATERITE_ROCK_SLAB, ModBlocks.LATERITE_ROCK);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.LATERITE_ROCK_WALL, ModBlocks.LATERITE_ROCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LATERITE_ROCK_STAIRS, ModBlocks.LATERITE_ROCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LATERITE_ROCK_SLAB, ModBlocks.LATERITE_ROCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LATERITE_ROCK_WALL, ModBlocks.LATERITE_ROCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LATERITE_ROCK, ModBlocks.LATERITE_ROCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LATERITE_ROCK_STAIRS, ModBlocks.LATERITE_ROCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LATERITE_ROCK_SLAB, ModBlocks.LATERITE_ROCK, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LATERITE_ROCK_STAIRS, 4)
                        .input('T', ModBlocks.LATERITE_ROCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LATERITE_ROCK), conditionsFromItem(ModBlocks.LATERITE_ROCK))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_LATERITE_ROCK_SLAB, ModBlocks.POLISHED_LATERITE_ROCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LATERITE_ROCK_STAIRS, ModBlocks.POLISHED_LATERITE_ROCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LATERITE_ROCK_SLAB, ModBlocks.POLISHED_LATERITE_ROCK, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_LATERITE_ROCK_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_LATERITE_ROCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_LATERITE_ROCK), conditionsFromItem(ModBlocks.POLISHED_LATERITE_ROCK))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE, ModBlocks.DUMORTIERITE, 8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_STAIRS, ModBlocks.DUMORTIERITE, 8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_SLAB, ModBlocks.DUMORTIERITE, 16);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_WALL, ModBlocks.DUMORTIERITE, 8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_DUMORTIERITE, ModBlocks.DUMORTIERITE, 8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_DUMORTIERITE_STAIRS, ModBlocks.DUMORTIERITE, 8);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_DUMORTIERITE_SLAB, ModBlocks.DUMORTIERITE, 16);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DUMORTIERITE_SLAB, ModBlocks.POLISHED_DUMORTIERITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_WALL, ModBlocks.POLISHED_DUMORTIERITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_STAIRS, ModBlocks.POLISHED_DUMORTIERITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_SLAB, ModBlocks.POLISHED_DUMORTIERITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_WALL, ModBlocks.POLISHED_DUMORTIERITE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_DUMORTIERITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_DUMORTIERITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_DUMORTIERITE), conditionsFromItem(ModBlocks.POLISHED_DUMORTIERITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DUMORTIERITE_SLAB, ModBlocks.SMOOTH_DUMORTIERITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_DUMORTIERITE_STAIRS, ModBlocks.SMOOTH_DUMORTIERITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_DUMORTIERITE_SLAB, ModBlocks.SMOOTH_DUMORTIERITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.SMOOTH_DUMORTIERITE_STAIRS, 4)
                        .input('T', ModBlocks.SMOOTH_DUMORTIERITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SMOOTH_DUMORTIERITE), conditionsFromItem(ModBlocks.SMOOTH_DUMORTIERITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREENSCHIST_SLAB, ModBlocks.GREENSCHIST);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.GREENSCHIST_WALL, ModBlocks.GREENSCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREENSCHIST_STAIRS, ModBlocks.GREENSCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREENSCHIST_SLAB, ModBlocks.GREENSCHIST, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREENSCHIST_WALL, ModBlocks.GREENSCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GREENSCHIST, ModBlocks.GREENSCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GREENSCHIST_STAIRS, ModBlocks.GREENSCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GREENSCHIST_SLAB, ModBlocks.GREENSCHIST, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHISELED_GREENSCHIST, ModBlocks.GREENSCHIST);
                createShaped(RecipeCategory.MISC, ModBlocks.GREENSCHIST_STAIRS, 4)
                        .input('T', ModBlocks.GREENSCHIST)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GREENSCHIST), conditionsFromItem(ModBlocks.GREENSCHIST))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GREENSCHIST_SLAB, ModBlocks.POLISHED_GREENSCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GREENSCHIST_STAIRS, ModBlocks.POLISHED_GREENSCHIST);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GREENSCHIST_SLAB, ModBlocks.POLISHED_GREENSCHIST, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_GREENSCHIST_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_GREENSCHIST)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_GREENSCHIST), conditionsFromItem(ModBlocks.POLISHED_GREENSCHIST))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHAROITE_SLAB, ModBlocks.CHAROITE_BLOCK);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.CHAROITE_WALL, ModBlocks.CHAROITE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHAROITE_STAIRS, ModBlocks.CHAROITE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHAROITE_SLAB, ModBlocks.CHAROITE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHAROITE_WALL, ModBlocks.CHAROITE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHAROITE, ModBlocks.CHAROITE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHAROITE_STAIRS, ModBlocks.CHAROITE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHAROITE_SLAB, ModBlocks.CHAROITE_BLOCK, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.CHAROITE_STAIRS, 4)
                        .input('T', ModBlocks.CHAROITE_BLOCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.CHAROITE_BLOCK), conditionsFromItem(ModBlocks.CHAROITE_BLOCK))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CHAROITE_SLAB, ModBlocks.POLISHED_CHAROITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHAROITE_STAIRS, ModBlocks.POLISHED_CHAROITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHAROITE_SLAB, ModBlocks.POLISHED_CHAROITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_CHAROITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_CHAROITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_CHAROITE), conditionsFromItem(ModBlocks.POLISHED_CHAROITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RHYOLITE_SLAB, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_STAIRS, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_SLAB, ModBlocks.RHYOLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICKS, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_STAIRS, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_SLAB, ModBlocks.RHYOLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_WALL, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RHYOLITE, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RHYOLITE_STAIRS, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RHYOLITE_SLAB, ModBlocks.RHYOLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_TILES, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_TILE_STAIRS, ModBlocks.RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_TILE_SLAB, ModBlocks.RHYOLITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RHYOLITE_STAIRS, 4)
                        .input('T', ModBlocks.RHYOLITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RHYOLITE), conditionsFromItem(ModBlocks.RHYOLITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RHYOLITE_BRICK_SLAB, ModBlocks.RHYOLITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_WALL, ModBlocks.RHYOLITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_STAIRS, ModBlocks.RHYOLITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_SLAB, ModBlocks.RHYOLITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_WALL, ModBlocks.RHYOLITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.RHYOLITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.RHYOLITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RHYOLITE_BRICKS), conditionsFromItem(ModBlocks.RHYOLITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_RHYOLITE_SLAB, ModBlocks.POLISHED_RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RHYOLITE_STAIRS, ModBlocks.POLISHED_RHYOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RHYOLITE_SLAB, ModBlocks.POLISHED_RHYOLITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_RHYOLITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_RHYOLITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_RHYOLITE), conditionsFromItem(ModBlocks.POLISHED_RHYOLITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RHYOLITE_TILE_SLAB, ModBlocks.RHYOLITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_TILE_STAIRS, ModBlocks.RHYOLITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RHYOLITE_TILE_SLAB, ModBlocks.RHYOLITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RHYOLITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.RHYOLITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RHYOLITE_TILES), conditionsFromItem(ModBlocks.RHYOLITE_TILES))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICKS, ModBlocks.TUFFACIOUS_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_STAIRS, ModBlocks.TUFFACIOUS_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_SLAB, ModBlocks.TUFFACIOUS_CLAY, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_WALL, ModBlocks.TUFFACIOUS_CLAY);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TUFFACIOUS_CLAY_BRICK_SLAB, ModBlocks.TUFFACIOUS_CLAY_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_WALL, ModBlocks.TUFFACIOUS_CLAY_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_STAIRS, ModBlocks.TUFFACIOUS_CLAY_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_SLAB, ModBlocks.TUFFACIOUS_CLAY_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_WALL, ModBlocks.TUFFACIOUS_CLAY_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.TUFFACIOUS_CLAY_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.TUFFACIOUS_CLAY_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.TUFFACIOUS_CLAY_BRICKS), conditionsFromItem(ModBlocks.TUFFACIOUS_CLAY_BRICKS))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModBlocks.MIXED_SHALE, 3)
                        .input(ModBlocks.DARK_SHALE)
                        .input(ModBlocks.LIGHT_SHALE)
                        .input(ModBlocks.OIL_SHALE)
                        .criterion(hasItem(ModBlocks.MIXED_SHALE), conditionsFromItem(ModBlocks.MIXED_SHALE))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModBlocks.DARK_SHALE, 3)
                        .input(ModBlocks.MIXED_SHALE, 3)
                        .input(Items.GRAY_DYE)
                        .criterion(hasItem(ModBlocks.DARK_SHALE), conditionsFromItem(ModBlocks.DARK_SHALE))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModBlocks.LIGHT_SHALE, 3)
                        .input(ModBlocks.MIXED_SHALE, 3)
                        .input(Items.WHITE_DYE)
                        .criterion(hasItem(ModBlocks.LIGHT_SHALE), conditionsFromItem(ModBlocks.LIGHT_SHALE))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModBlocks.OIL_SHALE, 3)
                        .input(ModBlocks.MIXED_SHALE, 3)
                        .input(Items.BLACK_DYE)
                        .criterion(hasItem(ModBlocks.OIL_SHALE), conditionsFromItem(ModBlocks.OIL_SHALE))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.SMALL_BUSH, 8)
                        .input('L',Blocks.OAK_LEAVES)
                        .input('T',ModItems.TWIG)
                        .pattern("LLL")
                        .pattern("LTL")
                        .criterion(hasItem(ModBlocks.SMALL_BUSH), conditionsFromItem(ModBlocks.SMALL_BUSH))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LARGE_BUSH, 8)
                        .input('L',Blocks.OAK_LEAVES)
                        .input('T',ModItems.TWIG)
                        .pattern("LLL")
                        .pattern("LLL")
                        .pattern("LTL")
                        .criterion(hasItem(ModBlocks.LARGE_BUSH), conditionsFromItem(ModBlocks.LARGE_BUSH))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LARGE_DRY_BUSH, 5)
                        .input('L',Blocks.ACACIA_LEAVES)
                        .input('T',Blocks.DEAD_BUSH)
                        .pattern("LLL")
                        .pattern("LTL")
                        .criterion(hasItem(ModBlocks.LARGE_DRY_BUSH), conditionsFromItem(ModBlocks.LARGE_DRY_BUSH))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.TALL_WHITE_PAMPAS_GRASS, 2)
                        .input('P',ModBlocks.WHITE_PAMPAS_GRASS)
                        .pattern("P")
                        .pattern("P")
                        .criterion(hasItem(ModBlocks.TALL_WHITE_PAMPAS_GRASS), conditionsFromItem(ModBlocks.TALL_WHITE_PAMPAS_GRASS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_PAMPAS_GRASS, 2)
                        .input('P',ModBlocks.WHITE_PAMPAS_GRASS)
                        .pattern("P")
                        .criterion(hasItem(ModBlocks.WHITE_PAMPAS_GRASS), conditionsFromItem(ModBlocks.WHITE_PAMPAS_GRASS))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModItems.TWIG, 8)
                        .input(Blocks.OAK_LEAVES)
                        .criterion(hasItem(ModItems.TWIG), conditionsFromItem(ModItems.TWIG))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.BRAMBLES)
                        .input('T',ModItems.TWIG)
                        .pattern("TT")
                        .pattern("TT")
                        .criterion(hasItem(ModBlocks.BRAMBLES), conditionsFromItem(ModBlocks.BRAMBLES))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModBlocks.PARRADIO)
                        .input(Blocks.JUKEBOX)
                        .criterion(hasItem(ModBlocks.PARRADIO), conditionsFromItem(ModBlocks.PARRADIO))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CRUMBLING_STONE_BRICKS, Blocks.CRACKED_STONE_BRICKS);
                createShapeless(RecipeCategory.MISC, ModBlocks.CRUMBLING_STONE_BRICKS)
                        .input(Blocks.CRACKED_STONE_BRICKS)
                        .criterion(hasItem(ModBlocks.CRUMBLING_STONE_BRICKS), conditionsFromItem(ModBlocks.CRUMBLING_STONE_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.ROUGH_COBBLESTONE_BRICKS,2)
                        .input('C',ModItems.COBBLE)
                        .input('L',Items.CLAY_BALL)
                        .pattern("CL")
                        .pattern("LC")
                        .criterion(hasItem(ModBlocks.ROUGH_COBBLESTONE_BRICKS), conditionsFromItem(ModBlocks.ROUGH_COBBLESTONE_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.MIXED_STONE_BRICKS,4)
                        .input('S',Blocks.STONE_BRICKS)
                        .input('C',ModBlocks.COBBLESTONE_BRICKS)
                        .pattern("SC")
                        .pattern("CS")
                        .criterion(hasItem(ModBlocks.MIXED_STONE_BRICKS), conditionsFromItem(ModBlocks.MIXED_STONE_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.COBBLESTONE_PATH,2)
                        .input('G',Blocks.GRASS_BLOCK)
                        .input('C',ModItems.COBBLE)
                        .pattern("C")
                        .pattern("G")
                        .criterion(hasItem(ModBlocks.COBBLESTONE_PATH), conditionsFromItem(ModBlocks.COBBLESTONE_PATH))
                        .offerTo(exporter);

                offerWallRecipe(RecipeCategory.MISC, ModBlocks.OAK_FENCING, Blocks.OAK_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SPRUCE_FENCING, Blocks.SPRUCE_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.BIRCH_FENCING, Blocks.BIRCH_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.JUNGLE_FENCING, Blocks.JUNGLE_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ACACIA_FENCING, Blocks.ACACIA_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.DARK_OAK_FENCING, Blocks.DARK_OAK_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.MANGROVE_FENCING, Blocks.MANGROVE_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.CHERRY_FENCING, Blocks.CHERRY_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.BAMBOO_FENCING, Blocks.BAMBOO_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.CRIMSON_FENCING, Blocks.CRIMSON_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.WARPED_FENCING, Blocks.WARPED_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.WROUGHT_IRON_FENCE, Blocks.IRON_BARS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SUGAR_MAPLE_FENCING, ModBlocks.SUGAR_MAPLE_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.WHITE_PINE_FENCING, ModBlocks.WHITE_PINE_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.YEW_FENCING, ModBlocks.YEW_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PEAR_FENCING, ModBlocks.PEAR_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.MUSA_FENCING, ModBlocks.MUSA_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_FENCING, ModBlocks.ORANGE_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ROWAN_FENCING, ModBlocks.ROWAN_FENCE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.BLUE_MAHOE_FENCING, ModBlocks.BLUE_MAHOE_FENCE);


                createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_ANCIENT_CLAY)
                        .input(ModBlocks.ANCIENT_CLAY)
                        .input(Blocks.VINE)
                        .group("mossy_cobblestone")
                        .criterion("has_vine", conditionsFromItem(Blocks.VINE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"vine_mossy_ancient_clay")));
                createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_ANCIENT_CLAY)
                        .input(ModBlocks.ANCIENT_CLAY)
                        .input(Blocks.MOSS_BLOCK)
                        .group("mossy_cobblestone")
                        .criterion("has_moss_block", conditionsFromItem(Blocks.MOSS_BLOCK))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"mossblock_mossy_ancient_clay")));

                createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.VERY_MOSSY_ANCIENT_CLAY)
                        .input(ModBlocks.MOSSY_ANCIENT_CLAY)
                        .input(Blocks.VINE)
                        .group("mossy_cobblestone")
                        .criterion("has_vine", conditionsFromItem(Blocks.VINE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"vine_verry_mossy_ancient_clay")));                createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.VERY_MOSSY_ANCIENT_CLAY)
                        .input(ModBlocks.MOSSY_ANCIENT_CLAY)
                        .input(Blocks.MOSS_BLOCK)
                        .group("mossy_cobblestone")
                        .criterion("has_moss_block", conditionsFromItem(Blocks.MOSS_BLOCK))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"mossblock_verry_mossy_ancient_clay")));

                createShaped(RecipeCategory.MISC, ModBlocks.STRAW_BLOCK, 4)
                        .input('W',Items.WHEAT)
                        .pattern("WW")
                        .pattern("WW")
                        .criterion(hasItem(ModBlocks.STRAW_BLOCK), conditionsFromItem(ModBlocks.STRAW_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.DARK_SHALE_ROCKS, 8)
                        .input('S',ModBlocks.DARK_SHALE)
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.DARK_SHALE_ROCKS), conditionsFromItem(ModBlocks.DARK_SHALE_ROCKS))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_SHALE_ROCKS, 8)
                        .input('S',ModBlocks.LIGHT_SHALE)
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.LIGHT_SHALE_ROCKS), conditionsFromItem(ModBlocks.LIGHT_SHALE_ROCKS))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.OIL_SHALE_ROCKS, 8)
                        .input('S',ModBlocks.OIL_SHALE)
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.OIL_SHALE_ROCKS), conditionsFromItem(ModBlocks.OIL_SHALE_ROCKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.GIANT_PINECONE_STAIRS, 4)
                        .input('T', ModBlocks.GIANT_PINECONE_BLOCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GIANT_PINECONE_STAIRS), conditionsFromItem(ModBlocks.GIANT_PINECONE_STAIRS))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.GIANT_PINECONE_PEDUNCLE, 2)
                        .input('T', ModBlocks.GIANT_PINECONE_BLOCK)
                        .pattern("T")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.GIANT_PINECONE_PEDUNCLE), conditionsFromItem(ModBlocks.GIANT_PINECONE_PEDUNCLE))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.PILE_OF_WOOD,9)
                        .input('T', Blocks.OAK_LOG)
                        .pattern("TTT")
                        .pattern("TTT")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PILE_OF_WOOD), conditionsFromItem(ModBlocks.PILE_OF_WOOD))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.STRIPPED_PILE_OF_WOOD,9)
                        .input('T', Blocks.STRIPPED_OAK_LOG)
                        .pattern("TTT")
                        .pattern("TTT")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.STRIPPED_PILE_OF_WOOD), conditionsFromItem(ModBlocks.STRIPPED_PILE_OF_WOOD))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS)
                        .input(ModBlocks.ANORTHITE_FELDSPAR_BRICKS)
                        .input(Blocks.VINE)
                        .group("mossy_cobblestone")
                        .criterion("has_vine", conditionsFromItem(Blocks.VINE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"vine_mossy_anorthite_feldspar_bricks")));
                createShapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS)
                        .input(ModBlocks.ANORTHITE_FELDSPAR_BRICKS)
                        .input(Blocks.MOSS_BLOCK)
                        .group("mossy_cobblestone")
                        .criterion("has_moss_block", conditionsFromItem(Blocks.MOSS_BLOCK))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"mossblock_mossy_anorthite_feldspar_bricks")));

                createShaped(RecipeCategory.MISC, ModBlocks.ANORTHITE_FELDSPAR_ROCKS, 8)
                        .input('S',ModBlocks.ANORTHITE_FELDSPAR)
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.ANORTHITE_FELDSPAR_ROCKS), conditionsFromItem(ModBlocks.ANORTHITE_FELDSPAR_ROCKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LATERITE_ROCK, 4)
                        .input('L',ModBlocks.LATERITE_SOIL)
                        .pattern("LL")
                        .pattern("LL")
                        .criterion(hasItem(ModBlocks.LATERITE_ROCK), conditionsFromItem(ModBlocks.LATERITE_ROCK))
                        .offerTo(exporter);


                offerSmelting( List.of(ModBlocks.JADE_ORE),RecipeCategory.MISC, ModItems.JADE, 5f,200, "jade_ore");
                offerSmelting( List.of(ModBlocks.ROSE_QUARTZ_ORE),RecipeCategory.MISC, ModItems.ROSE_QUARTZ, 5f,200, "rose_quartz_ore");
                offerSmelting( List.of(ModBlocks.CHAROITE_ORE),RecipeCategory.MISC, ModItems.CHAROITE, 5f,200, "charoite_ore");
                offerBlasting( List.of(ModBlocks.JADE_ORE),RecipeCategory.MISC, ModItems.JADE, 5f,100, "jade_ore");
                offerBlasting( List.of(ModBlocks.ROSE_QUARTZ_ORE),RecipeCategory.MISC, ModItems.ROSE_QUARTZ, 5f,100, "rose_quartz_ore");
                offerBlasting( List.of(ModBlocks.CHAROITE_ORE),RecipeCategory.MISC, ModItems.CHAROITE, 5f,100, "charoite_ore");

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MIXED_STONE_BRICK_SLAB, ModBlocks.MIXED_STONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MIXED_STONE_BRICK_STAIRS, ModBlocks.MIXED_STONE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MIXED_STONE_BRICK_SLAB, ModBlocks.MIXED_STONE_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.MIXED_STONE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.MIXED_STONE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MIXED_STONE_BRICKS), conditionsFromItem(ModBlocks.MIXED_STONE_BRICKS))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.FOOD, ModItems.LEEK_SOUP, 1)
                        .input(ModItems.LEEK)
                        .input(Items.BAKED_POTATO)
                        .input(Items.CARROT)
                        .input(Items.BOWL)
                        .group("leek_soup")
                        .criterion(hasItem(ModItems.LEEK), conditionsFromItem(ModItems.LEEK))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"leek_soup")));


                createShapeless(RecipeCategory.MISC, Items.YELLOW_DYE, 2)
                        .input(ModBlocks.WEAVERS_BROOM)
                        .group("weavers_broom")
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"weavers_broom")));
                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE, 2)
                        .input(ModBlocks.LAVENDER_BALL)
                        .group("lavender_ball")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"lavender_ball")));

                createShapeless(RecipeCategory.MISC, Items.ORANGE_DYE, 2)
                        .input(ModBlocks.DOG_ROSE_BUSH)
                        .group("dog_rose_bush")
                        .criterion(hasItem(Items.ORANGE_DYE), conditionsFromItem(Items.ORANGE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"dog_rose_bush")));
                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE, 2)
                        .input(ModBlocks.GIANT_PASSIFLORA_INCARNATA)
                        .group("giant_passiflora_incarnata")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"giant_passiflora_incarnata")));
                createShapeless(RecipeCategory.MISC, Items.WHITE_DYE, 2)
                        .input(ModBlocks.GIANT_PASSIFLORA_CAERULEA)
                        .group("giant_passiflora_caerula")
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"giant_passiflora_caerula")));
                createShapeless(RecipeCategory.MISC, Items.BROWN_DYE, 2)
                        .input(ModBlocks.CATTAILS)
                        .group("cattails")
                        .criterion(hasItem(Items.BROWN_DYE), conditionsFromItem(Items.BROWN_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"cattails")));

                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.PINK_VIOLA_TRICOLOR)
                        .group("pink_viola_tricolor")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"pink_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                        .input(ModBlocks.INDIGO_WHITE_VIOLA_TRICOLOR)
                        .group("indigo_white_viola_tricolor")
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"indigo_white_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.WHITE_DYE)
                        .input(ModBlocks.WHITE_VIOLA_TRICOLOR)
                        .group("white_viola_tricolor")
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"white_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.YELLOW_DYE)
                        .input(ModBlocks.HONEY_VIOLA_TRICOLOR)
                        .group("honey_viola_tricolor")
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"honey_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.YELLOW_DYE)
                        .input(ModBlocks.YELLOW_VIOLA_TRICOLOR)
                        .group("yellow_viola_tricolor")
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"yellow_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.MAGENTA_DYE)
                        .input(ModBlocks.PURPLE_VIOLA_TRICOLOR)
                        .group("purple_viola_tricolor")
                        .criterion(hasItem(Items.MAGENTA_DYE), conditionsFromItem(Items.MAGENTA_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"purple_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.MAGENTA_DYE)
                        .input(ModBlocks.PURPLE_CROWN_VIOLA_TRICOLOR)
                        .group("purple_crown_viola_tricolor")
                        .criterion(hasItem(Items.MAGENTA_DYE), conditionsFromItem(Items.MAGENTA_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"purple_crown_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.LIGHT_GRAY_DYE)
                        .input(ModBlocks.VIOLA_TRICOLOR)
                        .group("viola_tricolor")
                        .criterion(hasItem(Items.LIGHT_GRAY_DYE), conditionsFromItem(Items.LIGHT_GRAY_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE)
                        .input(ModBlocks.PEARL_VIOLET_VIOLA_TRICOLOR)
                        .group("pearl_violet_viola_tricolor")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"pearl_violet_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE)
                        .input(ModBlocks.HONEY_VIOLET_VIOLA_TRICOLOR)
                        .group("honey_violet_viola_tricolor")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"honey_violet_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR)
                        .group("light_pink_viola_tricolor")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"light_pink_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                        .input(ModBlocks.LIGHT_BLUE_VIOLA_TRICOLOR)
                        .group("light_blue_viola_tricolor")
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"light_blue_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.BLUE_DYE)
                        .input(ModBlocks.BLUE_VIOLA_TRICOLOR)
                        .group("blue_viola_tricolor")
                        .criterion(hasItem(Items.BLUE_DYE), conditionsFromItem(Items.BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"blue_viola_tricolor")));
                createShapeless(RecipeCategory.MISC, Items.CYAN_DYE)
                        .input(ModBlocks.COBALT_VIOLA_TRICOLOR)
                        .group("cobalt_viola_tricolor")
                        .criterion(hasItem(Items.CYAN_DYE), conditionsFromItem(Items.CYAN_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"cobalt_viola_tricolor")));

                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.HOT_PINK_HYACINTH)
                        .group("hot_pink_hyacinth")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"hot_pink_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.ORANGE_DYE)
                        .input(ModBlocks.CORAL_HYACINTH)
                        .group("coral_hyacinth")
                        .criterion(hasItem(Items.ORANGE_DYE), conditionsFromItem(Items.ORANGE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"coral_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.YELLOW_DYE)
                        .input(ModBlocks.YELLOW_HYACINTH)
                        .group("yellow_hyacinth")
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"yellow_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                        .input(ModBlocks.BLUE_HYACINTH)
                        .group("blue_hyacinth")
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"blue_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE)
                        .input(ModBlocks.PURPLE_HYACINTH)
                        .group("purple_hyacinth")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"purple_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.BLUE_DYE)
                        .input(ModBlocks.INDIGO_HYACINTH)
                        .group("indigo_hyacinth")
                        .criterion(hasItem(Items.BLUE_DYE), conditionsFromItem(Items.BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"indigo_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.PINK_HYACINTH)
                        .group("pink_hyacinth")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"pink_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.LIGHT_PINK_HYACINTH)
                        .group("light_pink_hyacinth")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"light_pink_hyacinth")));
                createShapeless(RecipeCategory.MISC, Items.WHITE_DYE)
                        .input(ModBlocks.WHITE_HYACINTH)
                        .group("white_hyacinth")
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"white_hyacinth")));

                createShapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                        .input(ModBlocks.BLUE_STARS)
                        .group("blue_stars")
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"blue_stars")));

                createShapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                        .input(ModBlocks.LAVENDER_BLUE_WALL_IRIS)
                        .group("lavender_blue_wall_iris")
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"lavender_blue_wall_iris")));
                createShapeless(RecipeCategory.MISC, Items.WHITE_DYE)
                        .input(ModBlocks.WHITE_WALL_IRIS)
                        .group("white_wall_iris")
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"white_wall_iris")));
                createShapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                        .input(ModBlocks.BLUE_LILAC_WALL_IRIS)
                        .group("blue_lilac_wall_iris")
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"blue_lilac_wall_iris")));
                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE)
                        .input(ModBlocks.PURPLE_BLUE_WALL_IRIS)
                        .group("purple_blue_wall_iris")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"purple_blue_wall_iris")));
                createShapeless(RecipeCategory.MISC, Items.LIGHT_BLUE_DYE)
                        .input(ModBlocks.SKY_BLUE_WALL_IRIS)
                        .group("sky_blue_wall_iris")
                        .criterion(hasItem(Items.LIGHT_BLUE_DYE), conditionsFromItem(Items.LIGHT_BLUE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"sky_blue_wall_iris")));
                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE)
                        .input(ModBlocks.BLUISH_VIOLET_WALL_IRIS)
                        .group("bluish_violet_wall_iris")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"bluish_violet_wall_iris")));

                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.BLANKET_FLOWER)
                        .group("blanket_flower")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"blanket_flower")));
                createShapeless(RecipeCategory.MISC, Items.RED_DYE)
                        .input(ModBlocks.RED_BLANKET_FLOWER)
                        .group("red_blanket_flower")
                        .criterion(hasItem(Items.RED_DYE), conditionsFromItem(Items.RED_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"red_blanket_flower")));

                createShapeless(RecipeCategory.MISC, Items.RED_DYE)
                        .input(ModBlocks.RED_NEMESIA)
                        .group("red_nemesia")
                        .criterion(hasItem(Items.RED_DYE), conditionsFromItem(Items.RED_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"red_nemesia")));

                createShapeless(RecipeCategory.MISC, Items.RED_DYE)
                        .input(ModBlocks.WHITE_DAFFODIL)
                        .group("white_daffodil")
                        .criterion(hasItem(Items.LIGHT_GRAY_DYE), conditionsFromItem(Items.LIGHT_GRAY_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"white_daffodil")));

                createShapeless(RecipeCategory.MISC, Items.RED_DYE)
                        .input(ModBlocks.YELLOW_DAFFODIL)
                        .group("yellow_daffodil")
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"yellow_daffodil")));

                createShapeless(RecipeCategory.MISC, Items.RED_DYE)
                        .input(ModBlocks.PINK_DAFFODIL)
                        .group("pink_daffodil")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"pink_daffodil")));

                createShapeless(RecipeCategory.MISC, Items.WHITE_DYE)
                        .input(ModBlocks.STAR_JASMINE)
                        .group("star_jasmine")
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"star_jasmine")));
                createShapeless(RecipeCategory.MISC, Items.YELLOW_DYE)
                        .input(ModBlocks.BASKET_OF_GOLD)
                        .group("basket_of_gold")
                        .criterion(hasItem(Items.YELLOW_DYE), conditionsFromItem(Items.YELLOW_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"basket_of_gold")));
                createShapeless(RecipeCategory.MISC, Items.RED_DYE)
                        .input(ModBlocks.JAPANESE_QUINCE)
                        .group("japanese_quince")
                        .criterion(hasItem(Items.RED_DYE), conditionsFromItem(Items.RED_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"japanese_quince")));

                createShapeless(RecipeCategory.MISC, Items.RED_DYE)
                        .input(ModBlocks.FLOWERING_OXYRIA)
                        .group("flowering_oxyria")
                        .criterion(hasItem(Items.RED_DYE), conditionsFromItem(Items.RED_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"flowering_oxyria")));
                createShapeless(RecipeCategory.MISC, Items.LIME_DYE)
                        .input(ModBlocks.EUPHORBIA_X_MARTINI)
                        .group("euphorbia_x_martini")
                        .criterion(hasItem(Items.LIME_DYE), conditionsFromItem(Items.LIME_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"euphorbia_x_martini")));
                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.SILVER_VASE)
                        .group("silver_vase")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"silver_vase")));

                createShapeless(RecipeCategory.MISC, Items.PURPLE_DYE)
                        .input(ModBlocks.WILD_COSMOS_AND_BACHELOR_BUTTONS)
                        .group("wild_cosmos_and_bachelor_buttons")
                        .criterion(hasItem(Items.PURPLE_DYE), conditionsFromItem(Items.PURPLE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"wild_cosmos_and_bachelor_buttons")));

                createShapeless(RecipeCategory.MISC, Items.CYAN_DYE)
                        .input(ModBlocks.LUMINESCENT_BRIAR)
                        .group("luminescent_briar")
                        .criterion(hasItem(Items.CYAN_DYE), conditionsFromItem(Items.CYAN_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"luminescent_briar")));

                createShapeless(RecipeCategory.MISC, Items.WHITE_DYE)
                        .input(ModBlocks.WHITE_LOTUS_FLOWER)
                        .group("white_lotus_flower")
                        .criterion(hasItem(Items.WHITE_DYE), conditionsFromItem(Items.WHITE_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"white_lotus_flower")));
                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.PINK_LOTUS_FLOWER)
                        .group("pink_lotus_flower")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"pink_lotus_flower")));

                createShapeless(RecipeCategory.MISC, Items.MAGENTA_DYE)
                        .input(ModBlocks.HUMMINGBIRD_FUCHSIA)
                        .group("hummingbird_fuchsia")
                        .criterion(hasItem(Items.MAGENTA_DYE), conditionsFromItem(Items.MAGENTA_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"hummingbird_fuchsia")));
                createShapeless(RecipeCategory.MISC, Items.PINK_DYE)
                        .input(ModBlocks.ASIAN_BLEEDING_HEART)
                        .group("asian_bleeding_heart")
                        .criterion(hasItem(Items.PINK_DYE), conditionsFromItem(Items.PINK_DYE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"asian_bleeding_heart")));

                offerReversibleCompactingRecipes(RecipeCategory.MISC, Items.FEATHER,RecipeCategory.MISC, ModBlocks.FEATHER_BLOCK);

                createShaped(RecipeCategory.MISC, ModItems.COBBLE_BRICK)
                        .input('C',ModItems.COBBLE)
                        .pattern("CC")
                        .criterion(hasItem(ModItems.COBBLE), conditionsFromItem(ModItems.COBBLE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.OOLITE_SLAB, ModBlocks.OOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OOLITE_STAIRS, ModBlocks.OOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.OOLITE_SLAB, ModBlocks.OOLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE, ModBlocks.OOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_STAIRS, ModBlocks.OOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_SLAB, ModBlocks.OOLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_WALL, ModBlocks.OOLITE);
                createShaped(RecipeCategory.MISC, ModBlocks.OOLITE_STAIRS, 4)
                        .input('T', ModBlocks.OOLITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.OOLITE), conditionsFromItem(ModBlocks.OOLITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OOLITE_SLAB, ModBlocks.POLISHED_OOLITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_WALL, ModBlocks.POLISHED_OOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_STAIRS, ModBlocks.POLISHED_OOLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_SLAB, ModBlocks.POLISHED_OOLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_WALL, ModBlocks.POLISHED_OOLITE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_OOLITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_OOLITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_OOLITE), conditionsFromItem(ModBlocks.POLISHED_OOLITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PORPHYRY_SLAB, ModBlocks.PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_STAIRS, ModBlocks.PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_SLAB, ModBlocks.PORPHYRY, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PORPHYRY, ModBlocks.PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PORPHYRY_STAIRS, ModBlocks.PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PORPHYRY_SLAB, ModBlocks.PORPHYRY, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICKS, ModBlocks.PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_STAIRS, ModBlocks.PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_SLAB, ModBlocks.PORPHYRY, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_WALL, ModBlocks.PORPHYRY);
                createShaped(RecipeCategory.MISC, ModBlocks.PORPHYRY_STAIRS, 4)
                        .input('T', ModBlocks.PORPHYRY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PORPHYRY), conditionsFromItem(ModBlocks.PORPHYRY))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PORPHYRY_SLAB, ModBlocks.POLISHED_PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PORPHYRY_STAIRS, ModBlocks.POLISHED_PORPHYRY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PORPHYRY_SLAB, ModBlocks.POLISHED_PORPHYRY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_PORPHYRY_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_PORPHYRY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_PORPHYRY), conditionsFromItem(ModBlocks.POLISHED_PORPHYRY))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PORPHYRY_BRICK_SLAB, ModBlocks.PORPHYRY_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_WALL, ModBlocks.PORPHYRY_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_STAIRS, ModBlocks.PORPHYRY_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_SLAB, ModBlocks.PORPHYRY_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_WALL, ModBlocks.PORPHYRY_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.PORPHYRY_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PORPHYRY_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PORPHYRY_BRICKS), conditionsFromItem(ModBlocks.PORPHYRY_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LARIMAR_SLAB, ModBlocks.LARIMAR);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.LARIMAR_WALL, ModBlocks.LARIMAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LARIMAR_STAIRS, ModBlocks.LARIMAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LARIMAR_SLAB, ModBlocks.LARIMAR, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LARIMAR_WALL, ModBlocks.LARIMAR);
                createShaped(RecipeCategory.MISC, ModBlocks.LARIMAR_STAIRS, 4)
                        .input('T', ModBlocks.LARIMAR)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LARIMAR), conditionsFromItem(ModBlocks.LARIMAR))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PIGEONITE_SLAB, ModBlocks.PIGEONITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_WALL, ModBlocks.PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_STAIRS, ModBlocks.PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_SLAB, ModBlocks.PIGEONITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_WALL, ModBlocks.PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PIGEONITE, ModBlocks.PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PIGEONITE_STAIRS, ModBlocks.PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PIGEONITE_SLAB, ModBlocks.PIGEONITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_TILES, ModBlocks.PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_TILE_STAIRS, ModBlocks.PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_TILE_SLAB, ModBlocks.PIGEONITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PIGEONITE_STAIRS, 4)
                        .input('T', ModBlocks.PIGEONITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PIGEONITE), conditionsFromItem(ModBlocks.PIGEONITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PIGEONITE_SLAB, ModBlocks.POLISHED_PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PIGEONITE_STAIRS, ModBlocks.POLISHED_PIGEONITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PIGEONITE_SLAB, ModBlocks.POLISHED_PIGEONITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_PIGEONITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_PIGEONITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_PIGEONITE), conditionsFromItem(ModBlocks.POLISHED_PIGEONITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PIGEONITE_TILE_SLAB, ModBlocks.PIGEONITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_TILE_STAIRS, ModBlocks.PIGEONITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PIGEONITE_TILE_SLAB, ModBlocks.PIGEONITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PIGEONITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.PIGEONITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PIGEONITE_TILES), conditionsFromItem(ModBlocks.PIGEONITE_TILES))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PERIDOTITE_SHELL_PAVEMENT, ModBlocks.PERIDOTITE);
                createShaped(RecipeCategory.MISC, ModBlocks.PERIDOTITE_SHELL_PAVEMENT, 2)
                        .input('S',ModBlocks.PERIDOTITE_SLAB)
                        .pattern("SS")
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.PERIDOTITE_SHELL_PAVEMENT), conditionsFromItem(ModBlocks.PERIDOTITE_SHELL_PAVEMENT))
                        .offerTo(exporter);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TRACHYANDESITE_SHELL_PAVEMENT, ModBlocks.TRACHYANDESITE);
                createShaped(RecipeCategory.MISC, ModBlocks.TRACHYANDESITE_SHELL_PAVEMENT, 2)
                        .input('S',ModBlocks.TRACHYANDESITE_SLAB)
                        .pattern("SS")
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.TRACHYANDESITE_SHELL_PAVEMENT), conditionsFromItem(ModBlocks.TRACHYANDESITE_SHELL_PAVEMENT))
                        .offerTo(exporter);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHLORAPATITE_SHELL_PAVEMENT, ModBlocks.CHLORAPATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.CHLORAPATITE_SHELL_PAVEMENT, 2)
                        .input('S',ModBlocks.CHLORAPATITE_SLAB)
                        .pattern("SS")
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.CHLORAPATITE_SHELL_PAVEMENT), conditionsFromItem(ModBlocks.CHLORAPATITE_SHELL_PAVEMENT))
                        .offerTo(exporter);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_SHELL_PAVEMENT, ModBlocks.HYDROXYLAPATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_SHELL_PAVEMENT, 2)
                        .input('S',ModBlocks.HYDROXYLAPATITE_SLAB)
                        .pattern("SS")
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.HYDROXYLAPATITE_SHELL_PAVEMENT), conditionsFromItem(ModBlocks.HYDROXYLAPATITE_SHELL_PAVEMENT))
                        .offerTo(exporter);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.STONE_SHELL_PAVEMENT, Blocks.STONE);
                createShaped(RecipeCategory.MISC, ModBlocks.STONE_SHELL_PAVEMENT, 2)
                        .input('S',Blocks.STONE_SLAB)
                        .pattern("SS")
                        .pattern("SS")
                        .criterion(hasItem(ModBlocks.STONE_SHELL_PAVEMENT), conditionsFromItem(ModBlocks.STONE_SHELL_PAVEMENT))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.ROPE, 2)
                        .input('S', Items.STRING)
                        .pattern("S")
                        .pattern("S")
                        .pattern("S")
                        .criterion(hasItem(ModBlocks.ROPE), conditionsFromItem(ModBlocks.ROPE))
                        .offerTo(exporter);

                offerSmelting( List.of(ModItems.ANCIENT_CLAY_BALL),RecipeCategory.MISC, ModItems.ANCIENT_BRICK, 0.3f,200, "ancient_brick");
                offerSmelting( List.of(ModItems.KAOLINITE_CLAY_CHUNK),RecipeCategory.MISC, ModItems.KAOLINITE_BRICK, 0.3f,200, "kaolinite_brick");
                createShaped(RecipeCategory.MISC, ModBlocks.PACKED_KAOLINITE_CLAY, 4)
                        .input('K',ModBlocks.KAOLINITE_CLAY)
                        .pattern("KK")
                        .pattern("KK")
                        .criterion(hasItem(ModBlocks.PACKED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.PACKED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSmelting( List.of(ModBlocks.KAOLINITE_CLAY),RecipeCategory.MISC, ModBlocks.HARDENED_KAOLINITE_CLAY, 0.3f,200, "hardened_kaolinite_clay");

                createShaped(RecipeCategory.MISC, ModBlocks.SALT_LAMP)
                        .input('S',ModItems.HIMALAYAN_SALT)
                        .input('T',Items.TORCH)
                        .pattern("SSS")
                        .pattern("STS")
                        .pattern("SSS")
                        .criterion(hasItem(ModBlocks.SALT_LAMP), conditionsFromItem(ModBlocks.SALT_LAMP))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.ORNATE_PICTURE_WINDOW,8)
                        .input('G',Blocks.GLASS)
                        .input('I',Items.IRON_NUGGET)
                        .pattern("GIG")
                        .pattern("IGI")
                        .pattern("GIG")
                        .criterion(hasItem(ModBlocks.ORNATE_PICTURE_WINDOW), conditionsFromItem(ModBlocks.ORNATE_PICTURE_WINDOW))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.SIMPLE_PICTURE_WINDOW,8)
                        .input('G',Blocks.GLASS)
                        .input('I',Items.IRON_NUGGET)
                        .pattern("GGG")
                        .pattern("GIG")
                        .pattern("GGG")
                        .criterion(hasItem(ModBlocks.SIMPLE_PICTURE_WINDOW), conditionsFromItem(ModBlocks.SIMPLE_PICTURE_WINDOW))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.LARGE_PICTURE_WINDOW_MIDDLE,7)
                        .input('G',Blocks.GLASS)
                        .input('I',Items.IRON_NUGGET)
                        .pattern("GGG")
                        .pattern("IGI")
                        .pattern("GGG")
                        .criterion(hasItem(ModBlocks.LARGE_PICTURE_WINDOW_MIDDLE), conditionsFromItem(ModBlocks.LARGE_PICTURE_WINDOW_MIDDLE))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.LARGE_PICTURE_WINDOW_BOTTOM,6)
                        .input('G',Blocks.GLASS)
                        .input('I',Items.IRON_NUGGET)
                        .pattern("GGG")
                        .pattern("IGI")
                        .pattern("GIG")
                        .criterion(hasItem(ModBlocks.LARGE_PICTURE_WINDOW_BOTTOM), conditionsFromItem(ModBlocks.LARGE_PICTURE_WINDOW_BOTTOM))
                        .offerTo(exporter);
                createShaped(RecipeCategory.MISC, ModBlocks.LARGE_PICTURE_WINDOW_TOP,6)
                        .input('G',Blocks.GLASS)
                        .input('I',Items.IRON_NUGGET)
                        .pattern("GIG")
                        .pattern("IGI")
                        .pattern("GGG")
                        .criterion(hasItem(ModBlocks.LARGE_PICTURE_WINDOW_TOP), conditionsFromItem(ModBlocks.LARGE_PICTURE_WINDOW_TOP))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.MISC, ModBlocks.BLOCK_OF_RUBBLE)
                        .input(ModItems.TWIG,3)
                        .input(ModItems.COBBLE,3)
                        .input(ItemTags.LEAVES)
                        .input(ItemTags.LEAVES)
                        .input(ItemTags.LEAVES)
                        .criterion(hasItem(ModItems.TWIG), conditionsFromItem(ModItems.TWIG))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_SILTSTONE_SLAB, ModBlocks.GRAY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_SILTSTONE_STAIRS, ModBlocks.GRAY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_SILTSTONE_SLAB, ModBlocks.GRAY_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE, ModBlocks.GRAY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_STAIRS, ModBlocks.GRAY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_SLAB, ModBlocks.GRAY_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_WALL, ModBlocks.GRAY_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.GRAY_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.GRAY_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GRAY_SILTSTONE), conditionsFromItem(ModBlocks.GRAY_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRAY_SILTSTONE_SLAB, ModBlocks.POLISHED_GRAY_SILTSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_WALL, ModBlocks.POLISHED_GRAY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_STAIRS, ModBlocks.POLISHED_GRAY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_SLAB, ModBlocks.POLISHED_GRAY_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_WALL, ModBlocks.POLISHED_GRAY_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_GRAY_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_GRAY_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_GRAY_SILTSTONE), conditionsFromItem(ModBlocks.POLISHED_GRAY_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUFF_SILTSTONE_SLAB, ModBlocks.BUFF_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BUFF_SILTSTONE_STAIRS, ModBlocks.BUFF_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BUFF_SILTSTONE_SLAB, ModBlocks.BUFF_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE, ModBlocks.BUFF_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_STAIRS, ModBlocks.BUFF_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_SLAB, ModBlocks.BUFF_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_WALL, ModBlocks.BUFF_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.BUFF_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.BUFF_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BUFF_SILTSTONE), conditionsFromItem(ModBlocks.BUFF_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUFF_SILTSTONE_SLAB, ModBlocks.POLISHED_BUFF_SILTSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_WALL, ModBlocks.POLISHED_BUFF_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_STAIRS, ModBlocks.POLISHED_BUFF_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_SLAB, ModBlocks.POLISHED_BUFF_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_WALL, ModBlocks.POLISHED_BUFF_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_BUFF_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_BUFF_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_BUFF_SILTSTONE), conditionsFromItem(ModBlocks.POLISHED_BUFF_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_SILTSTONE_SLAB, ModBlocks.RED_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_SILTSTONE_STAIRS, ModBlocks.RED_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_SILTSTONE_SLAB, ModBlocks.RED_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE, ModBlocks.RED_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_STAIRS, ModBlocks.RED_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_SLAB, ModBlocks.RED_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_WALL, ModBlocks.RED_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.RED_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.RED_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RED_SILTSTONE), conditionsFromItem(ModBlocks.RED_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_RED_SILTSTONE_SLAB, ModBlocks.POLISHED_RED_SILTSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_WALL, ModBlocks.POLISHED_RED_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_STAIRS, ModBlocks.POLISHED_RED_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_SLAB, ModBlocks.POLISHED_RED_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_WALL, ModBlocks.POLISHED_RED_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_RED_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_RED_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_RED_SILTSTONE), conditionsFromItem(ModBlocks.POLISHED_RED_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BURGUNDY_SILTSTONE_SLAB, ModBlocks.BURGUNDY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BURGUNDY_SILTSTONE_STAIRS, ModBlocks.BURGUNDY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BURGUNDY_SILTSTONE_SLAB, ModBlocks.BURGUNDY_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE, ModBlocks.BURGUNDY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_STAIRS, ModBlocks.BURGUNDY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_SLAB, ModBlocks.BURGUNDY_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_WALL, ModBlocks.BURGUNDY_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.BURGUNDY_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.BURGUNDY_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BURGUNDY_SILTSTONE), conditionsFromItem(ModBlocks.BURGUNDY_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_SLAB, ModBlocks.POLISHED_BURGUNDY_SILTSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_WALL, ModBlocks.POLISHED_BURGUNDY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_STAIRS, ModBlocks.POLISHED_BURGUNDY_SILTSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_SLAB, ModBlocks.POLISHED_BURGUNDY_SILTSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_WALL, ModBlocks.POLISHED_BURGUNDY_SILTSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_BURGUNDY_SILTSTONE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_BURGUNDY_SILTSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_BURGUNDY_SILTSTONE), conditionsFromItem(ModBlocks.POLISHED_BURGUNDY_SILTSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.KIMBERLITE_SLAB, ModBlocks.KIMBERLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KIMBERLITE_STAIRS, ModBlocks.KIMBERLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KIMBERLITE_SLAB, ModBlocks.KIMBERLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE, ModBlocks.KIMBERLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_STAIRS, ModBlocks.KIMBERLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_SLAB, ModBlocks.KIMBERLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_WALL, ModBlocks.KIMBERLITE);
                createShaped(RecipeCategory.MISC, ModBlocks.KIMBERLITE_STAIRS, 4)
                        .input('T', ModBlocks.KIMBERLITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.KIMBERLITE), conditionsFromItem(ModBlocks.KIMBERLITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_KIMBERLITE_SLAB, ModBlocks.POLISHED_KIMBERLITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_WALL, ModBlocks.POLISHED_KIMBERLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_STAIRS, ModBlocks.POLISHED_KIMBERLITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_SLAB, ModBlocks.POLISHED_KIMBERLITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_WALL, ModBlocks.POLISHED_KIMBERLITE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_KIMBERLITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_KIMBERLITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_KIMBERLITE), conditionsFromItem(ModBlocks.POLISHED_KIMBERLITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANCIENT_BRICK_SLAB, ModBlocks.ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANCIENT_BRICK_STAIRS, ModBlocks.ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ANCIENT_BRICK_SLAB, ModBlocks.ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.WHITE_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_ANCIENT_BRICK_SLAB, ModBlocks.WHITE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_ANCIENT_BRICK_STAIRS, ModBlocks.WHITE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_ANCIENT_BRICK_SLAB, ModBlocks.WHITE_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.WHITE_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.WHITE_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.WHITE_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.LIGHT_GRAY_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_SLAB, ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_STAIRS, ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_SLAB, ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.GRAY_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.GRAY_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_ANCIENT_BRICK_SLAB, ModBlocks.GRAY_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_ANCIENT_BRICK_STAIRS, ModBlocks.GRAY_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_ANCIENT_BRICK_SLAB, ModBlocks.GRAY_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GRAY_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.GRAY_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GRAY_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.GRAY_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.BLACK_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.BLACK_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_ANCIENT_BRICK_SLAB, ModBlocks.BLACK_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_ANCIENT_BRICK_STAIRS, ModBlocks.BLACK_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_ANCIENT_BRICK_SLAB, ModBlocks.BLACK_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BLACK_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.BLACK_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLACK_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.BLACK_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.BROWN_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.BROWN_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_ANCIENT_BRICK_SLAB, ModBlocks.BROWN_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_ANCIENT_BRICK_STAIRS, ModBlocks.BROWN_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_ANCIENT_BRICK_SLAB, ModBlocks.BROWN_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BROWN_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.BROWN_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BROWN_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.BROWN_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.RED_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.RED_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_ANCIENT_BRICK_SLAB, ModBlocks.RED_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_ANCIENT_BRICK_STAIRS, ModBlocks.RED_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_ANCIENT_BRICK_SLAB, ModBlocks.RED_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RED_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.RED_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RED_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.RED_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.ORANGE_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.ORANGE_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_ANCIENT_BRICK_SLAB, ModBlocks.ORANGE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_ANCIENT_BRICK_STAIRS, ModBlocks.ORANGE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_ANCIENT_BRICK_SLAB, ModBlocks.ORANGE_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ORANGE_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ORANGE_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORANGE_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ORANGE_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.YELLOW_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.YELLOW_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_ANCIENT_BRICK_SLAB, ModBlocks.YELLOW_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_ANCIENT_BRICK_STAIRS, ModBlocks.YELLOW_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_ANCIENT_BRICK_SLAB, ModBlocks.YELLOW_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.YELLOW_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.YELLOW_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.YELLOW_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.YELLOW_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LIME_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.LIME_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_ANCIENT_BRICK_SLAB, ModBlocks.LIME_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_ANCIENT_BRICK_STAIRS, ModBlocks.LIME_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_ANCIENT_BRICK_SLAB, ModBlocks.LIME_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIME_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.LIME_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIME_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.LIME_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.GREEN_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.GREEN_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_ANCIENT_BRICK_SLAB, ModBlocks.GREEN_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_ANCIENT_BRICK_STAIRS, ModBlocks.GREEN_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_ANCIENT_BRICK_SLAB, ModBlocks.GREEN_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GREEN_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.GREEN_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GREEN_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.GREEN_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.CYAN_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.CYAN_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_ANCIENT_BRICK_SLAB, ModBlocks.CYAN_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_ANCIENT_BRICK_STAIRS, ModBlocks.CYAN_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_ANCIENT_BRICK_SLAB, ModBlocks.CYAN_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.CYAN_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.CYAN_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.CYAN_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.CYAN_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.LIGHT_BLUE_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_SLAB, ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_STAIRS, ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_SLAB, ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.BLUE_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.BLUE_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_ANCIENT_BRICK_SLAB, ModBlocks.BLUE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_ANCIENT_BRICK_STAIRS, ModBlocks.BLUE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_ANCIENT_BRICK_SLAB, ModBlocks.BLUE_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BLUE_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.BLUE_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLUE_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.BLUE_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.PURPLE_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.PURPLE_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_ANCIENT_BRICK_SLAB, ModBlocks.PURPLE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_ANCIENT_BRICK_STAIRS, ModBlocks.PURPLE_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_ANCIENT_BRICK_SLAB, ModBlocks.PURPLE_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PURPLE_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PURPLE_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PURPLE_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.PURPLE_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.MAGENTA_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.MAGENTA_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_ANCIENT_BRICK_SLAB, ModBlocks.MAGENTA_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_ANCIENT_BRICK_STAIRS, ModBlocks.MAGENTA_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_ANCIENT_BRICK_SLAB, ModBlocks.MAGENTA_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.MAGENTA_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.MAGENTA_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MAGENTA_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.MAGENTA_ANCIENT_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.PINK_ANCIENT_BRICKS, 8)
                        .input('A', ModItemTagProvider.ModTags.Items.ANCIENT_BRICKS)
                        .input('D', ConventionalItemTags.PINK_DYES)
                        .pattern("AAA")
                        .pattern("ADA")
                        .pattern("AAA")
                        .criterion(hasItem(ModBlocks.ANCIENT_BRICKS), conditionsFromItem(ModBlocks.ANCIENT_BRICKS))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_ANCIENT_BRICK_SLAB, ModBlocks.PINK_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_ANCIENT_BRICK_STAIRS, ModBlocks.PINK_ANCIENT_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_ANCIENT_BRICK_SLAB, ModBlocks.PINK_ANCIENT_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PINK_ANCIENT_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PINK_ANCIENT_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PINK_ANCIENT_BRICKS), conditionsFromItem(ModBlocks.PINK_ANCIENT_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TRAVERTINE_SLAB, ModBlocks.TRAVERTINE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.TRAVERTINE_WALL, ModBlocks.TRAVERTINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TRAVERTINE_STAIRS, ModBlocks.TRAVERTINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TRAVERTINE_SLAB, ModBlocks.TRAVERTINE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TRAVERTINE_WALL, ModBlocks.TRAVERTINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRAVERTINE, ModBlocks.TRAVERTINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRAVERTINE_STAIRS, ModBlocks.TRAVERTINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRAVERTINE_SLAB, ModBlocks.TRAVERTINE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.TRAVERTINE_STAIRS, 4)
                        .input('T', ModBlocks.TRAVERTINE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.TRAVERTINE), conditionsFromItem(ModBlocks.TRAVERTINE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TRAVERTINE_SLAB, ModBlocks.POLISHED_TRAVERTINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRAVERTINE_STAIRS, ModBlocks.POLISHED_TRAVERTINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRAVERTINE_SLAB, ModBlocks.POLISHED_TRAVERTINE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_TRAVERTINE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_TRAVERTINE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_TRAVERTINE), conditionsFromItem(ModBlocks.POLISHED_TRAVERTINE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TRACHYANDESITE_SLAB, ModBlocks.TRACHYANDESITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.TRACHYANDESITE_WALL, ModBlocks.TRACHYANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TRACHYANDESITE_STAIRS, ModBlocks.TRACHYANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TRACHYANDESITE_SLAB, ModBlocks.TRACHYANDESITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.TRACHYANDESITE_WALL, ModBlocks.TRACHYANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRACHYANDESITE, ModBlocks.TRACHYANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRACHYANDESITE_STAIRS, ModBlocks.TRACHYANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRACHYANDESITE_SLAB, ModBlocks.TRACHYANDESITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.TRACHYANDESITE_STAIRS, 4)
                        .input('T', ModBlocks.TRACHYANDESITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.TRACHYANDESITE), conditionsFromItem(ModBlocks.TRACHYANDESITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TRACHYANDESITE_SLAB, ModBlocks.POLISHED_TRACHYANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRACHYANDESITE_STAIRS, ModBlocks.POLISHED_TRACHYANDESITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_TRACHYANDESITE_SLAB, ModBlocks.POLISHED_TRACHYANDESITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_TRACHYANDESITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_TRACHYANDESITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_TRACHYANDESITE), conditionsFromItem(ModBlocks.POLISHED_TRACHYANDESITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PICRITE_BASALT_SLAB, ModBlocks.PICRITE_BASALT);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PICRITE_BASALT_WALL, ModBlocks.PICRITE_BASALT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PICRITE_BASALT_STAIRS, ModBlocks.PICRITE_BASALT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PICRITE_BASALT_SLAB, ModBlocks.PICRITE_BASALT, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PICRITE_BASALT_WALL, ModBlocks.PICRITE_BASALT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT, ModBlocks.PICRITE_BASALT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_STAIRS, ModBlocks.PICRITE_BASALT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_SLAB, ModBlocks.PICRITE_BASALT, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_WALL, ModBlocks.PICRITE_BASALT);
                createShaped(RecipeCategory.MISC, ModBlocks.PICRITE_BASALT_STAIRS, 4)
                        .input('T', ModBlocks.PICRITE_BASALT)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PICRITE_BASALT), conditionsFromItem(ModBlocks.PICRITE_BASALT))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PICRITE_BASALT_SLAB, ModBlocks.POLISHED_PICRITE_BASALT);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_WALL, ModBlocks.POLISHED_PICRITE_BASALT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_STAIRS, ModBlocks.POLISHED_PICRITE_BASALT);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_SLAB, ModBlocks.POLISHED_PICRITE_BASALT, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_WALL, ModBlocks.POLISHED_PICRITE_BASALT);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_PICRITE_BASALT_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_PICRITE_BASALT)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_PICRITE_BASALT), conditionsFromItem(ModBlocks.POLISHED_PICRITE_BASALT))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHLORAPATITE_SLAB, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHLORAPATITE_STAIRS, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CHLORAPATITE_SLAB, ModBlocks.CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_STAIRS, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_SLAB, ModBlocks.CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_WALL, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_STAIRS, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_SLAB, ModBlocks.CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_WALL, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_STAIRS, ModBlocks.CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB, ModBlocks.CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL, ModBlocks.CHLORAPATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.CHLORAPATITE_STAIRS, 4)
                        .input('T', ModBlocks.CHLORAPATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.CHLORAPATITE), conditionsFromItem(ModBlocks.CHLORAPATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CHLORAPATITE_SLAB, ModBlocks.POLISHED_CHLORAPATITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_WALL, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_STAIRS, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_SLAB, ModBlocks.POLISHED_CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_WALL, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_STAIRS, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_SLAB, ModBlocks.POLISHED_CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_WALL, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_STAIRS, ModBlocks.POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB, ModBlocks.POLISHED_CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL, ModBlocks.POLISHED_CHLORAPATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_CHLORAPATITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_CHLORAPATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_CHLORAPATITE), conditionsFromItem(ModBlocks.POLISHED_CHLORAPATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_SLAB, ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_WALL, ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_STAIRS, ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_SLAB, ModBlocks.EXTRA_POLISHED_CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_WALL, ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE, ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_STAIRS, ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB, ModBlocks.EXTRA_POLISHED_CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL, ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.EXTRA_POLISHED_CHLORAPATITE_STAIRS, 4)
                        .input('T', ModBlocks.EXTRA_POLISHED_CHLORAPATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.EXTRA_POLISHED_CHLORAPATITE), conditionsFromItem(ModBlocks.EXTRA_POLISHED_CHLORAPATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB, ModBlocks.FULLY_POLISHED_CHLORAPATITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL, ModBlocks.FULLY_POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_STAIRS, ModBlocks.FULLY_POLISHED_CHLORAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB, ModBlocks.FULLY_POLISHED_CHLORAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL, ModBlocks.FULLY_POLISHED_CHLORAPATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.FULLY_POLISHED_CHLORAPATITE_STAIRS, 4)
                        .input('T', ModBlocks.FULLY_POLISHED_CHLORAPATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.FULLY_POLISHED_CHLORAPATITE), conditionsFromItem(ModBlocks.FULLY_POLISHED_CHLORAPATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DACITE_SLAB, ModBlocks.DACITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.DACITE_WALL, ModBlocks.DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_STAIRS, ModBlocks.DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_SLAB, ModBlocks.DACITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_WALL, ModBlocks.DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DACITE, ModBlocks.DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DACITE_STAIRS, ModBlocks.DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DACITE_SLAB, ModBlocks.DACITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_TILES, ModBlocks.DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_TILE_STAIRS, ModBlocks.DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_TILE_SLAB, ModBlocks.DACITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.DACITE_STAIRS, 4)
                        .input('T', ModBlocks.DACITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.DACITE), conditionsFromItem(ModBlocks.DACITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DACITE, ModBlocks.POLISHED_DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DACITE_STAIRS, ModBlocks.POLISHED_DACITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_DACITE_SLAB, ModBlocks.POLISHED_DACITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_DACITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_DACITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_DACITE), conditionsFromItem(ModBlocks.POLISHED_DACITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DACITE_TILE_SLAB, ModBlocks.DACITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_TILE_STAIRS, ModBlocks.DACITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.DACITE_TILE_SLAB, ModBlocks.DACITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.DACITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.DACITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.DACITE_TILES), conditionsFromItem(ModBlocks.DACITE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.HYDROXYLAPATITE_SLAB, ModBlocks.HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_STAIRS, ModBlocks.HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_SLAB, ModBlocks.HYDROXYLAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE, ModBlocks.HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_STAIRS, ModBlocks.HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_SLAB, ModBlocks.HYDROXYLAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_WALL, ModBlocks.HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_TILES, ModBlocks.HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_TILE_STAIRS, ModBlocks.HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_TILE_SLAB, ModBlocks.HYDROXYLAPATITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_STAIRS, 4)
                        .input('T', ModBlocks.HYDROXYLAPATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.HYDROXYLAPATITE), conditionsFromItem(ModBlocks.HYDROXYLAPATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_HYDROXYLAPATITE_SLAB, ModBlocks.POLISHED_HYDROXYLAPATITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_WALL, ModBlocks.POLISHED_HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_STAIRS, ModBlocks.POLISHED_HYDROXYLAPATITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_SLAB, ModBlocks.POLISHED_HYDROXYLAPATITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_WALL, ModBlocks.POLISHED_HYDROXYLAPATITE);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_HYDROXYLAPATITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_HYDROXYLAPATITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_HYDROXYLAPATITE), conditionsFromItem(ModBlocks.POLISHED_HYDROXYLAPATITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.HYDROXYLAPATITE_TILE_SLAB, ModBlocks.HYDROXYLAPATITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_TILE_STAIRS, ModBlocks.HYDROXYLAPATITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_TILE_SLAB, ModBlocks.HYDROXYLAPATITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.HYDROXYLAPATITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.HYDROXYLAPATITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.HYDROXYLAPATITE_TILES), conditionsFromItem(ModBlocks.HYDROXYLAPATITE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FOYAITE_SLAB, ModBlocks.FOYAITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_WALL, ModBlocks.FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_STAIRS, ModBlocks.FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_SLAB, ModBlocks.FOYAITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_WALL, ModBlocks.FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_FOYAITE, ModBlocks.FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_FOYAITE_STAIRS, ModBlocks.FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_FOYAITE_SLAB, ModBlocks.FOYAITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_TILES, ModBlocks.FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_TILE_STAIRS, ModBlocks.FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_TILE_SLAB, ModBlocks.FOYAITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.FOYAITE_STAIRS, 4)
                        .input('T', ModBlocks.FOYAITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.FOYAITE), conditionsFromItem(ModBlocks.FOYAITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FOYAITE_SLAB, ModBlocks.POLISHED_FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_FOYAITE_STAIRS, ModBlocks.POLISHED_FOYAITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_FOYAITE_SLAB, ModBlocks.POLISHED_FOYAITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_FOYAITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_FOYAITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_FOYAITE), conditionsFromItem(ModBlocks.POLISHED_FOYAITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FOYAITE_TILE_SLAB, ModBlocks.FOYAITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_TILE_STAIRS, ModBlocks.FOYAITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FOYAITE_TILE_SLAB, ModBlocks.FOYAITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.FOYAITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.FOYAITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.FOYAITE_TILES), conditionsFromItem(ModBlocks.FOYAITE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_SLAB, ModBlocks.GABBRO);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_WALL, ModBlocks.GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_STAIRS, ModBlocks.GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_SLAB, ModBlocks.GABBRO, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_WALL, ModBlocks.GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GABBRO, ModBlocks.GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GABBRO_STAIRS, ModBlocks.GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GABBRO_SLAB, ModBlocks.GABBRO, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_BRICKS, ModBlocks.GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_STAIRS, ModBlocks.GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_SLAB, ModBlocks.GABBRO, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GABBRO_STAIRS, 4)
                        .input('T', ModBlocks.GABBRO)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GABBRO), conditionsFromItem(ModBlocks.GABBRO))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GABBRO_SLAB, ModBlocks.POLISHED_GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GABBRO_STAIRS, ModBlocks.POLISHED_GABBRO);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_GABBRO_SLAB, ModBlocks.POLISHED_GABBRO, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_GABBRO_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_GABBRO)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_GABBRO), conditionsFromItem(ModBlocks.POLISHED_GABBRO))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GABBRO_BRICK_SLAB, ModBlocks.GABBRO_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_STAIRS, ModBlocks.GABBRO_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_SLAB, ModBlocks.GABBRO_BRICKS, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GABBRO_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.GABBRO_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GABBRO_BRICKS), conditionsFromItem(ModBlocks.GABBRO_BRICKS))
                        .offerTo(exporter);

                offerShapelessRecipe( ModBlocks.FLOWSTONE, ModBlocks.FLOWSTONE_BLOCK, "to_normal",1);
                offerShapelessRecipe( ModBlocks.FLOWSTONE_BLOCK, ModBlocks.FLOWSTONE, "to_block",1);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLOWSTONE_SLAB, ModBlocks.FLOWSTONE_BLOCK);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.FLOWSTONE_WALL, ModBlocks.FLOWSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FLOWSTONE_STAIRS, ModBlocks.FLOWSTONE_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FLOWSTONE_SLAB, ModBlocks.FLOWSTONE_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.FLOWSTONE_WALL, ModBlocks.FLOWSTONE_BLOCK);
                createShaped(RecipeCategory.MISC, ModBlocks.FLOWSTONE_STAIRS, 4)
                        .input('T', ModBlocks.FLOWSTONE_BLOCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.FLOWSTONE_BLOCK), conditionsFromItem(ModBlocks.FLOWSTONE_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MICROCLINE,4)
                        .input('M', ModBlocks.MICROCLINE)
                        .pattern("MM")
                        .pattern("MM")
                        .criterion(hasItem(ModBlocks.MICROCLINE), conditionsFromItem(ModBlocks.MICROCLINE))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_MICROCLINE,4)
                        .input('M', ModBlocks.POLISHED_MICROCLINE)
                        .pattern("MM")
                        .pattern("MM")
                        .criterion(hasItem(ModBlocks.POLISHED_MICROCLINE), conditionsFromItem(ModBlocks.POLISHED_MICROCLINE))
                        .offerTo(exporter);

                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_MICROCLINE, ModBlocks.MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_MICROCLINE_STAIRS, ModBlocks.MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_MICROCLINE_SLAB, ModBlocks.MICROCLINE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE, ModBlocks.MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_STAIRS, ModBlocks.MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_SLAB, ModBlocks.MICROCLINE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_WALL, ModBlocks.MICROCLINE);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MICROCLINE_SLAB, ModBlocks.POLISHED_MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_MICROCLINE_STAIRS, ModBlocks.POLISHED_MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_MICROCLINE_SLAB, ModBlocks.POLISHED_MICROCLINE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_MICROCLINE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_MICROCLINE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_MICROCLINE), conditionsFromItem(ModBlocks.POLISHED_MICROCLINE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_MICROCLINE_SLAB, ModBlocks.SMOOTH_MICROCLINE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_WALL, ModBlocks.SMOOTH_MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_STAIRS, ModBlocks.SMOOTH_MICROCLINE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_SLAB, ModBlocks.SMOOTH_MICROCLINE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_WALL, ModBlocks.SMOOTH_MICROCLINE);
                createShaped(RecipeCategory.MISC, ModBlocks.SMOOTH_MICROCLINE_STAIRS, 4)
                        .input('T', ModBlocks.SMOOTH_MICROCLINE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SMOOTH_MICROCLINE), conditionsFromItem(ModBlocks.SMOOTH_MICROCLINE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORTHOCLASE_FELDSPAR_SLAB, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_WALL, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_STAIRS, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_SLAB, ModBlocks.ORTHOCLASE_FELDSPAR, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_WALL, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_STAIRS, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_SLAB, ModBlocks.ORTHOCLASE_FELDSPAR, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_TILES, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_TILE_STAIRS, ModBlocks.ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_TILE_SLAB, ModBlocks.ORTHOCLASE_FELDSPAR, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_STAIRS, 4)
                        .input('T', ModBlocks.ORTHOCLASE_FELDSPAR)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORTHOCLASE_FELDSPAR), conditionsFromItem(ModBlocks.ORTHOCLASE_FELDSPAR))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_SLAB, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_STAIRS, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_SLAB, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR), conditionsFromItem(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORTHOCLASE_FELDSPAR_TILE_SLAB, ModBlocks.ORTHOCLASE_FELDSPAR_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_TILE_STAIRS, ModBlocks.ORTHOCLASE_FELDSPAR_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_TILE_SLAB, ModBlocks.ORTHOCLASE_FELDSPAR_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ORTHOCLASE_FELDSPAR_TILE_STAIRS, 4)
                        .input('T', ModBlocks.ORTHOCLASE_FELDSPAR_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORTHOCLASE_FELDSPAR_TILES), conditionsFromItem(ModBlocks.ORTHOCLASE_FELDSPAR_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_SLAB, ModBlocks.SALT_BLOCK);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SALT_WALL, ModBlocks.SALT_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SALT_STAIRS, ModBlocks.SALT_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SALT_SLAB, ModBlocks.SALT_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SALT_WALL, ModBlocks.SALT_BLOCK);
                createShaped(RecipeCategory.MISC, ModBlocks.SALT_STAIRS, 4)
                        .input('T', ModBlocks.SALT_BLOCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SALT_BLOCK), conditionsFromItem(ModBlocks.SALT_BLOCK))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.KHEWRA_SALT_SLAB, ModBlocks.KHEWRA_SALT_BLOCK);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.KHEWRA_SALT_WALL, ModBlocks.KHEWRA_SALT_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KHEWRA_SALT_STAIRS, ModBlocks.KHEWRA_SALT_BLOCK);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KHEWRA_SALT_SLAB, ModBlocks.KHEWRA_SALT_BLOCK, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KHEWRA_SALT_WALL, ModBlocks.KHEWRA_SALT_BLOCK);
                createShaped(RecipeCategory.MISC, ModBlocks.KHEWRA_SALT_STAIRS, 4)
                        .input('T', ModBlocks.KHEWRA_SALT_BLOCK)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.KHEWRA_SALT_BLOCK), conditionsFromItem(ModBlocks.KHEWRA_SALT_BLOCK))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_KAOLINITE_CLAY_SLAB, ModBlocks.PACKED_KAOLINITE_CLAY);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PACKED_KAOLINITE_CLAY_WALL, ModBlocks.PACKED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PACKED_KAOLINITE_CLAY_STAIRS, ModBlocks.PACKED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PACKED_KAOLINITE_CLAY_SLAB, ModBlocks.PACKED_KAOLINITE_CLAY, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PACKED_KAOLINITE_CLAY_WALL, ModBlocks.PACKED_KAOLINITE_CLAY);
                createShaped(RecipeCategory.MISC, ModBlocks.PACKED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.PACKED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PACKED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.PACKED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.WHITE_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.LIGHT_GRAY_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.GRAY_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.BLACK_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.BROWN_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.RED_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.RED_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.RED_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.RED_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.RED_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.RED_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.RED_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RED_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.RED_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.ORANGE_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.YELLOW_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.LIME_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.LIME_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.GREEN_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.CYAN_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.LIGHT_BLUE_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.BLUE_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.PURPLE_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.MAGENTA_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.MISC, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY, 8)
                        .input('H', ModItemTagProvider.ModTags.Items.HARDENED_KAOLINITE_CLAY)
                        .input('D', ConventionalItemTags.PINK_DYES)
                        .pattern("HHH")
                        .pattern("HDH")
                        .pattern("HHH")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_STAIRS, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_SLAB, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_STAIRS, 4)
                        .input('T', ModBlocks.PINK_HARDENED_KAOLINITE_CLAY)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);


                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.KAOLINITE_BRICK_SLAB, ModBlocks.KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.KAOLINITE_BRICK_WALL, ModBlocks.KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KAOLINITE_BRICK_STAIRS, ModBlocks.KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KAOLINITE_BRICK_SLAB, ModBlocks.KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.KAOLINITE_BRICK_WALL, ModBlocks.KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_KAOLINITE_BRICK_SLAB, ModBlocks.WHITE_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.WHITE_KAOLINITE_BRICK_WALL, ModBlocks.WHITE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_KAOLINITE_BRICK_STAIRS, ModBlocks.WHITE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_KAOLINITE_BRICK_SLAB, ModBlocks.WHITE_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.WHITE_KAOLINITE_BRICK_WALL, ModBlocks.WHITE_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.WHITE_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.WHITE_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.WHITE_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.WHITE_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_SLAB, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_WALL, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_STAIRS, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_SLAB, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_WALL, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_KAOLINITE_BRICK_SLAB, ModBlocks.GRAY_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.GRAY_KAOLINITE_BRICK_WALL, ModBlocks.GRAY_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_KAOLINITE_BRICK_STAIRS, ModBlocks.GRAY_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_KAOLINITE_BRICK_SLAB, ModBlocks.GRAY_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GRAY_KAOLINITE_BRICK_WALL, ModBlocks.GRAY_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.GRAY_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.GRAY_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GRAY_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.GRAY_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_KAOLINITE_BRICK_SLAB, ModBlocks.BLACK_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.BLACK_KAOLINITE_BRICK_WALL, ModBlocks.BLACK_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_KAOLINITE_BRICK_STAIRS, ModBlocks.BLACK_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_KAOLINITE_BRICK_SLAB, ModBlocks.BLACK_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLACK_KAOLINITE_BRICK_WALL, ModBlocks.BLACK_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.BLACK_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.BLACK_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLACK_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.BLACK_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BROWN_KAOLINITE_BRICK_SLAB, ModBlocks.BROWN_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.BROWN_KAOLINITE_BRICK_WALL, ModBlocks.BROWN_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_KAOLINITE_BRICK_STAIRS, ModBlocks.BROWN_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_KAOLINITE_BRICK_SLAB, ModBlocks.BROWN_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BROWN_KAOLINITE_BRICK_WALL, ModBlocks.BROWN_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.BROWN_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.BROWN_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BROWN_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.BROWN_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_KAOLINITE_BRICK_SLAB, ModBlocks.RED_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.RED_KAOLINITE_BRICK_WALL, ModBlocks.RED_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_KAOLINITE_BRICK_STAIRS, ModBlocks.RED_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_KAOLINITE_BRICK_SLAB, ModBlocks.RED_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RED_KAOLINITE_BRICK_WALL, ModBlocks.RED_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.RED_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.RED_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RED_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.RED_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_KAOLINITE_BRICK_SLAB, ModBlocks.ORANGE_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_KAOLINITE_BRICK_WALL, ModBlocks.ORANGE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_KAOLINITE_BRICK_STAIRS, ModBlocks.ORANGE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_KAOLINITE_BRICK_SLAB, ModBlocks.ORANGE_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.ORANGE_KAOLINITE_BRICK_WALL, ModBlocks.ORANGE_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.ORANGE_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.ORANGE_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.ORANGE_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.ORANGE_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_KAOLINITE_BRICK_SLAB, ModBlocks.YELLOW_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_KAOLINITE_BRICK_WALL, ModBlocks.YELLOW_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_KAOLINITE_BRICK_STAIRS, ModBlocks.YELLOW_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_KAOLINITE_BRICK_SLAB, ModBlocks.YELLOW_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.YELLOW_KAOLINITE_BRICK_WALL, ModBlocks.YELLOW_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.YELLOW_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.YELLOW_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.YELLOW_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.YELLOW_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_KAOLINITE_BRICK_SLAB, ModBlocks.LIME_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.LIME_KAOLINITE_BRICK_WALL, ModBlocks.LIME_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_KAOLINITE_BRICK_STAIRS, ModBlocks.LIME_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_KAOLINITE_BRICK_SLAB, ModBlocks.LIME_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIME_KAOLINITE_BRICK_WALL, ModBlocks.LIME_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.LIME_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.LIME_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIME_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.LIME_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_KAOLINITE_BRICK_SLAB, ModBlocks.GREEN_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.GREEN_KAOLINITE_BRICK_WALL, ModBlocks.GREEN_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_KAOLINITE_BRICK_STAIRS, ModBlocks.GREEN_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_KAOLINITE_BRICK_SLAB, ModBlocks.GREEN_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.GREEN_KAOLINITE_BRICK_WALL, ModBlocks.GREEN_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.GREEN_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.GREEN_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.GREEN_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.GREEN_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_KAOLINITE_BRICK_SLAB, ModBlocks.CYAN_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.CYAN_KAOLINITE_BRICK_WALL, ModBlocks.CYAN_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_KAOLINITE_BRICK_STAIRS, ModBlocks.CYAN_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_KAOLINITE_BRICK_SLAB, ModBlocks.CYAN_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.CYAN_KAOLINITE_BRICK_WALL, ModBlocks.CYAN_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.CYAN_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.CYAN_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.CYAN_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.CYAN_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_SLAB, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_WALL, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_STAIRS, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_SLAB, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_WALL, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_KAOLINITE_BRICK_SLAB, ModBlocks.BLUE_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.BLUE_KAOLINITE_BRICK_WALL, ModBlocks.BLUE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_KAOLINITE_BRICK_STAIRS, ModBlocks.BLUE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_KAOLINITE_BRICK_SLAB, ModBlocks.BLUE_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.BLUE_KAOLINITE_BRICK_WALL, ModBlocks.BLUE_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.BLUE_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.BLUE_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.BLUE_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.BLUE_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_KAOLINITE_BRICK_SLAB, ModBlocks.PURPLE_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_KAOLINITE_BRICK_WALL, ModBlocks.PURPLE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_KAOLINITE_BRICK_STAIRS, ModBlocks.PURPLE_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_KAOLINITE_BRICK_SLAB, ModBlocks.PURPLE_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PURPLE_KAOLINITE_BRICK_WALL, ModBlocks.PURPLE_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.PURPLE_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PURPLE_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PURPLE_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.PURPLE_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_KAOLINITE_BRICK_SLAB, ModBlocks.MAGENTA_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_KAOLINITE_BRICK_WALL, ModBlocks.MAGENTA_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_KAOLINITE_BRICK_STAIRS, ModBlocks.MAGENTA_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_KAOLINITE_BRICK_SLAB, ModBlocks.MAGENTA_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MAGENTA_KAOLINITE_BRICK_WALL, ModBlocks.MAGENTA_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.MAGENTA_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.MAGENTA_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MAGENTA_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.MAGENTA_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_KAOLINITE_BRICK_SLAB, ModBlocks.PINK_KAOLINITE_BRICKS);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PINK_KAOLINITE_BRICK_WALL, ModBlocks.PINK_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_KAOLINITE_BRICK_STAIRS, ModBlocks.PINK_KAOLINITE_BRICKS);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_KAOLINITE_BRICK_SLAB, ModBlocks.PINK_KAOLINITE_BRICKS, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PINK_KAOLINITE_BRICK_WALL, ModBlocks.PINK_KAOLINITE_BRICKS);
                createShaped(RecipeCategory.MISC, ModBlocks.PINK_KAOLINITE_BRICK_STAIRS, 4)
                        .input('T', ModBlocks.PINK_KAOLINITE_BRICKS)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PINK_KAOLINITE_BRICKS), conditionsFromItem(ModBlocks.PINK_KAOLINITE_BRICKS))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SUNSTONE,4)
                        .input('M', ModBlocks.RAW_SUNSTONE)
                        .pattern("MM")
                        .pattern("MM")
                        .criterion(hasItem(ModBlocks.RAW_SUNSTONE), conditionsFromItem(ModBlocks.RAW_SUNSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_SUNSTONE_SLAB, ModBlocks.RAW_SUNSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.RAW_SUNSTONE_WALL, ModBlocks.RAW_SUNSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_SUNSTONE_STAIRS, ModBlocks.RAW_SUNSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_SUNSTONE_SLAB, ModBlocks.RAW_SUNSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_SUNSTONE_WALL, ModBlocks.RAW_SUNSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE, ModBlocks.RAW_SUNSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE_STAIRS, ModBlocks.RAW_SUNSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE_SLAB, ModBlocks.RAW_SUNSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE_WALL, ModBlocks.RAW_SUNSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.RAW_SUNSTONE_STAIRS, 4)
                        .input('T', ModBlocks.RAW_SUNSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RAW_SUNSTONE), conditionsFromItem(ModBlocks.RAW_SUNSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SUNSTONE_SLAB, ModBlocks.SUNSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE_WALL, ModBlocks.SUNSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE_STAIRS, ModBlocks.SUNSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE_SLAB, ModBlocks.SUNSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SUNSTONE_WALL, ModBlocks.SUNSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.SUNSTONE_STAIRS, 4)
                        .input('T', ModBlocks.SUNSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SUNSTONE), conditionsFromItem(ModBlocks.SUNSTONE))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOONSTONE,4)
                        .input('M', ModBlocks.RAW_MOONSTONE)
                        .pattern("MM")
                        .pattern("MM")
                        .criterion(hasItem(ModBlocks.RAW_MOONSTONE), conditionsFromItem(ModBlocks.RAW_MOONSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_MOONSTONE_SLAB, ModBlocks.RAW_MOONSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.RAW_MOONSTONE_WALL, ModBlocks.RAW_MOONSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_MOONSTONE_STAIRS, ModBlocks.RAW_MOONSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_MOONSTONE_SLAB, ModBlocks.RAW_MOONSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.RAW_MOONSTONE_WALL, ModBlocks.RAW_MOONSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE, ModBlocks.RAW_MOONSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE_STAIRS, ModBlocks.RAW_MOONSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE_SLAB, ModBlocks.RAW_MOONSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE_WALL, ModBlocks.RAW_MOONSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.RAW_MOONSTONE_STAIRS, 4)
                        .input('T', ModBlocks.RAW_MOONSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.RAW_MOONSTONE), conditionsFromItem(ModBlocks.RAW_MOONSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOONSTONE_SLAB, ModBlocks.MOONSTONE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE_WALL, ModBlocks.MOONSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE_STAIRS, ModBlocks.MOONSTONE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE_SLAB, ModBlocks.MOONSTONE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.MOONSTONE_WALL, ModBlocks.MOONSTONE);
                createShaped(RecipeCategory.MISC, ModBlocks.MOONSTONE_STAIRS, 4)
                        .input('T', ModBlocks.MOONSTONE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.MOONSTONE), conditionsFromItem(ModBlocks.MOONSTONE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMBURGITE_SLAB, ModBlocks.LIMBURGITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_WALL, ModBlocks.LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_STAIRS, ModBlocks.LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_SLAB, ModBlocks.LIMBURGITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_WALL, ModBlocks.LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LIMBURGITE, ModBlocks.LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LIMBURGITE_STAIRS, ModBlocks.LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LIMBURGITE_SLAB, ModBlocks.LIMBURGITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_TILES, ModBlocks.LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_TILE_STAIRS, ModBlocks.LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_TILE_SLAB, ModBlocks.LIMBURGITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIMBURGITE_STAIRS, 4)
                        .input('T', ModBlocks.LIMBURGITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIMBURGITE), conditionsFromItem(ModBlocks.LIMBURGITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_LIMBURGITE_SLAB, ModBlocks.POLISHED_LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LIMBURGITE_STAIRS, ModBlocks.POLISHED_LIMBURGITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_LIMBURGITE_SLAB, ModBlocks.POLISHED_LIMBURGITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_LIMBURGITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_LIMBURGITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_LIMBURGITE), conditionsFromItem(ModBlocks.POLISHED_LIMBURGITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIMBURGITE_TILE_SLAB, ModBlocks.LIMBURGITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_TILE_STAIRS, ModBlocks.LIMBURGITE_TILES);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.LIMBURGITE_TILE_SLAB, ModBlocks.LIMBURGITE_TILES, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.LIMBURGITE_TILE_STAIRS, 4)
                        .input('T', ModBlocks.LIMBURGITE_TILES)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.LIMBURGITE_TILES), conditionsFromItem(ModBlocks.LIMBURGITE_TILES))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.HAWAIITE_SLAB, ModBlocks.HAWAIITE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.HAWAIITE_WALL, ModBlocks.HAWAIITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HAWAIITE_STAIRS, ModBlocks.HAWAIITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HAWAIITE_SLAB, ModBlocks.HAWAIITE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.HAWAIITE_WALL, ModBlocks.HAWAIITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HAWAIITE, ModBlocks.HAWAIITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HAWAIITE_STAIRS, ModBlocks.HAWAIITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HAWAIITE_SLAB, ModBlocks.HAWAIITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.HAWAIITE_STAIRS, 4)
                        .input('T', ModBlocks.HAWAIITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.HAWAIITE), conditionsFromItem(ModBlocks.HAWAIITE))
                        .offerTo(exporter);

                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_HAWAIITE_SLAB, ModBlocks.POLISHED_HAWAIITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HAWAIITE_STAIRS, ModBlocks.POLISHED_HAWAIITE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.POLISHED_HAWAIITE_SLAB, ModBlocks.POLISHED_HAWAIITE, 2);
                createShaped(RecipeCategory.MISC, ModBlocks.POLISHED_HAWAIITE_STAIRS, 4)
                        .input('T', ModBlocks.POLISHED_HAWAIITE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.POLISHED_HAWAIITE), conditionsFromItem(ModBlocks.POLISHED_HAWAIITE))
                        .offerTo(exporter);

                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PUMICE, ModBlocks.PUMICEOUS_LAPILLI);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PUMICE_SLAB, ModBlocks.PUMICE);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.PUMICE_WALL, ModBlocks.PUMICE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PUMICE_STAIRS, ModBlocks.PUMICE);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PUMICE_SLAB, ModBlocks.PUMICE, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.PUMICE_WALL, ModBlocks.PUMICE);
                createShaped(RecipeCategory.MISC, ModBlocks.PUMICE_STAIRS, 4)
                        .input('T', ModBlocks.PUMICE)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.PUMICE), conditionsFromItem(ModBlocks.PUMICE))
                        .offerTo(exporter);

                offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SCORIA, ModBlocks.SCORIACEOUS_LAPILLI);
                offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SCORIA_SLAB, ModBlocks.SCORIA);
                offerWallRecipe(RecipeCategory.MISC, ModBlocks.SCORIA_WALL, ModBlocks.SCORIA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SCORIA_STAIRS, ModBlocks.SCORIA);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SCORIA_SLAB, ModBlocks.SCORIA, 2);
                offerStonecuttingRecipe(RecipeCategory.MISC, ModBlocks.SCORIA_WALL, ModBlocks.SCORIA);
                createShaped(RecipeCategory.MISC, ModBlocks.SCORIA_STAIRS, 4)
                        .input('T', ModBlocks.SCORIA)
                        .pattern("T  ")
                        .pattern("TT ")
                        .pattern("TTT")
                        .criterion(hasItem(ModBlocks.SCORIA), conditionsFromItem(ModBlocks.SCORIA))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.BLAHAJ, 2)
                        .input('L', Blocks.LIGHT_BLUE_WOOL)
                        .input('P', Blocks.PINK_WOOL)
                        .input('H', ItemTags.FISHES)
                        .input('B', ModBlocks.BLAHAJ)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LHL")
                        .pattern("FBF")
                        .pattern("PHP")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.AXOLOTL_PLUSHIE_BLUE, 2)
                        .input('B', Blocks.BLUE_WOOL)
                        .input('H', ItemTags.FISHES)
                        .input('A', ModBlocks.AXOLOTL_PLUSHIE_BLUE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("BHB")
                        .pattern("HAH")
                        .pattern("FHF")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.AXOLOTL_PLUSHIE_BROWN, 2)
                        .input('B', Blocks.BROWN_WOOL)
                        .input('H', ItemTags.FISHES)
                        .input('A', ModBlocks.AXOLOTL_PLUSHIE_BROWN)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("BHB")
                        .pattern("HAH")
                        .pattern("FHF")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.AXOLOTL_PLUSHIE_CYAN, 2)
                        .input('B', Blocks.LIGHT_BLUE_WOOL)
                        .input('H', ItemTags.FISHES)
                        .input('A', ModBlocks.AXOLOTL_PLUSHIE_CYAN)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("BHB")
                        .pattern("HAH")
                        .pattern("FHF")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.AXOLOTL_PLUSHIE_GOLD, 2)
                        .input('B', Blocks.YELLOW_WOOL)
                        .input('H', ItemTags.FISHES)
                        .input('A', ModBlocks.AXOLOTL_PLUSHIE_GOLD)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("BHB")
                        .pattern("HAH")
                        .pattern("FHF")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.AXOLOTL_PLUSHIE_PINK, 2)
                        .input('B', Blocks.PINK_WOOL)
                        .input('H', ItemTags.FISHES)
                        .input('A', ModBlocks.AXOLOTL_PLUSHIE_PINK)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("BHB")
                        .pattern("HAH")
                        .pattern("FHF")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.TETO_PLUSHIE,2)
                        .input('R', Blocks.RED_WOOL)
                        .input('G', Blocks.GRAY_WOOL)
                        .input('B', Items.BREAD)
                        .input('T', ModBlocks.TETO_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("RBR")
                        .pattern("FTF")
                        .pattern("GBG")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.PEARTO_PLUSHIE,1)
                        .input('G', ModBlocks.GIANT_PEAR)
                        .input('T', ModBlocks.TETO_PLUSHIE)
                        .pattern("GGG")
                        .pattern("GTG")
                        .pattern("GGG")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.FOOD, ModBlocks.TETO_PLUSHIE,1)
                        .input(ModBlocks.PEARTO_PLUSHIE)
                        .criterion(hasItem(ModBlocks.PEARTO_PLUSHIE), conditionsFromItem(ModBlocks.PEARTO_PLUSHIE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"revert_pearto")));

                createShaped(RecipeCategory.FOOD, ModBlocks.MIKU_PLUSHIE,2)
                        .input('L', Blocks.LIGHT_BLUE_WOOL)
                        .input('G', Blocks.LIGHT_GRAY_WOOL)
                        .input('A', ModItems.LEEK)
                        .input('M', ModBlocks.MIKU_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LAL")
                        .pattern("FMF")
                        .pattern("GAG")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.FIREWORK_MIKU_PLUSHIE,1)
                        .input('L', Blocks.BLUE_WOOL)
                        .input('G', Blocks.YELLOW_WOOL)
                        .input('A', Items.FIREWORK_ROCKET)
                        .input('M', ModBlocks.MIKU_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LAL")
                        .pattern("FMF")
                        .pattern("GAG")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.FOOD, ModBlocks.MIKU_PLUSHIE,1)
                        .input(ModBlocks.FIREWORK_MIKU_PLUSHIE)
                        .criterion(hasItem(ModBlocks.FIREWORK_MIKU_PLUSHIE), conditionsFromItem(ModBlocks.FIREWORK_MIKU_PLUSHIE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"revert_miku_firework")));

                createShaped(RecipeCategory.FOOD, ModBlocks.CHERRY_MIKU_PLUSHIE,1)
                        .input('L', Blocks.PINK_WOOL)
                        .input('G', Blocks.PINK_WOOL)
                        .input('A', Blocks.PINK_PETALS)
                        .input('M', ModBlocks.MIKU_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LAL")
                        .pattern("FMF")
                        .pattern("GAG")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.FOOD, ModBlocks.MIKU_PLUSHIE,1)
                        .input(ModBlocks.CHERRY_MIKU_PLUSHIE)
                        .criterion(hasItem(ModBlocks.CHERRY_MIKU_PLUSHIE), conditionsFromItem(ModBlocks.CHERRY_MIKU_PLUSHIE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"revert_miku_cherry")));

                createShaped(RecipeCategory.FOOD, ModBlocks.AKITA_NERU_PLUSHIE,2)
                        .input('Y', Blocks.YELLOW_WOOL)
                        .input('B', Blocks.BROWN_WOOL)
                        .input('R', Items.REDSTONE)
                        .input('A', ModBlocks.AKITA_NERU_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("YRY")
                        .pattern("FAF")
                        .pattern("BRB")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.GUMI_PLUSHIE,2)
                        .input('L', Blocks.LIME_WOOL)
                        .input('O', Blocks.ORANGE_WOOL)
                        .input('C', Items.CARROT)
                        .input('G', ModBlocks.GUMI_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.OSAGE_CHAN_PLUSHIE,2)
                        .input('B', Blocks.BLACK_WOOL)
                        .input('L', Blocks.LIGHT_GRAY_WOOL)
                        .input('E', Items.ENDER_PEARL)
                        .input('M', ModBlocks.OSAGE_CHAN_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("BEB")
                        .pattern("FMF")
                        .pattern("LEL")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.LUKA_PLUSHIE,2)
                        .input('L', Blocks.PINK_WOOL)
                        .input('O', Blocks.BLACK_WOOL)
                        .input('C', ItemTags.FISHES)
                        .input('G', ModBlocks.LUKA_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.MEIKO_PLUSHIE,2)
                        .input('L', Blocks.BROWN_WOOL)
                        .input('O', Blocks.RED_WOOL)
                        .input('C', Items.GLASS_BOTTLE)
                        .input('G', ModBlocks.MEIKO_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.KAITO_PLUSHIE,2)
                        .input('L', Blocks.BLUE_WOOL)
                        .input('O', Blocks.WHITE_WOOL)
                        .input('C', Blocks.BLUE_ICE)
                        .input('G', ModBlocks.KAITO_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.LEN_PLUSHIE,2)
                        .input('L', Blocks.YELLOW_WOOL)
                        .input('O', Blocks.GRAY_WOOL)
                        .input('C', ModItems.BANANA)
                        .input('G', ModBlocks.LEN_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.LEN_FILIPINO_PLUSHIE,1)
                        .input('L', Blocks.RED_WOOL)
                        .input('O', Blocks.WHITE_WOOL)
                        .input('C', ModItems.BANANA)
                        .input('G', ModBlocks.LEN_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShapeless(RecipeCategory.FOOD, ModBlocks.LEN_PLUSHIE,1)
                        .input(ModBlocks.LEN_FILIPINO_PLUSHIE)
                        .criterion(hasItem(ModBlocks.LEN_FILIPINO_PLUSHIE), conditionsFromItem(ModBlocks.LEN_FILIPINO_PLUSHIE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"revert_len_filipino")));

                createShaped(RecipeCategory.FOOD, ModBlocks.RIN_PLUSHIE,2)
                        .input('L', Blocks.YELLOW_WOOL)
                        .input('O', Blocks.LIGHT_GRAY_WOOL)
                        .input('C', ModItems.ORANGE)
                        .input('G', ModBlocks.RIN_PLUSHIE)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.FAUST_PLUSHIE,1)
                        .input('L', Blocks.LIGHT_GRAY_WOOL)
                        .input('O', Blocks.BLACK_WOOL)
                        .input('C', Blocks.NETHERRACK)
                        .input('G', Items.HEART_OF_THE_SEA)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.LOPUNNY_PLUSHIE,1)
                        .input('L', Blocks.BROWN_WOOL)
                        .input('O', Blocks.PINK_WOOL)
                        .input('C', Items.GOLDEN_CARROT)
                        .input('G', Items.HEART_OF_THE_SEA)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.OWL_PLUSHIE,1)
                        .input('L', Blocks.BROWN_WOOL)
                        .input('O', Blocks.GREEN_WOOL)
                        .input('C', Blocks.DANDELION)
                        .input('G', Items.HEART_OF_THE_SEA)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.FLYNN_PLUSHIE,1)
                        .input('L', Blocks.BLACK_WOOL)
                        .input('O', Blocks.WHITE_WOOL)
                        .input('C', ModBlocks.SHORT_STINGING_NETTLE)
                        .input('G', Items.HEART_OF_THE_SEA)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.HEATHCLIFF_PLUSHIE,1)
                        .input('L', Blocks.PURPLE_WOOL)
                        .input('O', Blocks.BLACK_WOOL)
                        .input('C', Items.IRON_INGOT)
                        .input('G', Items.HEART_OF_THE_SEA)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.FOOD, ModBlocks.PARRA_PLUSHIE,1)
                        .input('L', ItemTags.WOOL)
                        .input('O', ItemTags.WOOL)
                        .input('C', Blocks.BLUE_ORCHID)
                        .input('G', Items.HEART_OF_THE_SEA)
                        .input('F', ModBlocks.FEATHER_BLOCK)
                        .pattern("LCL")
                        .pattern("FGF")
                        .pattern("OCO")
                        .criterion(hasItem(ModBlocks.FEATHER_BLOCK), conditionsFromItem(ModBlocks.FEATHER_BLOCK))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CAMOUFLAGED_FLOWER_POT,1)
                        .input('T', Blocks.FLOWER_POT)
                        .input('S', ItemTags.LEAVES)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.FLOWER_POT), conditionsFromItem(Blocks.FLOWER_POT))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"camouflaged_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TRIPLE_FLOWER_POT,3)
                        .input('T', Blocks.FLOWER_POT)
                        .pattern("T T")
                        .pattern(" T ")
                        .criterion(hasItem(Blocks.FLOWER_POT), conditionsFromItem(Blocks.FLOWER_POT))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"triple_flower_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_SUNFLOWER_POT,6)
                        .input('T', Blocks.TERRACOTTA)
                        .input('S', ModBlocks.FANCY_SUNFLOWER_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.SUNFLOWER), conditionsFromItem(Blocks.SUNFLOWER))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_sunflower_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_FLOWERING_AZALEA_POT,6)
                        .input('T', Blocks.CYAN_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_FLOWERING_AZALEA_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.FLOWERING_AZALEA), conditionsFromItem(Blocks.FLOWERING_AZALEA))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_flowering_azalea_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_AZALEA_POT,1)
                        .input('S', ModBlocks.FANCY_FLOWERING_AZALEA_POT)
                        .pattern("S")
                        .pattern("S")
                        .criterion(hasItem(Blocks.AZALEA), conditionsFromItem(Blocks.AZALEA))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_azalea_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_BLUE_HYACINTH_POT,4)
                        .input('T', Blocks.BARREL)
                        .input('S', ModBlocks.BLUE_HYACINTH)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.BLUE_HYACINTH), conditionsFromItem(ModBlocks.BLUE_HYACINTH))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_blue_hyacinth_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_ROSE_BUSH_POT,6)
                        .input('T', ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_ROSE_BUSH_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.ROSE_BUSH), conditionsFromItem(Blocks.ROSE_BUSH))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_rose_bush_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_PURPLE_CROWN_VIOLA_TRICOLOR_POT,6)
                        .input('T', ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_PURPLE_CROWN_VIOLA_TRICOLOR_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.PURPLE_CROWN_VIOLA_TRICOLOR), conditionsFromItem(ModBlocks.PURPLE_CROWN_VIOLA_TRICOLOR))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_purple_crown_viola_tricolor_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_POPPY_POT,6)
                        .input('T', Blocks.GRAY_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_POPPY_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.POPPY), conditionsFromItem(Blocks.POPPY))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_poppy_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_LAVENDER_BALL_POT,6)
                        .input('T', Blocks.TERRACOTTA)
                        .input('S', ModBlocks.FANCY_LAVENDER_BALL_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.LAVENDER_BALL), conditionsFromItem(ModBlocks.LAVENDER_BALL))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_lavender_ball_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_RED_MUSHROOM_POT,4)
                        .input('T', Blocks.RED_MUSHROOM_BLOCK)
                        .input('S', Blocks.RED_MUSHROOM)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.RED_MUSHROOM), conditionsFromItem(Blocks.RED_MUSHROOM))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_red_mushroom_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_ORANGE_TULIP_POT,6)
                        .input('T', Blocks.LIGHT_GRAY_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_ORANGE_TULIP_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.ORANGE_TULIP), conditionsFromItem(Blocks.ORANGE_TULIP))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_orange_tulip_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_INDIGO_HYACINTH_POT,2)
                        .input('T', Blocks.CAULDRON)
                        .input('S', ModBlocks.INDIGO_HYACINTH)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.INDIGO_HYACINTH), conditionsFromItem(ModBlocks.INDIGO_HYACINTH))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_indigo_hyacinth_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_DOG_ROSE_BUSH_POT,6)
                        .input('T', ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_DOG_ROSE_BUSH_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.DOG_ROSE_BUSH), conditionsFromItem(ModBlocks.DOG_ROSE_BUSH))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_dog_rose_bush_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_DEAD_BUSH_POT,6)
                        .input('T', Blocks.STONE)
                        .input('S', Blocks.DEAD_BUSH)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.DEAD_BUSH), conditionsFromItem(Blocks.DEAD_BUSH))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_dead_bush_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_ALLIUM_POT,6)
                        .input('T', ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY)
                        .input('S', Blocks.ALLIUM)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.ALLIUM), conditionsFromItem(Blocks.ALLIUM))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_allium_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_DARK_WILD_GRASS_POT,4)
                        .input('T', ItemTags.PLANKS)
                        .input('S', ModBlocks.DARK_WILD_GRASS)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.DARK_WILD_GRASS), conditionsFromItem(ModBlocks.DARK_WILD_GRASS))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_dark_wild_grass_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_WHITE_HYACINTH_POT,1)
                        .input('T', Blocks.PUMPKIN)
                        .input('S', ModBlocks.WHITE_HYACINTH)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.WHITE_HYACINTH), conditionsFromItem(ModBlocks.WHITE_HYACINTH))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_white_hyacinth_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_PINK_TULIP_POT,6)
                        .input('T', Blocks.PINK_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_PINK_TULIP_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.PINK_TULIP), conditionsFromItem(Blocks.PINK_TULIP))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_pink_tulip_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_SILVER_VASE_POT,6)
                        .input('T', ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_SILVER_VASE_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.SILVER_VASE), conditionsFromItem(ModBlocks.SILVER_VASE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_silver_vase_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_BLANKET_FLOWER_POT,6)
                        .input('T', ModBlocks.HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_BLANKET_FLOWER_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.BLANKET_FLOWER), conditionsFromItem(ModBlocks.BLANKET_FLOWER))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_blanket_flower_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_SKY_BLUE_WALL_IRIS_POT,6)
                        .input('T', Blocks.CYAN_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_SKY_BLUE_WALL_IRIS_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.SKY_BLUE_WALL_IRIS), conditionsFromItem(ModBlocks.SKY_BLUE_WALL_IRIS))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_sky_blue_wall_iris_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_RED_TULIP_POT,6)
                        .input('T', Blocks.ORANGE_GLAZED_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_RED_TULIP_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.RED_TULIP), conditionsFromItem(Blocks.RED_TULIP))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_red_tulip_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_BOXWOOD_POT,6)
                        .input('T', ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_BOXWOOD_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.BOXWOOD), conditionsFromItem(ModBlocks.BOXWOOD))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_bowxood_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_RED_BLANKET_FLOWER_POT,6)
                        .input('T', Blocks.GREEN_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_RED_BLANKET_FLOWER_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.RED_BLANKET_FLOWER), conditionsFromItem(ModBlocks.RED_BLANKET_FLOWER))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_red_blanket_flower_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_JAPANESE_QUINCE_POT,6)
                        .input('T', ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_JAPANESE_QUINCE_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.JAPANESE_QUINCE), conditionsFromItem(ModBlocks.JAPANESE_QUINCE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_japanese_quince_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_CORNFLOWER_POT,6)
                        .input('T', Blocks.LIGHT_GRAY_GLAZED_TERRACOTTA)
                        .input('S', ModBlocks.FANCY_CORNFLOWER_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.CORNFLOWER), conditionsFromItem(Blocks.CORNFLOWER))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_cornflower_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_EUPHORBIA_X_MARTINI_POT,6)
                        .input('T', ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_EUPHORBIA_X_MARTINI_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.EUPHORBIA_X_MARTINI), conditionsFromItem(ModBlocks.EUPHORBIA_X_MARTINI))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_euphorbia_x_martini_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_WILD_COSMOS_AND_BACHELOR_BUTTONS_POT,6)
                        .input('T', ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_WILD_COSMOS_AND_BACHELOR_BUTTONS_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.EUPHORBIA_X_MARTINI), conditionsFromItem(ModBlocks.EUPHORBIA_X_MARTINI))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_wild_cosmos_and_bachelor_buttons_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_LILY_OF_THE_VALLEY_POT,6)
                        .input('T', ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY)
                        .input('S', ModBlocks.FANCY_LILY_OF_THE_VALLEY_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.LILY_OF_THE_VALLEY), conditionsFromItem(Blocks.LILY_OF_THE_VALLEY))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_liy_of_the_valley_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_YELLOW_VIOLA_TRICOLOR_POT,6)
                        .input('T', Blocks.TERRACOTTA)
                        .input('S', ModBlocks.FANCY_YELLOW_VIOLA_TRICOLOR_POT)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.YELLOW_VIOLA_TRICOLOR), conditionsFromItem(ModBlocks.YELLOW_VIOLA_TRICOLOR))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_yellow_viola_tricolor_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_WITHER_ROSE_POT,16)
                        .input('T', Blocks.DEEPSLATE)
                        .input('S', Blocks.WITHER_ROSE)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(Blocks.WITHER_ROSE), conditionsFromItem(Blocks.WITHER_ROSE))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_wither_rose_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FANCY_WITHER_ROSE_POT,6)
                        .input('T', Blocks.PINK_STAINED_GLASS)
                        .input('S', ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR)
                        .pattern("S")
                        .pattern("T")
                        .criterion(hasItem(ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR), conditionsFromItem(ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"fancy_light_pink_viola_tricolor_pot_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BOTANY_TABLE,1)
                        .input('T', Blocks.SPRUCE_PLANKS)
                        .input('S', ItemTags.SMALL_FLOWERS)
                        .pattern("SS")
                        .pattern("TT")
                        .pattern("TT")
                        .criterion(hasItem(Blocks.SPRUCE_PLANKS), conditionsFromItem(Blocks.SPRUCE_PLANKS))
                        .offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(AntisolarBlocks.MOD_ID,"botany_table_crafting")));

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ")
                        .criterion(hasItem(ModBlocks.HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_WHITE_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_GRAY_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_BLACK_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_PINK_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.PINK_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_MAGENTA_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_PURPLE_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_BLUE_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_CYAN_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_GREEN_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_LIME_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.LIME_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_YELLOW_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_ORANGE_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_RED_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.RED_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.RED_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.RED_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_BROWN_HARDENED_KAOLINITE_CLAY_POT,1)
                        .input('O', ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY).pattern("O O").pattern(" O ").criterion(hasItem(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY), conditionsFromItem(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY))
                        .offerTo(exporter);

                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_TERRACOTTA_POT,1)
                        .input('O', Blocks.TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.TERRACOTTA), conditionsFromItem(Blocks.TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_WHITE_TERRACOTTA_POT,1)
                        .input('O', Blocks.WHITE_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.WHITE_TERRACOTTA), conditionsFromItem(Blocks.WHITE_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_LIGHT_GRAY_TERRACOTTA_POT,1)
                        .input('O', Blocks.LIGHT_GRAY_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.LIGHT_GRAY_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_GRAY_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_GRAY_TERRACOTTA_POT,1)
                        .input('O', Blocks.GRAY_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.GRAY_TERRACOTTA), conditionsFromItem(Blocks.GRAY_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_BLACK_TERRACOTTA_POT,1)
                        .input('O', Blocks.BLACK_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.BLACK_TERRACOTTA), conditionsFromItem(Blocks.BLACK_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_PINK_TERRACOTTA_POT,1)
                        .input('O', Blocks.PINK_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.PINK_TERRACOTTA), conditionsFromItem(Blocks.PINK_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_MAGENTA_TERRACOTTA_POT,1)
                        .input('O', Blocks.MAGENTA_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.MAGENTA_TERRACOTTA), conditionsFromItem(Blocks.MAGENTA_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_PURPLE_TERRACOTTA_POT,1)
                        .input('O', Blocks.PURPLE_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.PURPLE_TERRACOTTA), conditionsFromItem(Blocks.PURPLE_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_BLUE_TERRACOTTA_POT,1)
                        .input('O', Blocks.BLUE_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.BLUE_TERRACOTTA), conditionsFromItem(Blocks.BLUE_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_LIGHT_BLUE_TERRACOTTA_POT,1)
                        .input('O', Blocks.LIGHT_BLUE_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.LIGHT_BLUE_TERRACOTTA), conditionsFromItem(Blocks.LIGHT_BLUE_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_CYAN_TERRACOTTA_POT,1)
                        .input('O', Blocks.CYAN_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.CYAN_TERRACOTTA), conditionsFromItem(Blocks.CYAN_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_GREEN_TERRACOTTA_POT,1)
                        .input('O', Blocks.GREEN_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.GREEN_TERRACOTTA), conditionsFromItem(Blocks.GREEN_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_LIME_TERRACOTTA_POT,1)
                        .input('O', Blocks.LIME_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.LIME_TERRACOTTA), conditionsFromItem(Blocks.LIME_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_YELLOW_TERRACOTTA_POT,1)
                        .input('O', Blocks.YELLOW_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.YELLOW_TERRACOTTA), conditionsFromItem(Blocks.YELLOW_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_ORANGE_TERRACOTTA_POT,1)
                        .input('O', Blocks.ORANGE_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.ORANGE_TERRACOTTA), conditionsFromItem(Blocks.ORANGE_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_RED_TERRACOTTA_POT,1)
                        .input('O', Blocks.RED_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.RED_TERRACOTTA), conditionsFromItem(Blocks.RED_TERRACOTTA))
                        .offerTo(exporter);
                createShaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GIANT_BROWN_TERRACOTTA_POT,1)
                        .input('O', Blocks.BROWN_TERRACOTTA).pattern("O O").pattern(" O ").criterion(hasItem(Blocks.BROWN_TERRACOTTA), conditionsFromItem(Blocks.BROWN_TERRACOTTA))
                        .offerTo(exporter);



                createShaped(RecipeCategory.FOOD, ModItems.RADISH_TOAST, 2)
                        .input('T', Items.BREAD)
                        .input('R', ModItems.RED_RADISH)
                        .input('B', ModItems.BLACK_RADISH)
                        .input('W', ModItems.WHITE_RADISH)
                        .pattern("RBW")
                        .pattern(" T ")
                        .criterion(hasItem(ModItems.MIXED_RADISH_SEEDS), conditionsFromItem(ModItems.MIXED_RADISH_SEEDS))
                        .offerTo(exporter);
            }
        };
    }



    @Override
    public String getName() {
        return "Antisolarblocks Recipes";
    }
}
