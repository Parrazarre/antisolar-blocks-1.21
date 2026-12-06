package net.parra.antisolarblocks.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.parra.antisolarblocks.AntisolarBlocks;
import net.parra.antisolarblocks.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        var tagBuilder1 = getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE);
        tagBuilder1.add(ModBlocks.POTTERY_KILN);

        tagBuilder1.add(ModBlocks.GIANT_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_WHITE_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_GRAY_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_BLACK_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_PINK_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_MAGENTA_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_PURPLE_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_BLUE_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_CYAN_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_GREEN_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_LIME_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_YELLOW_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_ORANGE_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_RED_HARDENED_KAOLINITE_CLAY_POT);
        tagBuilder1.add(ModBlocks.GIANT_BROWN_HARDENED_KAOLINITE_CLAY_POT);

        tagBuilder1.add(ModBlocks.GIANT_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_WHITE_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_LIGHT_GRAY_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_GRAY_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_BLACK_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_PINK_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_MAGENTA_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_PURPLE_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_BLUE_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_LIGHT_BLUE_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_CYAN_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_GREEN_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_LIME_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_YELLOW_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_ORANGE_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_RED_TERRACOTTA_POT);
        tagBuilder1.add(ModBlocks.GIANT_BROWN_TERRACOTTA_POT);

        tagBuilder1.add(ModBlocks.ROUGH_COBBLESTONE_BRICKS);
        tagBuilder1.add(ModBlocks.ROUGH_COBBLESTONE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.ROUGH_COBBLESTONE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.COBBLESTONE_BRICKS);
        tagBuilder1.add(ModBlocks.COBBLESTONE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.COBBLESTONE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.COBBLESTONE_BRICK_WALL);

        tagBuilder1.add(ModBlocks.PERIDOTITE);
        tagBuilder1.add(ModBlocks.PERIDOTITE_STAIRS);
        tagBuilder1.add(ModBlocks.PERIDOTITE_SLAB);
        tagBuilder1.add(ModBlocks.PERIDOTITE_WALL);
        tagBuilder1.add(ModBlocks.PERIDOTITE_BRICKS);
        tagBuilder1.add(ModBlocks.PERIDOTITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PERIDOTITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_PERIDOTITE);
        tagBuilder1.add(ModBlocks.POLISHED_PERIDOTITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_PERIDOTITE_SLAB);
        tagBuilder1.add(ModBlocks.PERIDOTITE_TILES);
        tagBuilder1.add(ModBlocks.PERIDOTITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.PERIDOTITE_TILE_SLAB);
        tagBuilder1.add(ModBlocks.PERIDOTITE_SHELL_PAVEMENT);

        tagBuilder1.add(ModBlocks.CHERT);
        tagBuilder1.add(ModBlocks.CHERT_STAIRS);
        tagBuilder1.add(ModBlocks.CHERT_SLAB);
        tagBuilder1.add(ModBlocks.CHERT_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_CHERT);
        tagBuilder1.add(ModBlocks.POLISHED_CHERT_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_CHERT_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_CHERT_WALL);

        tagBuilder1.add(ModBlocks.GNEISS);
        tagBuilder1.add(ModBlocks.DARK_GNEISS_BRICKS);
        tagBuilder1.add(ModBlocks.DARK_GNEISS_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.DARK_GNEISS_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.DARK_GNEISS_BRICK_WALL);
        tagBuilder1.add(ModBlocks.DARK_POLISHED_GNEISS);
        tagBuilder1.add(ModBlocks.DARK_POLISHED_GNEISS_STAIRS);
        tagBuilder1.add(ModBlocks.DARK_POLISHED_GNEISS_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_GNEISS_BRICKS);
        tagBuilder1.add(ModBlocks.LIGHT_GNEISS_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_GNEISS_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_GNEISS_BRICK_WALL);
        tagBuilder1.add(ModBlocks.LIGHT_POLISHED_GNEISS);
        tagBuilder1.add(ModBlocks.LIGHT_POLISHED_GNEISS_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_POLISHED_GNEISS_SLAB);
        tagBuilder1.add(ModBlocks.PINK_GNEISS_BRICKS);
        tagBuilder1.add(ModBlocks.PINK_GNEISS_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PINK_GNEISS_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.PINK_GNEISS_BRICK_WALL);
        tagBuilder1.add(ModBlocks.PINK_POLISHED_GNEISS);
        tagBuilder1.add(ModBlocks.PINK_POLISHED_GNEISS_STAIRS);
        tagBuilder1.add(ModBlocks.PINK_POLISHED_GNEISS_SLAB);

        tagBuilder1.add(ModBlocks.GYPSUM_ALABASTER);
        tagBuilder1.add(ModBlocks.GYPSUM_ALABASTER_STAIRS);
        tagBuilder1.add(ModBlocks.GYPSUM_ALABASTER_SLAB);
        tagBuilder1.add(ModBlocks.GYPSUM_ALABASTER_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_GYPSUM_ALABASTER);
        tagBuilder1.add(ModBlocks.POLISHED_GYPSUM_ALABASTER_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_GYPSUM_ALABASTER_SLAB);
        tagBuilder1.add(ModBlocks.SMOOTH_GYPSUM_ALABASTER);
        tagBuilder1.add(ModBlocks.SMOOTH_GYPSUM_ALABASTER_STAIRS);
        tagBuilder1.add(ModBlocks.SMOOTH_GYPSUM_ALABASTER_SLAB);
        tagBuilder1.add(ModBlocks.SATIN_SPAR_GYPSUM);
        tagBuilder1.add(ModBlocks.SATIN_SPAR_GYPSUM_CRYSTAL);

        tagBuilder1.add(ModBlocks.ANDESITE_BRICKS);
        tagBuilder1.add(ModBlocks.ANDESITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.ANDESITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.ANDESITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.CHISELED_ANDESITE_BRICKS);
        tagBuilder1.add(ModBlocks.CHISELED_ANDESITE);

        tagBuilder1.add(ModBlocks.BLUESCHIST);
        tagBuilder1.add(ModBlocks.BLUESCHIST_STAIRS);
        tagBuilder1.add(ModBlocks.BLUESCHIST_SLAB);
        tagBuilder1.add(ModBlocks.BLUESCHIST_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_BLUESCHIST);
        tagBuilder1.add(ModBlocks.POLISHED_BLUESCHIST_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_BLUESCHIST_SLAB);
        tagBuilder1.add(ModBlocks.CHISELED_BLUESCHIST);

        tagBuilder1.add(ModBlocks.OLIVINE);
        tagBuilder1.add(ModBlocks.OLIVINE_STAIRS);
        tagBuilder1.add(ModBlocks.OLIVINE_SLAB);
        tagBuilder1.add(ModBlocks.OLIVINE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_OLIVINE);
        tagBuilder1.add(ModBlocks.POLISHED_OLIVINE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_OLIVINE_SLAB);
        tagBuilder1.add(ModBlocks.OLIVINE_TILES);
        tagBuilder1.add(ModBlocks.OLIVINE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.OLIVINE_TILE_SLAB);
        tagBuilder1.add(ModBlocks.SMALL_OLIVINE_TILES);
        tagBuilder1.add(ModBlocks.SMALL_OLIVINE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.SMALL_OLIVINE_TILE_SLAB);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR);
        tagBuilder1.add(ModBlocks.POLISHED_POTASSIUM_FELDSPAR);
        tagBuilder1.add(ModBlocks.POLISHED_POTASSIUM_FELDSPAR_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_POTASSIUM_FELDSPAR_SLAB);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR_BRICKS);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR_BRICK_WALL);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR_TILES);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.POTASSIUM_FELDSPAR_TILE_SLAB);

        tagBuilder1.add(ModBlocks.HARZBURGITE);
        tagBuilder1.add(ModBlocks.HARZBURGITE_STAIRS);
        tagBuilder1.add(ModBlocks.HARZBURGITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_HARZBURGITE);
        tagBuilder1.add(ModBlocks.POLISHED_HARZBURGITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_HARZBURGITE_SLAB);
        tagBuilder1.add(ModBlocks.HARZBURGITE_BRICKS);
        tagBuilder1.add(ModBlocks.HARZBURGITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.HARZBURGITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.HARZBURGITE_BRICK_WALL);

        tagBuilder1.add(ModBlocks.ORTHOPYROXENE);
        tagBuilder1.add(ModBlocks.ORTHOPYROXENE_STAIRS);
        tagBuilder1.add(ModBlocks.ORTHOPYROXENE_SLAB);
        tagBuilder1.add(ModBlocks.ORTHOPYROXENE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_ORTHOPYROXENE);
        tagBuilder1.add(ModBlocks.POLISHED_ORTHOPYROXENE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_ORTHOPYROXENE_SLAB);
        tagBuilder1.add(ModBlocks.SMOOTH_ORTHOPYROXENE);
        tagBuilder1.add(ModBlocks.SMOOTH_ORTHOPYROXENE_STAIRS);
        tagBuilder1.add(ModBlocks.SMOOTH_ORTHOPYROXENE_SLAB);
        tagBuilder1.add(ModBlocks.ORTHOPYROXENE_BRICKS);
        tagBuilder1.add(ModBlocks.ORTHOPYROXENE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.ORTHOPYROXENE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.ORTHOPYROXENE_BRICK_WALL);

        tagBuilder1.add(ModBlocks.POLISHED_DRIPSTONE);
        tagBuilder1.add(ModBlocks.POLISHED_DRIPSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_DRIPSTONE_SLAB);
        tagBuilder1.add(ModBlocks.DRIPSTONE_TILES);
        tagBuilder1.add(ModBlocks.DRIPSTONE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.DRIPSTONE_TILE_SLAB);
        tagBuilder1.add(ModBlocks.DRIPSTONE_BRICKS);
        tagBuilder1.add(ModBlocks.DRIPSTONE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.DRIPSTONE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.DRIPSTONE_BRICK_WALL);

        tagBuilder1.add(ModBlocks.LIGHT_SHALE);
        tagBuilder1.add(ModBlocks.LIGHT_SHALE_ROCKS);
        tagBuilder1.add(ModBlocks.DARK_SHALE);
        tagBuilder1.add(ModBlocks.DARK_SHALE_ROCKS);
        tagBuilder1.add(ModBlocks.OIL_SHALE);
        tagBuilder1.add(ModBlocks.OIL_SHALE_ROCKS);
        tagBuilder1.add(ModBlocks.MIXED_SHALE);

        tagBuilder1.add(ModBlocks.ALBITE_FELDSPAR);
        tagBuilder1.add(ModBlocks.ALBITE_FELDSPAR_STAIRS);
        tagBuilder1.add(ModBlocks.ALBITE_FELDSPAR_SLAB);
        tagBuilder1.add(ModBlocks.ALBITE_FELDSPAR_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_ALBITE_FELDSPAR);
        tagBuilder1.add(ModBlocks.POLISHED_ALBITE_FELDSPAR_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_ALBITE_FELDSPAR_SLAB);
        tagBuilder1.add(ModBlocks.ALBITE_FELDSPAR_TILES);
        tagBuilder1.add(ModBlocks.ALBITE_FELDSPAR_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.ALBITE_FELDSPAR_TILE_SLAB);

        tagBuilder1.add(ModBlocks.JADE_ORE);
        tagBuilder1.add(ModBlocks.JADE_BLOCK);
        tagBuilder1.add(ModBlocks.JADE_BLOCK_STAIRS);
        tagBuilder1.add(ModBlocks.JADE_BLOCK_SLAB);
        tagBuilder1.add(ModBlocks.JADE_BLOCK_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_JADE);
        tagBuilder1.add(ModBlocks.POLISHED_JADE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_JADE_SLAB);
        tagBuilder1.add(ModBlocks.JADE_TILES);
        tagBuilder1.add(ModBlocks.JADE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.JADE_TILE_SLAB);
        tagBuilder1.add(ModBlocks.CRACKED_JADE_TILES);
        tagBuilder1.add(ModBlocks.CHISELED_JADE);

        tagBuilder1.add(ModBlocks.ANORTHITE_FELDSPAR);
        tagBuilder1.add(ModBlocks.POLISHED_ANORTHITE_FELDSPAR);
        tagBuilder1.add(ModBlocks.POLISHED_ANORTHITE_FELDSPAR_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_ANORTHITE_FELDSPAR_SLAB);
        tagBuilder1.add(ModBlocks.ANORTHITE_FELDSPAR_BRICKS);
        tagBuilder1.add(ModBlocks.ANORTHITE_FELDSPAR_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.ANORTHITE_FELDSPAR_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.ANORTHITE_FELDSPAR_BRICK_WALL);
        tagBuilder1.add(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS);
        tagBuilder1.add(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_WALL);
        tagBuilder1.add(ModBlocks.ANORTHITE_FELDSPAR_ROCKS);

        tagBuilder1.add(ModBlocks.TEPHRITE);
        tagBuilder1.add(ModBlocks.TEPHRITE_STAIRS);
        tagBuilder1.add(ModBlocks.TEPHRITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_TEPHRITE);
        tagBuilder1.add(ModBlocks.POLISHED_TEPHRITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_TEPHRITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_TEPHRITE_WALL);

        tagBuilder1.add(ModBlocks.ARKOSE);
        tagBuilder1.add(ModBlocks.ARKOSE_STAIRS);
        tagBuilder1.add(ModBlocks.ARKOSE_SLAB);
        tagBuilder1.add(ModBlocks.ARKOSE_BRICKS);
        tagBuilder1.add(ModBlocks.ARKOSE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.ARKOSE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.ARKOSE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_ARKOSE);
        tagBuilder1.add(ModBlocks.POLISHED_ARKOSE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_ARKOSE_SLAB);

        tagBuilder1.add(ModBlocks.SODALITE);
        tagBuilder1.add(ModBlocks.POLISHED_SODALITE);
        tagBuilder1.add(ModBlocks.POLISHED_SODALITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_SODALITE_SLAB);
        tagBuilder1.add(ModBlocks.SODALITE_BRICKS);
        tagBuilder1.add(ModBlocks.SODALITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.SODALITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.SODALITE_BRICK_WALL);

        tagBuilder1.add(ModBlocks.PEGMATITE);
        tagBuilder1.add(ModBlocks.PEGMATITE_STAIRS);
        tagBuilder1.add(ModBlocks.PEGMATITE_SLAB);
        tagBuilder1.add(ModBlocks.PEGMATITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_PEGMATITE);
        tagBuilder1.add(ModBlocks.POLISHED_PEGMATITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_PEGMATITE_SLAB);
        tagBuilder1.add(ModBlocks.PEGMATITE_BRICKS);
        tagBuilder1.add(ModBlocks.PEGMATITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PEGMATITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.PEGMATITE_TILES);
        tagBuilder1.add(ModBlocks.PEGMATITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.PEGMATITE_TILE_SLAB);
        tagBuilder1.add(ModBlocks.SMALL_PEGMATITE_BRICKS);
        tagBuilder1.add(ModBlocks.SMALL_PEGMATITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.SMALL_PEGMATITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.SMALL_PEGMATITE_BRICK_WALL);

        tagBuilder1.add(ModBlocks.THULITE);
        tagBuilder1.add(ModBlocks.THULITE_STAIRS);
        tagBuilder1.add(ModBlocks.THULITE_SLAB);
        tagBuilder1.add(ModBlocks.THULITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_THULITE);
        tagBuilder1.add(ModBlocks.POLISHED_THULITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_THULITE_SLAB);
        tagBuilder1.add(ModBlocks.THULITE_BRICKS);
        tagBuilder1.add(ModBlocks.THULITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.THULITE_BRICK_SLAB);

        tagBuilder1.add(ModBlocks.RAPAKIVI);
        tagBuilder1.add(ModBlocks.RAPAKIVI_STAIRS);
        tagBuilder1.add(ModBlocks.RAPAKIVI_SLAB);
        tagBuilder1.add(ModBlocks.RAPAKIVI_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_RAPAKIVI);
        tagBuilder1.add(ModBlocks.POLISHED_RAPAKIVI_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_RAPAKIVI_SLAB);
        tagBuilder1.add(ModBlocks.RAPAKIVI_BRICKS);
        tagBuilder1.add(ModBlocks.RAPAKIVI_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.RAPAKIVI_BRICK_SLAB);

        tagBuilder1.add(ModBlocks.ROSE_QUARTZ_ORE);
        tagBuilder1.add(ModBlocks.RAW_ROSE_QUARTZ);
        tagBuilder1.add(ModBlocks.RAW_ROSE_QUARTZ_STAIRS);
        tagBuilder1.add(ModBlocks.RAW_ROSE_QUARTZ_SLAB);
        tagBuilder1.add(ModBlocks.RAW_ROSE_QUARTZ_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_ROSE_QUARTZ);
        tagBuilder1.add(ModBlocks.POLISHED_ROSE_QUARTZ_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_ROSE_QUARTZ_SLAB);

        tagBuilder1.add(ModBlocks.LATERITE_ROCK);
        tagBuilder1.add(ModBlocks.LATERITE_ROCK_STAIRS);
        tagBuilder1.add(ModBlocks.LATERITE_ROCK_SLAB);
        tagBuilder1.add(ModBlocks.LATERITE_ROCK_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_LATERITE_ROCK);
        tagBuilder1.add(ModBlocks.POLISHED_LATERITE_ROCK_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_LATERITE_ROCK_SLAB);

        tagBuilder1.add(ModBlocks.DUMORTIERITE);
        tagBuilder1.add(ModBlocks.POLISHED_DUMORTIERITE);
        tagBuilder1.add(ModBlocks.POLISHED_DUMORTIERITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_DUMORTIERITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_DUMORTIERITE_WALL);
        tagBuilder1.add(ModBlocks.SMOOTH_DUMORTIERITE);
        tagBuilder1.add(ModBlocks.SMOOTH_DUMORTIERITE_STAIRS);
        tagBuilder1.add(ModBlocks.SMOOTH_DUMORTIERITE_SLAB);
        tagBuilder1.add(ModBlocks.DUMORTIERITE_QUARTZ);

        tagBuilder1.add(ModBlocks.GREENSCHIST);
        tagBuilder1.add(ModBlocks.GREENSCHIST_STAIRS);
        tagBuilder1.add(ModBlocks.GREENSCHIST_SLAB);
        tagBuilder1.add(ModBlocks.GREENSCHIST_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_GREENSCHIST);
        tagBuilder1.add(ModBlocks.POLISHED_GREENSCHIST_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_GREENSCHIST_SLAB);
        tagBuilder1.add(ModBlocks.CHISELED_GREENSCHIST);

        tagBuilder1.add(ModBlocks.CHAROITE_ORE);
        tagBuilder1.add(ModBlocks.CHAROITE_BLOCK);
        tagBuilder1.add(ModBlocks.CHAROITE_STAIRS);
        tagBuilder1.add(ModBlocks.CHAROITE_SLAB);
        tagBuilder1.add(ModBlocks.CHAROITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_CHAROITE);
        tagBuilder1.add(ModBlocks.POLISHED_CHAROITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_CHAROITE_SLAB);

        tagBuilder1.add(ModBlocks.RHYOLITE);
        tagBuilder1.add(ModBlocks.RHYOLITE_STAIRS);
        tagBuilder1.add(ModBlocks.RHYOLITE_SLAB);
        tagBuilder1.add(ModBlocks.RHYOLITE_BRICKS);
        tagBuilder1.add(ModBlocks.RHYOLITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.RHYOLITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.RHYOLITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_RHYOLITE);
        tagBuilder1.add(ModBlocks.POLISHED_RHYOLITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_RHYOLITE_SLAB);
        tagBuilder1.add(ModBlocks.RHYOLITE_TILES);
        tagBuilder1.add(ModBlocks.RHYOLITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.RHYOLITE_TILE_SLAB);

        tagBuilder1.add(ModBlocks.TUFFACIOUS_CLAY);
        tagBuilder1.add(ModBlocks.TUFFACIOUS_CLAY_BRICKS);
        tagBuilder1.add(ModBlocks.TUFFACIOUS_CLAY_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.TUFFACIOUS_CLAY_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.TUFFACIOUS_CLAY_BRICK_WALL);

        tagBuilder1.add(ModBlocks.OOLITE);
        tagBuilder1.add(ModBlocks.OOLITE_STAIRS);
        tagBuilder1.add(ModBlocks.OOLITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_OOLITE);
        tagBuilder1.add(ModBlocks.POLISHED_OOLITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_OOLITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_OOLITE_WALL);

        tagBuilder1.add(ModBlocks.PORPHYRY);
        tagBuilder1.add(ModBlocks.PORPHYRY_STAIRS);
        tagBuilder1.add(ModBlocks.PORPHYRY_SLAB);
        tagBuilder1.add(ModBlocks.PORPHYRY_BRICKS);
        tagBuilder1.add(ModBlocks.PORPHYRY_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PORPHYRY_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.PORPHYRY_BRICK_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_PORPHYRY);
        tagBuilder1.add(ModBlocks.POLISHED_PORPHYRY_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_PORPHYRY_SLAB);

        tagBuilder1.add(ModBlocks.LARIMAR);
        tagBuilder1.add(ModBlocks.LARIMAR_STAIRS);
        tagBuilder1.add(ModBlocks.LARIMAR_SLAB);
        tagBuilder1.add(ModBlocks.LARIMAR_WALL);

        tagBuilder1.add(ModBlocks.PIGEONITE);
        tagBuilder1.add(ModBlocks.PIGEONITE_STAIRS);
        tagBuilder1.add(ModBlocks.PIGEONITE_SLAB);
        tagBuilder1.add(ModBlocks.PIGEONITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_PIGEONITE);
        tagBuilder1.add(ModBlocks.POLISHED_PIGEONITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_PIGEONITE_SLAB);
        tagBuilder1.add(ModBlocks.PIGEONITE_TILES);
        tagBuilder1.add(ModBlocks.PIGEONITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.PIGEONITE_TILE_SLAB);

        tagBuilder1.add(ModBlocks.GRAY_SILTSTONE);
        tagBuilder1.add(ModBlocks.GRAY_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.GRAY_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_GRAY_SILTSTONE);
        tagBuilder1.add(ModBlocks.POLISHED_GRAY_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_GRAY_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_GRAY_SILTSTONE_WALL);
        tagBuilder1.add(ModBlocks.BUFF_SILTSTONE);
        tagBuilder1.add(ModBlocks.BUFF_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.BUFF_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_BUFF_SILTSTONE);
        tagBuilder1.add(ModBlocks.POLISHED_BUFF_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_BUFF_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_BUFF_SILTSTONE_WALL);
        tagBuilder1.add(ModBlocks.RED_SILTSTONE);
        tagBuilder1.add(ModBlocks.RED_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.RED_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_RED_SILTSTONE);
        tagBuilder1.add(ModBlocks.POLISHED_RED_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_RED_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_RED_SILTSTONE_WALL);
        tagBuilder1.add(ModBlocks.BURGUNDY_SILTSTONE);
        tagBuilder1.add(ModBlocks.BURGUNDY_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.BURGUNDY_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_BURGUNDY_SILTSTONE);
        tagBuilder1.add(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_WALL);

        tagBuilder1.add(ModBlocks.KIMBERLITE);
        tagBuilder1.add(ModBlocks.KIMBERLITE_STAIRS);
        tagBuilder1.add(ModBlocks.KIMBERLITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_KIMBERLITE);
        tagBuilder1.add(ModBlocks.POLISHED_KIMBERLITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_KIMBERLITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_KIMBERLITE_WALL);

        tagBuilder1.add(ModBlocks.TRAVERTINE);
        tagBuilder1.add(ModBlocks.TRAVERTINE_STAIRS);
        tagBuilder1.add(ModBlocks.TRAVERTINE_SLAB);
        tagBuilder1.add(ModBlocks.TRAVERTINE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_TRAVERTINE);
        tagBuilder1.add(ModBlocks.POLISHED_TRAVERTINE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_TRAVERTINE_SLAB);

        tagBuilder1.add(ModBlocks.PARRADIO);

        tagBuilder1.add(ModBlocks.BLACK_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.GRAY_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.WHITE_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.PINK_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.MAGENTA_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.PURPLE_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.BLUE_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.CYAN_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.GREEN_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.LIME_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.YELLOW_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.ORANGE_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.RED_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.BROWN_CLAY_ROOF_TILES);
        tagBuilder1.add(ModBlocks.BLACK_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.GRAY_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.WHITE_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.PINK_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.MAGENTA_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.PURPLE_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.BLUE_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.CYAN_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.GREEN_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.LIME_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.YELLOW_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.ORANGE_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.RED_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.BROWN_CLAY_ROOF_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.BLACK_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.GRAY_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.WHITE_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.PINK_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.MAGENTA_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.PURPLE_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.BLUE_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.CYAN_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.GREEN_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.LIME_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.YELLOW_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.ORANGE_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.RED_CLAY_ROOF_TILE_SLAB);
        tagBuilder1.add(ModBlocks.BROWN_CLAY_ROOF_TILE_SLAB);

        tagBuilder1.add(ModBlocks.TRACHYANDESITE);
        tagBuilder1.add(ModBlocks.TRACHYANDESITE_STAIRS);
        tagBuilder1.add(ModBlocks.TRACHYANDESITE_SLAB);
        tagBuilder1.add(ModBlocks.TRACHYANDESITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_TRACHYANDESITE);
        tagBuilder1.add(ModBlocks.POLISHED_TRACHYANDESITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_TRACHYANDESITE_SLAB);
        tagBuilder1.add(ModBlocks.TRACHYANDESITE_SHELL_PAVEMENT);

        tagBuilder1.add(ModBlocks.PICRITE_BASALT);
        tagBuilder1.add(ModBlocks.PICRITE_BASALT_STAIRS);
        tagBuilder1.add(ModBlocks.PICRITE_BASALT_SLAB);
        tagBuilder1.add(ModBlocks.PICRITE_BASALT_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_PICRITE_BASALT);
        tagBuilder1.add(ModBlocks.POLISHED_PICRITE_BASALT_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_PICRITE_BASALT_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_PICRITE_BASALT_WALL);

        tagBuilder1.add(ModBlocks.CHLORAPATITE);
        tagBuilder1.add(ModBlocks.CHLORAPATITE_STAIRS);
        tagBuilder1.add(ModBlocks.CHLORAPATITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_CHLORAPATITE);
        tagBuilder1.add(ModBlocks.POLISHED_CHLORAPATITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_CHLORAPATITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_CHLORAPATITE_WALL);
        tagBuilder1.add(ModBlocks.EXTRA_POLISHED_CHLORAPATITE);
        tagBuilder1.add(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_STAIRS);
        tagBuilder1.add(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_SLAB);
        tagBuilder1.add(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_WALL);
        tagBuilder1.add(ModBlocks.FULLY_POLISHED_CHLORAPATITE);
        tagBuilder1.add(ModBlocks.FULLY_POLISHED_CHLORAPATITE_STAIRS);
        tagBuilder1.add(ModBlocks.FULLY_POLISHED_CHLORAPATITE_SLAB);
        tagBuilder1.add(ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL);
        tagBuilder1.add(ModBlocks.CHLORAPATITE_SHELL_PAVEMENT);

        tagBuilder1.add(ModBlocks.STONE_SHELL_PAVEMENT);

        tagBuilder1.add(ModBlocks.DACITE);
        tagBuilder1.add(ModBlocks.DACITE_STAIRS);
        tagBuilder1.add(ModBlocks.DACITE_SLAB);
        tagBuilder1.add(ModBlocks.DACITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_DACITE);
        tagBuilder1.add(ModBlocks.POLISHED_DACITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_DACITE_SLAB);
        tagBuilder1.add(ModBlocks.DACITE_TILES);
        tagBuilder1.add(ModBlocks.DACITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.DACITE_TILE_SLAB);

        tagBuilder1.add(ModBlocks.HYDROXYLAPATITE);
        tagBuilder1.add(ModBlocks.HYDROXYLAPATITE_STAIRS);
        tagBuilder1.add(ModBlocks.HYDROXYLAPATITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_HYDROXYLAPATITE);
        tagBuilder1.add(ModBlocks.POLISHED_HYDROXYLAPATITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_HYDROXYLAPATITE_SLAB);
        tagBuilder1.add(ModBlocks.POLISHED_HYDROXYLAPATITE_WALL);
        tagBuilder1.add(ModBlocks.HYDROXYLAPATITE_TILES);
        tagBuilder1.add(ModBlocks.HYDROXYLAPATITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.HYDROXYLAPATITE_TILE_SLAB);
        tagBuilder1.add(ModBlocks.HYDROXYLAPATITE_SHELL_PAVEMENT);

        tagBuilder1.add(ModBlocks.WROUGHT_IRON_FENCE);

        tagBuilder1.add(ModBlocks.FOYAITE);
        tagBuilder1.add(ModBlocks.FOYAITE_STAIRS);
        tagBuilder1.add(ModBlocks.FOYAITE_SLAB);
        tagBuilder1.add(ModBlocks.FOYAITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_FOYAITE);
        tagBuilder1.add(ModBlocks.POLISHED_FOYAITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_FOYAITE_SLAB);
        tagBuilder1.add(ModBlocks.FOYAITE_TILES);
        tagBuilder1.add(ModBlocks.FOYAITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.FOYAITE_TILE_SLAB);

        tagBuilder1.add(ModBlocks.GABBRO);
        tagBuilder1.add(ModBlocks.GABBRO_STAIRS);
        tagBuilder1.add(ModBlocks.GABBRO_SLAB);
        tagBuilder1.add(ModBlocks.GABBRO_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_GABBRO);
        tagBuilder1.add(ModBlocks.POLISHED_GABBRO_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_GABBRO_SLAB);
        tagBuilder1.add(ModBlocks.GABBRO_BRICKS);
        tagBuilder1.add(ModBlocks.GABBRO_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.GABBRO_BRICK_SLAB);

        tagBuilder1.add(ModBlocks.FLOWSTONE);
        tagBuilder1.add(ModBlocks.FLOWSTONE_BLOCK);
        tagBuilder1.add(ModBlocks.FLOWSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.FLOWSTONE_SLAB);
        tagBuilder1.add(ModBlocks.FLOWSTONE_WALL);

        tagBuilder1.add(ModBlocks.HYDROTHERMAL_VENT);

        tagBuilder1.add(ModBlocks.MICROCLINE);
        tagBuilder1.add(ModBlocks.POLISHED_MICROCLINE);
        tagBuilder1.add(ModBlocks.POLISHED_MICROCLINE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_MICROCLINE_SLAB);
        tagBuilder1.add(ModBlocks.SMOOTH_MICROCLINE);
        tagBuilder1.add(ModBlocks.SMOOTH_MICROCLINE_STAIRS);
        tagBuilder1.add(ModBlocks.SMOOTH_MICROCLINE_SLAB);
        tagBuilder1.add(ModBlocks.SMOOTH_MICROCLINE_WALL);

        tagBuilder1.add(ModBlocks.ORTHOCLASE_FELDSPAR);
        tagBuilder1.add(ModBlocks.ORTHOCLASE_FELDSPAR_STAIRS);
        tagBuilder1.add(ModBlocks.ORTHOCLASE_FELDSPAR_SLAB);
        tagBuilder1.add(ModBlocks.ORTHOCLASE_FELDSPAR_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR);
        tagBuilder1.add(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR_SLAB);
        tagBuilder1.add(ModBlocks.ORTHOCLASE_FELDSPAR_TILES);
        tagBuilder1.add(ModBlocks.ORTHOCLASE_FELDSPAR_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.ORTHOCLASE_FELDSPAR_TILE_SLAB);

        tagBuilder1.add(ModBlocks.SALT_BLOCK);
        tagBuilder1.add(ModBlocks.SALT_STAIRS);
        tagBuilder1.add(ModBlocks.SALT_SLAB);
        tagBuilder1.add(ModBlocks.SALT_WALL);

        tagBuilder1.add(ModBlocks.KHEWRA_SALT_BLOCK);
        tagBuilder1.add(ModBlocks.KHEWRA_SALT_STAIRS);
        tagBuilder1.add(ModBlocks.KHEWRA_SALT_SLAB);
        tagBuilder1.add(ModBlocks.KHEWRA_SALT_WALL);
        tagBuilder1.add(ModBlocks.SALT_LAMP);

        tagBuilder1.add(ModBlocks.PACKED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.PACKED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.PACKED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.PACKED_KAOLINITE_CLAY_WALL);
        tagBuilder1.add(ModBlocks.KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.WHITE_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.GRAY_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.BLACK_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.BROWN_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.RED_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.ORANGE_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.YELLOW_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.LIME_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.GREEN_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.CYAN_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.BLUE_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.PURPLE_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.MAGENTA_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.PINK_KAOLINITE_BRICKS);
        tagBuilder1.add(ModBlocks.KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.WHITE_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.GRAY_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.BLACK_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.BROWN_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.RED_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.ORANGE_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.YELLOW_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.LIME_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.GREEN_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.CYAN_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.BLUE_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PURPLE_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.MAGENTA_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PINK_KAOLINITE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.WHITE_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.GRAY_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.BLACK_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.BROWN_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.RED_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.ORANGE_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.YELLOW_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.LIME_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.GREEN_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.CYAN_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.BLUE_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.PURPLE_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.MAGENTA_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.PINK_KAOLINITE_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.WHITE_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.GRAY_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.BLACK_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.BROWN_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.RED_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.ORANGE_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.YELLOW_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.LIME_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.GREEN_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.CYAN_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.BLUE_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.PURPLE_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.MAGENTA_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.PINK_KAOLINITE_BRICK_WALL);
        tagBuilder1.add(ModBlocks.HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.RED_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY);
        tagBuilder1.add(ModBlocks.HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.RED_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_STAIRS);
        tagBuilder1.add(ModBlocks.HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.RED_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY_SLAB);
        tagBuilder1.add(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY_SLAB);

        tagBuilder1.add(ModBlocks.CRUMBLING_STONE_BRICKS);

        tagBuilder1.add(ModBlocks.RAW_SUNSTONE);
        tagBuilder1.add(ModBlocks.RAW_SUNSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.RAW_SUNSTONE_SLAB);
        tagBuilder1.add(ModBlocks.RAW_SUNSTONE_WALL);
        tagBuilder1.add(ModBlocks.SUNSTONE);
        tagBuilder1.add(ModBlocks.SUNSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.SUNSTONE_SLAB);
        tagBuilder1.add(ModBlocks.SUNSTONE_WALL);

        tagBuilder1.add(ModBlocks.RAW_MOONSTONE);
        tagBuilder1.add(ModBlocks.RAW_MOONSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.RAW_MOONSTONE_SLAB);
        tagBuilder1.add(ModBlocks.RAW_MOONSTONE_WALL);
        tagBuilder1.add(ModBlocks.MOONSTONE);
        tagBuilder1.add(ModBlocks.MOONSTONE_STAIRS);
        tagBuilder1.add(ModBlocks.MOONSTONE_SLAB);
        tagBuilder1.add(ModBlocks.MOONSTONE_WALL);

        tagBuilder1.add(ModBlocks.LIMBURGITE);
        tagBuilder1.add(ModBlocks.LIMBURGITE_STAIRS);
        tagBuilder1.add(ModBlocks.LIMBURGITE_SLAB);
        tagBuilder1.add(ModBlocks.LIMBURGITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_LIMBURGITE);
        tagBuilder1.add(ModBlocks.POLISHED_LIMBURGITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_LIMBURGITE_SLAB);
        tagBuilder1.add(ModBlocks.LIMBURGITE_TILES);
        tagBuilder1.add(ModBlocks.LIMBURGITE_TILE_STAIRS);
        tagBuilder1.add(ModBlocks.LIMBURGITE_TILE_SLAB);

        tagBuilder1.add(ModBlocks.MIXED_STONE_BRICKS);
        tagBuilder1.add(ModBlocks.MIXED_STONE_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.MIXED_STONE_BRICK_SLAB);

        tagBuilder1.add(ModBlocks.HAWAIITE);
        tagBuilder1.add(ModBlocks.HAWAIITE_STAIRS);
        tagBuilder1.add(ModBlocks.HAWAIITE_SLAB);
        tagBuilder1.add(ModBlocks.HAWAIITE_WALL);
        tagBuilder1.add(ModBlocks.POLISHED_HAWAIITE);
        tagBuilder1.add(ModBlocks.POLISHED_HAWAIITE_STAIRS);
        tagBuilder1.add(ModBlocks.POLISHED_HAWAIITE_SLAB);

        tagBuilder1.add(ModBlocks.SCORIA);
        tagBuilder1.add(ModBlocks.SCORIA_STAIRS);
        tagBuilder1.add(ModBlocks.SCORIA_SLAB);
        tagBuilder1.add(ModBlocks.SCORIA_WALL);

        tagBuilder1.add(ModBlocks.PUMICE);
        tagBuilder1.add(ModBlocks.PUMICE_STAIRS);
        tagBuilder1.add(ModBlocks.PUMICE_SLAB);
        tagBuilder1.add(ModBlocks.PUMICE_WALL);

        tagBuilder1.add(ModBlocks.ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.WHITE_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.GRAY_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.BLACK_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.BROWN_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.RED_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.ORANGE_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.YELLOW_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.LIME_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.GREEN_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.CYAN_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.BLUE_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.PURPLE_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.MAGENTA_ANCIENT_BRICKS);
        tagBuilder1.add(ModBlocks.PINK_ANCIENT_BRICKS);

        tagBuilder1.add(ModBlocks.ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.WHITE_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.GRAY_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.BLACK_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.BROWN_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.RED_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.ORANGE_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.YELLOW_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.LIME_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.GREEN_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.CYAN_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.BLUE_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PURPLE_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.MAGENTA_ANCIENT_BRICK_STAIRS);
        tagBuilder1.add(ModBlocks.PINK_ANCIENT_BRICK_STAIRS);

        tagBuilder1.add(ModBlocks.ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.WHITE_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.GRAY_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.BLACK_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.BROWN_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.RED_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.ORANGE_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.YELLOW_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.LIME_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.GREEN_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.CYAN_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.BLUE_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.PURPLE_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.MAGENTA_ANCIENT_BRICK_SLAB);
        tagBuilder1.add(ModBlocks.PINK_ANCIENT_BRICK_SLAB);




        var tagBuilder2 = getOrCreateTagBuilder(BlockTags.SHOVEL_MINEABLE);
        tagBuilder2.add(ModBlocks.COBBLESTONE_PATH);
        tagBuilder2.add(ModBlocks.ANCIENT_CLAY);
        tagBuilder2.add(ModBlocks.MOSSY_ANCIENT_CLAY);
        tagBuilder2.add(ModBlocks.VERY_MOSSY_ANCIENT_CLAY);
        tagBuilder2.add(ModBlocks.LATERITE_SOIL);
        tagBuilder2.add(ModBlocks.GLACIAL_TILL);
        tagBuilder2.add(ModBlocks.TUFFACIOUS_CLAY);
        tagBuilder2.add(ModBlocks.KAOLINITE_CLAY);
        tagBuilder2.add(ModBlocks.SCORIACEOUS_LAPILLI);
        tagBuilder2.add(ModBlocks.PUMICEOUS_LAPILLI);


        var tagBuilder3 = getOrCreateTagBuilder(BlockTags.AXE_MINEABLE);
        tagBuilder3.add(ModBlocks.GIANT_PEAR);
        tagBuilder3.add(ModBlocks.BANANA_BUNCH);
        tagBuilder3.add(ModBlocks.BOTANY_TABLE);
        tagBuilder3.add(ModBlocks.CHISELED_ACACIA_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_BAMBOO_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_BIRCH_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_CHERRY_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_CRIMSON_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_JUNGLE_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_MANGROVE_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_OAK_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_DARK_OAK_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_SPRUCE_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_WARPED_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_SUGAR_MAPLE_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_WHITE_PINE_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_YEW_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_PEAR_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_MUSA_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_ORANGE_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_ROWAN_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_BLUE_MAHOE_PLANKS);
        tagBuilder3.add(ModBlocks.CHISELED_MANGO_PLANKS);

        tagBuilder3.add(ModBlocks.ACACIA_FENCING);
        tagBuilder3.add(ModBlocks.BAMBOO_FENCING);
        tagBuilder3.add(ModBlocks.BIRCH_FENCING);
        tagBuilder3.add(ModBlocks.CHERRY_FENCING);
        tagBuilder3.add(ModBlocks.CRIMSON_FENCING);
        tagBuilder3.add(ModBlocks.DARK_OAK_FENCING);
        tagBuilder3.add(ModBlocks.JUNGLE_FENCING);
        tagBuilder3.add(ModBlocks.MANGROVE_FENCING);
        tagBuilder3.add(ModBlocks.OAK_FENCING);
        tagBuilder3.add(ModBlocks.SPRUCE_FENCING);
        tagBuilder3.add(ModBlocks.WARPED_FENCING);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_FENCING);
        tagBuilder3.add(ModBlocks.WHITE_PINE_FENCING);
        tagBuilder3.add(ModBlocks.YEW_FENCING);
        tagBuilder3.add(ModBlocks.PEAR_FENCING);
        tagBuilder3.add(ModBlocks.MUSA_FENCING);
        tagBuilder3.add(ModBlocks.ORANGE_FENCING);
        tagBuilder3.add(ModBlocks.ROWAN_FENCING);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_FENCING);
        tagBuilder3.add(ModBlocks.MANGO_FENCING);

        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_LOG);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_SUGAR_MAPLE_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_PLANKS);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_STAIRS);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_SLAB);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_FENCE);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_FENCE_GATE);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_DOOR);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_TRAPDOOR);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_BUTTON);

        tagBuilder3.add(ModBlocks.GIANT_PINECONE_BLOCK);
        tagBuilder3.add(ModBlocks.GIANT_PINECONE_STAIRS);
        tagBuilder3.add(ModBlocks.GIANT_PINECONE_PEDUNCLE);

        tagBuilder3.add(ModBlocks.PILE_OF_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_PILE_OF_WOOD);

        tagBuilder3.add(ModBlocks.WHITE_PINE_LOG);
        tagBuilder3.add(ModBlocks.WHITE_PINE_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_WHITE_PINE_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_WHITE_PINE_WOOD);
        tagBuilder3.add(ModBlocks.WHITE_PINE_PLANKS);
        tagBuilder3.add(ModBlocks.WHITE_PINE_STAIRS);
        tagBuilder3.add(ModBlocks.WHITE_PINE_SLAB);
        tagBuilder3.add(ModBlocks.WHITE_PINE_FENCE);
        tagBuilder3.add(ModBlocks.WHITE_PINE_FENCE_GATE);
        tagBuilder3.add(ModBlocks.WHITE_PINE_DOOR);
        tagBuilder3.add(ModBlocks.WHITE_PINE_TRAPDOOR);
        tagBuilder3.add(ModBlocks.WHITE_PINE_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.WHITE_PINE_BUTTON);

        tagBuilder3.add(ModBlocks.YEW_LOG);
        tagBuilder3.add(ModBlocks.YEW_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_YEW_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_YEW_WOOD);
        tagBuilder3.add(ModBlocks.YEW_PLANKS);
        tagBuilder3.add(ModBlocks.YEW_STAIRS);
        tagBuilder3.add(ModBlocks.YEW_SLAB);
        tagBuilder3.add(ModBlocks.YEW_FENCE);
        tagBuilder3.add(ModBlocks.YEW_FENCE_GATE);
        tagBuilder3.add(ModBlocks.YEW_DOOR);
        tagBuilder3.add(ModBlocks.YEW_TRAPDOOR);
        tagBuilder3.add(ModBlocks.YEW_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.YEW_BUTTON);

        tagBuilder3.add(ModBlocks.PEAR_LOG);
        tagBuilder3.add(ModBlocks.PEAR_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_PEAR_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_PEAR_WOOD);
        tagBuilder3.add(ModBlocks.PEAR_PLANKS);
        tagBuilder3.add(ModBlocks.PEAR_STAIRS);
        tagBuilder3.add(ModBlocks.PEAR_SLAB);
        tagBuilder3.add(ModBlocks.PEAR_FENCE);
        tagBuilder3.add(ModBlocks.PEAR_FENCE_GATE);
        tagBuilder3.add(ModBlocks.PEAR_DOOR);
        tagBuilder3.add(ModBlocks.PEAR_TRAPDOOR);
        tagBuilder3.add(ModBlocks.PEAR_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.PEAR_BUTTON);

        tagBuilder3.add(ModBlocks.MUSA_LOG);
        tagBuilder3.add(ModBlocks.MUSA_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_MUSA_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_MUSA_WOOD);
        tagBuilder3.add(ModBlocks.MUSA_PLANKS);
        tagBuilder3.add(ModBlocks.MUSA_STAIRS);
        tagBuilder3.add(ModBlocks.MUSA_SLAB);
        tagBuilder3.add(ModBlocks.MUSA_FENCE);
        tagBuilder3.add(ModBlocks.MUSA_FENCE_GATE);
        tagBuilder3.add(ModBlocks.MUSA_DOOR);
        tagBuilder3.add(ModBlocks.MUSA_TRAPDOOR);
        tagBuilder3.add(ModBlocks.MUSA_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.MUSA_BUTTON);

        tagBuilder3.add(ModBlocks.ORANGE_LOG);
        tagBuilder3.add(ModBlocks.LICHENOUS_ORANGE_LOG);
        tagBuilder3.add(ModBlocks.ORANGE_WOOD);
        tagBuilder3.add(ModBlocks.LICHENOUS_ORANGE_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_ORANGE_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_ORANGE_WOOD);
        tagBuilder3.add(ModBlocks.ORANGE_PLANKS);
        tagBuilder3.add(ModBlocks.ORANGE_STAIRS);
        tagBuilder3.add(ModBlocks.ORANGE_SLAB);
        tagBuilder3.add(ModBlocks.ORANGE_FENCE);
        tagBuilder3.add(ModBlocks.ORANGE_FENCE_GATE);
        tagBuilder3.add(ModBlocks.ORANGE_DOOR);
        tagBuilder3.add(ModBlocks.ORANGE_TRAPDOOR);
        tagBuilder3.add(ModBlocks.ORANGE_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.ORANGE_BUTTON);

        tagBuilder3.add(ModBlocks.ROWAN_LOG);
        tagBuilder3.add(ModBlocks.ROWAN_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_ROWAN_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_ROWAN_WOOD);
        tagBuilder3.add(ModBlocks.ROWAN_PLANKS);
        tagBuilder3.add(ModBlocks.ROWAN_STAIRS);
        tagBuilder3.add(ModBlocks.ROWAN_SLAB);
        tagBuilder3.add(ModBlocks.ROWAN_FENCE);
        tagBuilder3.add(ModBlocks.ROWAN_FENCE_GATE);
        tagBuilder3.add(ModBlocks.ROWAN_DOOR);
        tagBuilder3.add(ModBlocks.ROWAN_TRAPDOOR);
        tagBuilder3.add(ModBlocks.ROWAN_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.ROWAN_BUTTON);

        tagBuilder3.add(ModBlocks.BLUE_MAHOE_LOG);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_BLUE_MAHOE_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_BLUE_MAHOE_WOOD);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_PLANKS);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_STAIRS);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_SLAB);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_FENCE);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_FENCE_GATE);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_DOOR);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_TRAPDOOR);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_BUTTON);

        tagBuilder3.add(ModBlocks.MANGO_LOG);
        tagBuilder3.add(ModBlocks.MANGO_WOOD);
        tagBuilder3.add(ModBlocks.STRIPPED_MANGO_LOG);
        tagBuilder3.add(ModBlocks.STRIPPED_MANGO_WOOD);
        tagBuilder3.add(ModBlocks.MANGO_PLANKS);
        tagBuilder3.add(ModBlocks.MANGO_STAIRS);
        tagBuilder3.add(ModBlocks.MANGO_SLAB);
        tagBuilder3.add(ModBlocks.MANGO_FENCE);
        tagBuilder3.add(ModBlocks.MANGO_FENCE_GATE);
        tagBuilder3.add(ModBlocks.MANGO_DOOR);
        tagBuilder3.add(ModBlocks.MANGO_TRAPDOOR);
        tagBuilder3.add(ModBlocks.MANGO_PRESSURE_PLATE);
        tagBuilder3.add(ModBlocks.MANGO_BUTTON);


        tagBuilder3.add(ModBlocks.BLOCK_OF_RUBBLE);

        tagBuilder3.add(ModBlocks.SMALL_FORSYTHIA_LOG);
        tagBuilder3.add(ModBlocks.SMALL_JAPANESE_MAPLE_LOG);

        tagBuilder3.add(ModBlocks.WHITE_LOTUS_FLOWER);
        tagBuilder3.add(ModBlocks.PINK_LOTUS_FLOWER);
        tagBuilder3.add(ModBlocks.DUCKWEEDS);

        var tagBuilder4 = getOrCreateTagBuilder(BlockTags.HOE_MINEABLE);
        tagBuilder4.add(ModBlocks.STRAW_BLOCK);
        tagBuilder4.add(ModBlocks.BOXWOOD);

        tagBuilder4.add(ModBlocks.SUGAR_MAPLE_LEAVES);
        tagBuilder4.add(ModBlocks.WHITE_PINE_LEAVES);
        tagBuilder4.add(ModBlocks.YEW_LEAVES);
        tagBuilder4.add(ModBlocks.PEAR_LEAVES);
        tagBuilder4.add(ModBlocks.PEAR_BEARING_LEAVES);
        tagBuilder4.add(ModBlocks.MUSA_LEAVES);
        tagBuilder4.add(ModBlocks.ORANGE_LEAVES);
        tagBuilder4.add(ModBlocks.ORANGE_BEARING_LEAVES);
        tagBuilder4.add(ModBlocks.RED_ROWAN_LEAVES);
        tagBuilder4.add(ModBlocks.RED_ROWAN_BEARING_LEAVES);
        tagBuilder4.add(ModBlocks.YELLOW_ROWAN_LEAVES);
        tagBuilder4.add(ModBlocks.YELLOW_ROWAN_BEARING_LEAVES);
        tagBuilder4.add(ModBlocks.BLUE_MAHOE_LEAVES);
        tagBuilder4.add(ModBlocks.MANGO_LEAVES);
        tagBuilder4.add(ModBlocks.MANGO_BEARING_LEAVES);
        tagBuilder4.add(ModBlocks.FORSYTHIA_FLOWERS);
        tagBuilder4.add(ModBlocks.JAPANESE_MAPLE_LEAVES);

        tagBuilder4.add(ModBlocks.BRAMBLES);

        getOrCreateTagBuilder(BlockTags.WALLS)
        .add(ModBlocks.BOXWOOD)
        .add(ModBlocks.CHERT_WALL)
        .add(ModBlocks.POLISHED_CHERT_WALL)
        .add(ModBlocks.PERIDOTITE_WALL)
        .add(ModBlocks.DARK_GNEISS_BRICK_WALL)
        .add(ModBlocks.LIGHT_GNEISS_BRICK_WALL)
        .add(ModBlocks.PINK_GNEISS_BRICK_WALL)
        .add(ModBlocks.ANDESITE_BRICK_WALL)
        .add(ModBlocks.BLUESCHIST_WALL)
        .add(ModBlocks.OLIVINE_WALL)
        .add(ModBlocks.POTASSIUM_FELDSPAR_BRICK_WALL)
        .add(ModBlocks.HARZBURGITE_BRICK_WALL)
        .add(ModBlocks.ORTHOPYROXENE_WALL)
        .add(ModBlocks.ORTHOPYROXENE_BRICK_WALL)
        .add(ModBlocks.DRIPSTONE_BRICK_WALL)
        .add(ModBlocks.ALBITE_FELDSPAR_WALL)
        .add(ModBlocks.JADE_BLOCK_WALL)
        .add(ModBlocks.ANORTHITE_FELDSPAR_BRICK_WALL)
        .add(ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICK_WALL)
        .add(ModBlocks.ARKOSE_BRICK_WALL)
        .add(ModBlocks.SODALITE_BRICK_WALL)
        .add(ModBlocks.PEGMATITE_WALL)
        .add(ModBlocks.SMALL_PEGMATITE_BRICK_WALL)
        .add(ModBlocks.THULITE_WALL)
        .add(ModBlocks.RAPAKIVI_WALL)
        .add(ModBlocks.RAW_ROSE_QUARTZ_WALL)
        .add(ModBlocks.LATERITE_ROCK_WALL)
        .add(ModBlocks.POLISHED_DUMORTIERITE_WALL)
        .add(ModBlocks.GREENSCHIST_WALL)
        .add(ModBlocks.CHAROITE_WALL)
        .add(ModBlocks.RHYOLITE_BRICK_WALL)
        .add(ModBlocks.GYPSUM_ALABASTER_WALL)
        .add(ModBlocks.TUFFACIOUS_CLAY_BRICK_WALL)
        .add(ModBlocks.POLISHED_OOLITE_WALL)
        .add(ModBlocks.POLISHED_TEPHRITE_WALL)
        .add(ModBlocks.PORPHYRY_BRICK_WALL)
        .add(ModBlocks.LARIMAR_WALL)
        .add(ModBlocks.COBBLESTONE_BRICK_WALL)
        .add(ModBlocks.PIGEONITE_WALL)
        .add(ModBlocks.POLISHED_GRAY_SILTSTONE_WALL)
        .add(ModBlocks.POLISHED_BUFF_SILTSTONE_WALL)
        .add(ModBlocks.POLISHED_RED_SILTSTONE_WALL)
        .add(ModBlocks.POLISHED_KIMBERLITE_WALL)
        .add(ModBlocks.POLISHED_BURGUNDY_SILTSTONE_WALL)
        .add(ModBlocks.TRAVERTINE_WALL)
        .add(ModBlocks.SMALL_FORSYTHIA_LOG)
        .add(ModBlocks.SMALL_JAPANESE_MAPLE_LOG)
        .add(ModBlocks.TRACHYANDESITE_WALL)
        .add(ModBlocks.PICRITE_BASALT_WALL)
        .add(ModBlocks.POLISHED_PICRITE_BASALT_WALL)
        .add(ModBlocks.POLISHED_CHLORAPATITE_WALL)
        .add(ModBlocks.EXTRA_POLISHED_CHLORAPATITE_WALL)
        .add(ModBlocks.FULLY_POLISHED_CHLORAPATITE_WALL)
        .add(ModBlocks.DACITE_WALL)
        .add(ModBlocks.POLISHED_HYDROXYLAPATITE_WALL)
        .add(ModBlocks.WROUGHT_IRON_FENCE)
        .add(ModBlocks.FOYAITE_WALL)
        .add(ModBlocks.GABBRO_WALL)
        .add(ModBlocks.FLOWSTONE_WALL)
        .add(ModBlocks.SMOOTH_MICROCLINE_WALL)
        .add(ModBlocks.ORTHOCLASE_FELDSPAR_WALL)
        .add(ModBlocks.KHEWRA_SALT_WALL)
        .add(ModBlocks.SALT_WALL)
        .add(ModBlocks.PACKED_KAOLINITE_CLAY_WALL)
        .add(ModBlocks.KAOLINITE_BRICK_WALL)
        .add(ModBlocks.WHITE_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.LIGHT_GRAY_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.GRAY_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.BLACK_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.BROWN_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.RED_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.ORANGE_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.YELLOW_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.LIME_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.GREEN_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.CYAN_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.LIGHT_BLUE_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.BLUE_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.PURPLE_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.MAGENTA_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.PINK_KAOLINITE_BRICK_WALL)
        .add(ModBlocks.RAW_SUNSTONE_WALL)
        .add(ModBlocks.SUNSTONE_WALL)
        .add(ModBlocks.RAW_MOONSTONE_WALL)
        .add(ModBlocks.MOONSTONE_WALL)
        .add(ModBlocks.LIMBURGITE_WALL)
        .add(ModBlocks.HAWAIITE_WALL)
        .add(ModBlocks.SCORIA_WALL)
        .add(ModBlocks.PUMICE_WALL)

        .add(ModBlocks.ACACIA_FENCING)
        .add(ModBlocks.BAMBOO_FENCING)
        .add(ModBlocks.BIRCH_FENCING)
        .add(ModBlocks.CHERRY_FENCING)
        .add(ModBlocks.CRIMSON_FENCING)
        .add(ModBlocks.DARK_OAK_FENCING)
        .add(ModBlocks.JUNGLE_FENCING)
        .add(ModBlocks.MANGROVE_FENCING)
        .add(ModBlocks.OAK_FENCING)
        .add(ModBlocks.SPRUCE_FENCING)
        .add(ModBlocks.WARPED_FENCING)
        .add(ModBlocks.SUGAR_MAPLE_FENCING)
        .add(ModBlocks.WHITE_PINE_FENCING)
        .add(ModBlocks.YEW_FENCING)
        .add(ModBlocks.PEAR_FENCING)
        .add(ModBlocks.MUSA_FENCING)
        .add(ModBlocks.ORANGE_FENCING)
        .add(ModBlocks.ROWAN_FENCING)
        .add(ModBlocks.BLUE_MAHOE_FENCING)
        .add(ModBlocks.MANGO_FENCING);

        var tagBuilder6 = getOrCreateTagBuilder(BlockTags.FLOWERS);
        tagBuilder6.add(ModBlocks.PINK_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.INDIGO_WHITE_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.WHITE_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.HONEY_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.YELLOW_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.PURPLE_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.PURPLE_CROWN_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.PEARL_VIOLET_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.HONEY_VIOLET_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.LIGHT_BLUE_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.BLUE_VIOLA_TRICOLOR);
        tagBuilder6.add(ModBlocks.COBALT_VIOLA_TRICOLOR);

        tagBuilder6.add(ModBlocks.HOT_PINK_HYACINTH);
        tagBuilder6.add(ModBlocks.CORAL_HYACINTH);
        tagBuilder6.add(ModBlocks.YELLOW_HYACINTH);
        tagBuilder6.add(ModBlocks.BLUE_HYACINTH);
        tagBuilder6.add(ModBlocks.PURPLE_HYACINTH);
        tagBuilder6.add(ModBlocks.INDIGO_HYACINTH);
        tagBuilder6.add(ModBlocks.PINK_HYACINTH);
        tagBuilder6.add(ModBlocks.LIGHT_PINK_HYACINTH);
        tagBuilder6.add(ModBlocks.WHITE_HYACINTH);

        tagBuilder6.add(ModBlocks.BLUE_STARS);
        tagBuilder6.add(ModBlocks.LAVENDER_BLUE_WALL_IRIS);
        tagBuilder6.add(ModBlocks.WHITE_WALL_IRIS);
        tagBuilder6.add(ModBlocks.BLUE_LILAC_WALL_IRIS);
        tagBuilder6.add(ModBlocks.PURPLE_BLUE_WALL_IRIS);
        tagBuilder6.add(ModBlocks.SKY_BLUE_WALL_IRIS);
        tagBuilder6.add(ModBlocks.BLUISH_VIOLET_WALL_IRIS);
        tagBuilder6.add(ModBlocks.STAR_JASMINE);
        tagBuilder6.add(ModBlocks.BASKET_OF_GOLD);
        tagBuilder6.add(ModBlocks.JAPANESE_QUINCE);
        tagBuilder6.add(ModBlocks.VIRGINIA_CREEPER);
        tagBuilder6.add(ModBlocks.FLOWERING_OXYRIA);
        tagBuilder6.add(ModBlocks.LUMINESCENT_BRIAR);
        tagBuilder6.add(ModBlocks.BLANKET_FLOWER);
        tagBuilder6.add(ModBlocks.RED_BLANKET_FLOWER);
        tagBuilder6.add(ModBlocks.RED_NEMESIA);
        tagBuilder6.add(ModBlocks.WHITE_DAFFODIL);
        tagBuilder6.add(ModBlocks.YELLOW_DAFFODIL);
        tagBuilder6.add(ModBlocks.PINK_DAFFODIL);
        tagBuilder6.add(ModBlocks.EUPHORBIA_X_MARTINI);
        tagBuilder6.add(ModBlocks.SILVER_VASE);
        tagBuilder6.add(ModBlocks.HUMMINGBIRD_FUCHSIA);
        tagBuilder6.add(ModBlocks.ASIAN_BLEEDING_HEART);
        tagBuilder6.add(ModBlocks.WEAVERS_BROOM);
        tagBuilder6.add(ModBlocks.LAVENDER_BALL);
        tagBuilder6.add(ModBlocks.DOG_ROSE_BUSH);
        tagBuilder6.add(ModBlocks.GIANT_PASSIFLORA_INCARNATA);
        tagBuilder6.add(ModBlocks.GIANT_PASSIFLORA_CAERULEA);

        tagBuilder6.add(ModBlocks.WILD_COSMOS_AND_BACHELOR_BUTTONS);

        var tagBuilder7 = getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL);
        tagBuilder7.add(ModBlocks.JADE_ORE);
        tagBuilder7.add(ModBlocks.ROSE_QUARTZ_ORE);
        tagBuilder7.add(ModBlocks.CHAROITE_ORE);

        var tagBuilder8 = getOrCreateTagBuilder(BlockTags.LOGS);
        tagBuilder8.add(ModBlocks.SUGAR_MAPLE_LOG);
        tagBuilder8.add(ModBlocks.SUGAR_MAPLE_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_SUGAR_MAPLE_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD);
        tagBuilder8.add(ModBlocks.WHITE_PINE_LOG);
        tagBuilder8.add(ModBlocks.WHITE_PINE_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_WHITE_PINE_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_WHITE_PINE_WOOD);
        tagBuilder8.add(ModBlocks.YEW_LOG);
        tagBuilder8.add(ModBlocks.YEW_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_YEW_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_YEW_WOOD);
        tagBuilder8.add(ModBlocks.PEAR_LOG);
        tagBuilder8.add(ModBlocks.PEAR_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_PEAR_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_PEAR_WOOD);
        tagBuilder8.add(ModBlocks.MUSA_LOG);
        tagBuilder8.add(ModBlocks.MUSA_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_MUSA_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_MUSA_WOOD);
        tagBuilder8.add(ModBlocks.ORANGE_LOG);
        tagBuilder8.add(ModBlocks.LICHENOUS_ORANGE_LOG);
        tagBuilder8.add(ModBlocks.ORANGE_WOOD);
        tagBuilder8.add(ModBlocks.LICHENOUS_ORANGE_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_ORANGE_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_ORANGE_WOOD);
        tagBuilder8.add(ModBlocks.ROWAN_LOG);
        tagBuilder8.add(ModBlocks.ROWAN_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_ROWAN_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_ROWAN_WOOD);
        tagBuilder8.add(ModBlocks.BLUE_MAHOE_LOG);
        tagBuilder8.add(ModBlocks.BLUE_MAHOE_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_BLUE_MAHOE_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_BLUE_MAHOE_WOOD);
        tagBuilder8.add(ModBlocks.MANGO_LOG);
        tagBuilder8.add(ModBlocks.MANGO_WOOD);
        tagBuilder8.add(ModBlocks.STRIPPED_MANGO_LOG);
        tagBuilder8.add(ModBlocks.STRIPPED_MANGO_WOOD);
        tagBuilder8.add(ModBlocks.SMALL_FORSYTHIA_LOG);
        tagBuilder8.add(ModBlocks.SMALL_JAPANESE_MAPLE_LOG);

        var tagBuilder9 = getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN);
        tagBuilder9.add(ModBlocks.SUGAR_MAPLE_LOG);
        tagBuilder9.add(ModBlocks.SUGAR_MAPLE_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_SUGAR_MAPLE_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD);
        tagBuilder9.add(ModBlocks.WHITE_PINE_LOG);
        tagBuilder9.add(ModBlocks.WHITE_PINE_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_WHITE_PINE_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_WHITE_PINE_WOOD);
        tagBuilder9.add(ModBlocks.YEW_LOG);
        tagBuilder9.add(ModBlocks.YEW_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_YEW_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_YEW_WOOD);
        tagBuilder9.add(ModBlocks.PEAR_LOG);
        tagBuilder9.add(ModBlocks.PEAR_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_PEAR_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_PEAR_WOOD);
        tagBuilder9.add(ModBlocks.MUSA_LOG);
        tagBuilder9.add(ModBlocks.MUSA_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_MUSA_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_MUSA_WOOD);
        tagBuilder9.add(ModBlocks.ORANGE_LOG);
        tagBuilder9.add(ModBlocks.LICHENOUS_ORANGE_LOG);
        tagBuilder9.add(ModBlocks.ORANGE_WOOD);
        tagBuilder9.add(ModBlocks.LICHENOUS_ORANGE_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_ORANGE_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_ORANGE_WOOD);
        tagBuilder9.add(ModBlocks.ROWAN_LOG);
        tagBuilder9.add(ModBlocks.ROWAN_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_ROWAN_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_ROWAN_WOOD);
        tagBuilder9.add(ModBlocks.BLUE_MAHOE_LOG);
        tagBuilder9.add(ModBlocks.BLUE_MAHOE_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_BLUE_MAHOE_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_BLUE_MAHOE_WOOD);
        tagBuilder9.add(ModBlocks.MANGO_LOG);
        tagBuilder9.add(ModBlocks.MANGO_WOOD);
        tagBuilder9.add(ModBlocks.STRIPPED_MANGO_LOG);
        tagBuilder9.add(ModBlocks.STRIPPED_MANGO_WOOD);
        tagBuilder9.add(ModBlocks.SMALL_FORSYTHIA_LOG);
        tagBuilder9.add(ModBlocks.SMALL_JAPANESE_MAPLE_LOG);

        var tagBuilder10 = getOrCreateTagBuilder(BlockTags.COMPLETES_FIND_TREE_TUTORIAL);
        tagBuilder10.add(ModBlocks.SUGAR_MAPLE_LOG);
        tagBuilder10.add(ModBlocks.SUGAR_MAPLE_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_SUGAR_MAPLE_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD);
        tagBuilder10.add(ModBlocks.WHITE_PINE_LOG);
        tagBuilder10.add(ModBlocks.WHITE_PINE_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_WHITE_PINE_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_WHITE_PINE_WOOD);
        tagBuilder10.add(ModBlocks.YEW_LOG);
        tagBuilder10.add(ModBlocks.YEW_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_YEW_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_YEW_WOOD);
        tagBuilder10.add(ModBlocks.PEAR_LOG);
        tagBuilder10.add(ModBlocks.PEAR_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_PEAR_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_PEAR_WOOD);
        tagBuilder10.add(ModBlocks.MUSA_LOG);
        tagBuilder10.add(ModBlocks.MUSA_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_MUSA_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_MUSA_WOOD);
        tagBuilder10.add(ModBlocks.ORANGE_LOG);
        tagBuilder10.add(ModBlocks.LICHENOUS_ORANGE_LOG);
        tagBuilder10.add(ModBlocks.ORANGE_WOOD);
        tagBuilder10.add(ModBlocks.LICHENOUS_ORANGE_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_ORANGE_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_ORANGE_WOOD);
        tagBuilder10.add(ModBlocks.ROWAN_LOG);
        tagBuilder10.add(ModBlocks.ROWAN_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_ROWAN_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_ROWAN_WOOD);
        tagBuilder10.add(ModBlocks.BLUE_MAHOE_LOG);
        tagBuilder10.add(ModBlocks.BLUE_MAHOE_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_BLUE_MAHOE_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_BLUE_MAHOE_WOOD);
        tagBuilder10.add(ModBlocks.MANGO_LOG);
        tagBuilder10.add(ModBlocks.MANGO_WOOD);
        tagBuilder10.add(ModBlocks.STRIPPED_MANGO_LOG);
        tagBuilder10.add(ModBlocks.STRIPPED_MANGO_WOOD);
        tagBuilder10.add(ModBlocks.SMALL_FORSYTHIA_LOG);
        tagBuilder10.add(ModBlocks.SMALL_JAPANESE_MAPLE_LOG);

        var tagBuilder11 = getOrCreateTagBuilder(BlockTags.FENCES);
        tagBuilder11.add(ModBlocks.SUGAR_MAPLE_FENCE);
        tagBuilder11.add(ModBlocks.WHITE_PINE_FENCE);
        tagBuilder11.add(ModBlocks.YEW_FENCE);
        tagBuilder11.add(ModBlocks.PEAR_FENCE);
        tagBuilder11.add(ModBlocks.MUSA_FENCE);
        tagBuilder11.add(ModBlocks.ORANGE_FENCE);
        tagBuilder11.add(ModBlocks.ROWAN_FENCE);
        tagBuilder11.add(ModBlocks.BLUE_MAHOE_FENCE);
        tagBuilder11.add(ModBlocks.MANGO_FENCE);

        var tagBuilder12 = getOrCreateTagBuilder(BlockTags.WOODEN_FENCES);
        tagBuilder12.add(ModBlocks.SUGAR_MAPLE_FENCE);
        tagBuilder12.add(ModBlocks.WHITE_PINE_FENCE);
        tagBuilder12.add(ModBlocks.YEW_FENCE);
        tagBuilder12.add(ModBlocks.PEAR_FENCE);
        tagBuilder12.add(ModBlocks.MUSA_FENCE);
        tagBuilder12.add(ModBlocks.ORANGE_FENCE);
        tagBuilder12.add(ModBlocks.ROWAN_FENCE);
        tagBuilder12.add(ModBlocks.BLUE_MAHOE_FENCE);
        tagBuilder12.add(ModBlocks.MANGO_FENCE);

        var tagBuilder13 = getOrCreateTagBuilder(BlockTags.FENCE_GATES);
        tagBuilder13.add(ModBlocks.SUGAR_MAPLE_FENCE_GATE);
        tagBuilder13.add(ModBlocks.WHITE_PINE_FENCE_GATE);
        tagBuilder13.add(ModBlocks.YEW_FENCE_GATE);
        tagBuilder13.add(ModBlocks.PEAR_FENCE_GATE);
        tagBuilder13.add(ModBlocks.MUSA_FENCE_GATE);
        tagBuilder13.add(ModBlocks.ORANGE_FENCE_GATE);
        tagBuilder13.add(ModBlocks.ROWAN_FENCE_GATE);
        tagBuilder13.add(ModBlocks.BLUE_MAHOE_FENCE_GATE);
        tagBuilder13.add(ModBlocks.MANGO_FENCE_GATE);

        var tagBuilder14 = getOrCreateTagBuilder(BlockTags.WOODEN_PRESSURE_PLATES);
        tagBuilder14.add(ModBlocks.SUGAR_MAPLE_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.WHITE_PINE_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.YEW_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.PEAR_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.MUSA_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.ORANGE_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.ROWAN_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.BLUE_MAHOE_PRESSURE_PLATE);
        tagBuilder14.add(ModBlocks.MANGO_PRESSURE_PLATE);

        var tagBuilder15 = getOrCreateTagBuilder(BlockTags.WOODEN_BUTTONS);
        tagBuilder15.add(ModBlocks.SUGAR_MAPLE_BUTTON);
        tagBuilder15.add(ModBlocks.WHITE_PINE_BUTTON);
        tagBuilder15.add(ModBlocks.YEW_BUTTON);
        tagBuilder15.add(ModBlocks.PEAR_BUTTON);
        tagBuilder15.add(ModBlocks.MUSA_BUTTON);
        tagBuilder15.add(ModBlocks.ORANGE_BUTTON);
        tagBuilder15.add(ModBlocks.ROWAN_BUTTON);
        tagBuilder15.add(ModBlocks.BLUE_MAHOE_BUTTON);
        tagBuilder15.add(ModBlocks.MANGO_BUTTON);

        var tagBuilder16 = getOrCreateTagBuilder(BlockTags.BUTTONS);
        tagBuilder16.add(ModBlocks.SUGAR_MAPLE_BUTTON);
        tagBuilder16.add(ModBlocks.WHITE_PINE_BUTTON);
        tagBuilder16.add(ModBlocks.YEW_BUTTON);
        tagBuilder16.add(ModBlocks.PEAR_BUTTON);
        tagBuilder16.add(ModBlocks.MUSA_BUTTON);
        tagBuilder16.add(ModBlocks.ORANGE_BUTTON);
        tagBuilder16.add(ModBlocks.ROWAN_BUTTON);
        tagBuilder16.add(ModBlocks.BLUE_MAHOE_BUTTON);
        tagBuilder16.add(ModBlocks.MANGO_BUTTON);

        var tagBuilder17 = getOrCreateTagBuilder(BlockTags.DIRT);
        tagBuilder17.add(ModBlocks.COBBLESTONE_PATH);
        tagBuilder17.add(ModBlocks.ANCIENT_CLAY);
        tagBuilder17.add(ModBlocks.MOSSY_ANCIENT_CLAY);
        tagBuilder17.add(ModBlocks.VERY_MOSSY_ANCIENT_CLAY);
        tagBuilder17.add(ModBlocks.TUFFACIOUS_CLAY);
        tagBuilder17.add(ModBlocks.SCORIACEOUS_LAPILLI);
        tagBuilder17.add(ModBlocks.PUMICEOUS_LAPILLI);

        var tagBuilder18 = getOrCreateTagBuilder(BlockTags.SAND);
        tagBuilder18.add(ModBlocks.LATERITE_SOIL);
        tagBuilder18.add(ModBlocks.GLACIAL_TILL);
        tagBuilder18.add(ModBlocks.SCORIACEOUS_LAPILLI);
        tagBuilder18.add(ModBlocks.PUMICEOUS_LAPILLI);

        var tagBuilder19 = getOrCreateTagBuilder(BlockTags.CLIMBABLE);
        tagBuilder19.add(ModBlocks.VIRGINIA_CREEPER);
        tagBuilder19.add(ModBlocks.ROPE);

        var tagBuilder20 = getOrCreateTagBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS);
        tagBuilder20.add(ModBlocks.WHITE_LOTUS_FLOWER);
        tagBuilder20.add(ModBlocks.PINK_LOTUS_FLOWER);
        tagBuilder20.add(ModBlocks.DUCKWEEDS);

        var tagBuilder21 = getOrCreateTagBuilder(BlockTags.SWORD_EFFICIENT);
        tagBuilder21.add(ModBlocks.WHITE_LOTUS_FLOWER);
        tagBuilder21.add(ModBlocks.PINK_LOTUS_FLOWER);
        tagBuilder21.add(ModBlocks.BRAMBLES);
        tagBuilder21.add(ModBlocks.DUCKWEEDS);
        tagBuilder21.add(ModBlocks.ROPE);

        var tagBuilder22 = getOrCreateTagBuilder(BlockTags.FROG_PREFER_JUMP_TO);
        tagBuilder22.add(ModBlocks.WHITE_LOTUS_FLOWER);
        tagBuilder22.add(ModBlocks.PINK_LOTUS_FLOWER);

        var tagBuilder23 = getOrCreateTagBuilder(BlockTags.DAMPENS_VIBRATIONS);
        tagBuilder23.add(ModBlocks.FEATHER_BLOCK);

        var tagBuilder24 = getOrCreateTagBuilder(BlockTags.OCCLUDES_VIBRATION_SIGNALS);
        tagBuilder24.add(ModBlocks.FEATHER_BLOCK);

        var tagBuilder25 = getOrCreateTagBuilder(BlockTags.FALL_DAMAGE_RESETTING);
        tagBuilder25.add(ModBlocks.FEATHER_BLOCK);

        var tagBuilder26 = getOrCreateTagBuilder(BlockTags.DRAGON_IMMUNE);
        tagBuilder26.add(ModBlocks.WROUGHT_IRON_FENCE);

        var tagBuilder27 = getOrCreateTagBuilder(ModTags.Blocks.PICTURE_WINDOW);
        tagBuilder27.add(ModBlocks.SIMPLE_PICTURE_WINDOW);
        tagBuilder27.add(ModBlocks.ORNATE_PICTURE_WINDOW);
        tagBuilder27.add(ModBlocks.LARGE_PICTURE_WINDOW_TOP);
        tagBuilder27.add(ModBlocks.LARGE_PICTURE_WINDOW_MIDDLE);
        tagBuilder27.add(ModBlocks.LARGE_PICTURE_WINDOW_BOTTOM);

        var tagBuilder28 = getOrCreateTagBuilder(BlockTags.FLOWER_POTS);
        tagBuilder28.add(ModBlocks.POTTED_SMALL_BUSH);
        tagBuilder28.add(ModBlocks.POTTED_SUGAR_MAPLE_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_WHITE_PINE_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_YEW_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_PEAR_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_MUSA_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_ORANGE_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_RED_ROWAN_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_YELLOW_ROWAN_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_BLUE_MAHOE_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_MANGO_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_FORSYTHIA_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_JAPANESE_MAPLE_SAPLING);
        tagBuilder28.add(ModBlocks.POTTED_DARK_WILD_GRASS);
        tagBuilder28.add(ModBlocks.POTTED_LIGHT_WILD_GRASS);
        tagBuilder28.add(ModBlocks.POTTED_BOXWOOD);

        tagBuilder28.add(ModBlocks.POTTED_PINK_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_INDIGO_WHITE_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_WHITE_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_HONEY_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_YELLOW_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_PURPLE_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_PURPLE_CROWN_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_PEARL_VIOLET_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_HONEY_VIOLET_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_LIGHT_PINK_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_LIGHT_BLUE_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_BLUE_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.POTTED_COBALT_VIOLA_TRICOLOR);

        tagBuilder28.add(ModBlocks.POTTED_BLUE_STARS);
        tagBuilder28.add(ModBlocks.POTTED_BLANKET_FLOWER);
        tagBuilder28.add(ModBlocks.POTTED_RED_BLANKET_FLOWER);

        tagBuilder28.add(ModBlocks.POTTED_LAVENDER_BLUE_WALL_IRIS);
        tagBuilder28.add(ModBlocks.POTTED_WHITE_WALL_IRIS);
        tagBuilder28.add(ModBlocks.POTTED_BLUE_LILAC_WALL_IRIS);
        tagBuilder28.add(ModBlocks.POTTED_PURPLE_BLUE_WALL_IRIS);
        tagBuilder28.add(ModBlocks.POTTED_SKY_BLUE_WALL_IRIS);
        tagBuilder28.add(ModBlocks.POTTED_BLUISH_VIOLET_WALL_IRIS);

        tagBuilder28.add(ModBlocks.POTTED_HOT_PINK_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_CORAL_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_YELLOW_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_BLUE_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_PURPLE_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_INDIGO_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_PINK_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_LIGHT_PINK_HYACINTH);
        tagBuilder28.add(ModBlocks.POTTED_WHITE_HYACINTH);

        tagBuilder28.add(ModBlocks.POTTED_RED_NEMESIA);

        tagBuilder28.add(ModBlocks.POTTED_WHITE_DAFFODIL);
        tagBuilder28.add(ModBlocks.POTTED_YELLOW_DAFFODIL);
        tagBuilder28.add(ModBlocks.POTTED_PINK_DAFFODIL);

        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_SMALL_BUSH);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_LARGE_BUSH);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_SHORT_STINGING_NETTLE);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_DARK_WILD_GRASS);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_LIGHT_WILD_GRASS);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_OXYRIA);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_SUGAR_MAPLE_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_WHITE_PINE_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_YEW_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_FORSYTHIA_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_JAPANESE_MAPLE_SAPLING);

        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_FERN);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_CACTUS);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_DEAD_BUSH);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_BAMBOO);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_AZALEA_BUSH);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_OAK_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_SPRUCE_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_BIRCH_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_JUNGLE_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_ACACIA_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_DARK_OAK_SAPLING);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_MANGROVE_PROPAGULE);
        tagBuilder28.add(ModBlocks.CAMOUFLAGED_POTTED_CHERRY_SAPLING);

        tagBuilder28.add(ModBlocks.FANCY_POTTED_LAVENDER_BALL);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_DOG_ROSE_BUSH);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_DARK_WILD_GRASS);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_SKY_BLUE_WALL_IRIS);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_JAPANESE_QUINCE);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_LIGHT_PINK_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_YELLOW_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_PURPLE_CROWN_VIOLA_TRICOLOR);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_BLUE_HYACINTH);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_INDIGO_HYACINTH);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_WHITE_HYACINTH);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_BLANKET_FLOWER);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_RED_BLANKET_FLOWER);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_EUPHORBIA_X_MARTINI);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_SILVER_VASE);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_WILD_COSMOS_AND_BACHELOR_BUTTONS);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_BOXWOOD);

        tagBuilder28.add(ModBlocks.FANCY_POTTED_AZALEA);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_FLOWERING_AZALEA);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_RED_MUSHROOM);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_DEAD_BUSH);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_ALLIUM);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_RED_TULIP);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_ORANGE_TULIP);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_PINK_TULIP);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_CORNFLOWER);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_LILY_OF_THE_VALLEY);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_WITHER_ROSE);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_SUNFLOWER);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_ROSE_BUSH);
        tagBuilder28.add(ModBlocks.FANCY_POTTED_POPPY);

    }
    public class ModTags {
        public static class Blocks {
            public static final TagKey<Block> PICTURE_WINDOW = createTag("picture_window");

            private static TagKey<Block> createTag(String name) {
                return TagKey.of(RegistryKeys.BLOCK, Identifier.of(AntisolarBlocks.MOD_ID, name));
            }
        }
    }
}
