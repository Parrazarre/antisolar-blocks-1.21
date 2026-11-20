package net.parra.antisolarblocks.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.CarrotsBlock;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.parra.antisolarblocks.block.ModBlocks;
import net.parra.antisolarblocks.block.custom.*;
import net.parra.antisolarblocks.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.SMALL_BUSH);
        addPottedPlantDrops(ModBlocks.POTTED_SMALL_BUSH);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_SMALL_BUSH);
        addDrop(ModBlocks.LARGE_BUSH);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_LARGE_BUSH);
        addDrop(ModBlocks.LARGE_DRY_BUSH);
        addDrop(ModBlocks.TALL_WHITE_PAMPAS_GRASS, dropsWithShears(ModBlocks.WHITE_PAMPAS_GRASS));
        addDrop(ModBlocks.TALL_WHITE_PAMPAS_GRASS, dropsWithSilkTouch(ModBlocks.WHITE_PAMPAS_GRASS));
        addDrop(ModBlocks.WHITE_PAMPAS_GRASS);
        addDrop(ModBlocks.WEAVERS_BROOM);
        addDrop(ModBlocks.DARK_WILD_GRASS);
        addPottedPlantDrops(ModBlocks.POTTED_DARK_WILD_GRASS);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_DARK_WILD_GRASS);
        addDrop(ModBlocks.LIGHT_WILD_GRASS);
        addPottedPlantDrops(ModBlocks.POTTED_LIGHT_WILD_GRASS);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_LIGHT_WILD_GRASS);

        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        LootCondition.Builder builder3 = BlockStatePropertyLootCondition.builder(ModBlocks.LEEK).properties(StatePredicate.Builder.create().exactMatch(CarrotsBlock.AGE, 7));
        this.addDrop(ModBlocks.LEEK, this.applyExplosionDecay(ModBlocks.LEEK, LootTable.builder().pool(LootPool.builder().with(ItemEntry.builder(ModItems.LEEK))).pool(LootPool.builder().conditionally(builder3).with(ItemEntry.builder(ModItems.LEEK).apply(ApplyBonusLootFunction.binomialWithBonusCount(impl.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))))));

        addDrop(ModBlocks.GIANT_RED_RADISH, multipleOreDrops(ModBlocks.GIANT_RED_RADISH, ModItems.MIXED_RADISH_SEEDS, 1,9));
        addDrop(ModBlocks.GIANT_BLACK_RADISH, multipleOreDrops(ModBlocks.GIANT_BLACK_RADISH, ModItems.MIXED_RADISH_SEEDS, 1,9));
        addDrop(ModBlocks.GIANT_WHITE_RADISH, multipleOreDrops(ModBlocks.GIANT_WHITE_RADISH, ModItems.MIXED_RADISH_SEEDS, 1,9));

        addDrop(ModBlocks.BOXWOOD);
        addFancyFlowerPot_BOXDrops(ModBlocks.FANCY_POTTED_BOXWOOD);
        addPottedPlantDrops(ModBlocks.POTTED_BOXWOOD);

        this.addDrop(
                ModBlocks.RADISH_CROP,
                cropDrops(
                        ModBlocks.RADISH_CROP,
                        List.of(
                                ModItems.RED_RADISH,
                                ModItems.BLACK_RADISH,
                                ModItems.WHITE_RADISH
                        ),
                        ModItems.MIXED_RADISH_SEEDS,

                        BlockStatePropertyLootCondition.builder(ModBlocks.RADISH_CROP)
                                .properties(
                                        StatePredicate.Builder.create()
                                                .exactMatch(RadishCropBlock.AGE, 4)
                                ),

                        BlockStatePropertyLootCondition.builder(ModBlocks.RADISH_CROP)
                                .properties(
                                        StatePredicate.Builder.create()
                                                .exactMatch(RadishCropBlock.AGE, 5)
                                ),

                        BlockStatePropertyLootCondition.builder(ModBlocks.RADISH_CROP)
                                .properties(
                                        StatePredicate.Builder.create()
                                                .exactMatch(RadishCropBlock.AGE, 6)
                                ),

                        BlockStatePropertyLootCondition.builder(ModBlocks.RADISH_CROP)
                                .properties(
                                        StatePredicate.Builder.create()
                                                .exactMatch(RadishCropBlock.AGE, 7)
                                )
                )
        );

        addDrop(ModBlocks.PINK_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_PINK_VIOLA_TRICOLOR);
        addDrop(ModBlocks.INDIGO_WHITE_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_INDIGO_WHITE_VIOLA_TRICOLOR);
        addDrop(ModBlocks.WHITE_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_WHITE_VIOLA_TRICOLOR);
        addDrop(ModBlocks.HONEY_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_HONEY_VIOLA_TRICOLOR);
        addDrop(ModBlocks.YELLOW_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_YELLOW_VIOLA_TRICOLOR);
        addDrop(ModBlocks.PURPLE_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_PURPLE_VIOLA_TRICOLOR);
        addDrop(ModBlocks.PURPLE_CROWN_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_PURPLE_CROWN_VIOLA_TRICOLOR);
        addDrop(ModBlocks.VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_VIOLA_TRICOLOR);
        addDrop(ModBlocks.PEARL_VIOLET_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_PEARL_VIOLET_VIOLA_TRICOLOR);
        addDrop(ModBlocks.HONEY_VIOLET_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_HONEY_VIOLET_VIOLA_TRICOLOR);
        addDrop(ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_LIGHT_PINK_VIOLA_TRICOLOR);
        addDrop(ModBlocks.LIGHT_BLUE_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_LIGHT_BLUE_VIOLA_TRICOLOR);
        addDrop(ModBlocks.BLUE_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_BLUE_VIOLA_TRICOLOR);
        addDrop(ModBlocks.COBALT_VIOLA_TRICOLOR);
        addPottedPlantDrops(ModBlocks.POTTED_COBALT_VIOLA_TRICOLOR);
        addDrop(ModBlocks.BLUE_STARS);
        addPottedPlantDrops(ModBlocks.POTTED_BLUE_STARS);
        addDrop(ModBlocks.LAVENDER_BLUE_WALL_IRIS);
        addPottedPlantDrops(ModBlocks.POTTED_LAVENDER_BLUE_WALL_IRIS);
        addDrop(ModBlocks.WHITE_WALL_IRIS);
        addPottedPlantDrops(ModBlocks.POTTED_WHITE_WALL_IRIS);
        addDrop(ModBlocks.BLUE_LILAC_WALL_IRIS);
        addPottedPlantDrops(ModBlocks.POTTED_BLUE_LILAC_WALL_IRIS);
        addDrop(ModBlocks.PURPLE_BLUE_WALL_IRIS);
        addPottedPlantDrops(ModBlocks.POTTED_PURPLE_BLUE_WALL_IRIS);
        addDrop(ModBlocks.SKY_BLUE_WALL_IRIS);
        addPottedPlantDrops(ModBlocks.POTTED_SKY_BLUE_WALL_IRIS);
        addDrop(ModBlocks.BLUISH_VIOLET_WALL_IRIS);
        addPottedPlantDrops(ModBlocks.POTTED_BLUISH_VIOLET_WALL_IRIS);
        addDrop(ModBlocks.STAR_JASMINE);
        addDrop(ModBlocks.BASKET_OF_GOLD);
        addDrop(ModBlocks.HUMMINGBIRD_FUCHSIA);
        addDrop(ModBlocks.ASIAN_BLEEDING_HEART);

        addDrop(ModBlocks.ROUGH_COBBLESTONE_BRICKS);
        addDrop(ModBlocks.ROUGH_COBBLESTONE_BRICK_STAIRS);
        addDrop(ModBlocks.ROUGH_COBBLESTONE_BRICK_SLAB, slabDrops(ModBlocks.ROUGH_COBBLESTONE_BRICK_SLAB));
        addDrop(ModBlocks.COBBLESTONE_BRICKS);
        addDrop(ModBlocks.COBBLESTONE_BRICK_STAIRS);
        addDrop(ModBlocks.COBBLESTONE_BRICK_SLAB, slabDrops(ModBlocks.COBBLESTONE_BRICK_SLAB));
        addDrop(ModBlocks.COBBLESTONE_BRICK_WALL);
        addDrop(ModBlocks.COBBLESTONE_PATH);

        addDrop(ModBlocks.CHISELED_ACACIA_PLANKS);
        addDrop(ModBlocks.CHISELED_BAMBOO_PLANKS);
        addDrop(ModBlocks.CHISELED_BIRCH_PLANKS);
        addDrop(ModBlocks.CHISELED_CHERRY_PLANKS);
        addDrop(ModBlocks.CHISELED_CRIMSON_PLANKS);
        addDrop(ModBlocks.CHISELED_JUNGLE_PLANKS);
        addDrop(ModBlocks.CHISELED_MANGROVE_PLANKS);
        addDrop(ModBlocks.CHISELED_OAK_PLANKS);
        addDrop(ModBlocks.CHISELED_DARK_OAK_PLANKS);
        addDrop(ModBlocks.CHISELED_SPRUCE_PLANKS);
        addDrop(ModBlocks.CHISELED_WARPED_PLANKS);
        addDrop(ModBlocks.CHISELED_SUGAR_MAPLE_PLANKS);
        addDrop(ModBlocks.CHISELED_WHITE_PINE_PLANKS);
        addDrop(ModBlocks.CHISELED_YEW_PLANKS);
        addDrop(ModBlocks.CHISELED_PEAR_PLANKS);
        addDrop(ModBlocks.CHISELED_MUSA_PLANKS);
        addDrop(ModBlocks.CHISELED_ORANGE_PLANKS);
        addDrop(ModBlocks.CHISELED_ROWAN_PLANKS);
        addDrop(ModBlocks.CHISELED_BLUE_MAHOE_PLANKS);

        addDrop(ModBlocks.SUGAR_MAPLE_LOG);
        addDrop(ModBlocks.SUGAR_MAPLE_WOOD);
        addDrop(ModBlocks.STRIPPED_SUGAR_MAPLE_LOG);
        addDrop(ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD);
        addDrop(ModBlocks.SUGAR_MAPLE_PLANKS);
        addDrop(ModBlocks.SUGAR_MAPLE_STAIRS);
        addDrop(ModBlocks.SUGAR_MAPLE_SLAB, slabDrops(ModBlocks.SUGAR_MAPLE_SLAB));
        addDrop(ModBlocks.SUGAR_MAPLE_FENCE);
        addDrop(ModBlocks.SUGAR_MAPLE_FENCE_GATE);
        addDrop(ModBlocks.SUGAR_MAPLE_DOOR, doorDrops(ModBlocks.SUGAR_MAPLE_DOOR));
        addDrop(ModBlocks.SUGAR_MAPLE_TRAPDOOR);
        addDrop(ModBlocks.SUGAR_MAPLE_PRESSURE_PLATE);
        addDrop(ModBlocks.SUGAR_MAPLE_BUTTON);
        addDrop(ModBlocks.SUGAR_MAPLE_LEAVES,leavesDrops(ModBlocks.SUGAR_MAPLE_LEAVES, ModBlocks.SUGAR_MAPLE_SAPLING, 0.0625f));
        addDrop(ModBlocks.SUGAR_MAPLE_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_SUGAR_MAPLE_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_SUGAR_MAPLE_SAPLING);

        addDrop(ModBlocks.PERIDOTITE);
        addDrop(ModBlocks.PERIDOTITE_STAIRS);
        addDrop(ModBlocks.PERIDOTITE_SLAB, slabDrops(ModBlocks.PERIDOTITE_SLAB));
        addDrop(ModBlocks.PERIDOTITE_WALL);
        addDrop(ModBlocks.PERIDOTITE_BRICKS);
        addDrop(ModBlocks.PERIDOTITE_BRICK_STAIRS);
        addDrop(ModBlocks.PERIDOTITE_BRICK_SLAB, slabDrops(ModBlocks.PERIDOTITE_BRICK_SLAB));
        addDrop(ModBlocks.POLISHED_PERIDOTITE);
        addDrop(ModBlocks.POLISHED_PERIDOTITE_STAIRS);
        addDrop(ModBlocks.POLISHED_PERIDOTITE_SLAB, slabDrops(ModBlocks.POLISHED_PERIDOTITE_SLAB));
        addDrop(ModBlocks.PERIDOTITE_TILES);
        addDrop(ModBlocks.PERIDOTITE_TILE_STAIRS);
        addDrop(ModBlocks.PERIDOTITE_TILE_SLAB, slabDrops(ModBlocks.PERIDOTITE_TILE_SLAB));

        addDrop(ModBlocks.CHERT);
        addDrop(ModBlocks.CHERT_STAIRS);
        addDrop(ModBlocks.CHERT_SLAB, slabDrops(ModBlocks.CHERT_SLAB));
        addDrop(ModBlocks.CHERT_WALL);
        addDrop(ModBlocks.POLISHED_CHERT);
        addDrop(ModBlocks.POLISHED_CHERT_STAIRS);
        addDrop(ModBlocks.POLISHED_CHERT_SLAB, slabDrops(ModBlocks.POLISHED_CHERT_SLAB));
        addDrop(ModBlocks.POLISHED_CHERT_WALL);

        addDrop(ModBlocks.GNEISS);
        addDrop(ModBlocks.DARK_GNEISS_BRICKS);
        addDrop(ModBlocks.DARK_GNEISS_BRICK_STAIRS);
        addDrop(ModBlocks.DARK_GNEISS_BRICK_SLAB, slabDrops(ModBlocks.DARK_GNEISS_BRICK_SLAB));
        addDrop(ModBlocks.DARK_GNEISS_BRICK_WALL);
        addDrop(ModBlocks.DARK_POLISHED_GNEISS);
        addDrop(ModBlocks.DARK_POLISHED_GNEISS_STAIRS);
        addDrop(ModBlocks.DARK_POLISHED_GNEISS_SLAB, slabDrops(ModBlocks.DARK_POLISHED_GNEISS_SLAB));
        addDrop(ModBlocks.LIGHT_GNEISS_BRICKS);
        addDrop(ModBlocks.LIGHT_GNEISS_BRICK_STAIRS);
        addDrop(ModBlocks.LIGHT_GNEISS_BRICK_SLAB, slabDrops(ModBlocks.LIGHT_GNEISS_BRICK_SLAB));
        addDrop(ModBlocks.LIGHT_GNEISS_BRICK_WALL);
        addDrop(ModBlocks.LIGHT_POLISHED_GNEISS);
        addDrop(ModBlocks.LIGHT_POLISHED_GNEISS_STAIRS);
        addDrop(ModBlocks.LIGHT_POLISHED_GNEISS_SLAB, slabDrops(ModBlocks.LIGHT_POLISHED_GNEISS_SLAB));
        addDrop(ModBlocks.PINK_GNEISS_BRICKS);
        addDrop(ModBlocks.PINK_GNEISS_BRICK_STAIRS);
        addDrop(ModBlocks.PINK_GNEISS_BRICK_SLAB, slabDrops(ModBlocks.PINK_GNEISS_BRICK_SLAB));
        addDrop(ModBlocks.PINK_GNEISS_BRICK_WALL);
        addDrop(ModBlocks.PINK_POLISHED_GNEISS);
        addDrop(ModBlocks.PINK_POLISHED_GNEISS_STAIRS);
        addDrop(ModBlocks.PINK_POLISHED_GNEISS_SLAB, slabDrops(ModBlocks.PINK_POLISHED_GNEISS_SLAB));

        addDrop(ModBlocks.GYPSUM_ALABASTER);
        addDrop(ModBlocks.GYPSUM_ALABASTER_STAIRS);
        addDrop(ModBlocks.GYPSUM_ALABASTER_SLAB, slabDrops(ModBlocks.GYPSUM_ALABASTER_SLAB));
        addDrop(ModBlocks.GYPSUM_ALABASTER_WALL);
        addDrop(ModBlocks.POLISHED_GYPSUM_ALABASTER);
        addDrop(ModBlocks.POLISHED_GYPSUM_ALABASTER_STAIRS);
        addDrop(ModBlocks.POLISHED_GYPSUM_ALABASTER_SLAB, slabDrops(ModBlocks.POLISHED_GYPSUM_ALABASTER_SLAB));
        addDrop(ModBlocks.SMOOTH_GYPSUM_ALABASTER);
        addDrop(ModBlocks.SMOOTH_GYPSUM_ALABASTER_STAIRS);
        addDrop(ModBlocks.SMOOTH_GYPSUM_ALABASTER_SLAB, slabDrops(ModBlocks.SMOOTH_GYPSUM_ALABASTER_SLAB));
        addDrop(ModBlocks.SATIN_SPAR_GYPSUM);
        addDrop(ModBlocks.SATIN_SPAR_GYPSUM_CRYSTAL);

        addDrop(ModBlocks.ANCIENT_CLAY, multipleOreDrops(ModBlocks.ANCIENT_CLAY, ModItems.ANCIENT_CLAY_BALL, 4,4));
        addDrop(ModBlocks.MOSSY_ANCIENT_CLAY);
        addDrop(ModBlocks.VERY_MOSSY_ANCIENT_CLAY);

        addDrop(ModBlocks.ANDESITE_BRICKS);
        addDrop(ModBlocks.ANDESITE_BRICK_STAIRS);
        addDrop(ModBlocks.ANDESITE_BRICK_SLAB, slabDrops(ModBlocks.ANDESITE_BRICK_SLAB));
        addDrop(ModBlocks.ANDESITE_BRICK_WALL);
        addDrop(ModBlocks.CHISELED_ANDESITE_BRICKS);
        addDrop(ModBlocks.CHISELED_ANDESITE);

        addDrop(ModBlocks.BLUESCHIST);
        addDrop(ModBlocks.BLUESCHIST_STAIRS);
        addDrop(ModBlocks.BLUESCHIST_SLAB, slabDrops(ModBlocks.BLUESCHIST_SLAB));
        addDrop(ModBlocks.BLUESCHIST_WALL);
        addDrop(ModBlocks.POLISHED_BLUESCHIST);
        addDrop(ModBlocks.POLISHED_BLUESCHIST_STAIRS);
        addDrop(ModBlocks.POLISHED_BLUESCHIST_SLAB, slabDrops(ModBlocks.POLISHED_BLUESCHIST_SLAB));
        addDrop(ModBlocks.CHISELED_BLUESCHIST);

        addDrop(ModBlocks.OLIVINE);
        addDrop(ModBlocks.OLIVINE_STAIRS);
        addDrop(ModBlocks.OLIVINE_SLAB, slabDrops(ModBlocks.OLIVINE_SLAB));
        addDrop(ModBlocks.OLIVINE_WALL);
        addDrop(ModBlocks.POLISHED_OLIVINE);
        addDrop(ModBlocks.POLISHED_OLIVINE_STAIRS);
        addDrop(ModBlocks.POLISHED_OLIVINE_SLAB, slabDrops(ModBlocks.POLISHED_OLIVINE_SLAB));
        addDrop(ModBlocks.OLIVINE_TILES);
        addDrop(ModBlocks.OLIVINE_TILE_STAIRS);
        addDrop(ModBlocks.OLIVINE_TILE_SLAB, slabDrops(ModBlocks.OLIVINE_TILE_SLAB));
        addDrop(ModBlocks.SMALL_OLIVINE_TILES);
        addDrop(ModBlocks.SMALL_OLIVINE_TILE_STAIRS);
        addDrop(ModBlocks.SMALL_OLIVINE_TILE_SLAB, slabDrops(ModBlocks.SMALL_OLIVINE_TILE_SLAB));

        addDrop(ModBlocks.POTASSIUM_FELDSPAR);
        addDrop(ModBlocks.POLISHED_POTASSIUM_FELDSPAR);
        addDrop(ModBlocks.POLISHED_POTASSIUM_FELDSPAR_STAIRS);
        addDrop(ModBlocks.POLISHED_POTASSIUM_FELDSPAR_SLAB, slabDrops(ModBlocks.POLISHED_POTASSIUM_FELDSPAR_SLAB));
        addDrop(ModBlocks.POTASSIUM_FELDSPAR_BRICKS);
        addDrop(ModBlocks.POTASSIUM_FELDSPAR_BRICK_STAIRS);
        addDrop(ModBlocks.POTASSIUM_FELDSPAR_BRICK_SLAB, slabDrops(ModBlocks.POTASSIUM_FELDSPAR_BRICK_SLAB));
        addDrop(ModBlocks.POTASSIUM_FELDSPAR_BRICK_WALL);
        addDrop(ModBlocks.POTASSIUM_FELDSPAR_TILES);
        addDrop(ModBlocks.POTASSIUM_FELDSPAR_TILE_STAIRS);
        addDrop(ModBlocks.POTASSIUM_FELDSPAR_TILE_SLAB, slabDrops(ModBlocks.POTASSIUM_FELDSPAR_TILE_SLAB));

        addDrop(ModBlocks.STRAW_BLOCK);

        addDrop(ModBlocks.HARZBURGITE);
        addDrop(ModBlocks.HARZBURGITE_STAIRS);
        addDrop(ModBlocks.HARZBURGITE_SLAB, slabDrops(ModBlocks.HARZBURGITE_SLAB));
        addDrop(ModBlocks.POLISHED_HARZBURGITE);
        addDrop(ModBlocks.POLISHED_HARZBURGITE_STAIRS);
        addDrop(ModBlocks.POLISHED_HARZBURGITE_SLAB, slabDrops(ModBlocks.POLISHED_HARZBURGITE_SLAB));
        addDrop(ModBlocks.HARZBURGITE_BRICKS);
        addDrop(ModBlocks.HARZBURGITE_BRICK_STAIRS);
        addDrop(ModBlocks.HARZBURGITE_BRICK_SLAB, slabDrops(ModBlocks.HARZBURGITE_BRICK_SLAB));
        addDrop(ModBlocks.HARZBURGITE_BRICK_WALL);

        addDrop(ModBlocks.ORTHOPYROXENE);
        addDrop(ModBlocks.ORTHOPYROXENE_STAIRS);
        addDrop(ModBlocks.ORTHOPYROXENE_SLAB, slabDrops(ModBlocks.ORTHOPYROXENE_SLAB));
        addDrop(ModBlocks.ORTHOPYROXENE_WALL);
        addDrop(ModBlocks.POLISHED_ORTHOPYROXENE);
        addDrop(ModBlocks.POLISHED_ORTHOPYROXENE_STAIRS);
        addDrop(ModBlocks.POLISHED_ORTHOPYROXENE_SLAB, slabDrops(ModBlocks.POLISHED_ORTHOPYROXENE_SLAB));
        addDrop(ModBlocks.SMOOTH_ORTHOPYROXENE);
        addDrop(ModBlocks.SMOOTH_ORTHOPYROXENE_STAIRS);
        addDrop(ModBlocks.SMOOTH_ORTHOPYROXENE_SLAB, slabDrops(ModBlocks.SMOOTH_ORTHOPYROXENE_SLAB));
        addDrop(ModBlocks.ORTHOPYROXENE_BRICKS);
        addDrop(ModBlocks.ORTHOPYROXENE_BRICK_STAIRS);
        addDrop(ModBlocks.ORTHOPYROXENE_BRICK_SLAB, slabDrops(ModBlocks.ORTHOPYROXENE_BRICK_SLAB));
        addDrop(ModBlocks.ORTHOPYROXENE_BRICK_WALL);

        addDrop(ModBlocks.POLISHED_DRIPSTONE);
        addDrop(ModBlocks.POLISHED_DRIPSTONE_STAIRS);
        addDrop(ModBlocks.POLISHED_DRIPSTONE_SLAB, slabDrops(ModBlocks.POLISHED_DRIPSTONE_SLAB));
        addDrop(ModBlocks.DRIPSTONE_TILES);
        addDrop(ModBlocks.DRIPSTONE_TILE_STAIRS);
        addDrop(ModBlocks.DRIPSTONE_TILE_SLAB, slabDrops(ModBlocks.DRIPSTONE_TILE_SLAB));
        addDrop(ModBlocks.DRIPSTONE_BRICKS);
        addDrop(ModBlocks.DRIPSTONE_BRICK_STAIRS);
        addDrop(ModBlocks.DRIPSTONE_BRICK_SLAB, slabDrops(ModBlocks.DRIPSTONE_BRICK_SLAB));
        addDrop(ModBlocks.DRIPSTONE_BRICK_WALL);

        addDrop(ModBlocks.LIGHT_SHALE);
        addDrop(ModBlocks.LIGHT_SHALE_ROCKS);
        addDrop(ModBlocks.DARK_SHALE);
        addDrop(ModBlocks.DARK_SHALE_ROCKS);
        addDrop(ModBlocks.OIL_SHALE);
        addDrop(ModBlocks.OIL_SHALE_ROCKS);
        addDrop(ModBlocks.MIXED_SHALE);

        addDrop(ModBlocks.ALBITE_FELDSPAR);
        addDrop(ModBlocks.ALBITE_FELDSPAR_STAIRS);
        addDrop(ModBlocks.ALBITE_FELDSPAR_SLAB, slabDrops(ModBlocks.PERIDOTITE_SLAB));
        addDrop(ModBlocks.ALBITE_FELDSPAR_WALL);
        addDrop(ModBlocks.POLISHED_ALBITE_FELDSPAR);
        addDrop(ModBlocks.POLISHED_ALBITE_FELDSPAR_STAIRS);
        addDrop(ModBlocks.POLISHED_ALBITE_FELDSPAR_SLAB, slabDrops(ModBlocks.POLISHED_ALBITE_FELDSPAR_SLAB));
        addDrop(ModBlocks.ALBITE_FELDSPAR_TILES);
        addDrop(ModBlocks.ALBITE_FELDSPAR_TILE_STAIRS);
        addDrop(ModBlocks.ALBITE_FELDSPAR_TILE_SLAB, slabDrops(ModBlocks.ALBITE_FELDSPAR_TILE_SLAB));

        addDrop(ModBlocks.GIANT_PINECONE_BLOCK);
        addDrop(ModBlocks.GIANT_PINECONE_STAIRS);
        addDrop(ModBlocks.GIANT_PINECONE_PEDUNCLE);

        addDrop(ModBlocks.PILE_OF_WOOD);
        addDrop(ModBlocks.STRIPPED_PILE_OF_WOOD);

        addDrop(ModBlocks.JADE_ORE, multipleOreDrops(ModBlocks.JADE_ORE, ModItems.JADE, 3, 7));
        addDrop(ModBlocks.JADE_BLOCK);
        addDrop(ModBlocks.JADE_BLOCK_STAIRS);
        addDrop(ModBlocks.JADE_BLOCK_SLAB, slabDrops(ModBlocks.JADE_BLOCK_SLAB));
        addDrop(ModBlocks.JADE_BLOCK_WALL);
        addDrop(ModBlocks.POLISHED_JADE);
        addDrop(ModBlocks.POLISHED_JADE_STAIRS);
        addDrop(ModBlocks.POLISHED_JADE_SLAB, slabDrops(ModBlocks.POLISHED_JADE_SLAB));
        addDrop(ModBlocks.JADE_TILES);
        addDrop(ModBlocks.JADE_TILE_STAIRS);
        addDrop(ModBlocks.JADE_TILE_SLAB, slabDrops(ModBlocks.JADE_TILE_SLAB));
        addDrop(ModBlocks.CRACKED_JADE_TILES);
        addDrop(ModBlocks.CHISELED_JADE);

        addDrop(ModBlocks.ANORTHITE_FELDSPAR);
        addDrop(ModBlocks.POLISHED_ANORTHITE_FELDSPAR);
        addDrop(ModBlocks.POLISHED_ANORTHITE_FELDSPAR_STAIRS);
        addDrop(ModBlocks.POLISHED_ANORTHITE_FELDSPAR_SLAB, slabDrops(ModBlocks.POLISHED_ANORTHITE_FELDSPAR_SLAB));
        addDrop(ModBlocks.ANORTHITE_FELDSPAR_BRICKS);
        addDrop(ModBlocks.ANORTHITE_FELDSPAR_BRICK_STAIRS);
        addDrop(ModBlocks.ANORTHITE_FELDSPAR_BRICK_SLAB, slabDrops(ModBlocks.ANORTHITE_FELDSPAR_BRICK_SLAB));
        addDrop(ModBlocks.ANORTHITE_FELDSPAR_BRICK_WALL);
        addDrop(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS);
        addDrop(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_STAIRS);
        addDrop(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_SLAB, slabDrops(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_SLAB));
        addDrop(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_WALL);
        addDrop(ModBlocks.ANORTHITE_FELDSPAR_ROCKS);

        addDrop(ModBlocks.TEPHRITE);
        addDrop(ModBlocks.TEPHRITE_STAIRS);
        addDrop(ModBlocks.TEPHRITE_SLAB, slabDrops(ModBlocks.TEPHRITE_SLAB));
        addDrop(ModBlocks.POLISHED_TEPHRITE);
        addDrop(ModBlocks.POLISHED_TEPHRITE_STAIRS);
        addDrop(ModBlocks.POLISHED_TEPHRITE_SLAB, slabDrops(ModBlocks.POLISHED_TEPHRITE_SLAB));
        addDrop(ModBlocks.POLISHED_TEPHRITE_WALL);

        addDrop(ModBlocks.ARKOSE);
        addDrop(ModBlocks.ARKOSE_STAIRS);
        addDrop(ModBlocks.ARKOSE_SLAB, slabDrops(ModBlocks.ARKOSE_SLAB));
        addDrop(ModBlocks.ARKOSE_BRICKS);
        addDrop(ModBlocks.ARKOSE_BRICK_STAIRS);
        addDrop(ModBlocks.ARKOSE_BRICK_SLAB, slabDrops(ModBlocks.ARKOSE_BRICK_SLAB));
        addDrop(ModBlocks.ARKOSE_BRICK_WALL);
        addDrop(ModBlocks.POLISHED_ARKOSE);
        addDrop(ModBlocks.POLISHED_ARKOSE_STAIRS);
        addDrop(ModBlocks.POLISHED_ARKOSE_SLAB, slabDrops(ModBlocks.POLISHED_ARKOSE_SLAB));

        addDrop(ModBlocks.SODALITE);
        addDrop(ModBlocks.POLISHED_SODALITE);
        addDrop(ModBlocks.POLISHED_SODALITE_STAIRS);
        addDrop(ModBlocks.POLISHED_SODALITE_SLAB, slabDrops(ModBlocks.POLISHED_SODALITE_SLAB));
        addDrop(ModBlocks.SODALITE_BRICKS);
        addDrop(ModBlocks.SODALITE_BRICK_STAIRS);
        addDrop(ModBlocks.SODALITE_BRICK_SLAB, slabDrops(ModBlocks.SODALITE_BRICK_SLAB));
        addDrop(ModBlocks.SODALITE_BRICK_WALL);

        addDrop(ModBlocks.PEGMATITE);
        addDrop(ModBlocks.PEGMATITE_STAIRS);
        addDrop(ModBlocks.PEGMATITE_SLAB, slabDrops(ModBlocks.PEGMATITE_SLAB));
        addDrop(ModBlocks.PEGMATITE_WALL);
        addDrop(ModBlocks.POLISHED_PEGMATITE);
        addDrop(ModBlocks.POLISHED_PEGMATITE_STAIRS);
        addDrop(ModBlocks.POLISHED_PEGMATITE_SLAB, slabDrops(ModBlocks.POLISHED_PEGMATITE_SLAB));
        addDrop(ModBlocks.PEGMATITE_BRICKS);
        addDrop(ModBlocks.PEGMATITE_BRICK_STAIRS);
        addDrop(ModBlocks.PEGMATITE_BRICK_SLAB, slabDrops(ModBlocks.PEGMATITE_BRICK_SLAB));
        addDrop(ModBlocks.PEGMATITE_TILES);
        addDrop(ModBlocks.PEGMATITE_TILE_STAIRS);
        addDrop(ModBlocks.PEGMATITE_TILE_SLAB, slabDrops(ModBlocks.PEGMATITE_TILE_SLAB));
        addDrop(ModBlocks.SMALL_PEGMATITE_BRICKS);
        addDrop(ModBlocks.SMALL_PEGMATITE_BRICK_STAIRS);
        addDrop(ModBlocks.SMALL_PEGMATITE_BRICK_SLAB, slabDrops(ModBlocks.SMALL_PEGMATITE_BRICK_SLAB));
        addDrop(ModBlocks.SMALL_PEGMATITE_BRICK_WALL);

        addDrop(ModBlocks.THULITE);
        addDrop(ModBlocks.THULITE_STAIRS);
        addDrop(ModBlocks.THULITE_SLAB, slabDrops(ModBlocks.THULITE_SLAB));
        addDrop(ModBlocks.THULITE_WALL);
        addDrop(ModBlocks.POLISHED_THULITE);
        addDrop(ModBlocks.POLISHED_THULITE_STAIRS);
        addDrop(ModBlocks.POLISHED_THULITE_SLAB, slabDrops(ModBlocks.POLISHED_THULITE_SLAB));
        addDrop(ModBlocks.THULITE_BRICKS);
        addDrop(ModBlocks.THULITE_BRICK_STAIRS);
        addDrop(ModBlocks.THULITE_BRICK_SLAB, slabDrops(ModBlocks.THULITE_BRICK_SLAB));

        addDrop(ModBlocks.RAPAKIVI);
        addDrop(ModBlocks.RAPAKIVI_STAIRS);
        addDrop(ModBlocks.RAPAKIVI_SLAB, slabDrops(ModBlocks.RAPAKIVI_SLAB));
        addDrop(ModBlocks.RAPAKIVI_WALL);
        addDrop(ModBlocks.POLISHED_RAPAKIVI);
        addDrop(ModBlocks.POLISHED_RAPAKIVI_STAIRS);
        addDrop(ModBlocks.POLISHED_RAPAKIVI_SLAB, slabDrops(ModBlocks.POLISHED_RAPAKIVI_SLAB));
        addDrop(ModBlocks.RAPAKIVI_BRICKS);
        addDrop(ModBlocks.RAPAKIVI_BRICK_STAIRS);
        addDrop(ModBlocks.RAPAKIVI_BRICK_SLAB, slabDrops(ModBlocks.RAPAKIVI_BRICK_SLAB));

        addDrop(ModBlocks.ROSE_QUARTZ_ORE, multipleOreDrops(ModBlocks.ROSE_QUARTZ_ORE, ModItems.ROSE_QUARTZ, 3, 7));
        addDrop(ModBlocks.RAW_ROSE_QUARTZ);
        addDrop(ModBlocks.RAW_ROSE_QUARTZ_STAIRS);
        addDrop(ModBlocks.RAW_ROSE_QUARTZ_SLAB, slabDrops(ModBlocks.RAW_ROSE_QUARTZ_SLAB));
        addDrop(ModBlocks.RAW_ROSE_QUARTZ_WALL);
        addDrop(ModBlocks.POLISHED_ROSE_QUARTZ);
        addDrop(ModBlocks.POLISHED_ROSE_QUARTZ_STAIRS);
        addDrop(ModBlocks.POLISHED_ROSE_QUARTZ_SLAB, slabDrops(ModBlocks.POLISHED_ROSE_QUARTZ_SLAB));

        addDrop(ModBlocks.LATERITE_SOIL);
        addDrop(ModBlocks.LATERITE_ROCK);
        addDrop(ModBlocks.LATERITE_ROCK_STAIRS);
        addDrop(ModBlocks.LATERITE_ROCK_SLAB, slabDrops(ModBlocks.LATERITE_ROCK_SLAB));
        addDrop(ModBlocks.LATERITE_ROCK_WALL);
        addDrop(ModBlocks.POLISHED_LATERITE_ROCK);
        addDrop(ModBlocks.POLISHED_LATERITE_ROCK_STAIRS);
        addDrop(ModBlocks.POLISHED_LATERITE_ROCK_SLAB, slabDrops(ModBlocks.POLISHED_LATERITE_ROCK_SLAB));


        addDrop(ModBlocks.DUMORTIERITE);
        addDrop(ModBlocks.POLISHED_DUMORTIERITE);
        addDrop(ModBlocks.POLISHED_DUMORTIERITE_STAIRS);
        addDrop(ModBlocks.POLISHED_DUMORTIERITE_SLAB, slabDrops(ModBlocks.POLISHED_DUMORTIERITE_SLAB));
        addDrop(ModBlocks.POLISHED_DUMORTIERITE_WALL);
        addDrop(ModBlocks.SMOOTH_DUMORTIERITE);
        addDrop(ModBlocks.SMOOTH_DUMORTIERITE_STAIRS);
        addDrop(ModBlocks.SMOOTH_DUMORTIERITE_SLAB, slabDrops(ModBlocks.SMOOTH_DUMORTIERITE_SLAB));
        addDrop(ModBlocks.DUMORTIERITE_QUARTZ);

        addDrop(ModBlocks.GREENSCHIST);
        addDrop(ModBlocks.GREENSCHIST_STAIRS);
        addDrop(ModBlocks.GREENSCHIST_SLAB, slabDrops(ModBlocks.GREENSCHIST_SLAB));
        addDrop(ModBlocks.GREENSCHIST_WALL);
        addDrop(ModBlocks.POLISHED_GREENSCHIST);
        addDrop(ModBlocks.POLISHED_GREENSCHIST_STAIRS);
        addDrop(ModBlocks.POLISHED_GREENSCHIST_SLAB, slabDrops(ModBlocks.POLISHED_GREENSCHIST_SLAB));
        addDrop(ModBlocks.CHISELED_GREENSCHIST);

        addDrop(ModBlocks.CHAROITE_ORE, multipleOreDrops(ModBlocks.CHAROITE_ORE, ModItems.CHAROITE, 3, 7));
        addDrop(ModBlocks.CHAROITE_BLOCK);
        addDrop(ModBlocks.CHAROITE_STAIRS);
        addDrop(ModBlocks.CHAROITE_SLAB, slabDrops(ModBlocks.CHAROITE_SLAB));
        addDrop(ModBlocks.CHAROITE_WALL);
        addDrop(ModBlocks.POLISHED_CHAROITE);
        addDrop(ModBlocks.POLISHED_CHAROITE_STAIRS);
        addDrop(ModBlocks.POLISHED_CHAROITE_SLAB, slabDrops(ModBlocks.POLISHED_CHAROITE_SLAB));

        addDrop(ModBlocks.TALLER_GRASS, shortPlantDrops(ModBlocks.TALLER_GRASS));

        addDrop(ModBlocks.RHYOLITE);
        addDrop(ModBlocks.RHYOLITE_STAIRS);
        addDrop(ModBlocks.RHYOLITE_SLAB, slabDrops(ModBlocks.RHYOLITE_SLAB));
        addDrop(ModBlocks.RHYOLITE_BRICKS);
        addDrop(ModBlocks.RHYOLITE_BRICK_STAIRS);
        addDrop(ModBlocks.RHYOLITE_BRICK_SLAB, slabDrops(ModBlocks.RHYOLITE_BRICK_SLAB));
        addDrop(ModBlocks.RHYOLITE_BRICK_WALL);
        addDrop(ModBlocks.POLISHED_RHYOLITE);
        addDrop(ModBlocks.POLISHED_RHYOLITE_STAIRS);
        addDrop(ModBlocks.POLISHED_RHYOLITE_SLAB, slabDrops(ModBlocks.POLISHED_RHYOLITE_SLAB));
        addDrop(ModBlocks.RHYOLITE_TILES);
        addDrop(ModBlocks.RHYOLITE_TILE_STAIRS);
        addDrop(ModBlocks.RHYOLITE_TILE_SLAB, slabDrops(ModBlocks.RHYOLITE_TILE_SLAB));

        addDrop(ModBlocks.WHITE_PINE_LOG);
        addDrop(ModBlocks.WHITE_PINE_WOOD);
        addDrop(ModBlocks.STRIPPED_WHITE_PINE_LOG);
        addDrop(ModBlocks.STRIPPED_WHITE_PINE_WOOD);
        addDrop(ModBlocks.WHITE_PINE_PLANKS);
        addDrop(ModBlocks.WHITE_PINE_STAIRS);
        addDrop(ModBlocks.WHITE_PINE_SLAB, slabDrops(ModBlocks.WHITE_PINE_SLAB));
        addDrop(ModBlocks.WHITE_PINE_FENCE);
        addDrop(ModBlocks.WHITE_PINE_FENCE_GATE);
        addDrop(ModBlocks.WHITE_PINE_DOOR, doorDrops(ModBlocks.WHITE_PINE_DOOR));
        addDrop(ModBlocks.WHITE_PINE_TRAPDOOR);
        addDrop(ModBlocks.WHITE_PINE_PRESSURE_PLATE);
        addDrop(ModBlocks.WHITE_PINE_BUTTON);
        addDrop(ModBlocks.WHITE_PINE_LEAVES, leavesDrops(ModBlocks.WHITE_PINE_LEAVES, ModBlocks.WHITE_PINE_SAPLING, 0.0625f));
        addDrop(ModBlocks.WHITE_PINE_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_WHITE_PINE_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_WHITE_PINE_SAPLING);

        addDropWithSilkTouch(ModBlocks.SIMPLE_PICTURE_WINDOW);
        addDropWithSilkTouch(ModBlocks.ORNATE_PICTURE_WINDOW);
        addDropWithSilkTouch(ModBlocks.LARGE_PICTURE_WINDOW_BOTTOM);
        addDropWithSilkTouch(ModBlocks.LARGE_PICTURE_WINDOW_MIDDLE);
        addDropWithSilkTouch(ModBlocks.LARGE_PICTURE_WINDOW_TOP);

        addDrop(ModBlocks.FLOWERING_OXYRIA);
        addDrop(ModBlocks.OXYRIA);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_OXYRIA);

        addDrop(ModBlocks.GLACIAL_TILL);

        addDrop(ModBlocks.LUMINESCENT_BRIAR);

        addDrop(ModBlocks.JAPANESE_QUINCE);

        addDrop(ModBlocks.VIRGINIA_CREEPER, shortPlantDrops(ModBlocks.VIRGINIA_CREEPER));

        addDrop(ModBlocks.WILD_COSMOS_AND_BACHELOR_BUTTONS, flowerbedDrops(ModBlocks.WILD_COSMOS_AND_BACHELOR_BUTTONS));

        addDrop(ModBlocks.TUFFACIOUS_CLAY, multipleOreDrops(ModBlocks.TUFFACIOUS_CLAY, ModItems.TUFFACIOUS_CLAY_BALL, 4,4));
        addDrop(ModBlocks.TUFFACIOUS_CLAY_BRICKS);
        addDrop(ModBlocks.TUFFACIOUS_CLAY_BRICK_STAIRS);
        addDrop(ModBlocks.TUFFACIOUS_CLAY_BRICK_SLAB, slabDrops(ModBlocks.TUFFACIOUS_CLAY_BRICK_SLAB));
        addDrop(ModBlocks.TUFFACIOUS_CLAY_BRICK_WALL);

        addDrop(ModBlocks.OOLITE);
        addDrop(ModBlocks.OOLITE_STAIRS);
        addDrop(ModBlocks.OOLITE_SLAB, slabDrops(ModBlocks.OOLITE_SLAB));
        addDrop(ModBlocks.POLISHED_OOLITE);
        addDrop(ModBlocks.POLISHED_OOLITE_STAIRS);
        addDrop(ModBlocks.POLISHED_OOLITE_SLAB, slabDrops(ModBlocks.POLISHED_OOLITE_SLAB));
        addDrop(ModBlocks.POLISHED_OOLITE_WALL);

        addDrop(ModBlocks.PORPHYRY);
        addDrop(ModBlocks.PORPHYRY_STAIRS);
        addDrop(ModBlocks.PORPHYRY_SLAB, slabDrops(ModBlocks.PORPHYRY_SLAB));
        addDrop(ModBlocks.PORPHYRY_BRICKS);
        addDrop(ModBlocks.PORPHYRY_BRICK_STAIRS);
        addDrop(ModBlocks.PORPHYRY_BRICK_SLAB, slabDrops(ModBlocks.PORPHYRY_BRICK_SLAB));
        addDrop(ModBlocks.PORPHYRY_BRICK_WALL);
        addDrop(ModBlocks.POLISHED_PORPHYRY);
        addDrop(ModBlocks.POLISHED_PORPHYRY_STAIRS);
        addDrop(ModBlocks.POLISHED_PORPHYRY_SLAB, slabDrops(ModBlocks.POLISHED_PORPHYRY_SLAB));

        addDrop(ModBlocks.LARIMAR);
        addDrop(ModBlocks.LARIMAR_STAIRS);
        addDrop(ModBlocks.LARIMAR_SLAB, slabDrops(ModBlocks.LARIMAR_SLAB));
        addDrop(ModBlocks.LARIMAR_WALL);

        addDrop(ModBlocks.BLANKET_FLOWER);
        addPottedPlantDrops(ModBlocks.POTTED_BLANKET_FLOWER);
        addDrop(ModBlocks.RED_BLANKET_FLOWER);
        addPottedPlantDrops(ModBlocks.POTTED_RED_BLANKET_FLOWER);
        addDrop(ModBlocks.RED_NEMESIA);
        addTriplePottedPlantDrops(ModBlocks.POTTED_RED_NEMESIA);
        addDrop(ModBlocks.WHITE_DAFFODIL);
        addPottedPlantDrops(ModBlocks.POTTED_WHITE_DAFFODIL);
        addDrop(ModBlocks.YELLOW_DAFFODIL);
        addPottedPlantDrops(ModBlocks.POTTED_YELLOW_DAFFODIL);
        addDrop(ModBlocks.PINK_DAFFODIL);
        addPottedPlantDrops(ModBlocks.POTTED_PINK_DAFFODIL);
        addDrop(ModBlocks.EUPHORBIA_X_MARTINI);
        addDrop(ModBlocks.EMPETRUM);

        addDrop(ModBlocks.PIGEONITE);
        addDrop(ModBlocks.PIGEONITE_STAIRS);
        addDrop(ModBlocks.PIGEONITE_SLAB, slabDrops(ModBlocks.PIGEONITE_SLAB));
        addDrop(ModBlocks.PIGEONITE_WALL);
        addDrop(ModBlocks.POLISHED_PIGEONITE);
        addDrop(ModBlocks.POLISHED_PIGEONITE_STAIRS);
        addDrop(ModBlocks.POLISHED_PIGEONITE_SLAB, slabDrops(ModBlocks.POLISHED_PIGEONITE_SLAB));
        addDrop(ModBlocks.PIGEONITE_TILES);
        addDrop(ModBlocks.PIGEONITE_TILE_STAIRS);
        addDrop(ModBlocks.PIGEONITE_TILE_SLAB, slabDrops(ModBlocks.PIGEONITE_TILE_SLAB));

        addDrop(ModBlocks.YEW_LOG);
        addDrop(ModBlocks.YEW_WOOD);
        addDrop(ModBlocks.STRIPPED_YEW_LOG);
        addDrop(ModBlocks.STRIPPED_YEW_WOOD);
        addDrop(ModBlocks.YEW_PLANKS);
        addDrop(ModBlocks.YEW_STAIRS);
        addDrop(ModBlocks.YEW_SLAB, slabDrops(ModBlocks.YEW_SLAB));
        addDrop(ModBlocks.YEW_FENCE);
        addDrop(ModBlocks.YEW_FENCE_GATE);
        addDrop(ModBlocks.YEW_DOOR, doorDrops(ModBlocks.YEW_DOOR));
        addDrop(ModBlocks.YEW_TRAPDOOR);
        addDrop(ModBlocks.YEW_PRESSURE_PLATE);
        addDrop(ModBlocks.YEW_BUTTON);
        addDrop(ModBlocks.YEW_LEAVES, leavesDrops(ModBlocks.YEW_LEAVES, ModBlocks.YEW_SAPLING, 0.0625f));
        addDrop(ModBlocks.YEW_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_YEW_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_YEW_SAPLING);


        addDrop(ModBlocks.GIANT_PEAR, multipleOreDrops(ModBlocks.GIANT_PEAR, ModItems.PEAR,4, 9));
        addDrop(ModBlocks.PEAR_LOG);
        addDrop(ModBlocks.PEAR_WOOD);
        addDrop(ModBlocks.STRIPPED_PEAR_LOG);
        addDrop(ModBlocks.STRIPPED_PEAR_WOOD);
        addDrop(ModBlocks.PEAR_PLANKS);
        addDrop(ModBlocks.PEAR_STAIRS);
        addDrop(ModBlocks.PEAR_SLAB, slabDrops(ModBlocks.PEAR_SLAB));
        addDrop(ModBlocks.PEAR_FENCE);
        addDrop(ModBlocks.PEAR_FENCE_GATE);
        addDrop(ModBlocks.PEAR_DOOR, doorDrops(ModBlocks.PEAR_DOOR));
        addDrop(ModBlocks.PEAR_TRAPDOOR);
        addDrop(ModBlocks.PEAR_PRESSURE_PLATE);
        addDrop(ModBlocks.PEAR_BUTTON);
        addDrop(ModBlocks.PEAR_LEAVES, leavesDrops(ModBlocks.PEAR_LEAVES, ModBlocks.PEAR_SAPLING, 0.0625f));
        addDrop(ModBlocks.PEAR_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_PEAR_SAPLING);

        addDrop(ModBlocks.BANANA_BUNCH, multipleOreDrops(ModBlocks.BANANA_BUNCH, ModItems.BANANA,4, 9));
        addDrop(ModBlocks.MUSA_LOG);
        addDrop(ModBlocks.MUSA_WOOD);
        addDrop(ModBlocks.STRIPPED_MUSA_LOG);
        addDrop(ModBlocks.STRIPPED_MUSA_WOOD);
        addDrop(ModBlocks.MUSA_PLANKS);
        addDrop(ModBlocks.MUSA_STAIRS);
        addDrop(ModBlocks.MUSA_SLAB, slabDrops(ModBlocks.MUSA_SLAB));
        addDrop(ModBlocks.MUSA_FENCE);
        addDrop(ModBlocks.MUSA_FENCE_GATE);
        addDrop(ModBlocks.MUSA_DOOR, doorDrops(ModBlocks.MUSA_DOOR));
        addDrop(ModBlocks.MUSA_TRAPDOOR);
        addDrop(ModBlocks.MUSA_PRESSURE_PLATE);
        addDrop(ModBlocks.MUSA_BUTTON);
        addDrop(ModBlocks.MUSA_LEAVES, leavesDrops(ModBlocks.MUSA_LEAVES, ModBlocks.MUSA_SAPLING, 0.125f));
        addDrop(ModBlocks.MUSA_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_MUSA_SAPLING);

        addDrop(ModBlocks.ORANGE_LOG);
        addDrop(ModBlocks.LICHENOUS_ORANGE_LOG);
        addDrop(ModBlocks.ORANGE_WOOD);
        addDrop(ModBlocks.LICHENOUS_ORANGE_WOOD);
        addDrop(ModBlocks.STRIPPED_ORANGE_LOG);
        addDrop(ModBlocks.STRIPPED_ORANGE_WOOD);
        addDrop(ModBlocks.ORANGE_PLANKS);
        addDrop(ModBlocks.ORANGE_STAIRS);
        addDrop(ModBlocks.ORANGE_SLAB, slabDrops(ModBlocks.ORANGE_SLAB));
        addDrop(ModBlocks.ORANGE_FENCE);
        addDrop(ModBlocks.ORANGE_FENCE_GATE);
        addDrop(ModBlocks.ORANGE_DOOR, doorDrops(ModBlocks.ORANGE_DOOR));
        addDrop(ModBlocks.ORANGE_TRAPDOOR);
        addDrop(ModBlocks.ORANGE_PRESSURE_PLATE);
        addDrop(ModBlocks.ORANGE_BUTTON);
        addDrop(ModBlocks.ORANGE_LEAVES, leavesDrops(ModBlocks.ORANGE_LEAVES, ModBlocks.ORANGE_SAPLING, 0.125f));
        addDrop(ModBlocks.ORANGE_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_ORANGE_SAPLING);

        addDrop(ModBlocks.ROWAN_LOG);
        addDrop(ModBlocks.ROWAN_WOOD);
        addDrop(ModBlocks.STRIPPED_ROWAN_LOG);
        addDrop(ModBlocks.STRIPPED_ROWAN_WOOD);
        addDrop(ModBlocks.ROWAN_PLANKS);
        addDrop(ModBlocks.ROWAN_STAIRS);
        addDrop(ModBlocks.ROWAN_SLAB, slabDrops(ModBlocks.ROWAN_SLAB));
        addDrop(ModBlocks.ROWAN_FENCE);
        addDrop(ModBlocks.ROWAN_FENCE_GATE);
        addDrop(ModBlocks.ROWAN_DOOR, doorDrops(ModBlocks.ROWAN_DOOR));
        addDrop(ModBlocks.ROWAN_TRAPDOOR);
        addDrop(ModBlocks.ROWAN_PRESSURE_PLATE);
        addDrop(ModBlocks.ROWAN_BUTTON);
        addDrop(ModBlocks.RED_ROWAN_LEAVES, leavesDrops(ModBlocks.RED_ROWAN_LEAVES, ModBlocks.RED_ROWAN_SAPLING, 0.125f));
        addDrop(ModBlocks.RED_ROWAN_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_RED_ROWAN_SAPLING);
        addDrop(ModBlocks.YELLOW_ROWAN_LEAVES, leavesDrops(ModBlocks.YELLOW_ROWAN_LEAVES, ModBlocks.YELLOW_ROWAN_SAPLING, 0.125f));
        addDrop(ModBlocks.YELLOW_ROWAN_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_YELLOW_ROWAN_SAPLING);

        addDrop(ModBlocks.BLUE_MAHOE_LOG);
        addDrop(ModBlocks.BLUE_MAHOE_WOOD);
        addDrop(ModBlocks.STRIPPED_BLUE_MAHOE_LOG);
        addDrop(ModBlocks.STRIPPED_BLUE_MAHOE_WOOD);
        addDrop(ModBlocks.BLUE_MAHOE_PLANKS);
        addDrop(ModBlocks.BLUE_MAHOE_STAIRS);
        addDrop(ModBlocks.BLUE_MAHOE_SLAB, slabDrops(ModBlocks.BLUE_MAHOE_SLAB));
        addDrop(ModBlocks.BLUE_MAHOE_FENCE);
        addDrop(ModBlocks.BLUE_MAHOE_FENCE_GATE);
        addDrop(ModBlocks.BLUE_MAHOE_DOOR, doorDrops(ModBlocks.BLUE_MAHOE_DOOR));
        addDrop(ModBlocks.BLUE_MAHOE_TRAPDOOR);
        addDrop(ModBlocks.BLUE_MAHOE_PRESSURE_PLATE);
        addDrop(ModBlocks.BLUE_MAHOE_BUTTON);
        addDrop(ModBlocks.BLUE_MAHOE_LEAVES, leavesDrops(ModBlocks.BLUE_MAHOE_LEAVES, ModBlocks.BLUE_MAHOE_SAPLING, 0.125f));
        addDrop(ModBlocks.BLUE_MAHOE_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_BLUE_MAHOE_SAPLING);

        addDrop(ModBlocks.GRAY_SILTSTONE);
        addDrop(ModBlocks.GRAY_SILTSTONE_STAIRS);
        addDrop(ModBlocks.GRAY_SILTSTONE_SLAB, slabDrops(ModBlocks.GRAY_SILTSTONE_SLAB));
        addDrop(ModBlocks.BUFF_SILTSTONE);
        addDrop(ModBlocks.BUFF_SILTSTONE_STAIRS);
        addDrop(ModBlocks.BUFF_SILTSTONE_SLAB, slabDrops(ModBlocks.BUFF_SILTSTONE_SLAB));
        addDrop(ModBlocks.RED_SILTSTONE);
        addDrop(ModBlocks.RED_SILTSTONE_STAIRS);
        addDrop(ModBlocks.RED_SILTSTONE_SLAB, slabDrops(ModBlocks.RED_SILTSTONE_SLAB));
        addDrop(ModBlocks.BURGUNDY_SILTSTONE);
        addDrop(ModBlocks.BURGUNDY_SILTSTONE_STAIRS);
        addDrop(ModBlocks.BURGUNDY_SILTSTONE_SLAB, slabDrops(ModBlocks.BURGUNDY_SILTSTONE_SLAB));

        addDrop(ModBlocks.BOTANY_TABLE);

        addDrop(ModBlocks.KIMBERLITE);
        addDrop(ModBlocks.KIMBERLITE_STAIRS);
        addDrop(ModBlocks.KIMBERLITE_SLAB, slabDrops(ModBlocks.KIMBERLITE_SLAB));
        addDrop(ModBlocks.POLISHED_KIMBERLITE);
        addDrop(ModBlocks.POLISHED_KIMBERLITE_STAIRS);
        addDrop(ModBlocks.POLISHED_KIMBERLITE_SLAB, slabDrops(ModBlocks.POLISHED_KIMBERLITE_SLAB));
        addDrop(ModBlocks.POLISHED_KIMBERLITE_WALL);

        addDrop(ModBlocks.POLISHED_GRAY_SILTSTONE);
        addDrop(ModBlocks.POLISHED_GRAY_SILTSTONE_STAIRS);
        addDrop(ModBlocks.POLISHED_GRAY_SILTSTONE_SLAB, slabDrops(ModBlocks.POLISHED_GRAY_SILTSTONE_SLAB));
        addDrop(ModBlocks.POLISHED_GRAY_SILTSTONE_WALL);
        addDrop(ModBlocks.POLISHED_BUFF_SILTSTONE);
        addDrop(ModBlocks.POLISHED_BUFF_SILTSTONE_STAIRS);
        addDrop(ModBlocks.POLISHED_BUFF_SILTSTONE_SLAB, slabDrops(ModBlocks.POLISHED_BUFF_SILTSTONE_SLAB));
        addDrop(ModBlocks.POLISHED_BUFF_SILTSTONE_WALL);
        addDrop(ModBlocks.POLISHED_RED_SILTSTONE);
        addDrop(ModBlocks.POLISHED_RED_SILTSTONE_STAIRS);
        addDrop(ModBlocks.POLISHED_RED_SILTSTONE_SLAB, slabDrops(ModBlocks.POLISHED_RED_SILTSTONE_SLAB));
        addDrop(ModBlocks.POLISHED_RED_SILTSTONE_WALL);
        addDrop(ModBlocks.POLISHED_BURGUNDY_SILTSTONE);
        addDrop(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_STAIRS);
        addDrop(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_SLAB, slabDrops(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_SLAB));
        addDrop(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_WALL);

        addDrop(ModBlocks.PARRADIO);

        addDrop(ModBlocks.BLOCK_OF_RUBBLE, multipleOreDrops(ModBlocks.BLOCK_OF_RUBBLE, ModItems.TWIG, 1, 2));


        addDrop(ModBlocks.BRAMBLES, dropsWithShears(ModBlocks.BRAMBLES));
        addDrop(ModBlocks.BRAMBLES, dropsWithSilkTouch(ModBlocks.BRAMBLES));

        addDrop(ModBlocks.DUCKWEEDS, dropsWithShears(ModBlocks.DUCKWEEDS));
        addDrop(ModBlocks.DUCKWEEDS, dropsWithSilkTouch(ModBlocks.DUCKWEEDS));

        addDrop(ModBlocks.TRAVERTINE);
        addDrop(ModBlocks.TRAVERTINE_STAIRS);
        addDrop(ModBlocks.TRAVERTINE_SLAB, slabDrops(ModBlocks.TRAVERTINE_SLAB));
        addDrop(ModBlocks.TRAVERTINE_WALL);
        addDrop(ModBlocks.POLISHED_TRAVERTINE);
        addDrop(ModBlocks.POLISHED_TRAVERTINE_STAIRS);
        addDrop(ModBlocks.POLISHED_TRAVERTINE_SLAB, slabDrops(ModBlocks.POLISHED_TRAVERTINE_SLAB));

        addDrop(ModBlocks.SMALL_FORSYTHIA_LOG);
        addDrop(ModBlocks.FORSYTHIA_FLOWERS, leavesDrops(ModBlocks.FORSYTHIA_FLOWERS, ModBlocks.FORSYTHIA_SAPLING, 0.125f));
        addDrop(ModBlocks.FORSYTHIA_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_FORSYTHIA_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_FORSYTHIA_SAPLING);

        addDrop(ModBlocks.SMALL_JAPANESE_MAPLE_LOG);
        addDrop(ModBlocks.JAPANESE_MAPLE_LEAVES, leavesDrops(ModBlocks.JAPANESE_MAPLE_LEAVES, ModBlocks.JAPANESE_MAPLE_SAPLING, 0.0625f));
        addDrop(ModBlocks.JAPANESE_MAPLE_SAPLING);
        addPottedPlantDrops(ModBlocks.POTTED_JAPANESE_MAPLE_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_JAPANESE_MAPLE_SAPLING);

        addDrop(ModBlocks.LAVENDER_BALL);
        addDrop(ModBlocks.DOG_ROSE_BUSH);

        addDrop(ModBlocks.BLACK_CLAY_ROOF_TILES);
                addDrop(ModBlocks.GRAY_CLAY_ROOF_TILES);
                addDrop(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES);
                addDrop(ModBlocks.WHITE_CLAY_ROOF_TILES);
                addDrop(ModBlocks.PINK_CLAY_ROOF_TILES);
                addDrop(ModBlocks.MAGENTA_CLAY_ROOF_TILES);
                addDrop(ModBlocks.PURPLE_CLAY_ROOF_TILES);
                addDrop(ModBlocks.BLUE_CLAY_ROOF_TILES);
                addDrop(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES);
                addDrop(ModBlocks.CYAN_CLAY_ROOF_TILES);
                addDrop(ModBlocks.GREEN_CLAY_ROOF_TILES);
                addDrop(ModBlocks.LIME_CLAY_ROOF_TILES);
                addDrop(ModBlocks.YELLOW_CLAY_ROOF_TILES);
                addDrop(ModBlocks.ORANGE_CLAY_ROOF_TILES);
                addDrop(ModBlocks.RED_CLAY_ROOF_TILES);
                addDrop(ModBlocks.BROWN_CLAY_ROOF_TILES);
                addDrop(ModBlocks.BLACK_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.GRAY_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.WHITE_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.PINK_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.MAGENTA_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.PURPLE_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.BLUE_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.CYAN_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.GREEN_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.LIME_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.YELLOW_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.ORANGE_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.RED_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.BROWN_CLAY_ROOF_TILE_STAIRS);
                addDrop(ModBlocks.BLACK_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.BLACK_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.GRAY_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.GRAY_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.WHITE_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.WHITE_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.PINK_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.PINK_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.MAGENTA_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.MAGENTA_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.PURPLE_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.PURPLE_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.BLUE_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.BLUE_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.CYAN_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.CYAN_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.GREEN_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.GREEN_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.LIME_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.LIME_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.YELLOW_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.YELLOW_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.ORANGE_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.ORANGE_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.RED_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.RED_CLAY_ROOF_TILE_SLAB));
                addDrop(ModBlocks.BROWN_CLAY_ROOF_TILE_SLAB, slabDrops(ModBlocks.BROWN_CLAY_ROOF_TILE_SLAB));

        addDrop(ModBlocks.TRACHYANDESITE);
        addDrop(ModBlocks.TRACHYANDESITE_STAIRS);
        addDrop(ModBlocks.TRACHYANDESITE_SLAB, slabDrops(ModBlocks.TRACHYANDESITE_SLAB));
        addDrop(ModBlocks.TRACHYANDESITE_WALL);
        addDrop(ModBlocks.POLISHED_TRACHYANDESITE);
        addDrop(ModBlocks.POLISHED_TRACHYANDESITE_STAIRS);
        addDrop(ModBlocks.POLISHED_TRACHYANDESITE_SLAB, slabDrops(ModBlocks.POLISHED_TRACHYANDESITE_SLAB));

        addDrop(ModBlocks.GIANT_PASSIFLORA_INCARNATA);
        addDrop(ModBlocks.GIANT_PASSIFLORA_CAERULA);

        addDrop(ModBlocks.WHITE_LOTUS_FLOWER);
        addDrop(ModBlocks.PINK_LOTUS_FLOWER);

        addDrop(ModBlocks.PICRITE_BASALT);
        addDrop(ModBlocks.PICRITE_BASALT_STAIRS);
        addDrop(ModBlocks.PICRITE_BASALT_SLAB, slabDrops(ModBlocks.PICRITE_BASALT_SLAB));
        addDrop(ModBlocks.PICRITE_BASALT_WALL);
        addDrop(ModBlocks.POLISHED_PICRITE_BASALT);
        addDrop(ModBlocks.POLISHED_PICRITE_BASALT_STAIRS);
        addDrop(ModBlocks.POLISHED_PICRITE_BASALT_SLAB, slabDrops(ModBlocks.POLISHED_PICRITE_BASALT_SLAB));
        addDrop(ModBlocks.POLISHED_PICRITE_BASALT_WALL);

        addDrop(ModBlocks.CATTAILS, doorDrops(ModBlocks.CATTAILS));

        addDrop(ModBlocks.BLAHAJ);

        addDrop(ModBlocks.AXOLOTL_PLUSHIE_BLUE);
        addDrop(ModBlocks.AXOLOTL_PLUSHIE_BROWN);
        addDrop(ModBlocks.AXOLOTL_PLUSHIE_CYAN);
        addDrop(ModBlocks.AXOLOTL_PLUSHIE_GOLD);
        addDrop(ModBlocks.AXOLOTL_PLUSHIE_PINK);

        addDrop(ModBlocks.TETO_PLUSHIE);
        addDrop(ModBlocks.PEARTO_PLUSHIE);
        addDrop(ModBlocks.MIKU_PLUSHIE);
        addDrop(ModBlocks.FIREWORK_MIKU_PLUSHIE);
        addDrop(ModBlocks.CHERRY_MIKU_PLUSHIE);
        addDrop(ModBlocks.AKITA_NERU_PLUSHIE);
        addDrop(ModBlocks.LUKA_PLUSHIE);
        addDrop(ModBlocks.MEIKO_PLUSHIE);
        addDrop(ModBlocks.KAITO_PLUSHIE);
        addDrop(ModBlocks.RIN_PLUSHIE);
        addDrop(ModBlocks.LEN_PLUSHIE);
        addDrop(ModBlocks.LEN_FILIPINO_PLUSHIE);
        addDrop(ModBlocks.GUMI_PLUSHIE);
        addDrop(ModBlocks.OSAGE_CHAN_PLUSHIE);
        addDrop(ModBlocks.FAUST_PLUSHIE);
        addDrop(ModBlocks.LOPUNNY_PLUSHIE);
        addDrop(ModBlocks.OWL_PLUSHIE);
        addDrop(ModBlocks.FLYNN_PLUSHIE);
        addDrop(ModBlocks.HEATHCLIFF_PLUSHIE);
        addDrop(ModBlocks.PARRA_PLUSHIE);

        addDrop(ModBlocks.GIANT_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_WHITE_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_GRAY_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_BLACK_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_PINK_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_MAGENTA_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_PURPLE_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_BLUE_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_CYAN_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_GREEN_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_LIME_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_YELLOW_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_ORANGE_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_RED_HARDENED_KAOLINITE_CLAY_POT);
        addDrop(ModBlocks.GIANT_BROWN_HARDENED_KAOLINITE_CLAY_POT);

        addDrop(ModBlocks.GIANT_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_WHITE_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_LIGHT_GRAY_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_GRAY_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_BLACK_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_PINK_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_MAGENTA_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_PURPLE_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_BLUE_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_LIGHT_BLUE_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_CYAN_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_GREEN_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_LIME_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_YELLOW_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_ORANGE_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_RED_TERRACOTTA_POT);
        addDrop(ModBlocks.GIANT_BROWN_TERRACOTTA_POT);

        addDrop(ModBlocks.CHLORAPATITE);
        addDrop(ModBlocks.CHLORAPATITE_STAIRS);
        addDrop(ModBlocks.CHLORAPATITE_SLAB, slabDrops(ModBlocks.CHLORAPATITE_SLAB));
        addDrop(ModBlocks.POLISHED_CHLORAPATITE);
        addDrop(ModBlocks.POLISHED_CHLORAPATITE_STAIRS);
        addDrop(ModBlocks.POLISHED_CHLORAPATITE_SLAB, slabDrops(ModBlocks.POLISHED_CHLORAPATITE_SLAB));
        addDrop(ModBlocks.POLISHED_CHLORAPATITE_WALL);
        addDrop(ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
        addDrop(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_STAIRS);
        addDrop(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_SLAB, slabDrops(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_SLAB));
        addDrop(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_WALL);
        addDrop(ModBlocks.FULLY_POLISHED_CHLORAPATITE);
        addDrop(ModBlocks.FULLY_POLISHED_CHLORAPATITE_STAIRS);
        addDrop(ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB, slabDrops(ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB));
        addDrop(ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL);

        addDrop(ModBlocks.SHORT_STINGING_NETTLE, shortPlantDrops(ModBlocks.SHORT_STINGING_NETTLE));
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_SHORT_STINGING_NETTLE);
        addDrop(ModBlocks.TALL_STINGING_NETTLE, tallPlantDrops(ModBlocks.TALL_STINGING_NETTLE, ModBlocks.SHORT_STINGING_NETTLE));

        addDrop(ModBlocks.FEATHER_BLOCK);

        addDrop(ModBlocks.PERIDOTITE_SHELL_PAVEMENT);
        addDrop(ModBlocks.TRACHYANDESITE_SHELL_PAVEMENT);
        addDrop(ModBlocks.STONE_SHELL_PAVEMENT);
        addDrop(ModBlocks.CHLORAPATITE_SHELL_PAVEMENT);

        addDrop(ModBlocks.DACITE);
        addDrop(ModBlocks.DACITE_STAIRS);
        addDrop(ModBlocks.DACITE_SLAB, slabDrops(ModBlocks.DACITE_SLAB));
        addDrop(ModBlocks.DACITE_WALL);
        addDrop(ModBlocks.POLISHED_DACITE);
        addDrop(ModBlocks.POLISHED_DACITE_STAIRS);
        addDrop(ModBlocks.POLISHED_DACITE_SLAB, slabDrops(ModBlocks.POLISHED_DACITE_SLAB));
        addDrop(ModBlocks.DACITE_TILES);
        addDrop(ModBlocks.DACITE_TILE_STAIRS);
        addDrop(ModBlocks.DACITE_TILE_SLAB, slabDrops(ModBlocks.DACITE_TILE_SLAB));

        addDrop(ModBlocks.HYDROXYLAPATITE);
        addDrop(ModBlocks.HYDROXYLAPATITE_STAIRS);
        addDrop(ModBlocks.HYDROXYLAPATITE_SLAB, slabDrops(ModBlocks.HYDROXYLAPATITE_SLAB));
        addDrop(ModBlocks.POLISHED_HYDROXYLAPATITE);
        addDrop(ModBlocks.POLISHED_HYDROXYLAPATITE_STAIRS);
        addDrop(ModBlocks.POLISHED_HYDROXYLAPATITE_SLAB, slabDrops(ModBlocks.POLISHED_HYDROXYLAPATITE_SLAB));
        addDrop(ModBlocks.POLISHED_HYDROXYLAPATITE_WALL);
        addDrop(ModBlocks.HYDROXYLAPATITE_TILES);
        addDrop(ModBlocks.HYDROXYLAPATITE_TILE_STAIRS);
        addDrop(ModBlocks.HYDROXYLAPATITE_TILE_SLAB, slabDrops(ModBlocks.HYDROXYLAPATITE_TILE_SLAB));
        addDrop(ModBlocks.HYDROXYLAPATITE_SHELL_PAVEMENT);

        addDrop(ModBlocks.WROUGHT_IRON_FENCE);

        addDrop(ModBlocks.FOYAITE);
        addDrop(ModBlocks.FOYAITE_STAIRS);
        addDrop(ModBlocks.FOYAITE_SLAB, slabDrops(ModBlocks.FOYAITE_SLAB));
        addDrop(ModBlocks.FOYAITE_WALL);
        addDrop(ModBlocks.POLISHED_FOYAITE);
        addDrop(ModBlocks.POLISHED_FOYAITE_STAIRS);
        addDrop(ModBlocks.POLISHED_FOYAITE_SLAB, slabDrops(ModBlocks.POLISHED_FOYAITE_SLAB));
        addDrop(ModBlocks.FOYAITE_TILES);
        addDrop(ModBlocks.FOYAITE_TILE_STAIRS);
        addDrop(ModBlocks.FOYAITE_TILE_SLAB, slabDrops(ModBlocks.FOYAITE_TILE_SLAB));

        addDrop(ModBlocks.ACACIA_FENCING);
        addDrop(ModBlocks.BAMBOO_FENCING);
        addDrop(ModBlocks.BIRCH_FENCING);
        addDrop(ModBlocks.CHERRY_FENCING);
        addDrop(ModBlocks.CRIMSON_FENCING);
        addDrop(ModBlocks.DARK_OAK_FENCING);
        addDrop(ModBlocks.JUNGLE_FENCING);
        addDrop(ModBlocks.MANGROVE_FENCING);
        addDrop(ModBlocks.OAK_FENCING);
        addDrop(ModBlocks.SPRUCE_FENCING);
        addDrop(ModBlocks.WARPED_FENCING);
        addDrop(ModBlocks.SUGAR_MAPLE_FENCING);
        addDrop(ModBlocks.WHITE_PINE_FENCING);
        addDrop(ModBlocks.YEW_FENCING);
        addDrop(ModBlocks.PEAR_FENCING);
        addDrop(ModBlocks.MUSA_FENCING);
        addDrop(ModBlocks.ORANGE_FENCING);
        addDrop(ModBlocks.ROWAN_FENCING);
        addDrop(ModBlocks.BLUE_MAHOE_FENCING);

        addDrop(ModBlocks.GABBRO);
        addDrop(ModBlocks.GABBRO_STAIRS);
        addDrop(ModBlocks.GABBRO_SLAB, slabDrops(ModBlocks.GABBRO_SLAB));
        addDrop(ModBlocks.GABBRO_WALL);
        addDrop(ModBlocks.POLISHED_GABBRO);
        addDrop(ModBlocks.POLISHED_GABBRO_STAIRS);
        addDrop(ModBlocks.POLISHED_GABBRO_SLAB, slabDrops(ModBlocks.POLISHED_GABBRO_SLAB));
        addDrop(ModBlocks.GABBRO_BRICKS);
        addDrop(ModBlocks.GABBRO_BRICK_STAIRS);
        addDrop(ModBlocks.GABBRO_BRICK_SLAB, slabDrops(ModBlocks.GABBRO_BRICK_SLAB));

        addDrop(ModBlocks.FLOWSTONE);
        addDrop(ModBlocks.FLOWSTONE_BLOCK);
        addDrop(ModBlocks.FLOWSTONE_STAIRS);
        addDrop(ModBlocks.FLOWSTONE_SLAB, slabDrops(ModBlocks.FLOWSTONE_SLAB));
        addDrop(ModBlocks.FLOWSTONE_WALL);

        addDrop(ModBlocks.HYDROTHERMAL_VENT);

        addDrop(ModBlocks.MICROCLINE);
        addDrop(ModBlocks.POLISHED_MICROCLINE);
        addDrop(ModBlocks.POLISHED_MICROCLINE_STAIRS);
        addDrop(ModBlocks.POLISHED_MICROCLINE_SLAB, slabDrops(ModBlocks.POLISHED_MICROCLINE_SLAB));
        addDrop(ModBlocks.SMOOTH_MICROCLINE);
        addDrop(ModBlocks.SMOOTH_MICROCLINE_STAIRS);
        addDrop(ModBlocks.SMOOTH_MICROCLINE_SLAB, slabDrops(ModBlocks.SMOOTH_MICROCLINE_SLAB));
        addDrop(ModBlocks.SMOOTH_MICROCLINE_WALL);

        addDrop(ModBlocks.ORTHOCLASE_FELDSPAR);
        addDrop(ModBlocks.ORTHOCLASE_FELDSPAR_STAIRS);
        addDrop(ModBlocks.ORTHOCLASE_FELDSPAR_SLAB, slabDrops(ModBlocks.ORTHOCLASE_FELDSPAR_SLAB));
        addDrop(ModBlocks.ORTHOCLASE_FELDSPAR_WALL);
        addDrop(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR);
        addDrop(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_STAIRS);
        addDrop(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_SLAB, slabDrops(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_SLAB));
        addDrop(ModBlocks.ORTHOCLASE_FELDSPAR_TILES);
        addDrop(ModBlocks.ORTHOCLASE_FELDSPAR_TILE_STAIRS);
        addDrop(ModBlocks.ORTHOCLASE_FELDSPAR_TILE_SLAB, slabDrops(ModBlocks.ORTHOCLASE_FELDSPAR_TILE_SLAB));

        addDrop(ModBlocks.KHEWRA_SALT_BLOCK);
        addDrop(ModBlocks.KHEWRA_SALT_STAIRS);
        addDrop(ModBlocks.KHEWRA_SALT_SLAB, slabDrops(ModBlocks.KHEWRA_SALT_SLAB));
        addDrop(ModBlocks.KHEWRA_SALT_WALL);
        addDrop(ModBlocks.SALT_LAMP);

        addDrop(ModBlocks.KAOLINITE_CLAY, multipleOreDrops(ModBlocks.KAOLINITE_CLAY, ModItems.KAOLINITE_CLAY_CHUNK, 4,4));
        addDrop(ModBlocks.PACKED_KAOLINITE_CLAY);
        addDrop(ModBlocks.PACKED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.PACKED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.PACKED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.PACKED_KAOLINITE_CLAY_WALL);
        addDrop(ModBlocks.KAOLINITE_BRICKS);
        addDrop(ModBlocks.WHITE_KAOLINITE_BRICKS);
        addDrop(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS);
        addDrop(ModBlocks.GRAY_KAOLINITE_BRICKS);
        addDrop(ModBlocks.BLACK_KAOLINITE_BRICKS);
        addDrop(ModBlocks.BROWN_KAOLINITE_BRICKS);
        addDrop(ModBlocks.RED_KAOLINITE_BRICKS);
        addDrop(ModBlocks.ORANGE_KAOLINITE_BRICKS);
        addDrop(ModBlocks.YELLOW_KAOLINITE_BRICKS);
        addDrop(ModBlocks.LIME_KAOLINITE_BRICKS);
        addDrop(ModBlocks.GREEN_KAOLINITE_BRICKS);
        addDrop(ModBlocks.CYAN_KAOLINITE_BRICKS);
        addDrop(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS);
        addDrop(ModBlocks.BLUE_KAOLINITE_BRICKS);
        addDrop(ModBlocks.PURPLE_KAOLINITE_BRICKS);
        addDrop(ModBlocks.MAGENTA_KAOLINITE_BRICKS);
        addDrop(ModBlocks.PINK_KAOLINITE_BRICKS);
        addDrop(ModBlocks.KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.WHITE_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.GRAY_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.BLACK_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.BROWN_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.RED_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.ORANGE_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.YELLOW_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.LIME_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.GREEN_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.CYAN_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.BLUE_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.PURPLE_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.MAGENTA_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.PINK_KAOLINITE_BRICK_STAIRS);
        addDrop(ModBlocks.KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.WHITE_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.WHITE_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.GRAY_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.GRAY_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.BLACK_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.BLACK_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.BROWN_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.BROWN_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.RED_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.RED_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.ORANGE_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.ORANGE_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.YELLOW_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.YELLOW_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.LIME_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.LIME_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.GREEN_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.GREEN_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.CYAN_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.CYAN_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.BLUE_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.BLUE_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.PURPLE_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.PURPLE_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.MAGENTA_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.MAGENTA_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.PINK_KAOLINITE_BRICK_SLAB, slabDrops(ModBlocks.PINK_KAOLINITE_BRICK_SLAB));
        addDrop(ModBlocks.KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.WHITE_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.GRAY_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.BLACK_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.BROWN_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.RED_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.ORANGE_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.YELLOW_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.LIME_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.GREEN_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.CYAN_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.BLUE_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.PURPLE_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.MAGENTA_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.PINK_KAOLINITE_BRICK_WALL);
        addDrop(ModBlocks.HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.RED_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY);
        addDrop(ModBlocks.HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.RED_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_STAIRS);
        addDrop(ModBlocks.HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.RED_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.RED_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_SLAB));
        addDrop(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_SLAB, slabDrops(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_SLAB));

        addDrop(ModBlocks.ROPE);

        addDropWithSilkTouch(ModBlocks.CRUMBLING_STONE_BRICKS);

        addDrop(ModBlocks.RAW_SUNSTONE);
        addDrop(ModBlocks.RAW_SUNSTONE_STAIRS);
        addDrop(ModBlocks.RAW_SUNSTONE_SLAB, slabDrops(ModBlocks.RAW_SUNSTONE_SLAB));
        addDrop(ModBlocks.RAW_SUNSTONE_WALL);
        addDrop(ModBlocks.SUNSTONE);
        addDrop(ModBlocks.SUNSTONE_STAIRS);
        addDrop(ModBlocks.SUNSTONE_SLAB, slabDrops(ModBlocks.SUNSTONE_SLAB));
        addDrop(ModBlocks.SUNSTONE_WALL);

        addDrop(ModBlocks.RAW_MOONSTONE);
        addDrop(ModBlocks.RAW_MOONSTONE_STAIRS);
        addDrop(ModBlocks.RAW_MOONSTONE_SLAB, slabDrops(ModBlocks.RAW_MOONSTONE_SLAB));
        addDrop(ModBlocks.RAW_MOONSTONE_WALL);
        addDrop(ModBlocks.MOONSTONE);
        addDrop(ModBlocks.MOONSTONE_STAIRS);
        addDrop(ModBlocks.MOONSTONE_SLAB, slabDrops(ModBlocks.MOONSTONE_SLAB));
        addDrop(ModBlocks.MOONSTONE_WALL);

        addDrop(ModBlocks.HOT_PINK_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_HOT_PINK_HYACINTH);
        addDrop(ModBlocks.CORAL_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_CORAL_HYACINTH);
        addDrop(ModBlocks.YELLOW_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_YELLOW_HYACINTH);
        addDrop(ModBlocks.BLUE_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_BLUE_HYACINTH);
        addDrop(ModBlocks.PURPLE_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_PURPLE_HYACINTH);
        addDrop(ModBlocks.INDIGO_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_INDIGO_HYACINTH);
        addDrop(ModBlocks.PINK_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_PINK_HYACINTH);
        addDrop(ModBlocks.LIGHT_PINK_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_LIGHT_PINK_HYACINTH);
        addDrop(ModBlocks.WHITE_HYACINTH);
        addTriplePottedPlantDrops(ModBlocks.POTTED_WHITE_HYACINTH);

        addDrop(ModBlocks.SILVER_VASE);

        addDrop(ModBlocks.LIMBURGITE);
        addDrop(ModBlocks.LIMBURGITE_STAIRS);
        addDrop(ModBlocks.LIMBURGITE_SLAB, slabDrops(ModBlocks.LIMBURGITE_SLAB));
        addDrop(ModBlocks.LIMBURGITE_WALL);
        addDrop(ModBlocks.POLISHED_LIMBURGITE);
        addDrop(ModBlocks.POLISHED_LIMBURGITE_STAIRS);
        addDrop(ModBlocks.POLISHED_LIMBURGITE_SLAB, slabDrops(ModBlocks.POLISHED_LIMBURGITE_SLAB));
        addDrop(ModBlocks.LIMBURGITE_TILES);
        addDrop(ModBlocks.LIMBURGITE_TILE_STAIRS);
        addDrop(ModBlocks.LIMBURGITE_TILE_SLAB, slabDrops(ModBlocks.LIMBURGITE_TILE_SLAB));

        addDrop(ModBlocks.MIXED_STONE_BRICKS);
        addDrop(ModBlocks.MIXED_STONE_BRICK_STAIRS);
        addDrop(ModBlocks.MIXED_STONE_BRICK_SLAB, slabDrops(ModBlocks.MIXED_STONE_BRICK_SLAB));

        addDrop(ModBlocks.HAWAIITE);
        addDrop(ModBlocks.HAWAIITE_STAIRS);
        addDrop(ModBlocks.HAWAIITE_SLAB, slabDrops(ModBlocks.HAWAIITE_SLAB));
        addDrop(ModBlocks.HAWAIITE_WALL);
        addDrop(ModBlocks.POLISHED_HAWAIITE);
        addDrop(ModBlocks.POLISHED_HAWAIITE_STAIRS);
        addDrop(ModBlocks.POLISHED_HAWAIITE_SLAB, slabDrops(ModBlocks.POLISHED_HAWAIITE_SLAB));

        addDrop(ModBlocks.SCORIACEOUS_LAPILLI);
        addDrop(ModBlocks.SCORIA);
        addDrop(ModBlocks.SCORIA_STAIRS);
        addDrop(ModBlocks.SCORIA_SLAB, slabDrops(ModBlocks.SCORIA_SLAB));
        addDrop(ModBlocks.SCORIA_WALL);

        addDrop(ModBlocks.PUMICEOUS_LAPILLI);
        addDrop(ModBlocks.PUMICE);
        addDrop(ModBlocks.PUMICE_STAIRS);
        addDrop(ModBlocks.PUMICE_SLAB, slabDrops(ModBlocks.PUMICE_SLAB));
        addDrop(ModBlocks.PUMICE_WALL);

        addDrop(ModBlocks.ANCIENT_BRICKS);
        addDrop(ModBlocks.WHITE_ANCIENT_BRICKS);
        addDrop(ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS);
        addDrop(ModBlocks.GRAY_ANCIENT_BRICKS);
        addDrop(ModBlocks.BLACK_ANCIENT_BRICKS);
        addDrop(ModBlocks.BROWN_ANCIENT_BRICKS);
        addDrop(ModBlocks.RED_ANCIENT_BRICKS);
        addDrop(ModBlocks.ORANGE_ANCIENT_BRICKS);
        addDrop(ModBlocks.YELLOW_ANCIENT_BRICKS);
        addDrop(ModBlocks.LIME_ANCIENT_BRICKS);
        addDrop(ModBlocks.GREEN_ANCIENT_BRICKS);
        addDrop(ModBlocks.CYAN_ANCIENT_BRICKS);
        addDrop(ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS);
        addDrop(ModBlocks.BLUE_ANCIENT_BRICKS);
        addDrop(ModBlocks.PURPLE_ANCIENT_BRICKS);
        addDrop(ModBlocks.MAGENTA_ANCIENT_BRICKS);
        addDrop(ModBlocks.PINK_ANCIENT_BRICKS);

        addDrop(ModBlocks.ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.WHITE_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.GRAY_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.BLACK_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.BROWN_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.RED_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.ORANGE_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.YELLOW_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.LIME_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.GREEN_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.CYAN_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.BLUE_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.PURPLE_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.MAGENTA_ANCIENT_BRICK_STAIRS);
        addDrop(ModBlocks.PINK_ANCIENT_BRICK_STAIRS);

        addDrop(ModBlocks.ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.WHITE_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.WHITE_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.GRAY_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.GRAY_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.BLACK_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.BLACK_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.BROWN_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.BROWN_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.RED_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.RED_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.ORANGE_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.ORANGE_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.YELLOW_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.YELLOW_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.LIME_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.LIME_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.GREEN_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.GREEN_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.CYAN_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.CYAN_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.BLUE_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.BLUE_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.PURPLE_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.PURPLE_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.MAGENTA_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.MAGENTA_ANCIENT_BRICK_SLAB));
        addDrop(ModBlocks.PINK_ANCIENT_BRICK_SLAB, slabDrops(ModBlocks.PINK_ANCIENT_BRICK_SLAB));

        addDrop(ModBlocks.TRIPLE_FLOWER_POT);

        addDrop(ModBlocks.CAMOUFLAGED_FLOWER_POT);

        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_FERN);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_CACTUS);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_DEAD_BUSH);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_BAMBOO);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_AZALEA_BUSH);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_OAK_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_SPRUCE_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_BIRCH_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_JUNGLE_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_ACACIA_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_DARK_OAK_SAPLING);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_MANGROVE_PROPAGULE);
        addCamouflagedPottedPlantDrops(ModBlocks.CAMOUFLAGED_POTTED_CHERRY_SAPLING);

        addFancyFlowerPot_LVDDrops(ModBlocks.FANCY_POTTED_LAVENDER_BALL);
        addDrop(ModBlocks.FANCY_LAVENDER_BALL_POT);

        addFancyFlowerPot_DRBDrops(ModBlocks.FANCY_POTTED_DOG_ROSE_BUSH);
        addDrop(ModBlocks.FANCY_DOG_ROSE_BUSH_POT);

        addFancyFlowerPot_DWGDrops(ModBlocks.FANCY_POTTED_DARK_WILD_GRASS);
        addDrop(ModBlocks.FANCY_DARK_WILD_GRASS_POT);

        addFancyFlowerPot_SWIDrops(ModBlocks.FANCY_POTTED_SKY_BLUE_WALL_IRIS);
        addDrop(ModBlocks.FANCY_SKY_BLUE_WALL_IRIS_POT);

        addFancyFlowerPot_JPQDrops(ModBlocks.FANCY_POTTED_JAPANESE_QUINCE);
        addDrop(ModBlocks.FANCY_JAPANESE_QUINCE_POT);

        addFancyFlowerPot_YLVDrops(ModBlocks.FANCY_POTTED_YELLOW_VIOLA_TRICOLOR);
        addDrop(ModBlocks.FANCY_YELLOW_VIOLA_TRICOLOR_POT);

        addFancyFlowerPot_LPVDrops(ModBlocks.FANCY_POTTED_LIGHT_PINK_VIOLA_TRICOLOR);
        addDrop(ModBlocks.FANCY_LIGHT_PINK_VIOLA_TRICOLOR_POT);

        addFancyFlowerPot_PCVDrops(ModBlocks.FANCY_POTTED_PURPLE_CROWN_VIOLA_TRICOLOR);
        addDrop(ModBlocks.FANCY_PURPLE_CROWN_VIOLA_TRICOLOR_POT);

        addFancyFlowerPot_BHYDrops(ModBlocks.FANCY_POTTED_BLUE_HYACINTH);
        addDrop(ModBlocks.FANCY_BLUE_HYACINTH_POT);

        addFancyFlowerPot_IHYDrops(ModBlocks.FANCY_POTTED_INDIGO_HYACINTH);
        addDrop(ModBlocks.FANCY_INDIGO_HYACINTH_POT);

        addFancyFlowerPot_WHYDrops(ModBlocks.FANCY_POTTED_WHITE_HYACINTH);
        addDrop(ModBlocks.FANCY_WHITE_HYACINTH_POT);

        addFancyFlowerPot_0BFDrops(ModBlocks.FANCY_POTTED_BLANKET_FLOWER);
        addDrop(ModBlocks.FANCY_BLANKET_FLOWER_POT);

        addFancyDirectionalFlowerPotBlock_RBFDrops(ModBlocks.FANCY_POTTED_RED_BLANKET_FLOWER);
        addDrop(ModBlocks.FANCY_RED_BLANKET_FLOWER_POT);

        addFancyFlowerPot_EXMDrops(ModBlocks.FANCY_POTTED_EUPHORBIA_X_MARTINI);
        addDrop(ModBlocks.FANCY_EUPHORBIA_X_MARTINI_POT);

        addFancyFlowerPot_SIVDrops(ModBlocks.FANCY_POTTED_SILVER_VASE);
        addDrop(ModBlocks.FANCY_SILVER_VASE_POT);

        addFancyFlowerPot_WABDrops(ModBlocks.FANCY_POTTED_WILD_COSMOS_AND_BACHELOR_BUTTONS);
        addDrop(ModBlocks.FANCY_WILD_COSMOS_AND_BACHELOR_BUTTONS_POT);

        addFancyFlowerPot_FLADrops(ModBlocks.FANCY_POTTED_FLOWERING_AZALEA);
        addDrop(ModBlocks.FANCY_FLOWERING_AZALEA_POT);

        addFancyDirectionalFlowerPotBlock_RMHDrops(ModBlocks.FANCY_POTTED_RED_MUSHROOM);
        addDrop(ModBlocks.FANCY_RED_MUSHROOM_POT);

        addFancyFlowerPot_DDBDrops(ModBlocks.FANCY_POTTED_DEAD_BUSH);
        addDrop(ModBlocks.FANCY_DEAD_BUSH_POT);

        addFancyFlowerPot_AUMDrops(ModBlocks.FANCY_POTTED_ALLIUM);
        addDrop(ModBlocks.FANCY_ALLIUM_POT);

        addFancyFlowerPot_RTLDrops(ModBlocks.FANCY_POTTED_RED_TULIP);
        addDrop(ModBlocks.FANCY_RED_TULIP_POT);

        addFancyFlowerPot_OTLDrops(ModBlocks.FANCY_POTTED_ORANGE_TULIP);
        addDrop(ModBlocks.FANCY_ORANGE_TULIP_POT);

        addFancyDirectionalFlowerPotBlock_PTLDrops(ModBlocks.FANCY_POTTED_PINK_TULIP);
        addDrop(ModBlocks.FANCY_PINK_TULIP_POT);

        addFancyFlowerPot_CRNDrops(ModBlocks.FANCY_POTTED_CORNFLOWER);
        addDrop(ModBlocks.FANCY_CORNFLOWER_POT);

        addFancyFlowerPot_LOVDrops(ModBlocks.FANCY_POTTED_LILY_OF_THE_VALLEY);
        addDrop(ModBlocks.FANCY_LILY_OF_THE_VALLEY_POT);

        addFancyDirectionalFlowerPotBlock_WIRDrops(ModBlocks.FANCY_POTTED_WITHER_ROSE);
        addDrop(ModBlocks.FANCY_WITHER_ROSE_POT);

        addFancyFlowerPot_SNFDrops(ModBlocks.FANCY_POTTED_SUNFLOWER);
        addDrop(ModBlocks.FANCY_SUNFLOWER_POT);

        addFancyFlowerPot_ROBDrops(ModBlocks.FANCY_POTTED_ROSE_BUSH);
        addDrop(ModBlocks.FANCY_ROSE_BUSH_POT);

        addFancyFlowerPot_POPDrops(ModBlocks.FANCY_POTTED_POPPY);
        addDrop(ModBlocks.FANCY_POPPY_POT);

        addFancyFlowerPot_AZADrops(ModBlocks.FANCY_POTTED_AZALEA);
        addDrop(ModBlocks.FANCY_AZALEA_POT);

    }



    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops) {
        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        return this.dropsWithSilkTouch(drop, this.applyExplosionDecay(drop, ((LeafEntry.Builder<?>)
                ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops))))
                .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE)))));
    }

    public void addTriplePottedPlantDrops(Block block) {
        this.addDrop(block, tripleflowerPot -> this.triplePottedPlantDrops(((TripleFlowerPotBlock)tripleflowerPot).getContent()));
    }

    public final LootTable.Builder triplePottedPlantDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.TRIPLE_FLOWER_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.TRIPLE_FLOWER_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addCamouflagedPottedPlantDrops(Block block) {
        this.addDrop(block, camouflagedFlowerPot -> this.camouflagedPottedPlantDrops(((CamouflagedFlowerPotBlock)camouflagedFlowerPot).getContent()));
    }

    public final LootTable.Builder camouflagedPottedPlantDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.CAMOUFLAGED_FLOWER_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.CAMOUFLAGED_FLOWER_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyDirectionalFlowerPotBlock_RBFDrops(Block block) {
        this.addDrop(block, fancyDirectionalFlowerPotBlock_RBF -> this.FancyDirectionalFlowerPotBlock_RBFDrops(((FancyDirectionalFlowerPotBlock_RBF)fancyDirectionalFlowerPotBlock_RBF).getContent()));
    }

    public final LootTable.Builder FancyDirectionalFlowerPotBlock_RBFDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_RED_BLANKET_FLOWER_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_RED_BLANKET_FLOWER_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyDirectionalFlowerPotBlock_WIRDrops(Block block) {
        this.addDrop(block, fancyDirectionalFlowerPotBlock_WIR -> this.FancyDirectionalFlowerPotBlock_WIRDrops(((FancyDirectionalFlowerPotBlock_WIR)fancyDirectionalFlowerPotBlock_WIR).getContent()));
    }

    public final LootTable.Builder FancyDirectionalFlowerPotBlock_WIRDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_WITHER_ROSE_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_WITHER_ROSE_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyDirectionalFlowerPotBlock_RMHDrops(Block block) {
        this.addDrop(block, fancyDirectionalFlowerPotBlock_RMH -> this.FancyDirectionalFlowerPotBlock_RMHDrops(((FancyDirectionalFlowerPotBlock_RMH)fancyDirectionalFlowerPotBlock_RMH).getContent()));
    }

    public final LootTable.Builder FancyDirectionalFlowerPotBlock_RMHDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_RED_MUSHROOM_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_RED_MUSHROOM_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_CRNDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_CRN -> this.FancyFlowerPot_CRNDrops(((FancyFlowerPot_CRN)fancyFlowerPot_CRN).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_CRNDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_CORNFLOWER_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_CORNFLOWER_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_SNFDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_SNF -> this.FancyFlowerPot_SNFDrops(((FancyFlowerPot_SNF)fancyFlowerPot_SNF).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_SNFDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_SUNFLOWER_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_SUNFLOWER_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_WHYDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_WHY -> this.FancyFlowerPot_WHYDrops(((FancyFlowerPot_WHY)fancyFlowerPot_WHY).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_WHYDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_WHITE_HYACINTH_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_WHITE_HYACINTH_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_PCVDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_PCV -> this.FancyFlowerPot_PCVDrops(((FancyFlowerPot_PCV)fancyFlowerPot_PCV).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_PCVDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_PURPLE_CROWN_VIOLA_TRICOLOR_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_PURPLE_CROWN_VIOLA_TRICOLOR_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_LPVDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_LPV -> this.FancyFlowerPot_LPVDrops(((FancyFlowerPot_LPV)fancyFlowerPot_LPV).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_LPVDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_LIGHT_PINK_VIOLA_TRICOLOR_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_LIGHT_PINK_VIOLA_TRICOLOR_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_DRBDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_DRB -> this.FancyFlowerPot_DRBDrops(((FancyFlowerPot_DRB)fancyFlowerPot_DRB).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_DRBDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_DOG_ROSE_BUSH_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_DOG_ROSE_BUSH_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_LVDDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_LVD -> this.FancyFlowerPot_LVDDrops(((FancyFlowerPot_LVD)fancyFlowerPot_LVD).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_LVDDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_LAVENDER_BALL_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_LAVENDER_BALL_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_EXMDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_EXM -> this.FancyFlowerPot_EXMDrops(((FancyFlowerPot_EXM)fancyFlowerPot_EXM).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_EXMDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_EUPHORBIA_X_MARTINI_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_EUPHORBIA_X_MARTINI_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_0BFDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_0BF -> this.FancyFlowerPot_0BFDrops(((FancyFlowerPot_0BF)fancyFlowerPot_0BF).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_0BFDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_BLANKET_FLOWER_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_BLANKET_FLOWER_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_DWGDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_DWG -> this.FancyFlowerPot_DWGDrops(((FancyFlowerPot_DWG)fancyFlowerPot_DWG).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_DWGDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_DARK_WILD_GRASS_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_DARK_WILD_GRASS_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_JPQDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_JPQ -> this.FancyFlowerPot_JPQDrops(((FancyFlowerPot_JPQ)fancyFlowerPot_JPQ).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_JPQDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_JAPANESE_QUINCE_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_JAPANESE_QUINCE_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_WABDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_WAB -> this.FancyFlowerPot_WABDrops(((FancyFlowerPot_WAB)fancyFlowerPot_WAB).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_WABDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_WILD_COSMOS_AND_BACHELOR_BUTTONS_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_WILD_COSMOS_AND_BACHELOR_BUTTONS_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_DDBDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_DDB -> this.FancyFlowerPot_DDBDrops(((FancyFlowerPot_DDB)fancyFlowerPot_DDB).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_DDBDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_DEAD_BUSH_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_DEAD_BUSH_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_SWIDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_SWI -> this.FancyFlowerPot_SWIDrops(((FancyFlowerPot_SWI)fancyFlowerPot_SWI).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_SWIDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_SKY_BLUE_WALL_IRIS_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_SKY_BLUE_WALL_IRIS_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_LOVDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_LOV -> this.FancyFlowerPot_LOVDrops(((FancyFlowerPot_LOV)fancyFlowerPot_LOV).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_LOVDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_LILY_OF_THE_VALLEY_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_LILY_OF_THE_VALLEY_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_AUMDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_AUM -> this.FancyFlowerPot_AUMDrops(((FancyFlowerPot_AUM)fancyFlowerPot_AUM).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_AUMDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_ALLIUM_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_ALLIUM_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_ROBDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_ROB -> this.FancyFlowerPot_ROBDrops(((FancyFlowerPot_ROB)fancyFlowerPot_ROB).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_ROBDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_ROSE_BUSH_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_ROSE_BUSH_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_YLVDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_YLV -> this.FancyFlowerPot_YLVDrops(((FancyFlowerPot_YLV)fancyFlowerPot_YLV).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_YLVDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_YELLOW_VIOLA_TRICOLOR_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_YELLOW_VIOLA_TRICOLOR_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_FLADrops(Block block) {
        this.addDrop(block, fancyFlowerPot_FLA -> this.FancyFlowerPot_FLADrops(((FancyFlowerPot_FLA)fancyFlowerPot_FLA).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_FLADrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_FLOWERING_AZALEA_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_FLOWERING_AZALEA_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_BHYDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_BHY -> this.FancyFlowerPot_BHYDrops(((FancyFlowerPot_BHY)fancyFlowerPot_BHY).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_BHYDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_BLUE_HYACINTH_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_BLUE_HYACINTH_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_IHYDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_IHY -> this.FancyFlowerPot_IHYDrops(((FancyFlowerPot_IHY)fancyFlowerPot_IHY).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_IHYDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_INDIGO_HYACINTH_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_INDIGO_HYACINTH_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_RTLDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_RTL -> this.FancyFlowerPot_RTLDrops(((FancyFlowerPot_RTL)fancyFlowerPot_RTL).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_RTLDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_RED_TULIP_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_RED_TULIP_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_POPDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_POP -> this.FancyFlowerPot_POPDrops(((FancyFlowerPot_POP)fancyFlowerPot_POP).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_POPDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_POPPY_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_POPPY_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_AZADrops(Block block) {
        this.addDrop(block, fancyFlowerPot_AZA -> this.FancyFlowerPot_AZADrops(((FancyFlowerPot_AZA)fancyFlowerPot_AZA).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_AZADrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_AZALEA_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_AZALEA_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_OTLDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_OTL -> this.FancyFlowerPot_OTLDrops(((FancyFlowerPot_OTL)fancyFlowerPot_OTL).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_OTLDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_ORANGE_TULIP_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_ORANGE_TULIP_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyDirectionalFlowerPotBlock_PTLDrops(Block block) {
        this.addDrop(block, fancyDirectionalFlowerPotBlock_PTL -> this.FancyDirectionalFlowerPotBlock_PTLDrops(((FancyDirectionalFlowerPotBlock_PTL)fancyDirectionalFlowerPotBlock_PTL).getContent()));
    }

    public final LootTable.Builder FancyDirectionalFlowerPotBlock_PTLDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_PINK_TULIP_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_PINK_TULIP_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_SIVDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_SIV -> this.FancyFlowerPot_SIVDrops(((FancyFlowerPot_SIV)fancyFlowerPot_SIV).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_SIVDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_SILVER_VASE_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_SILVER_VASE_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public void addFancyFlowerPot_BOXDrops(Block block) {
        this.addDrop(block, fancyFlowerPot_BOX -> this.FancyFlowerPot_BOXDrops(((FancyFlowerPot_BOX)fancyFlowerPot_BOX).getContent()));
    }

    public final LootTable.Builder FancyFlowerPot_BOXDrops(ItemConvertible drop) {
        return LootTable.builder()
                .pool(
                        this.addSurvivesExplosionCondition(
                                ModBlocks.FANCY_BOXWOOD_POT, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(ModBlocks.FANCY_BOXWOOD_POT))
                        )
                )
                .pool(this.addSurvivesExplosionCondition(drop, LootPool.builder().rolls(ConstantLootNumberProvider.create(1.0F)).with(ItemEntry.builder(drop))));
    }

    public LootTable.Builder cropDrops(
            Block crop,
            List<ItemConvertible> cropItems,
            Item seeds,
            LootCondition.Builder age4Condition,
            LootCondition.Builder age5Condition,
            LootCondition.Builder age6Condition,
            LootCondition.Builder age7Condition
    ) {
        RegistryWrapper.Impl<Enchantment> impl =
                this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);

        // Random radish: RED, BLACK, or WHITE
        LootPoolEntry.Builder<?> radishDrop =
                ItemEntry.builder(cropItems.get(0));

        for (int i = 1; i < cropItems.size(); i++) {
            radishDrop = radishDrop.alternatively(
                    ItemEntry.builder(cropItems.get(i))
            );
        }

        return this.applyExplosionDecay(
                crop,
                LootTable.builder()

                        // AGE 4 - exactly 1 random radish
                        .pool(
                                LootPool.builder()
                                        .conditionally(age4Condition)
                                        .with(radishDrop)
                        )

                        // AGE 5 - exactly 1 random radish
                        .pool(
                                LootPool.builder()
                                        .conditionally(age5Condition)
                                        .with(radishDrop)
                        )

                        // AGE 6 - exactly 1 random radish
                        .pool(
                                LootPool.builder()
                                        .conditionally(age6Condition)
                                        .with(radishDrop)
                        )

                        // AGE 7 - ALWAYS 1 random radish
                        .pool(
                                LootPool.builder()
                                        .conditionally(age7Condition)
                                        .with(radishDrop)
                        )

                        // AGE 7 - additional radishes affected by Fortune
                        .pool(
                                LootPool.builder()
                                        .conditionally(age7Condition)
                                        .with(
                                                ItemEntry.builder(cropItems.get(0))
                                                        .apply(
                                                                ApplyBonusLootFunction.binomialWithBonusCount(
                                                                        impl.getOrThrow(Enchantments.FORTUNE),
                                                                        0.5714286F,
                                                                        3
                                                                )
                                                        )
                                        )
                                        .with(
                                                ItemEntry.builder(cropItems.get(1))
                                                        .apply(
                                                                ApplyBonusLootFunction.binomialWithBonusCount(
                                                                        impl.getOrThrow(Enchantments.FORTUNE),
                                                                        0.5714286F,
                                                                        3
                                                                )
                                                        )
                                        )
                                        .with(
                                                ItemEntry.builder(cropItems.get(2))
                                                        .apply(
                                                                ApplyBonusLootFunction.binomialWithBonusCount(
                                                                        impl.getOrThrow(Enchantments.FORTUNE),
                                                                        0.5714286F,
                                                                        3
                                                                )
                                                        )
                                        )
                        )

                        // SEEDS - independent of age
                        .pool(
                                LootPool.builder()
                                        .with(
                                                ItemEntry.builder(seeds)
                                                        .apply(
                                                                ApplyBonusLootFunction.binomialWithBonusCount(
                                                                        impl.getOrThrow(Enchantments.FORTUNE),
                                                                        0.5714286F,
                                                                        3
                                                                )
                                                        )
                                        )
                        )
        );
    }
}
