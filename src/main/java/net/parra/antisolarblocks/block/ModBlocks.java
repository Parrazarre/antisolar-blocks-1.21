package net.parra.antisolarblocks.block;

import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.ColorCode;
import net.minecraft.util.Colors;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.parra.antisolarblocks.AntisolarBlocks;
import net.parra.antisolarblocks.block.custom.*;
import net.parra.antisolarblocks.world.tree.ModSaplingGenerators;

public class ModBlocks {

    public static final Block SMALL_BUSH = registerBlock("small_bush",
            new FlowerBlock(
                    StatusEffects.WEAVING,
                    0.35F,
                    createSettings("small_bush")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_SMALL_BUSH = registerBlockNoItem("potted_small_bush",
            new FlowerPotBlock(SMALL_BUSH,
                    createSettings("potted_small_bush")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block LARGE_BUSH = registerBlock("large_bush",
            new FlowerBlock(
                    StatusEffects.WEAVING,
                    0.35F,
                    createSettings("large_bush")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LARGE_DRY_BUSH = registerBlock("large_dry_bush",
            new FlowerBlock(
                    StatusEffects.WEAVING,
                    0.35F,
                    createSettings("large_dry_bush")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block WEAVERS_BROOM = registerBlock("weavers_broom",
            new FlowerBlock(
                    StatusEffects.WEAVING,
                    0.35F,
                    createSettings("weavers_broom")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LAVENDER_BALL = registerBlock("lavender_ball",
            new FlowerBlock(
                    StatusEffects.SPEED,
                    3.00F,
                    createSettings("lavender_ball")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block DOG_ROSE_BUSH = registerBlock("dog_rose_bush",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.30F,
                    createSettings("dog_rose_bush")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block GIANT_PASSIFLORA_INCARNATA = registerBlockNoItem("giant_passiflora_incarnata",
            new WearableFlowerBlock(
                    StatusEffects.NIGHT_VISION,
                    3.00F,
                    createSettings("giant_passiflora_incarnata")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block GIANT_PASSIFLORA_CAERULEA = registerBlockNoItem("giant_passiflora_caerulea",
            new WearableFlowerBlock(
                    StatusEffects.NIGHT_VISION,
                    3.00F,
                    createSettings("giant_passiflora_caerulea")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block DARK_WILD_GRASS = registerBlock("dark_wild_grass",
            new FlowerBlock(
                    StatusEffects.WEAVING,
                    0.35F,
                    createSettings("dark_wild_grass")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_DARK_WILD_GRASS = registerBlockNoItem("potted_dark_wild_grass",
            new FlowerPotBlock(DARK_WILD_GRASS,
                    createSettings("potted_dark_wild_grass")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LIGHT_WILD_GRASS = registerBlock("light_wild_grass",
            new FlowerBlock(
                    StatusEffects.WEAVING,
                    0.35F,
                    createSettings("light_wild_grass")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_LIGHT_WILD_GRASS = registerBlockNoItem("potted_light_wild_grass",
            new FlowerPotBlock(LIGHT_WILD_GRASS,
                    createSettings("potted_light_wild_grass")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block TALLER_GRASS = registerBlock("taller_grass",
            new TallPlantBlock(
                    createSettings("taller_grass")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block TALL_WHITE_PAMPAS_GRASS = registerBlock("tall_white_pampas_grass",
            new TallPlantBlock(
                    createSettings("tall_white_pampas_grass")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block WHITE_PAMPAS_GRASS = registerBlock("white_pampas_grass",
            new FlowerBlock(
                    StatusEffects.WEAVING,
                    0.35F,
                    createSettings("white_pampas_grass")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block PINK_VIOLA_TRICOLOR = registerBlock("pink_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("pink_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_PINK_VIOLA_TRICOLOR = registerBlockNoItem("potted_pink_viola_tricolor",
            new FlowerPotBlock(PINK_VIOLA_TRICOLOR,
                    createSettings("potted_pink_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block INDIGO_WHITE_VIOLA_TRICOLOR = registerBlock("indigo_white_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("indigo_white_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_INDIGO_WHITE_VIOLA_TRICOLOR = registerBlockNoItem("potted_indigo_white_viola_tricolor",
            new FlowerPotBlock(INDIGO_WHITE_VIOLA_TRICOLOR,
                    createSettings("potted_indigo_white_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block WHITE_VIOLA_TRICOLOR = registerBlock("white_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("white_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_WHITE_VIOLA_TRICOLOR = registerBlockNoItem("potted_white_viola_tricolor",
            new FlowerPotBlock(WHITE_VIOLA_TRICOLOR,
                    createSettings("potted_white_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block HONEY_VIOLA_TRICOLOR = registerBlock("honey_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("honey_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_HONEY_VIOLA_TRICOLOR = registerBlockNoItem("potted_honey_viola_tricolor",
            new FlowerPotBlock(HONEY_VIOLA_TRICOLOR,
                    createSettings("potted_honey_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block YELLOW_VIOLA_TRICOLOR = registerBlock("yellow_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("yellow_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_YELLOW_VIOLA_TRICOLOR = registerBlockNoItem("potted_yellow_viola_tricolor",
            new FlowerPotBlock(YELLOW_VIOLA_TRICOLOR,
                    createSettings("potted_yellow_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PURPLE_VIOLA_TRICOLOR = registerBlock("purple_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("purple_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_PURPLE_VIOLA_TRICOLOR = registerBlockNoItem("potted_purple_viola_tricolor",
            new FlowerPotBlock(PURPLE_VIOLA_TRICOLOR,
                    createSettings("potted_purple_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PURPLE_CROWN_VIOLA_TRICOLOR = registerBlock("purple_crown_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("purple_crown_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_PURPLE_CROWN_VIOLA_TRICOLOR = registerBlockNoItem("potted_purple_crown_viola_tricolor",
            new FlowerPotBlock(PURPLE_CROWN_VIOLA_TRICOLOR,
                    createSettings("potted_purple_crown_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block VIOLA_TRICOLOR = registerBlock("viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_VIOLA_TRICOLOR = registerBlockNoItem("potted_viola_tricolor",
            new FlowerPotBlock(VIOLA_TRICOLOR,
                    createSettings("potted_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PEARL_VIOLET_VIOLA_TRICOLOR = registerBlock("pearl_violet_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("pearl_violet_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_PEARL_VIOLET_VIOLA_TRICOLOR = registerBlockNoItem("potted_pearl_violet_viola_tricolor",
            new FlowerPotBlock(PEARL_VIOLET_VIOLA_TRICOLOR,
                    createSettings("potted_pearl_violet_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block HONEY_VIOLET_VIOLA_TRICOLOR = registerBlock("honey_violet_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("honey_violet_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_HONEY_VIOLET_VIOLA_TRICOLOR = registerBlockNoItem("potted_honey_violet_viola_tricolor",
            new FlowerPotBlock(HONEY_VIOLET_VIOLA_TRICOLOR,
                    createSettings("potted_honey_violet_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LIGHT_PINK_VIOLA_TRICOLOR = registerBlock("light_pink_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("light_pink_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_LIGHT_PINK_VIOLA_TRICOLOR = registerBlockNoItem("potted_light_pink_viola_tricolor",
            new FlowerPotBlock(LIGHT_PINK_VIOLA_TRICOLOR,
                    createSettings("potted_light_pink_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LIGHT_BLUE_VIOLA_TRICOLOR = registerBlock("light_blue_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("light_blue_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_LIGHT_BLUE_VIOLA_TRICOLOR = registerBlockNoItem("potted_light_blue_viola_tricolor",
            new FlowerPotBlock(LIGHT_BLUE_VIOLA_TRICOLOR,
                    createSettings("potted_light_blue_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLUE_VIOLA_TRICOLOR = registerBlock("blue_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("blue_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_BLUE_VIOLA_TRICOLOR = registerBlockNoItem("potted_blue_viola_tricolor",
            new FlowerPotBlock(BLUE_VIOLA_TRICOLOR,
                    createSettings("potted_blue_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block COBALT_VIOLA_TRICOLOR = registerBlock("cobalt_viola_tricolor",
            new FlowerBlock(
                    StatusEffects.REGENERATION,
                    0.10F,
                    createSettings("cobalt_viola_tricolor")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_COBALT_VIOLA_TRICOLOR = registerBlockNoItem("potted_cobalt_viola_tricolor",
            new FlowerPotBlock(COBALT_VIOLA_TRICOLOR,
                    createSettings("potted_cobalt_viola_tricolor")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block HOT_PINK_HYACINTH = registerBlock("hot_pink_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("hot_pink_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block CORAL_HYACINTH = registerBlock("coral_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("coral_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block YELLOW_HYACINTH = registerBlock("yellow_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("yellow_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLUE_HYACINTH = registerBlock("blue_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("blue_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PURPLE_HYACINTH = registerBlock("purple_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("purple_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block INDIGO_HYACINTH = registerBlock("indigo_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("indigo_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PINK_HYACINTH = registerBlock("pink_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("pink_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LIGHT_PINK_HYACINTH = registerBlock("light_pink_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("light_pink_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block WHITE_HYACINTH = registerBlock("white_hyacinth",
            new FlowerBlock(
                    StatusEffects.JUMP_BOOST,
                    1.00F,
                    createSettings("white_hyacinth")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block BLUE_STARS = registerBlock("blue_stars",
            new FlowerBlock(
                    StatusEffects.WATER_BREATHING,
                    2.00F,
                    createSettings("blue_stars")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_BLUE_STARS = registerBlockNoItem("potted_blue_stars",
            new FlowerPotBlock(BLUE_STARS,
                    createSettings("potted_blue_stars")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block LAVENDER_BLUE_WALL_IRIS = registerBlock("lavender_blue_wall_iris",
            new FlowerBlock(
                    StatusEffects.LEVITATION,
                    8.00F,
                    createSettings("lavender_blue_wall_iris")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_LAVENDER_BLUE_WALL_IRIS = registerBlockNoItem("potted_lavender_blue_wall_iris",
            new FlowerPotBlock(LAVENDER_BLUE_WALL_IRIS,
                    createSettings("potted_lavender_blue_wall_iris")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block WHITE_WALL_IRIS = registerBlock("white_wall_iris",
            new FlowerBlock(
                    StatusEffects.LEVITATION,
                    8.00F,
                    createSettings("white_wall_iris")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_WHITE_WALL_IRIS = registerBlockNoItem("potted_white_wall_iris",
            new FlowerPotBlock(WHITE_WALL_IRIS,
                    createSettings("potted_white_wall_iris")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLUE_LILAC_WALL_IRIS = registerBlock("blue_lilac_wall_iris",
            new FlowerBlock(
                    StatusEffects.LEVITATION,
                    8.00F,
                    createSettings("blue_lilac_wall_iris")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_BLUE_LILAC_WALL_IRIS = registerBlockNoItem("potted_blue_lilac_wall_iris",
            new FlowerPotBlock(BLUE_LILAC_WALL_IRIS,
                    createSettings("potted_blue_lilac_wall_iris")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PURPLE_BLUE_WALL_IRIS = registerBlock("purple_blue_wall_iris",
            new FlowerBlock(
                    StatusEffects.LEVITATION,
                    8.00F,
                    createSettings("purple_blue_wall_iris")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_PURPLE_BLUE_WALL_IRIS = registerBlockNoItem("potted_purple_blue_wall_iris",
            new FlowerPotBlock(PURPLE_BLUE_WALL_IRIS,
                    createSettings("potted_purple_blue_wall_iris")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block SKY_BLUE_WALL_IRIS = registerBlock("sky_blue_wall_iris",
            new FlowerBlock(
                    StatusEffects.LEVITATION,
                    8.00F,
                    createSettings("sky_blue_wall_iris")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_SKY_BLUE_WALL_IRIS = registerBlockNoItem("potted_sky_blue_wall_iris",
            new FlowerPotBlock(SKY_BLUE_WALL_IRIS,
                    createSettings("potted_sky_blue_wall_iris")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLUISH_VIOLET_WALL_IRIS = registerBlock("bluish_violet_wall_iris",
            new FlowerBlock(
                    StatusEffects.LEVITATION,
                    8.00F,
                    createSettings("bluish_violet_wall_iris")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_BLUISH_VIOLET_WALL_IRIS = registerBlockNoItem("potted_bluish_violet_wall_iris",
            new FlowerPotBlock(BLUISH_VIOLET_WALL_IRIS,
                    createSettings("potted_bluish_violet_wall_iris")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLANKET_FLOWER = registerBlock("blanket_flower",
            new FlowerBlock(
                    StatusEffects.FIRE_RESISTANCE,
                    2.00F,
                    createSettings("blanket_flower")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_BLANKET_FLOWER = registerBlockNoItem("potted_blanket_flower",
            new FlowerPotBlock(BLANKET_FLOWER,
                    createSettings("potted_blanket_flower")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block RED_BLANKET_FLOWER = registerBlock("red_blanket_flower",
            new FlowerBlock(
                    StatusEffects.FIRE_RESISTANCE,
                    2.00F,
                    createSettings("red_blanket_flower")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_RED_BLANKET_FLOWER = registerBlockNoItem("potted_red_blanket_flower",
            new FlowerPotBlock(RED_BLANKET_FLOWER,
                    createSettings("potted_red_blanket_flower")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block RED_NEMESIA = registerBlock("red_nemesia",
            new FlowerBlock(
                    StatusEffects.INSTANT_HEALTH,
                    0.30F,
                    createSettings("red_nemesia")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block WHITE_DAFFODIL = registerBlock("white_daffodil",
            new FlowerBlock(
                    StatusEffects.SLOWNESS,
                    0.30F,
                    createSettings("white_daffodil")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_WHITE_DAFFODIL = registerBlockNoItem("potted_white_daffodil",
            new FlowerPotBlock(WHITE_DAFFODIL,
                    createSettings("potted_white_daffodil")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block YELLOW_DAFFODIL = registerBlock("yellow_daffodil",
            new FlowerBlock(
                    StatusEffects.SLOWNESS,
                    0.30F,
                    createSettings("yellow_daffodil")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_YELLOW_DAFFODIL = registerBlockNoItem("potted_yellow_daffodil",
            new FlowerPotBlock(YELLOW_DAFFODIL,
                    createSettings("potted_yellow_daffodil")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PINK_DAFFODIL = registerBlock("pink_daffodil",
            new FlowerBlock(
                    StatusEffects.SLOWNESS,
                    0.30F,
                    createSettings("pink_daffodil")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_PINK_DAFFODIL = registerBlockNoItem("potted_pink_daffodil",
            new FlowerPotBlock(PINK_DAFFODIL,
                    createSettings("potted_pink_daffodil")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block STAR_JASMINE = registerBlock("star_jasmine",
            new GlowLichenBlock(
                    createSettings("star_jasmine")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block BASKET_OF_GOLD = registerBlock("basket_of_gold",
            new GlowLichenBlock(
                    createSettings("basket_of_gold")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block JAPANESE_QUINCE = registerBlock("japanese_quince",
            new GlowLichenBlock(
                    createSettings("japanese_quince")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block VIRGINIA_CREEPER = registerBlock("virginia_creeper",
            new VineBlock(
                    createSettings("virginia_creeper")
                            .mapColor(MapColor.DARK_GREEN)
                            .replaceable()
                            .noCollision()
                            .ticksRandomly()
                            .strength(0.2F)
                            .sounds(BlockSoundGroup.VINE)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block FLOWERING_OXYRIA = registerBlock("flowering_oxyria",
            new DeadBushBlock(
                    createSettings("flowering_oxyria")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block OXYRIA = registerBlock("oxyria",
            new DeadBushBlock(
                    createSettings("oxyria")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block EUPHORBIA_X_MARTINI = registerBlock("euphorbia_x_martini",
            new DeadBushBlock(
                    createSettings("euphorbia_x_martini")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block EMPETRUM = registerBlock("empetrum",
            new DeadBushBlock(
                    createSettings("empetrum")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block SILVER_VASE = registerBlock("silver_vase",
            new DeadBushBlock(
                    createSettings("silver_vase")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block WILD_COSMOS_AND_BACHELOR_BUTTONS = registerBlock("wild_cosmos_and_bachelor_buttons",
            new FlowerbedBlock(
                    createSettings("wild_cosmos_and_bachelor_buttons")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .sounds(BlockSoundGroup.PINK_PETALS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block LUMINESCENT_BRIAR = registerBlock("luminescent_briar",
            new SeagrassBlock(
                    createSettings("luminescent_briar")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .luminance(state -> 8)
            )
    );
    public static final Block WHITE_LOTUS_FLOWER = registerBlockNoItem("white_lotus_flower",
            new LilyPadBlock(
                    createSettings("white_lotus_flower")
                            .mapColor(MapColor.DARK_GREEN)
                            .breakInstantly()
                            .sounds(BlockSoundGroup.LILY_PAD)
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PINK_LOTUS_FLOWER = registerBlockNoItem("pink_lotus_flower",
            new LilyPadBlock(
                    createSettings("pink_lotus_flower")
                            .mapColor(MapColor.DARK_GREEN)
                            .breakInstantly()
                            .sounds(BlockSoundGroup.LILY_PAD)
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block DUCKWEEDS = registerBlockNoItem("duckweeds",
            new LilyPadBlock(
                    createSettings("duckweeds")
                            .mapColor(MapColor.DARK_GREEN)
                            .breakInstantly()
                            .sounds(BlockSoundGroup.MUD)
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .noCollision()
            )
    );
    public static final Block HUMMINGBIRD_FUCHSIA = registerBlock("hummingbird_fuchsia",
            new HangingRootsBlock(
                    createSettings("hummingbird_fuchsia")
                            .mapColor(MapColor.DARK_GREEN)
                            .replaceable()
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.HANGING_ROOTS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block ASIAN_BLEEDING_HEART = registerBlock("asian_bleeding_heart",
            new HangingRootsBlock(
                    createSettings("asian_bleeding_heart")
                            .mapColor(MapColor.DARK_GREEN)
                            .replaceable()
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.HANGING_ROOTS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block ROUGH_COBBLESTONE_BRICKS = registerBlock("rough_cobblestone_bricks",
            new Block(
                    createSettings("rough_cobblestone_bricks")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
                            .sounds(BlockSoundGroup.PACKED_MUD)
            )
    );
    public static final Block ROUGH_COBBLESTONE_BRICK_STAIRS = registerBlock("rough_cobblestone_brick_stairs",
            new StairsBlock(
                    ModBlocks.ROUGH_COBBLESTONE_BRICKS.getDefaultState(),
                    createSettings("rough_cobblestone_brick_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
                            .sounds(BlockSoundGroup.PACKED_MUD)
            )
    );
    public static final Block ROUGH_COBBLESTONE_BRICK_SLAB = registerBlock("rough_cobblestone_brick_slab",
            new SlabBlock(
                    createSettings("rough_cobblestone_brick_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
                            .sounds(BlockSoundGroup.PACKED_MUD)
            )
    );
    public static final Block COBBLESTONE_BRICKS = registerBlock("cobblestone_bricks",
            new Block(
                    createSettings("cobblestone_bricks")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block COBBLESTONE_BRICK_STAIRS = registerBlock("cobblestone_brick_stairs",
            new StairsBlock(
                    ModBlocks.COBBLESTONE_BRICKS.getDefaultState(),
                    createSettings("cobblestone_brick_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block COBBLESTONE_BRICK_SLAB = registerBlock("cobblestone_brick_slab",
            new SlabBlock(
                    createSettings("cobblestone_brick_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BOXWOOD = registerBlock("boxwood",
            new BoxwoodBlock(
                    createSettings("boxwood")
                            .mapColor(MapColor.LIME)
                            .strength(0.5F, 3.0F)
                            .sounds(BlockSoundGroup.AZALEA_LEAVES)
                            .nonOpaque()
            )
    );

    public static final Block FANCY_BOXWOOD_POT = registerBlock("fancy_boxwood_pot"
            , createFancyFlowerPot_BOX(Blocks.AIR, "fancy_boxwood_pot"));
    public static final Block FANCY_POTTED_BOXWOOD = registerBlockNoItem("fancy_potted_boxwood"
            , createFancyFlowerPot_BOX(ModBlocks.BOXWOOD, "fancy_potted_boxwood"));

    public static final Block POTTED_BOXWOOD = registerBlockNoItem("potted_boxwood",
            new FlowerPotBlock(BOXWOOD,
                    createSettings("potted_boxwood")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block COBBLESTONE_BRICK_WALL = registerBlock("cobblestone_brick_wall",
            new WallBlock(
                    createSettings("cobblestone_brick_wall")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE = registerBlock("peridotite",
            new Block(
                    createSettings("peridotite")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_STAIRS = registerBlock("peridotite_stairs",
            new StairsBlock(
                    ModBlocks.PERIDOTITE.getDefaultState(),
                    createSettings("peridotite_stairs")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_SLAB = registerBlock("peridotite_slab",
            new SlabBlock(
                    createSettings("peridotite_slab")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_WALL = registerBlock("peridotite_wall",
            new WallBlock(
                    createSettings("peridotite_wall")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_BRICKS = registerBlock("peridotite_bricks",
            new Block(
                    createSettings("peridotite_bricks")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_BRICK_STAIRS = registerBlock("peridotite_brick_stairs",
            new StairsBlock(
                    ModBlocks.PERIDOTITE_BRICKS.getDefaultState(),
                    createSettings("peridotite_brick_stairs")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_BRICK_SLAB = registerBlock("peridotite_brick_slab",
            new SlabBlock(
                    createSettings("peridotite_brick_slab")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PERIDOTITE = registerBlock("polished_peridotite",
            new Block(
                    createSettings("polished_peridotite")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PERIDOTITE_STAIRS = registerBlock("polished_peridotite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_PERIDOTITE.getDefaultState(),
                    createSettings("polished_peridotite_stairs")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PERIDOTITE_SLAB = registerBlock("polished_peridotite_slab",
            new SlabBlock(
                    createSettings("polished_peridotite_slab")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_TILES = registerBlock("peridotite_tiles",
            new Block(
                    createSettings("peridotite_tiles")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_TILE_STAIRS = registerBlock("peridotite_tile_stairs",
            new StairsBlock(
                    ModBlocks.PERIDOTITE_TILES.getDefaultState(),
                    createSettings("peridotite_tile_stairs")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );    public static final Block PERIDOTITE_TILE_SLAB = registerBlock("peridotite_tile_slab",
            new SlabBlock(
                    createSettings("peridotite_tile_slab")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block COBBLESTONE_PATH = registerBlock("cobblestone_path",
            new GrassBlock(createSettings("cobblestone_path")
                    .mapColor(MapColor.STONE_GRAY)
                    .strength(0.6F)
                    .sounds(BlockSoundGroup.GRAVEL)
            )
    );
    public static final Block CHISELED_OAK_PLANKS = registerBlock("chiseled_oak_planks",
            new Block(
                    createSettings("chiseled_oak_planks")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_SPRUCE_PLANKS = registerBlock("chiseled_spruce_planks",
            new Block(
                    createSettings("chiseled_spruce_planks")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_BIRCH_PLANKS = registerBlock("chiseled_birch_planks",
            new Block(
                    createSettings("chiseled_birch_planks")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_JUNGLE_PLANKS = registerBlock("chiseled_jungle_planks",
            new Block(
                    createSettings("chiseled_jungle_planks")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_ACACIA_PLANKS = registerBlock("chiseled_acacia_planks",
            new GrateBlock(
                    createSettings("chiseled_acacia_planks")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_CHERRY_PLANKS = registerBlock("chiseled_cherry_planks",
            new Block(
                    createSettings("chiseled_cherry_planks")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_DARK_OAK_PLANKS = registerBlock("chiseled_dark_oak_planks",
            new Block(
                    createSettings("chiseled_dark_oak_planks")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_MANGROVE_PLANKS = registerBlock("chiseled_mangrove_planks",
            new Block(
                    createSettings("chiseled_mangrove_planks")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_BAMBOO_PLANKS = registerBlock("chiseled_bamboo_planks",
            new GrateBlock(
                    createSettings("chiseled_bamboo_planks")
                            .mapColor(MapColor.YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_CRIMSON_PLANKS = registerBlock("chiseled_crimson_planks",
            new Block(
                    createSettings("chiseled_crimson_planks")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_WARPED_PLANKS = registerBlock("chiseled_warped_planks",
            new Block(
                    createSettings("chiseled_warped_planks")
                            .mapColor(MapColor.DARK_AQUA)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_SUGAR_MAPLE_PLANKS = registerBlock("chiseled_sugar_maple_planks",
            new Block(
                    createSettings("chiseled_sugar_maple_planks")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_WHITE_PINE_PLANKS = registerBlock("chiseled_white_pine_planks",
            new Block(
                    createSettings("chiseled_white_pine_planks")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_YEW_PLANKS = registerBlock("chiseled_yew_planks",
            new Block(
                    createSettings("chiseled_yew_planks")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ACACIA_FENCING = registerBlock("acacia_fencing",
            new FenceWithSpikesBlock(
                    createSettings("acacia_fencing")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block BAMBOO_FENCING = registerBlock("bamboo_fencing",
            new FenceWithSpikesBlock(
                    createSettings("bamboo_fencing")
                            .mapColor(MapColor.YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block BIRCH_FENCING = registerBlock("birch_fencing",
            new FenceWithSpikesBlock(
                    createSettings("birch_fencing")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block CHERRY_FENCING = registerBlock("cherry_fencing",
            new FenceWithSpikesBlock(
                    createSettings("cherry_fencing")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block CRIMSON_FENCING = registerBlock("crimson_fencing",
            new FenceWithSpikesBlock(
                    createSettings("crimson_fencing")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block DARK_OAK_FENCING = registerBlock("dark_oak_fencing",
            new FenceWithSpikesBlock(
                    createSettings("dark_oak_fencing")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block JUNGLE_FENCING = registerBlock("jungle_fencing",
            new FenceWithSpikesBlock(
                    createSettings("jungle_fencing")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block MANGROVE_FENCING = registerBlock("mangrove_fencing",
            new FenceWithSpikesBlock(
                    createSettings("mangrove_fencing")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block OAK_FENCING = registerBlock("oak_fencing",
            new FenceWithSpikesBlock(
                    createSettings("oak_fencing")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block SPRUCE_FENCING = registerBlock("spruce_fencing",
            new FenceWithSpikesBlock(
                    createSettings("spruce_fencing")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block WARPED_FENCING = registerBlock("warped_fencing",
            new FenceWithSpikesBlock(
                    createSettings("warped_fencing")
                            .mapColor(MapColor.DARK_AQUA)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block SUGAR_MAPLE_FENCING = registerBlock("sugar_maple_fencing",
            new FenceWithSpikesBlock(
                    createSettings("sugar_maple_fencing")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block WHITE_PINE_FENCING = registerBlock("white_pine_fencing",
            new FenceWithSpikesBlock(
                    createSettings("white_pine_fencing")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block YEW_FENCING = registerBlock("yew_fencing",
            new FenceWithSpikesBlock(
                    createSettings("yew_fencing")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block CHERT = registerBlock("chert",
            new Block(
                    createSettings("chert")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHERT_STAIRS = registerBlock("chert_stairs",
            new StairsBlock(
                    ModBlocks.CHERT.getDefaultState(),
                    createSettings("chert_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHERT_SLAB = registerBlock("chert_slab",
            new SlabBlock(
                    createSettings("chert_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHERT_WALL = registerBlock("chert_wall",
            new WallBlock(
                    createSettings("chert_wall")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHERT = registerBlock("polished_chert",
            new Block(
                    createSettings("polished_chert")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHERT_STAIRS = registerBlock("polished_chert_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_CHERT.getDefaultState(),
                    createSettings("polished_chert_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHERT_SLAB = registerBlock("polished_chert_slab",
            new SlabBlock(
                    createSettings("polished_chert_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHERT_WALL = registerBlock("polished_chert_wall",
            new WallBlock(
                    createSettings("polished_chert_wall")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GNEISS = registerBlock("gneiss",
            new Block(
                    createSettings("gneiss")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DARK_GNEISS_BRICKS = registerBlock("dark_gneiss_bricks",
            new Block(
                    createSettings("dark_gneiss_bricks")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DARK_GNEISS_BRICK_STAIRS = registerBlock("dark_gneiss_brick_stairs",
            new StairsBlock(
                    ModBlocks.DARK_GNEISS_BRICKS.getDefaultState(),
                    createSettings("dark_gneiss_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DARK_GNEISS_BRICK_SLAB = registerBlock("dark_gneiss_brick_slab",
            new SlabBlock(
                    createSettings("dark_gneiss_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DARK_GNEISS_BRICK_WALL = registerBlock("dark_gneiss_brick_wall",
            new WallBlock(
                    createSettings("dark_gneiss_brick_wall")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DARK_POLISHED_GNEISS = registerBlock("dark_polished_gneiss",
            new Block(
                    createSettings("dark_polished_gneiss")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DARK_POLISHED_GNEISS_STAIRS = registerBlock("dark_polished_gneiss_stairs",
            new StairsBlock(
                    ModBlocks.DARK_POLISHED_GNEISS.getDefaultState(),
                    createSettings("dark_polished_gneiss_stairs")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DARK_POLISHED_GNEISS_SLAB = registerBlock("dark_polished_gneiss_slab",
            new SlabBlock(
                    createSettings("dark_polished_gneiss_slab")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GNEISS_BRICKS = registerBlock("light_gneiss_bricks",
            new Block(
                    createSettings("light_gneiss_bricks")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GNEISS_BRICK_STAIRS = registerBlock("light_gneiss_brick_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_GNEISS_BRICKS.getDefaultState(),
                    createSettings("light_gneiss_brick_stairs")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GNEISS_BRICK_SLAB = registerBlock("light_gneiss_brick_slab",
            new SlabBlock(
                    createSettings("light_gneiss_brick_slab")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GNEISS_BRICK_WALL = registerBlock("light_gneiss_brick_wall",
            new WallBlock(
                    createSettings("light_gneiss_brick_wall")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_POLISHED_GNEISS = registerBlock("light_polished_gneiss",
            new Block(
                    createSettings("light_polished_gneiss")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_POLISHED_GNEISS_STAIRS = registerBlock("light_polished_gneiss_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_POLISHED_GNEISS.getDefaultState(),
                    createSettings("light_polished_gneiss_stairs")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_POLISHED_GNEISS_SLAB = registerBlock("light_polished_gneiss_slab",
            new SlabBlock(
                    createSettings("light_polished_gneiss_slab")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_GNEISS_BRICKS = registerBlock("pink_gneiss_bricks",
            new Block(
                    createSettings("pink_gneiss_bricks")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_GNEISS_BRICK_STAIRS = registerBlock("pink_gneiss_brick_stairs",
            new StairsBlock(
                    ModBlocks.PINK_GNEISS_BRICKS.getDefaultState(),
                    createSettings("pink_gneiss_brick_stairs")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_GNEISS_BRICK_SLAB = registerBlock("pink_gneiss_brick_slab",
            new SlabBlock(
                    createSettings("pink_gneiss_brick_slab")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_GNEISS_BRICK_WALL = registerBlock("pink_gneiss_brick_wall",
            new WallBlock(
                    createSettings("pink_gneiss_brick_wall")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_POLISHED_GNEISS = registerBlock("pink_polished_gneiss",
            new Block(
                    createSettings("pink_polished_gneiss")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_POLISHED_GNEISS_STAIRS = registerBlock("pink_polished_gneiss_stairs",
            new StairsBlock(
                    ModBlocks.PINK_POLISHED_GNEISS.getDefaultState(),
                    createSettings("pink_polished_gneiss_stairs")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_POLISHED_GNEISS_SLAB = registerBlock("pink_polished_gneiss_slab",
            new SlabBlock(
                    createSettings("pink_polished_gneiss_slab")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GYPSUM_ALABASTER = registerBlock("gypsum_alabaster",
            new Block(
                    createSettings("gypsum_alabaster")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GYPSUM_ALABASTER_STAIRS = registerBlock("gypsum_alabaster_stairs",
            new StairsBlock(
                    ModBlocks.GYPSUM_ALABASTER.getDefaultState(),
                    createSettings("gypsum_alabaster_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GYPSUM_ALABASTER_SLAB = registerBlock("gypsum_alabaster_slab",
            new SlabBlock(
                    createSettings("gypsum_alabaster_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GYPSUM_ALABASTER_WALL = registerBlock("gypsum_alabaster_wall",
            new WallBlock(
                    createSettings("gypsum_alabaster_wall")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GYPSUM_ALABASTER = registerBlock("polished_gypsum_alabaster",
            new Block(
                    createSettings("polished_gypsum_alabaster")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GYPSUM_ALABASTER_STAIRS = registerBlock("polished_gypsum_alabaster_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_GYPSUM_ALABASTER.getDefaultState(),
                    createSettings("polished_gypsum_alabaster_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GYPSUM_ALABASTER_SLAB = registerBlock("polished_gypsum_alabaster_slab",
            new SlabBlock(
                    createSettings("polished_gypsum_alabaster_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_GYPSUM_ALABASTER = registerBlock("smooth_gypsum_alabaster",
            new Block(
                    createSettings("smooth_gypsum_alabaster")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_GYPSUM_ALABASTER_STAIRS = registerBlock("smooth_gypsum_alabaster_stairs",
            new StairsBlock(
                    ModBlocks.SMOOTH_GYPSUM_ALABASTER.getDefaultState(),
                    createSettings("smooth_gypsum_alabaster_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_GYPSUM_ALABASTER_SLAB = registerBlock("smooth_gypsum_alabaster_slab",
            new SlabBlock(
                    createSettings("smooth_gypsum_alabaster_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SATIN_SPAR_GYPSUM = registerBlock("satin_spar_gypsum",
            new Block(
                    createSettings("satin_spar_gypsum")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .requiresTool()
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SATIN_SPAR_GYPSUM_CRYSTAL = registerBlock("satin_spar_gypsum_crystal",
            new AmethystClusterBlock(5.0F,3.0F,
                    createSettings("satin_spar_gypsum_crystal")
                            .mapColor(MapColor.OFF_WHITE)
                            .requiresTool()
                            .nonOpaque()
                            .sounds(BlockSoundGroup.POINTED_DRIPSTONE)
                            .strength(1.0F, 6.0F)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block ANCIENT_CLAY = registerBlock("ancient_clay",
            new Block(
                    createSettings("ancient_clay")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .sounds(BlockSoundGroup.PACKED_MUD)
                            .strength(0.6F)
            )
    );
    public static final Block MOSSY_ANCIENT_CLAY = registerBlock("mossy_ancient_clay",
            new Block(
                    createSettings("mossy_ancient_clay")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .sounds(BlockSoundGroup.PACKED_MUD)
                            .strength(0.6F)
            )
    );
    public static final Block VERY_MOSSY_ANCIENT_CLAY = registerBlock("very_mossy_ancient_clay",
            new Block(
                    createSettings("very_mossy_ancient_clay")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .sounds(BlockSoundGroup.PACKED_MUD)
                            .strength(0.6F)
            )
    );
    public static final Block ANDESITE_BRICKS = registerBlock("andesite_bricks",
            new Block(
                    createSettings("andesite_bricks")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANDESITE_BRICK_STAIRS = registerBlock("andesite_brick_stairs",
            new StairsBlock(
                    ModBlocks.ANDESITE_BRICKS.getDefaultState(),
                    createSettings("andesite_brick_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANDESITE_BRICK_SLAB = registerBlock("andesite_brick_slab",
            new SlabBlock(
                    createSettings("andesite_brick_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANDESITE_BRICK_WALL = registerBlock("andesite_brick_wall",
            new WallBlock(
                    createSettings("andesite_brick_wall")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHISELED_ANDESITE_BRICKS = registerBlock("chiseled_andesite_bricks",
            new Block(
                    createSettings("chiseled_andesite_bricks")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHISELED_ANDESITE = registerBlock("chiseled_andesite",
            new Block(
                    createSettings("chiseled_andesite")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUESCHIST = registerBlock("blueschist",
            new Block(
                    createSettings("blueschist")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUESCHIST_STAIRS = registerBlock("blueschist_stairs",
            new StairsBlock(
                    ModBlocks.BLUESCHIST.getDefaultState(),
                    createSettings("blueschist_stairs")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUESCHIST_SLAB = registerBlock("blueschist_slab",
            new SlabBlock(
                    createSettings("blueschist_slab")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUESCHIST_WALL = registerBlock("blueschist_wall",
            new WallBlock(
                    createSettings("blueschist_wall")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BLUESCHIST = registerBlock("polished_blueschist",
            new Block(
                    createSettings("polished_blueschist")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BLUESCHIST_STAIRS = registerBlock("polished_blueschist_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_BLUESCHIST.getDefaultState(),
                    createSettings("polished_blueschist_stairs")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BLUESCHIST_SLAB = registerBlock("polished_blueschist_slab",
            new SlabBlock(
                    createSettings("polished_blueschist_slab")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHISELED_BLUESCHIST = registerBlock("chiseled_blueschist",
            new Block(
                    createSettings("chiseled_blueschist")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OLIVINE = registerBlock("olivine",
            new Block(
                    createSettings("olivine")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OLIVINE_STAIRS = registerBlock("olivine_stairs",
            new StairsBlock(
                    ModBlocks.OLIVINE.getDefaultState(),
                    createSettings("olivine_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OLIVINE_SLAB = registerBlock("olivine_slab",
            new SlabBlock(
                    createSettings("olivine_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OLIVINE_WALL = registerBlock("olivine_wall",
            new WallBlock(
                    createSettings("olivine_wall")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_OLIVINE = registerBlock("polished_olivine",
            new Block(
                    createSettings("polished_olivine")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_OLIVINE_STAIRS = registerBlock("polished_olivine_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_OLIVINE.getDefaultState(),
                    createSettings("polished_olivine_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_OLIVINE_SLAB = registerBlock("polished_olivine_slab",
            new SlabBlock(
                    createSettings("polished_olivine_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OLIVINE_TILES = registerBlock("olivine_tiles",
            new Block(
                    createSettings("olivine_tiles")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OLIVINE_TILE_STAIRS = registerBlock("olivine_tile_stairs",
            new StairsBlock(
                    ModBlocks.OLIVINE_TILES.getDefaultState(),
                    createSettings("olivine_tile_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OLIVINE_TILE_SLAB = registerBlock("olivine_tile_slab",
            new SlabBlock(
                    createSettings("olivine_tile_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_OLIVINE_TILES = registerBlock("small_olivine_tiles",
            new Block(
                    createSettings("small_olivine_tiles")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_OLIVINE_TILE_STAIRS = registerBlock("small_olivine_tile_stairs",
            new StairsBlock(
                    ModBlocks.SMALL_OLIVINE_TILES.getDefaultState(),
                    createSettings("small_olivine_tile_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_OLIVINE_TILE_SLAB = registerBlock("small_olivine_tile_slab",
            new SlabBlock(
                    createSettings("small_olivine_tile_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR = registerBlock("potassium_feldspar",
            new Block(
                    createSettings("potassium_feldspar")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_POTASSIUM_FELDSPAR = registerBlock("polished_potassium_feldspar",
            new Block(
                    createSettings("polished_potassium_feldspar")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_POTASSIUM_FELDSPAR_STAIRS = registerBlock("polished_potassium_feldspar_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_POTASSIUM_FELDSPAR.getDefaultState(),
                    createSettings("polished_potassium_feldspar_stairs")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_POTASSIUM_FELDSPAR_SLAB = registerBlock("polished_potassium_feldspar_slab",
            new SlabBlock(
                    createSettings("polished_potassium_feldspar_slab")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR_BRICKS = registerBlock("potassium_feldspar_bricks",
            new Block(
                    createSettings("potassium_feldspar_bricks")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR_BRICK_STAIRS = registerBlock("potassium_feldspar_brick_stairs",
            new StairsBlock(
                    ModBlocks.POTASSIUM_FELDSPAR_BRICKS.getDefaultState(),
                    createSettings("potassium_feldspar_brick_stairs")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR_BRICK_SLAB = registerBlock("potassium_feldspar_brick_slab",
            new SlabBlock(
                    createSettings("potassium_feldspar_brick_slab")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR_BRICK_WALL = registerBlock("potassium_feldspar_brick_wall",
            new WallBlock(
                    createSettings("potassium_feldspar_brick_wall")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR_TILES = registerBlock("potassium_feldspar_tiles",
            new Block(
                    createSettings("potassium_feldspar_tiles")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR_TILE_STAIRS = registerBlock("potassium_feldspar_tile_stairs",
            new StairsBlock(
                    ModBlocks.POTASSIUM_FELDSPAR_TILES.getDefaultState(),
                    createSettings("potassium_feldspar_tile_stairs")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POTASSIUM_FELDSPAR_TILE_SLAB = registerBlock("potassium_feldspar_tile_slab",
            new SlabBlock(
                    createSettings("potassium_feldspar_tile_slab")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block STRAW_BLOCK = registerBlock("straw_block",
            new TranslucentBlock(
                    createSettings("straw_block")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BANJO)
                            .sounds(BlockSoundGroup.GRASS)
                            .strength(0.5F)
            )
    );
    public static final Block HARZBURGITE = registerBlock("harzburgite",
            new Block(
                    createSettings("harzburgite")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARZBURGITE_STAIRS = registerBlock("harzburgite_stairs",
            new StairsBlock(
                    ModBlocks.HARZBURGITE.getDefaultState(),
                    createSettings("harzburgite_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARZBURGITE_SLAB = registerBlock("harzburgite_slab",
            new SlabBlock(
                    createSettings("harzburgite_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HARZBURGITE = registerBlock("polished_harzburgite",
            new Block(
                    createSettings("polished_harzburgite")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HARZBURGITE_STAIRS = registerBlock("polished_harzburgite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_HARZBURGITE.getDefaultState(),
                    createSettings("polished_harzburgite_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HARZBURGITE_SLAB = registerBlock("polished_harzburgite_slab",
            new SlabBlock(
                    createSettings("polished_harzburgite_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARZBURGITE_BRICKS = registerBlock("harzburgite_bricks",
            new Block(
                    createSettings("harzburgite_bricks")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARZBURGITE_BRICK_STAIRS = registerBlock("harzburgite_brick_stairs",
            new StairsBlock(
                    ModBlocks.HARZBURGITE_BRICKS.getDefaultState(),
                    createSettings("harzburgite_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARZBURGITE_BRICK_SLAB = registerBlock("harzburgite_brick_slab",
            new SlabBlock(
                    createSettings("harzburgite_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARZBURGITE_BRICK_WALL = registerBlock("harzburgite_brick_wall",
            new WallBlock(
                    createSettings("harzburgite_brick_wall")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE = registerBlock("orthopyroxene",
            new Block(
                    createSettings("orthopyroxene")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE_STAIRS = registerBlock("orthopyroxene_stairs",
            new StairsBlock(
                    ModBlocks.ORTHOPYROXENE.getDefaultState(),
                    createSettings("orthopyroxene_stairs")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE_SLAB = registerBlock("orthopyroxene_slab",
            new SlabBlock(
                    createSettings("orthopyroxene_slab")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE_WALL = registerBlock("orthopyroxene_wall",
            new WallBlock(
                    createSettings("orthopyroxene_wall")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ORTHOPYROXENE = registerBlock("polished_orthopyroxene",
            new Block(
                    createSettings("polished_orthopyroxene")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ORTHOPYROXENE_STAIRS = registerBlock("polished_orthopyroxene_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_ORTHOPYROXENE.getDefaultState(),
                    createSettings("polished_orthopyroxene_stairs")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ORTHOPYROXENE_SLAB = registerBlock("polished_orthopyroxene_slab",
            new SlabBlock(
                    createSettings("polished_orthopyroxene_slab")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_ORTHOPYROXENE = registerBlock("smooth_orthopyroxene",
            new Block(
                    createSettings("smooth_orthopyroxene")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_ORTHOPYROXENE_STAIRS = registerBlock("smooth_orthopyroxene_stairs",
            new StairsBlock(
                    ModBlocks.SMOOTH_ORTHOPYROXENE.getDefaultState(),
                    createSettings("smooth_orthopyroxene_stairs")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_ORTHOPYROXENE_SLAB = registerBlock("smooth_orthopyroxene_slab",
            new SlabBlock(
                    createSettings("smooth_orthopyroxene_slab")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE_BRICKS = registerBlock("orthopyroxene_bricks",
            new Block(
                    createSettings("orthopyroxene_bricks")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE_BRICK_STAIRS = registerBlock("orthopyroxene_brick_stairs",
            new StairsBlock(
                    ModBlocks.ORTHOPYROXENE_BRICKS.getDefaultState(),
                    createSettings("orthopyroxene_brick_stairs")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE_BRICK_SLAB = registerBlock("orthopyroxene_brick_slab",
            new SlabBlock(
                    createSettings("orthopyroxene_brick_slab")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOPYROXENE_BRICK_WALL = registerBlock("orthopyroxene_brick_wall",
            new WallBlock(
                    createSettings("orthopyroxene_brick_wall")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_DRIPSTONE = registerBlock("polished_dripstone",
            new Block(
                    createSettings("polished_dripstone")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_DRIPSTONE_STAIRS = registerBlock("polished_dripstone_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_DRIPSTONE.getDefaultState(),
                    createSettings("polished_dripstone_stairs")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_DRIPSTONE_SLAB = registerBlock("polished_dripstone_slab",
            new SlabBlock(
                    createSettings("polished_dripstone_slab")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DRIPSTONE_TILES = registerBlock("dripstone_tiles",
            new Block(
                    createSettings("dripstone_tiles")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DRIPSTONE_TILE_STAIRS = registerBlock("dripstone_tile_stairs",
            new StairsBlock(
                    ModBlocks.DRIPSTONE_TILES.getDefaultState(),
                    createSettings("dripstone_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DRIPSTONE_TILE_SLAB = registerBlock("dripstone_tile_slab",
            new SlabBlock(
                    createSettings("dripstone_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DRIPSTONE_BRICKS = registerBlock("dripstone_bricks",
            new Block(
                    createSettings("dripstone_bricks")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DRIPSTONE_BRICK_STAIRS = registerBlock("dripstone_brick_stairs",
            new StairsBlock(
                    ModBlocks.DRIPSTONE_BRICKS.getDefaultState(),
                    createSettings("dripstone_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DRIPSTONE_BRICK_SLAB = registerBlock("dripstone_brick_slab",
            new SlabBlock(
                    createSettings("dripstone_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DRIPSTONE_BRICK_WALL = registerBlock("dripstone_brick_wall",
            new WallBlock(
                    createSettings("dripstone_brick_wall")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DRIPSTONE_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block LIGHT_SHALE = registerBlock("light_shale",
            new Block(
                    createSettings("light_shale")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block LIGHT_SHALE_ROCKS = registerBlock("light_shale_rocks",
            new CarpetBlock(
                    createSettings("light_shale_rocks")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .strength(0.5F)
                            .nonOpaque()
            )
    );
    public static final Block DARK_SHALE = registerBlock("dark_shale",
            new Block(
                    createSettings("dark_shale")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DARK_SHALE_ROCKS = registerBlock("dark_shale_rocks",
            new CarpetBlock(
                    createSettings("dark_shale_rocks")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .strength(0.5F)
                            .nonOpaque()
            )
    );
    public static final Block OIL_SHALE = registerBlock("oil_shale",
            new Block(
                    createSettings("oil_shale")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block OIL_SHALE_ROCKS = registerBlock("oil_shale_rocks",
            new CarpetBlock(
                    createSettings("oil_shale_rocks")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .strength(0.5F)
                            .nonOpaque()
            )
    );
    public static final Block MIXED_SHALE = registerBlock("mixed_shale",
            new Block(
                    createSettings("mixed_shale")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ALBITE_FELDSPAR = registerBlock("albite_feldspar",
            new Block(
                    createSettings("albite_feldspar")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ALBITE_FELDSPAR_STAIRS = registerBlock("albite_feldspar_stairs",
            new StairsBlock(
                    ModBlocks.ALBITE_FELDSPAR.getDefaultState(),
                    createSettings("albite_feldspar_stairs")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ALBITE_FELDSPAR_SLAB = registerBlock("albite_feldspar_slab",
            new SlabBlock(
                    createSettings("albite_feldspar_slab")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ALBITE_FELDSPAR_WALL = registerBlock("albite_feldspar_wall",
            new WallBlock(
                    createSettings("albite_feldspar_wall")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ALBITE_FELDSPAR = registerBlock("polished_albite_feldspar",
            new Block(
                    createSettings("polished_albite_feldspar")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ALBITE_FELDSPAR_STAIRS = registerBlock("polished_albite_feldspar_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_ALBITE_FELDSPAR.getDefaultState(),
                    createSettings("polished_albite_feldspar_stairs")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ALBITE_FELDSPAR_SLAB = registerBlock("polished_albite_feldspar_slab",
            new SlabBlock(
                    createSettings("polished_albite_feldspar_slab")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ALBITE_FELDSPAR_TILES = registerBlock("albite_feldspar_tiles",
            new Block(
                    createSettings("albite_feldspar_tiles")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ALBITE_FELDSPAR_TILE_STAIRS = registerBlock("albite_feldspar_tile_stairs",
            new StairsBlock(
                    ModBlocks.ALBITE_FELDSPAR_TILES.getDefaultState(),
                    createSettings("albite_feldspar_tile_stairs")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ALBITE_FELDSPAR_TILE_SLAB = registerBlock("albite_feldspar_tile_slab",
            new SlabBlock(
                    createSettings("albite_feldspar_tile_slab")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GIANT_PINECONE_BLOCK = registerBlock("giant_pinecone_block",
            new GlazedTerracottaBlock(
                    createSettings("giant_pinecone_block")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .sounds(BlockSoundGroup.WOOD)
                            .strength(2.0F, 3.0F)
                            .burnable()
            )
    );
    public static final Block GIANT_PINECONE_STAIRS = registerBlock("giant_pinecone_stairs",
            new StairsBlock(
                    ModBlocks.GIANT_PINECONE_BLOCK.getDefaultState(),
                    createSettings("giant_pinecone_stairs")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .sounds(BlockSoundGroup.WOOD)
                            .strength(2.0F, 3.0F)
                            .burnable()
            )
    );
    public static final Block GIANT_PINECONE_PEDUNCLE = registerBlock("giant_pinecone_peduncle",
            new PillarBlock(
                    createSettings("giant_pinecone_peduncle")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .sounds(BlockSoundGroup.WOOD)
                            .strength(2.0F, 3.0F)
                            .burnable()
            )
    );
    public static final Block PILE_OF_WOOD = registerBlock("pile_of_wood",
            new PillarBlock(
                    createSettings("pile_of_wood")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .sounds(BlockSoundGroup.WOOD)
                            .strength(2.0F, 3.0F)
                            .burnable()
            )
    );
    public static final Block STRIPPED_PILE_OF_WOOD = registerBlock("stripped_pile_of_wood",
            new PillarBlock(
                    createSettings("stripped_pile_of_wood")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .sounds(BlockSoundGroup.WOOD)
                            .strength(2.0F, 3.0F)
                            .burnable()
            )
    );
    public static final Block JADE_ORE = registerBlock("jade_ore",
            new ExperienceDroppingBlock(
                    UniformIntProvider.create(1, 3),
                    createSettings("jade_ore")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(3.0F, 3.0F)
            )
    );
    public static final Block JADE_BLOCK = registerBlock("jade_block",
            new Block(
                    createSettings("jade_block")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block JADE_BLOCK_STAIRS = registerBlock("jade_block_stairs",
            new StairsBlock(
                    ModBlocks.JADE_BLOCK.getDefaultState(),
                    createSettings("jade_block_stairs")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block JADE_BLOCK_SLAB = registerBlock("jade_block_slab",
            new SlabBlock(
                    createSettings("jade_block_slab")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block JADE_BLOCK_WALL = registerBlock("jade_block_wall",
            new WallBlock(
                    createSettings("jade_block_wall")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_JADE = registerBlock("polished_jade",
            new Block(
                    createSettings("polished_jade")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_JADE_STAIRS = registerBlock("polished_jade_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_JADE.getDefaultState(),
                    createSettings("polished_jade_stairs")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_JADE_SLAB = registerBlock("polished_jade_slab",
            new SlabBlock(
                    createSettings("polished_jade_slab")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block JADE_TILES = registerBlock("jade_tiles",
            new Block(
                    createSettings("jade_tiles")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block JADE_TILE_STAIRS = registerBlock("jade_tile_stairs",
            new StairsBlock(
                    ModBlocks.JADE_TILES.getDefaultState(),
                    createSettings("jade_tile_stairs")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block JADE_TILE_SLAB = registerBlock("jade_tile_slab",
            new SlabBlock(
                    createSettings("jade_tile_slab")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block CRACKED_JADE_TILES = registerBlock("cracked_jade_tiles",
            new Block(
                    createSettings("cracked_jade_tiles")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block CHISELED_JADE = registerBlock("chiseled_jade",
            new Block(
                    createSettings("chiseled_jade")
                            .mapColor(MapColor.TEAL)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ANORTHITE_FELDSPAR = registerBlock("anorthite_feldspar",
            new Block(
                    createSettings("anorthite_feldspar")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ANORTHITE_FELDSPAR = registerBlock("polished_anorthite_feldspar",
            new Block(
                    createSettings("polished_anorthite_feldspar")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ANORTHITE_FELDSPAR_STAIRS = registerBlock("polished_anorthite_feldspar_stairs",
            new StairsBlock(
                    ModBlocks.ANORTHITE_FELDSPAR.getDefaultState(),
                    createSettings("polished_anorthite_feldspar_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ANORTHITE_FELDSPAR_SLAB = registerBlock("polished_anorthite_feldspar_slab",
            new SlabBlock(
                    createSettings("polished_anorthite_feldspar_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANORTHITE_FELDSPAR_BRICKS = registerBlock("anorthite_feldspar_bricks",
            new Block(
                    createSettings("anorthite_feldspar_bricks")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANORTHITE_FELDSPAR_BRICK_STAIRS = registerBlock("anorthite_feldspar_brick_stairs",
            new StairsBlock(
                    ModBlocks.ANORTHITE_FELDSPAR_BRICKS.getDefaultState(),
                    createSettings("anorthite_feldspar_brick_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANORTHITE_FELDSPAR_BRICK_SLAB = registerBlock("anorthite_feldspar_brick_slab",
            new SlabBlock(
                    createSettings("anorthite_feldspar_brick_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANORTHITE_FELDSPAR_BRICK_WALL = registerBlock("anorthite_feldspar_brick_wall",
            new WallBlock(
                    createSettings("anorthite_feldspar_brick_wall")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOSSY_ANORTHITE_FELDSPAR_BRICKS = registerBlock("mossy_anorthite_feldspar_bricks",
            new Block(
                    createSettings("mossy_anorthite_feldspar_bricks")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOSSY_ANORTHITE_FELDSPAR_BRICK_STAIRS = registerBlock("mossy_anorthite_feldspar_brick_stairs",
            new StairsBlock(
                    ModBlocks.MOSSY_ANORTHITE_FELDSPAR_BRICKS.getDefaultState(),
                    createSettings("mossy_anorthite_feldspar_brick_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOSSY_ANORTHITE_FELDSPAR_BRICK_SLAB = registerBlock("mossy_anorthite_feldspar_brick_slab",
            new SlabBlock(
                    createSettings("mossy_anorthite_feldspar_brick_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOSSY_ANORTHITE_FELDSPAR_BRICK_WALL = registerBlock("mossy_anorthite_feldspar_brick_wall",
            new WallBlock(
                    createSettings("mossy_anorthite_feldspar_brick_wall")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANORTHITE_FELDSPAR_ROCKS = registerBlock("anorthite_feldspar_rocks",
            new CarpetBlock(
                    createSettings("anorthite_feldspar_rocks")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .strength(0.5F)
                            .nonOpaque()
            )
    );
    public static final Block TEPHRITE = registerBlock("tephrite",
            new Block(
                    createSettings("tephrite")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TEPHRITE_STAIRS = registerBlock("tephrite_stairs",
            new StairsBlock(
                    ModBlocks.TEPHRITE.getDefaultState(),
                    createSettings("tephrite_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TEPHRITE_SLAB = registerBlock("tephrite_slab",
            new SlabBlock(
                    createSettings("tephrite_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TEPHRITE = registerBlock("polished_tephrite",
            new Block(
                    createSettings("polished_tephrite")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TEPHRITE_STAIRS = registerBlock("polished_tephrite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_TEPHRITE.getDefaultState(),
                    createSettings("polished_tephrite_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TEPHRITE_SLAB = registerBlock("polished_tephrite_slab",
            new SlabBlock(
                    createSettings("polished_tephrite_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TEPHRITE_WALL = registerBlock("polished_tephrite_wall",
            new WallBlock(
                    createSettings("polished_tephrite_wall")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ARKOSE = registerBlock("arkose",
            new Block(
                    createSettings("arkose")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ARKOSE_STAIRS = registerBlock("arkose_stairs",
            new StairsBlock(
                    ModBlocks.ARKOSE.getDefaultState(),
                    createSettings("arkose_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ARKOSE_SLAB = registerBlock("arkose_slab",
            new SlabBlock(
                    createSettings("arkose_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ARKOSE_BRICKS = registerBlock("arkose_bricks",
            new Block(
                    createSettings("arkose_bricks")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ARKOSE_BRICK_STAIRS = registerBlock("arkose_brick_stairs",
            new StairsBlock(
                    ModBlocks.ARKOSE_BRICKS.getDefaultState(),
                    createSettings("arkose_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ARKOSE_BRICK_SLAB = registerBlock("arkose_brick_slab",
            new SlabBlock(
                    createSettings("arkose_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ARKOSE_BRICK_WALL = registerBlock("arkose_brick_wall",
            new WallBlock(
                    createSettings("arkose_brick_wall")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_ARKOSE = registerBlock("polished_arkose",
            new Block(
                    createSettings("polished_arkose")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ARKOSE_STAIRS = registerBlock("polished_arkose_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_ARKOSE.getDefaultState(),
                    createSettings("polished_arkose_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ARKOSE_SLAB = registerBlock("polished_arkose_slab",
            new SlabBlock(
                    createSettings("polished_arkose_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SODALITE = registerBlock("sodalite",
            new Block(
                    createSettings("sodalite")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_SODALITE = registerBlock("polished_sodalite",
            new Block(
                    createSettings("polished_sodalite")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_SODALITE_STAIRS = registerBlock("polished_sodalite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_SODALITE.getDefaultState(),
                    createSettings("polished_sodalite_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_SODALITE_SLAB = registerBlock("polished_sodalite_slab",
            new SlabBlock(
                    createSettings("polished_sodalite_slab")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SODALITE_BRICKS = registerBlock("sodalite_bricks",
            new Block(
                    createSettings("sodalite_bricks")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block SODALITE_BRICK_STAIRS = registerBlock("sodalite_brick_stairs",
            new StairsBlock(
                    ModBlocks.SODALITE_BRICKS.getDefaultState(),
                    createSettings("sodalite_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block SODALITE_BRICK_SLAB = registerBlock("sodalite_brick_slab",
            new SlabBlock(
                    createSettings("sodalite_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block SODALITE_BRICK_WALL = registerBlock("sodalite_brick_wall",
            new WallBlock(
                    createSettings("sodalite_brick_wall")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PEGMATITE = registerBlock("pegmatite",
            new Block(
                    createSettings("pegmatite")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PEGMATITE_STAIRS = registerBlock("pegmatite_stairs",
            new StairsBlock(
                    ModBlocks.PEGMATITE.getDefaultState(),
                    createSettings("pegmatite_stairs")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PEGMATITE_SLAB = registerBlock("pegmatite_slab",
            new SlabBlock(
                    createSettings("pegmatite_slab")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PEGMATITE_WALL = registerBlock("pegmatite_wall",
            new WallBlock(
                    createSettings("pegmatite_wall")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PEGMATITE = registerBlock("polished_pegmatite",
            new Block(
                    createSettings("polished_pegmatite")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_PEGMATITE_STAIRS = registerBlock("polished_pegmatite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_PEGMATITE.getDefaultState(),
                    createSettings("polished_pegmatite_stairs")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PEGMATITE_SLAB = registerBlock("polished_pegmatite_slab",
            new SlabBlock(
                    createSettings("polished_pegmatite_slab")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PEGMATITE_BRICKS = registerBlock("pegmatite_bricks",
            new Block(
                    createSettings("pegmatite_bricks")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PEGMATITE_BRICK_STAIRS = registerBlock("pegmatite_brick_stairs",
            new StairsBlock(
                    ModBlocks.PEGMATITE_BRICKS.getDefaultState(),
                    createSettings("pegmatite_brick_stairs")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PEGMATITE_BRICK_SLAB = registerBlock("pegmatite_brick_slab",
            new SlabBlock(
                    createSettings("pegmatite_brick_slab")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PEGMATITE_TILES = registerBlock("pegmatite_tiles",
            new Block(
                    createSettings("pegmatite_tiles")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PEGMATITE_TILE_STAIRS = registerBlock("pegmatite_tile_stairs",
            new StairsBlock(
                    ModBlocks.PEGMATITE_TILES.getDefaultState(),
                    createSettings("pegmatite_tile_stairs")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PEGMATITE_TILE_SLAB = registerBlock("pegmatite_tile_slab",
            new SlabBlock(
                    createSettings("pegmatite_tile_slab")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_PEGMATITE_BRICKS = registerBlock("small_pegmatite_bricks",
            new Block(
                    createSettings("small_pegmatite_bricks")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block SMALL_PEGMATITE_BRICK_STAIRS = registerBlock("small_pegmatite_brick_stairs",
            new StairsBlock(
                    ModBlocks.SMALL_PEGMATITE_BRICKS.getDefaultState(),
                    createSettings("small_pegmatite_brick_stairs")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_PEGMATITE_BRICK_SLAB = registerBlock("small_pegmatite_brick_slab",
            new SlabBlock(
                    createSettings("small_pegmatite_brick_slab")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_PEGMATITE_BRICK_WALL = registerBlock("small_pegmatite_brick_wall",
            new WallBlock(
                    createSettings("small_pegmatite_brick_wall")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block THULITE = registerBlock("thulite",
            new Block(
                    createSettings("thulite")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block THULITE_STAIRS = registerBlock("thulite_stairs",
            new StairsBlock(
                    ModBlocks.THULITE.getDefaultState(),
                    createSettings("thulite_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block THULITE_SLAB = registerBlock("thulite_slab",
            new SlabBlock(
                    createSettings("thulite_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block THULITE_WALL = registerBlock("thulite_wall",
            new WallBlock(
                    createSettings("thulite_wall")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_THULITE = registerBlock("polished_thulite",
            new Block(
                    createSettings("polished_thulite")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_THULITE_STAIRS = registerBlock("polished_thulite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_THULITE.getDefaultState(),
                    createSettings("polished_thulite_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_THULITE_SLAB = registerBlock("polished_thulite_slab",
            new SlabBlock(
                    createSettings("polished_thulite_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block THULITE_BRICKS = registerBlock("thulite_bricks",
            new Block(
                    createSettings("thulite_bricks")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block THULITE_BRICK_STAIRS = registerBlock("thulite_brick_stairs",
            new StairsBlock(
                    ModBlocks.THULITE_BRICKS.getDefaultState(),
                    createSettings("thulite_brick_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block THULITE_BRICK_SLAB = registerBlock("thulite_brick_slab",
            new SlabBlock(
                    createSettings("thulite_brick_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAPAKIVI = registerBlock("rapakivi",
            new Block(
                    createSettings("rapakivi")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block RAPAKIVI_STAIRS = registerBlock("rapakivi_stairs",
            new StairsBlock(
                    ModBlocks.RAPAKIVI.getDefaultState(),
                    createSettings("rapakivi_stairs")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAPAKIVI_SLAB = registerBlock("rapakivi_slab",
            new SlabBlock(
                    createSettings("rapakivi_slab")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAPAKIVI_WALL = registerBlock("rapakivi_wall",
            new WallBlock(
                    createSettings("rapakivi_wall")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RAPAKIVI = registerBlock("polished_rapakivi",
            new Block(
                    createSettings("polished_rapakivi")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_RAPAKIVI_STAIRS = registerBlock("polished_rapakivi_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_RAPAKIVI.getDefaultState(),
                    createSettings("polished_rapakivi_stairs")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RAPAKIVI_SLAB = registerBlock("polished_rapakivi_slab",
            new SlabBlock(
                    createSettings("polished_rapakivi_slab")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAPAKIVI_BRICKS = registerBlock("rapakivi_bricks",
            new Block(
                    createSettings("rapakivi_bricks")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block RAPAKIVI_BRICK_STAIRS = registerBlock("rapakivi_brick_stairs",
            new StairsBlock(
                    ModBlocks.RAPAKIVI_BRICKS.getDefaultState(),
                    createSettings("rapakivi_brick_stairs")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAPAKIVI_BRICK_SLAB = registerBlock("rapakivi_brick_slab",
            new SlabBlock(
                    createSettings("rapakivi_brick_slab")
                            .mapColor(MapColor.DARK_DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ROSE_QUARTZ_ORE = registerBlock("rose_quartz_ore",
            new ExperienceDroppingBlock(
                    UniformIntProvider.create(1, 3),
                    createSettings("rose_quartz_ore")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(3.0F, 3.0F)
            )
    );
    public static final Block RAW_ROSE_QUARTZ = registerBlock("raw_rose_quartz",
            new Block(
                    createSettings("raw_rose_quartz")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block RAW_ROSE_QUARTZ_STAIRS = registerBlock("raw_rose_quartz_stairs",
            new StairsBlock(
                    ModBlocks.RAW_ROSE_QUARTZ.getDefaultState(),
                    createSettings("raw_rose_quartz_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_ROSE_QUARTZ_SLAB = registerBlock("raw_rose_quartz_slab",
            new SlabBlock(
                    createSettings("raw_rose_quartz_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_ROSE_QUARTZ_WALL = registerBlock("raw_rose_quartz_wall",
            new WallBlock(
                    createSettings("raw_rose_quartz_wall")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ROSE_QUARTZ = registerBlock("polished_rose_quartz",
            new Block(
                    createSettings("polished_rose_quartz")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_ROSE_QUARTZ_STAIRS = registerBlock("polished_rose_quartz_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_ROSE_QUARTZ.getDefaultState(),
                    createSettings("polished_rose_quartz_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ROSE_QUARTZ_SLAB = registerBlock("polished_rose_quartz_slab",
            new SlabBlock(
                    createSettings("polished_rose_quartz_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LATERITE_SOIL = registerBlock("laterite_soil",
            new ColoredFallingBlock(
                    new ColorCode(11098145),
                    createSettings("laterite_soil")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.SNARE)
                            .strength(0.5F)
                            .sounds(BlockSoundGroup.SAND)
            )
    );
    public static final Block LATERITE_ROCK = registerBlock("laterite_rock",
            new Block(
                    createSettings("laterite_rock")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block LATERITE_ROCK_STAIRS = registerBlock("laterite_rock_stairs",
            new StairsBlock(
                    ModBlocks.LATERITE_ROCK.getDefaultState(),
                    createSettings("laterite_rock_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LATERITE_ROCK_SLAB = registerBlock("laterite_rock_slab",
            new SlabBlock(
                    createSettings("laterite_rock_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LATERITE_ROCK_WALL = registerBlock("laterite_rock_wall",
            new WallBlock(
                    createSettings("laterite_rock_wall")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_LATERITE_ROCK = registerBlock("polished_laterite_rock",
            new Block(
                    createSettings("polished_laterite_rock")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_LATERITE_ROCK_STAIRS = registerBlock("polished_laterite_rock_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_LATERITE_ROCK.getDefaultState(),
                    createSettings("polished_laterite_rock_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_LATERITE_ROCK_SLAB = registerBlock("polished_laterite_rock_slab",
            new SlabBlock(
                    createSettings("polished_laterite_rock_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DUMORTIERITE = registerBlock("dumortierite",
            new Block(
                    createSettings("dumortierite")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_DUMORTIERITE = registerBlock("polished_dumortierite",
            new Block(
                    createSettings("polished_dumortierite")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_DUMORTIERITE_STAIRS = registerBlock("polished_dumortierite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_DUMORTIERITE.getDefaultState(),
                    createSettings("polished_dumortierite_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_DUMORTIERITE_SLAB = registerBlock("polished_dumortierite_slab",
            new SlabBlock(
                    createSettings("polished_dumortierite_slab")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_DUMORTIERITE_WALL = registerBlock("polished_dumortierite_wall",
            new WallBlock(
                    createSettings("polished_dumortierite_wall")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_DUMORTIERITE = registerBlock("smooth_dumortierite",
            new Block(
                    createSettings("smooth_dumortierite")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block SMOOTH_DUMORTIERITE_STAIRS = registerBlock("smooth_dumortierite_stairs",
            new StairsBlock(
                    ModBlocks.SMOOTH_DUMORTIERITE.getDefaultState(),
                    createSettings("smooth_dumortierite_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_DUMORTIERITE_SLAB = registerBlock("smooth_dumortierite_slab",
            new SlabBlock(
                    createSettings("smooth_dumortierite_slab")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DUMORTIERITE_QUARTZ = registerBlock("dumortierite_quartz",
            new DeadCoralBlock(
                    createSettings("dumortierite_quartz")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.GLASS)
                            .requiresTool()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .strength(1.5F, 6.0F)
                            .dynamicBounds()
            )
    );
    public static final Block GREENSCHIST = registerBlock("greenschist",
            new Block(
                    createSettings("greenschist")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREENSCHIST_STAIRS = registerBlock("greenschist_stairs",
            new StairsBlock(
                    ModBlocks.GREENSCHIST.getDefaultState(),
                    createSettings("greenschist_stairs")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREENSCHIST_SLAB = registerBlock("greenschist_slab",
            new SlabBlock(
                    createSettings("greenschist_slab")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREENSCHIST_WALL = registerBlock("greenschist_wall",
            new WallBlock(
                    createSettings("greenschist_wall")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GREENSCHIST = registerBlock("polished_greenschist",
            new Block(
                    createSettings("polished_greenschist")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GREENSCHIST_STAIRS = registerBlock("polished_greenschist_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_GREENSCHIST.getDefaultState(),
                    createSettings("polished_greenschist_stairs")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GREENSCHIST_SLAB = registerBlock("polished_greenschist_slab",
            new SlabBlock(
                    createSettings("polished_greenschist_slab")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHISELED_GREENSCHIST = registerBlock("chiseled_greenschist",
            new Block(
                    createSettings("chiseled_greenschist")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SUGAR_MAPLE_LOG = registerBlock("sugar_maple_log",
            new PillarBlock(
                    createSettings("sugar_maple_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.OAK_TAN : MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_WOOD = registerBlock("sugar_maple_wood",
            new PillarBlock(
                    createSettings("sugar_maple_wood")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_SUGAR_MAPLE_LOG = registerBlock("stripped_sugar_maple_log",
            new PillarBlock(
                    createSettings("stripped_sugar_maple_log")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_SUGAR_MAPLE_WOOD = registerBlock("stripped_sugar_maple_wood",
            new PillarBlock(
                    createSettings("stripped_sugar_maple_wood")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_PLANKS = registerBlock("sugar_maple_planks",
            new Block(
                    createSettings("sugar_maple_planks")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_STAIRS = registerBlock("sugar_maple_stairs",
            new StairsBlock(
                    ModBlocks.SUGAR_MAPLE_PLANKS.getDefaultState(),
                    createSettings("sugar_maple_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_SLAB = registerBlock("sugar_maple_slab",
            new SlabBlock(
                    createSettings("sugar_maple_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_FENCE = registerBlock("sugar_maple_fence",
            new FenceBlock(
                    createSettings("sugar_maple_fence")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_FENCE_GATE = registerBlock("sugar_maple_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("sugar_maple_fence_gate")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_DOOR = registerBlock("sugar_maple_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("sugar_maple_door")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block SUGAR_MAPLE_TRAPDOOR = registerBlock("sugar_maple_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("sugar_maple_trapdoor")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block SUGAR_MAPLE_PRESSURE_PLATE = registerBlock("sugar_maple_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("sugar_maple_pressure_plate")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block SUGAR_MAPLE_BUTTON = registerBlock("sugar_maple_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("sugar_maple_button")
                            .mapColor(MapColor.OAK_TAN)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block SUGAR_MAPLE_LEAVES = registerBlock("sugar_maple_leaves",
            new LeavesBlock(
                    createSettings("sugar_maple_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block SUGAR_MAPLE_SAPLING = registerBlock("sugar_maple_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.SUGAR_MAPLE,
                    createSettings("sugar_maple_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_SUGAR_MAPLE_SAPLING = registerBlockNoItem("potted_sugar_maple_sapling",
            new FlowerPotBlock(SUGAR_MAPLE_SAPLING,
                    createSettings("potted_sugar_maple_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );

    public static final Block CHAROITE_ORE = registerBlock("charoite_ore",
            new ExperienceDroppingBlock(
                    UniformIntProvider.create(1, 3),
                    createSettings("charoite_ore")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(3.0F, 3.0F)
            )
    );
    public static final Block CHAROITE_BLOCK = registerBlock("charoite_block",
            new Block(
                    createSettings("charoite_block")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block CHAROITE_STAIRS = registerBlock("charoite_stairs",
            new StairsBlock(
                    ModBlocks.CHAROITE_BLOCK.getDefaultState(),
                    createSettings("charoite_stairs")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHAROITE_SLAB = registerBlock("charoite_slab",
            new SlabBlock(
                    createSettings("charoite_slab")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHAROITE_WALL = registerBlock("charoite_wall",
            new WallBlock(
                    createSettings("charoite_wall")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHAROITE = registerBlock("polished_charoite",
            new Block(
                    createSettings("polished_charoite")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_CHAROITE_STAIRS = registerBlock("polished_charoite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_CHAROITE.getDefaultState(),
                    createSettings("polished_charoite_stairs")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHAROITE_SLAB = registerBlock("polished_charoite_slab",
            new SlabBlock(
                    createSettings("polished_charoite_slab")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE = registerBlock("rhyolite",
            new Block(
                    createSettings("rhyolite")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_STAIRS = registerBlock("rhyolite_stairs",
            new StairsBlock(
                    ModBlocks.RHYOLITE.getDefaultState(),
                    createSettings("rhyolite_stairs")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_SLAB = registerBlock("rhyolite_slab",
            new SlabBlock(
                    createSettings("rhyolite_slab")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_BRICKS = registerBlock("rhyolite_bricks",
            new Block(
                    createSettings("rhyolite_bricks")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_BRICK_STAIRS = registerBlock("rhyolite_brick_stairs",
            new StairsBlock(
                    ModBlocks.RHYOLITE_BRICKS.getDefaultState(),
                    createSettings("rhyolite_brick_stairs")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_BRICK_SLAB = registerBlock("rhyolite_brick_slab",
            new SlabBlock(
                    createSettings("rhyolite_brick_slab")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_BRICK_WALL = registerBlock("rhyolite_brick_wall",
            new WallBlock(
                    createSettings("rhyolite_brick_wall")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RHYOLITE = registerBlock("polished_rhyolite",
            new Block(
                    createSettings("polished_rhyolite")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RHYOLITE_STAIRS = registerBlock("polished_rhyolite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_RHYOLITE.getDefaultState(),
                    createSettings("polished_rhyolite_stairs")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RHYOLITE_SLAB = registerBlock("polished_rhyolite_slab",
            new SlabBlock(
                    createSettings("polished_rhyolite_slab")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_TILES = registerBlock("rhyolite_tiles",
            new Block(
                    createSettings("rhyolite_tiles")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RHYOLITE_TILE_STAIRS = registerBlock("rhyolite_tile_stairs",
            new StairsBlock(
                    ModBlocks.RHYOLITE_TILES.getDefaultState(),
                    createSettings("rhyolite_tile_stairs")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );    public static final Block RHYOLITE_TILE_SLAB = registerBlock("rhyolite_tile_slab",
            new SlabBlock(
                    createSettings("rhyolite_tile_slab")
                            .mapColor(MapColor.DULL_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );

    public static final Block WHITE_PINE_LOG = registerBlock("white_pine_log",
            new PillarBlock(
                    createSettings("white_pine_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.PALE_YELLOW : MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_WOOD = registerBlock("white_pine_wood",
            new PillarBlock(
                    createSettings("white_pine_wood")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_WHITE_PINE_LOG = registerBlock("stripped_white_pine_log",
            new PillarBlock(
                    createSettings("stripped_white_pine_log")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_WHITE_PINE_WOOD = registerBlock("stripped_white_pine_wood",
            new PillarBlock(
                    createSettings("stripped_white_pine_wood")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_PLANKS = registerBlock("white_pine_planks",
            new Block(
                    createSettings("white_pine_planks")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_STAIRS = registerBlock("white_pine_stairs",
            new StairsBlock(
                    ModBlocks.WHITE_PINE_PLANKS.getDefaultState(),
                    createSettings("white_pine_stairs")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_SLAB = registerBlock("white_pine_slab",
            new SlabBlock(
                    createSettings("white_pine_slab")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_FENCE = registerBlock("white_pine_fence",
            new FenceBlock(
                    createSettings("white_pine_fence")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_FENCE_GATE = registerBlock("white_pine_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("white_pine_fence_gate")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_DOOR = registerBlock("white_pine_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("white_pine_door")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block WHITE_PINE_TRAPDOOR = registerBlock("white_pine_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("white_pine_trapdoor")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block WHITE_PINE_PRESSURE_PLATE = registerBlock("white_pine_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("white_pine_pressure_plate")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block WHITE_PINE_BUTTON = registerBlock("white_pine_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("white_pine_button")
                            .mapColor(MapColor.PALE_YELLOW)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block WHITE_PINE_LEAVES = registerBlock("white_pine_leaves",
            new LeavesBlock(
                    createSettings("white_pine_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block WHITE_PINE_SAPLING = registerBlock("white_pine_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.WHITE_PINE,
                    createSettings("white_pine_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_WHITE_PINE_SAPLING = registerBlockNoItem("potted_white_pine_sapling",
            new FlowerPotBlock(WHITE_PINE_SAPLING,
                    createSettings("potted_white_pine_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block ORNATE_PICTURE_WINDOW = registerBlock("ornate_picture_window",
            new PictureWindowBlock(
                    createSettings("ornate_picture_window")
                            .instrument(NoteBlockInstrument.HAT)
                            .strength(0.3F)
                            .sounds(BlockSoundGroup.GLASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::never)
                            .solidBlock(Blocks::never)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
            )
    );
    public static final Block SIMPLE_PICTURE_WINDOW = registerBlock("simple_picture_window",
            new PictureWindowBlock(
                    createSettings("simple_picture_window")
                            .instrument(NoteBlockInstrument.HAT)
                            .strength(0.3F)
                            .sounds(BlockSoundGroup.GLASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::never)
                            .solidBlock(Blocks::never)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
            )
    );
    public static final Block LARGE_PICTURE_WINDOW_BOTTOM = registerBlock("large_picture_window_bottom",
            new PictureWindowBlock(
                    createSettings("large_picture_window_bottom")
                            .instrument(NoteBlockInstrument.HAT)
                            .strength(0.3F)
                            .sounds(BlockSoundGroup.GLASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::never)
                            .solidBlock(Blocks::never)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
            )
    );
    public static final Block LARGE_PICTURE_WINDOW_MIDDLE = registerBlock("large_picture_window_middle",
            new PictureWindowBlock(
                    createSettings("large_picture_window_middle")
                            .instrument(NoteBlockInstrument.HAT)
                            .strength(0.3F)
                            .sounds(BlockSoundGroup.GLASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::never)
                            .solidBlock(Blocks::never)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
            )
    );
    public static final Block LARGE_PICTURE_WINDOW_TOP = registerBlock("large_picture_window_top",
            new PictureWindowBlock(
                    createSettings("large_picture_window_top")
                            .instrument(NoteBlockInstrument.HAT)
                            .strength(0.3F)
                            .sounds(BlockSoundGroup.GLASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::never)
                            .solidBlock(Blocks::never)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
            )
    );
    public static final Block GLACIAL_TILL = registerBlock("glacial_till",
            new ColoredFallingBlock(
                    new ColorCode(-8356741),
                    createSettings("glacial_till")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.SNARE)
                            .strength(0.5F)
                            .sounds(BlockSoundGroup.GRAVEL)
            )
    );

    public static final Block TUFFACIOUS_CLAY = registerBlock("tuffacious_clay",
            new Block(
                    createSettings("tuffacious_clay")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .sounds(BlockSoundGroup.GRAVEL)
                            .strength(0.6F)
            )
    );
    public static final Block TUFFACIOUS_CLAY_BRICKS = registerBlock("tuffacious_clay_bricks",
            new Block(
                    createSettings("tuffacious_clay_bricks")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TUFFACIOUS_CLAY_BRICK_STAIRS = registerBlock("tuffacious_clay_brick_stairs",
            new StairsBlock(
                    ModBlocks.TUFFACIOUS_CLAY_BRICKS.getDefaultState(),
                    createSettings("tuffacious_clay_brick_stairs")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TUFFACIOUS_CLAY_BRICK_SLAB = registerBlock("tuffacious_clay_brick_slab",
            new SlabBlock(
                    createSettings("tuffacious_clay_brick_slab")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TUFFACIOUS_CLAY_BRICK_WALL = registerBlock("tuffacious_clay_brick_wall",
            new WallBlock(
                    createSettings("tuffacious_clay_brick_wall")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OOLITE = registerBlock("oolite",
            new Block(
                    createSettings("oolite")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OOLITE_STAIRS = registerBlock("oolite_stairs",
            new StairsBlock(
                    ModBlocks.OOLITE.getDefaultState(),
                    createSettings("oolite_stairs")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block OOLITE_SLAB = registerBlock("oolite_slab",
            new SlabBlock(
                    createSettings("oolite_slab")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_OOLITE = registerBlock("polished_oolite",
            new Block(
                    createSettings("polished_oolite")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_OOLITE_STAIRS = registerBlock("polished_oolite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_OOLITE.getDefaultState(),
                    createSettings("polished_oolite_stairs")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_OOLITE_SLAB = registerBlock("polished_oolite_slab",
            new SlabBlock(
                    createSettings("polished_oolite_slab")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_OOLITE_WALL = registerBlock("polished_oolite_wall",
            new WallBlock(
                    createSettings("polished_oolite_wall")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PORPHYRY = registerBlock("porphyry",
            new Block(
                    createSettings("porphyry")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PORPHYRY_STAIRS = registerBlock("porphyry_stairs",
            new StairsBlock(
                    ModBlocks.PORPHYRY.getDefaultState(),
                    createSettings("porphyry_stairs")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PORPHYRY_SLAB = registerBlock("porphyry_slab",
            new SlabBlock(
                    createSettings("porphyry_slab")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PORPHYRY_BRICKS = registerBlock("porphyry_bricks",
            new Block(
                    createSettings("porphyry_bricks")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PORPHYRY_BRICK_STAIRS = registerBlock("porphyry_brick_stairs",
            new StairsBlock(
                    ModBlocks.PORPHYRY_BRICKS.getDefaultState(),
                    createSettings("porphyry_brick_stairs")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PORPHYRY_BRICK_SLAB = registerBlock("porphyry_brick_slab",
            new SlabBlock(
                    createSettings("porphyry_brick_slab")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PORPHYRY_BRICK_WALL = registerBlock("porphyry_brick_wall",
            new WallBlock(
                    createSettings("porphyry_brick_wall")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block POLISHED_PORPHYRY = registerBlock("polished_porphyry",
            new Block(
                    createSettings("polished_porphyry")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PORPHYRY_STAIRS = registerBlock("polished_porphyry_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_PORPHYRY.getDefaultState(),
                    createSettings("polished_porphyry_stairs")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PORPHYRY_SLAB = registerBlock("polished_porphyry_slab",
            new SlabBlock(
                    createSettings("polished_porphyry_slab")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LARIMAR = registerBlock("larimar",
            new Block(
                    createSettings("larimar")
                            .mapColor(MapColor.DARK_AQUA)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .strength(0.5F)
            )
    );
    public static final Block LARIMAR_STAIRS = registerBlock("larimar_stairs",
            new StairsBlock(
                    ModBlocks.LARIMAR.getDefaultState(),
                    createSettings("larimar_stairs")
                            .mapColor(MapColor.DARK_AQUA)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .strength(0.5F)
            )
    );
    public static final Block LARIMAR_SLAB = registerBlock("larimar_slab",
            new SlabBlock(
                    createSettings("larimar_slab")
                            .mapColor(MapColor.DARK_AQUA)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .strength(0.5F)
            )
    );
    public static final Block LARIMAR_WALL = registerBlock("larimar_wall",
            new WallBlock(
                    createSettings("larimar_wall")
                            .mapColor(MapColor.DARK_AQUA)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .strength(0.5F)
            )
    );
    public static final Block PIGEONITE = registerBlock("pigeonite",
            new Block(
                    createSettings("pigeonite")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PIGEONITE_STAIRS = registerBlock("pigeonite_stairs",
            new StairsBlock(
                    ModBlocks.PIGEONITE.getDefaultState(),
                    createSettings("pigeonite_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PIGEONITE_SLAB = registerBlock("pigeonite_slab",
            new SlabBlock(
                    createSettings("pigeonite_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PIGEONITE_WALL = registerBlock("pigeonite_wall",
            new WallBlock(
                    createSettings("pigeonite_wall")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PIGEONITE = registerBlock("polished_pigeonite",
            new Block(
                    createSettings("polished_pigeonite")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PIGEONITE_STAIRS = registerBlock("polished_pigeonite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_PIGEONITE.getDefaultState(),
                    createSettings("polished_pigeonite_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PIGEONITE_SLAB = registerBlock("polished_pigeonite_slab",
            new SlabBlock(
                    createSettings("polished_pigeonite_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PIGEONITE_TILES = registerBlock("pigeonite_tiles",
            new Block(
                    createSettings("pigeonite_tiles")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PIGEONITE_TILE_STAIRS = registerBlock("pigeonite_tile_stairs",
            new StairsBlock(
                    ModBlocks.PIGEONITE_TILES.getDefaultState(),
                    createSettings("pigeonite_tile_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );    public static final Block PIGEONITE_TILE_SLAB = registerBlock("pigeonite_tile_slab",
            new SlabBlock(
                    createSettings("pigeonite_tile_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YEW_LOG = registerBlock("yew_log",
            new PillarBlock(
                    createSettings("yew_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.TERRACOTTA_GRAY : MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_WOOD = registerBlock("yew_wood",
            new PillarBlock(
                    createSettings("yew_wood")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_YEW_LOG = registerBlock("stripped_yew_log",
            new PillarBlock(
                    createSettings("stripped_yew_log")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_YEW_WOOD = registerBlock("stripped_yew_wood",
            new PillarBlock(
                    createSettings("stripped_yew_wood")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_PLANKS = registerBlock("yew_planks",
            new Block(
                    createSettings("yew_planks")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_STAIRS = registerBlock("yew_stairs",
            new StairsBlock(
                    ModBlocks.YEW_PLANKS.getDefaultState(),
                    createSettings("yew_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_SLAB = registerBlock("yew_slab",
            new SlabBlock(
                    createSettings("yew_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_FENCE = registerBlock("yew_fence",
            new FenceBlock(
                    createSettings("yew_fence")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_FENCE_GATE = registerBlock("yew_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("yew_fence_gate")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_DOOR = registerBlock("yew_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("yew_door")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block YEW_TRAPDOOR = registerBlock("yew_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("yew_trapdoor")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block YEW_PRESSURE_PLATE = registerBlock("yew_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("yew_pressure_plate")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block YEW_BUTTON = registerBlock("yew_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("yew_button")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block YEW_LEAVES = registerBlock("yew_leaves",
            new LeavesBlock(
                    createSettings("yew_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block YEW_SAPLING = registerBlock("yew_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.YEW,
                    createSettings("yew_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_YEW_SAPLING = registerBlockNoItem("potted_yew_sapling",
            new FlowerPotBlock(YEW_SAPLING,
                    createSettings("potted_yew_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PEAR_LOG = registerBlock("pear_log",
            new PillarBlock(
                    createSettings("pear_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.ORANGE : MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_WOOD = registerBlock("pear_wood",
            new PillarBlock(
                    createSettings("pear_wood")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_PEAR_LOG = registerBlock("stripped_pear_log",
            new PillarBlock(
                    createSettings("stripped_pear_log")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_PEAR_WOOD = registerBlock("stripped_pear_wood",
            new PillarBlock(
                    createSettings("stripped_pear_wood")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_PLANKS = registerBlock("pear_planks",
            new Block(
                    createSettings("pear_planks")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_PEAR_PLANKS = registerBlock("chiseled_pear_planks",
            new Block(
                    createSettings("chiseled_pear_planks")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_STAIRS = registerBlock("pear_stairs",
            new StairsBlock(
                    ModBlocks.PEAR_PLANKS.getDefaultState(),
                    createSettings("pear_stairs")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_SLAB = registerBlock("pear_slab",
            new SlabBlock(
                    createSettings("pear_slab")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_FENCE = registerBlock("pear_fence",
            new FenceBlock(
                    createSettings("pear_fence")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_FENCE_GATE = registerBlock("pear_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("pear_fence_gate")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_DOOR = registerBlock("pear_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("pear_door")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block PEAR_TRAPDOOR = registerBlock("pear_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("pear_trapdoor")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block PEAR_PRESSURE_PLATE = registerBlock("pear_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("pear_pressure_plate")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block PEAR_BUTTON = registerBlock("pear_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("pear_button")
                            .mapColor(MapColor.ORANGE)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block PEAR_LEAVES = registerBlock("pear_leaves",
            new LeavesBlock(
                    createSettings("pear_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block PEAR_BEARING_LEAVES = registerBlock("pear_bearing_leaves",
            new PearBearingLeavesBlock(
                    createSettings("pear_bearing_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block PEAR_SAPLING = registerBlock("pear_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.PEAR,
                    createSettings("pear_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block GIANT_PEAR = registerBlock("giant_pear",
            new GiantPearBlock(
                    createSettings("giant_pear")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .breakInstantly()
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOD)
                            .pistonBehavior(PistonBehavior.DESTROY)

            )
    );
    public static final Block POTTED_PEAR_SAPLING = registerBlockNoItem("potted_pear_sapling",
            new FlowerPotBlock(PEAR_SAPLING,
                    createSettings("potted_pear_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PEAR_FENCING = registerBlock("pear_fencing",
            new FenceWithSpikesBlock(
                    createSettings("pear_fencing")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block MUSA_LOG = registerBlock("musa_log",
            new PillarBlock(
                    createSettings("musa_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.DARK_RED : MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_WOOD = registerBlock("musa_wood",
            new PillarBlock(
                    createSettings("musa_wood")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_MUSA_LOG = registerBlock("stripped_musa_log",
            new PillarBlock(
                    createSettings("stripped_musa_log")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_MUSA_WOOD = registerBlock("stripped_musa_wood",
            new PillarBlock(
                    createSettings("stripped_musa_wood")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_PLANKS = registerBlock("musa_planks",
            new Block(
                    createSettings("musa_planks")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_MUSA_PLANKS = registerBlock("chiseled_musa_planks",
            new Block(
                    createSettings("chiseled_musa_planks")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_STAIRS = registerBlock("musa_stairs",
            new StairsBlock(
                    ModBlocks.MUSA_PLANKS.getDefaultState(),
                    createSettings("musa_stairs")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_SLAB = registerBlock("musa_slab",
            new SlabBlock(
                    createSettings("musa_slab")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_FENCE = registerBlock("musa_fence",
            new FenceBlock(
                    createSettings("musa_fence")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_FENCE_GATE = registerBlock("musa_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("musa_fence_gate")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_DOOR = registerBlock("musa_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("musa_door")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block MUSA_TRAPDOOR = registerBlock("musa_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("musa_trapdoor")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block MUSA_PRESSURE_PLATE = registerBlock("musa_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("musa_pressure_plate")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MUSA_BUTTON = registerBlock("musa_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("musa_button")
                            .mapColor(MapColor.DARK_RED)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block MUSA_LEAVES = registerBlock("musa_leaves",
            new BananaBearingLeavesBlock(
                    createSettings("musa_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block MUSA_SAPLING = registerBlock("musa_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.MUSA,
                    createSettings("musa_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BANANA_BUNCH = registerBlock("banana_bunch",
            new BananaBunchBlock(
                    createSettings("banana_bunch")
                            .mapColor(MapColor.YELLOW)
                            .breakInstantly()
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOD)
                            .pistonBehavior(PistonBehavior.DESTROY)

            )
    );
    public static final Block POTTED_MUSA_SAPLING = registerBlockNoItem("potted_musa_sapling",
            new FlowerPotBlock(MUSA_SAPLING,
                    createSettings("potted_musa_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block MUSA_FENCING = registerBlock("musa_fencing",
            new FenceWithSpikesBlock(
                    createSettings("musa_fencing")
                            .mapColor(MapColor.DARK_RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block ORANGE_LOG = registerBlock("orange_log",
            new PillarBlock(
                    createSettings("orange_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.PALE_YELLOW : MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block LICHENOUS_ORANGE_LOG = registerBlock("lichenous_orange_log",
            new PillarBlock(
                    createSettings("lichenous_orange_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.PALE_YELLOW : MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_WOOD = registerBlock("orange_wood",
            new PillarBlock(
                    createSettings("orange_wood")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block LICHENOUS_ORANGE_WOOD = registerBlock("lichenous_orange_wood",
            new PillarBlock(
                    createSettings("lichenous_orange_wood")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_ORANGE_LOG = registerBlock("stripped_orange_log",
            new PillarBlock(
                    createSettings("stripped_orange_log")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_ORANGE_WOOD = registerBlock("stripped_orange_wood",
            new PillarBlock(
                    createSettings("stripped_orange_wood")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_PLANKS = registerBlock("orange_planks",
            new Block(
                    createSettings("orange_planks")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_ORANGE_PLANKS = registerBlock("chiseled_orange_planks",
            new Block(
                    createSettings("chiseled_orange_planks")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_STAIRS = registerBlock("orange_stairs",
            new StairsBlock(
                    ModBlocks.ORANGE_PLANKS.getDefaultState(),
                    createSettings("orange_stairs")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_SLAB = registerBlock("orange_slab",
            new SlabBlock(
                    createSettings("orange_slab")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_FENCE = registerBlock("orange_fence",
            new FenceBlock(
                    createSettings("orange_fence")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_FENCE_GATE = registerBlock("orange_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("orange_fence_gate")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_DOOR = registerBlock("orange_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("orange_door")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block ORANGE_TRAPDOOR = registerBlock("orange_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("orange_trapdoor")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block ORANGE_PRESSURE_PLATE = registerBlock("orange_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("orange_pressure_plate")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ORANGE_BUTTON = registerBlock("orange_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("orange_button")
                            .mapColor(MapColor.PALE_YELLOW)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block ORANGE_LEAVES = registerBlock("orange_leaves",
            new LeavesBlock(
                    createSettings("orange_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block ORANGE_BEARING_LEAVES = registerBlock("orange_bearing_leaves",
            new LeavesBlock(
                    createSettings("orange_bearing_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block ORANGE_SAPLING = registerBlock("orange_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.ORANGE,
                    createSettings("orange_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_ORANGE_SAPLING = registerBlockNoItem("potted_orange_sapling",
            new FlowerPotBlock(ORANGE_SAPLING,
                    createSettings("potted_orange_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block ORANGE_FENCING = registerBlock("orange_fencing",
            new FenceWithSpikesBlock(
                    createSettings("orange_fencing")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block ROWAN_LOG = registerBlock("rowan_log",
            new PillarBlock(
                    createSettings("rowan_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.PALE_GREEN : MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_WOOD = registerBlock("rowan_wood",
            new PillarBlock(
                    createSettings("rowan_wood")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_ROWAN_LOG = registerBlock("stripped_rowan_log",
            new PillarBlock(
                    createSettings("stripped_rowan_log")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_ROWAN_WOOD = registerBlock("stripped_rowan_wood",
            new PillarBlock(
                    createSettings("stripped_rowan_wood")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_PLANKS = registerBlock("rowan_planks",
            new Block(
                    createSettings("rowan_planks")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_ROWAN_PLANKS = registerBlock("chiseled_rowan_planks",
            new Block(
                    createSettings("chiseled_rowan_planks")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_STAIRS = registerBlock("rowan_stairs",
            new StairsBlock(
                    ModBlocks.ROWAN_PLANKS.getDefaultState(),
                    createSettings("rowan_stairs")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_SLAB = registerBlock("rowan_slab",
            new SlabBlock(
                    createSettings("rowan_slab")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_FENCE = registerBlock("rowan_fence",
            new FenceBlock(
                    createSettings("rowan_fence")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_FENCE_GATE = registerBlock("rowan_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("rowan_fence_gate")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_DOOR = registerBlock("rowan_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("rowan_door")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block ROWAN_TRAPDOOR = registerBlock("rowan_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("rowan_trapdoor")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block ROWAN_PRESSURE_PLATE = registerBlock("rowan_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("rowan_pressure_plate")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block ROWAN_BUTTON = registerBlock("rowan_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("rowan_button")
                            .mapColor(MapColor.PALE_GREEN)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block RED_ROWAN_LEAVES = registerBlock("red_rowan_leaves",
            new LeavesBlock(
                    createSettings("red_rowan_leaves")
                            .mapColor(MapColor.GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block RED_ROWAN_BEARING_LEAVES = registerBlock("red_rowan_bearing_leaves",
            new LeavesBlock(
                    createSettings("red_rowan_bearing_leaves")
                            .mapColor(MapColor.GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block RED_ROWAN_SAPLING = registerBlock("red_rowan_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.RED_ROWAN,
                    createSettings("red_rowan_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_RED_ROWAN_SAPLING = registerBlockNoItem("potted_red_rowan_sapling",
            new FlowerPotBlock(RED_ROWAN_SAPLING,
                    createSettings("potted_red_rowan_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block YELLOW_ROWAN_LEAVES = registerBlock("yellow_rowan_leaves",
            new LeavesBlock(
                    createSettings("yellow_rowan_leaves")
                            .mapColor(MapColor.ORANGE)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block YELLOW_ROWAN_BEARING_LEAVES = registerBlock("yellow_rowan_bearing_leaves",
            new LeavesBlock(
                    createSettings("yellow_rowan_bearing_leaves")
                            .mapColor(MapColor.ORANGE)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block YELLOW_ROWAN_SAPLING = registerBlock("yellow_rowan_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.YELLOW_ROWAN,
                    createSettings("yellow_rowan_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_YELLOW_ROWAN_SAPLING = registerBlockNoItem("potted_yellow_rowan_sapling",
            new FlowerPotBlock(YELLOW_ROWAN_SAPLING,
                    createSettings("potted_yellow_rowan_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block ROWAN_FENCING = registerBlock("rowan_fencing",
            new FenceWithSpikesBlock(
                    createSettings("rowan_fencing")
                            .mapColor(MapColor.PALE_GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block BLUE_MAHOE_LOG = registerBlock("blue_mahoe_log",
            new PillarBlock(
                    createSettings("blue_mahoe_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.LIGHT_BLUE : MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_WOOD = registerBlock("blue_mahoe_wood",
            new PillarBlock(
                    createSettings("blue_mahoe_wood")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_BLUE_MAHOE_LOG = registerBlock("stripped_blue_mahoe_log",
            new PillarBlock(
                    createSettings("stripped_blue_mahoe_log")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_BLUE_MAHOE_WOOD = registerBlock("stripped_blue_mahoe_wood",
            new PillarBlock(
                    createSettings("stripped_blue_mahoe_wood")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_PLANKS = registerBlock("blue_mahoe_planks",
            new Block(
                    createSettings("blue_mahoe_planks")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_BLUE_MAHOE_PLANKS = registerBlock("chiseled_blue_mahoe_planks",
            new Block(
                    createSettings("chiseled_blue_mahoe_planks")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_STAIRS = registerBlock("blue_mahoe_stairs",
            new StairsBlock(
                    ModBlocks.BLUE_MAHOE_PLANKS.getDefaultState(),
                    createSettings("blue_mahoe_stairs")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_SLAB = registerBlock("blue_mahoe_slab",
            new SlabBlock(
                    createSettings("blue_mahoe_slab")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_FENCE = registerBlock("blue_mahoe_fence",
            new FenceBlock(
                    createSettings("blue_mahoe_fence")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_FENCE_GATE = registerBlock("blue_mahoe_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("blue_mahoe_fence_gate")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_DOOR = registerBlock("blue_mahoe_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("blue_mahoe_door")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block BLUE_MAHOE_TRAPDOOR = registerBlock("blue_mahoe_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("blue_mahoe_trapdoor")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block BLUE_MAHOE_PRESSURE_PLATE = registerBlock("blue_mahoe_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("blue_mahoe_pressure_plate")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block BLUE_MAHOE_BUTTON = registerBlock("blue_mahoe_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("blue_mahoe_button")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block BLUE_MAHOE_LEAVES = registerBlock("blue_mahoe_leaves",
            new LeavesBlock(
                    createSettings("blue_mahoe_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block BLUE_MAHOE_SAPLING = registerBlock("blue_mahoe_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.BLUE_MAHOE,
                    createSettings("blue_mahoe_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_BLUE_MAHOE_SAPLING = registerBlockNoItem("potted_blue_mahoe_sapling",
            new FlowerPotBlock(BLUE_MAHOE_SAPLING,
                    createSettings("potted_blue_mahoe_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLUE_MAHOE_FENCING = registerBlock("blue_mahoe_fencing",
            new FenceWithSpikesBlock(
                    createSettings("blue_mahoe_fencing")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block MANGO_LOG = registerBlock("mango_log",
            new PillarBlock(
                    createSettings("mango_log")
                            .mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? MapColor.OAK_TAN : MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_WOOD = registerBlock("mango_wood",
            new PillarBlock(
                    createSettings("mango_wood")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_MANGO_LOG = registerBlock("stripped_mango_log",
            new PillarBlock(
                    createSettings("stripped_mango_log")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block STRIPPED_MANGO_WOOD = registerBlock("stripped_mango_wood",
            new PillarBlock(
                    createSettings("stripped_mango_wood")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_PLANKS = registerBlock("mango_planks",
            new Block(
                    createSettings("mango_planks")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block CHISELED_MANGO_PLANKS = registerBlock("chiseled_mango_planks",
            new Block(
                    createSettings("chiseled_mango_planks")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_STAIRS = registerBlock("mango_stairs",
            new StairsBlock(
                    ModBlocks.MANGO_PLANKS.getDefaultState(),
                    createSettings("mango_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_SLAB = registerBlock("mango_slab",
            new SlabBlock(
                    createSettings("mango_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_FENCE = registerBlock("mango_fence",
            new FenceBlock(
                    createSettings("mango_fence")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_FENCE_GATE = registerBlock("mango_fence_gate",
            new FenceGateBlock(WoodType.OAK,
                    createSettings("mango_fence_gate")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_DOOR = registerBlock("mango_door",
            new DoorBlock(BlockSetType.OAK,
                    createSettings("mango_door")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block MANGO_TRAPDOOR = registerBlock("mango_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK,
                    createSettings("mango_trapdoor")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block MANGO_PRESSURE_PLATE = registerBlock("mango_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK,
                    createSettings("mango_pressure_plate")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
            )
    );
    public static final Block MANGO_BUTTON = registerBlock("mango_button",
            new ButtonBlock(BlockSetType.OAK,
                    30,
                    createSettings("mango_button")
                            .mapColor(MapColor.OAK_TAN)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .noCollision()
            )
    );
    public static final Block MANGO_LEAVES = registerBlock("mango_leaves",
            new LeavesBlock(
                    createSettings("mango_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block MANGO_BEARING_LEAVES = registerBlock("mango_bearing_leaves",
            new LeavesBlock(
                    createSettings("mango_bearing_leaves")
                            .mapColor(MapColor.DARK_GREEN)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block MANGO_SAPLING = registerBlock("mango_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.MANGO,
                    createSettings("mango_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_MANGO_SAPLING = registerBlockNoItem("potted_mango_sapling",
            new FlowerPotBlock(MANGO_SAPLING,
                    createSettings("potted_mango_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block MANGO_FENCING = registerBlock("mango_fencing",
            new FenceWithSpikesBlock(
                    createSettings("mango_fencing")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(2.0F, 3.0F)
                            .sounds(BlockSoundGroup.WOOD)
                            .burnable()
                            .nonOpaque()
            )
    );
    public static final Block GRAY_SILTSTONE = registerBlock("gray_siltstone",
            new Block(
                    createSettings("gray_siltstone")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_SILTSTONE_STAIRS = registerBlock("gray_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.GRAY_SILTSTONE.getDefaultState(),
                    createSettings("gray_siltstone_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_SILTSTONE_SLAB = registerBlock("gray_siltstone_slab",
            new SlabBlock(
                    createSettings("gray_siltstone_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GRAY_SILTSTONE = registerBlock("polished_gray_siltstone",
            new Block(
                    createSettings("polished_gray_siltstone")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GRAY_SILTSTONE_STAIRS = registerBlock("polished_gray_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_GRAY_SILTSTONE.getDefaultState(),
                    createSettings("polished_gray_siltstone_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GRAY_SILTSTONE_SLAB = registerBlock("polished_gray_siltstone_slab",
            new SlabBlock(
                    createSettings("polished_gray_siltstone_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GRAY_SILTSTONE_WALL = registerBlock("polished_gray_siltstone_wall",
            new WallBlock(
                    createSettings("polished_gray_siltstone_wall")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BUFF_SILTSTONE = registerBlock("buff_siltstone",
            new Block(
                    createSettings("buff_siltstone")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BUFF_SILTSTONE_STAIRS = registerBlock("buff_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.BUFF_SILTSTONE.getDefaultState(),
                    createSettings("buff_siltstone_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BUFF_SILTSTONE_SLAB = registerBlock("buff_siltstone_slab",
            new SlabBlock(
                    createSettings("buff_siltstone_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BUFF_SILTSTONE = registerBlock("polished_buff_siltstone",
            new Block(
                    createSettings("polished_buff_siltstone")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BUFF_SILTSTONE_STAIRS = registerBlock("polished_buff_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_BUFF_SILTSTONE.getDefaultState(),
                    createSettings("polished_buff_siltstone_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BUFF_SILTSTONE_SLAB = registerBlock("polished_buff_siltstone_slab",
            new SlabBlock(
                    createSettings("polished_buff_siltstone_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BUFF_SILTSTONE_WALL = registerBlock("polished_buff_siltstone_wall",
            new WallBlock(
                    createSettings("polished_buff_siltstone_wall")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_SILTSTONE = registerBlock("red_siltstone",
            new Block(
                    createSettings("red_siltstone")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_SILTSTONE_STAIRS = registerBlock("red_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.RED_SILTSTONE.getDefaultState(),
                    createSettings("red_siltstone_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_SILTSTONE_SLAB = registerBlock("red_siltstone_slab",
            new SlabBlock(
                    createSettings("red_siltstone_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RED_SILTSTONE = registerBlock("polished_red_siltstone",
            new Block(
                    createSettings("polished_red_siltstone")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RED_SILTSTONE_STAIRS = registerBlock("polished_red_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_RED_SILTSTONE.getDefaultState(),
                    createSettings("polished_red_siltstone_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RED_SILTSTONE_SLAB = registerBlock("polished_red_siltstone_slab",
            new SlabBlock(
                    createSettings("polished_red_siltstone_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_RED_SILTSTONE_WALL = registerBlock("polished_red_siltstone_wall",
            new WallBlock(
                    createSettings("polished_red_siltstone_wall")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BURGUNDY_SILTSTONE = registerBlock("burgundy_siltstone",
            new Block(
                    createSettings("burgundy_siltstone")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BURGUNDY_SILTSTONE_STAIRS = registerBlock("burgundy_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.BURGUNDY_SILTSTONE.getDefaultState(),
                    createSettings("burgundy_siltstone_stairs")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BURGUNDY_SILTSTONE_SLAB = registerBlock("burgundy_siltstone_slab",
            new SlabBlock(
                    createSettings("burgundy_siltstone_slab")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );

    public static final Block POLISHED_BURGUNDY_SILTSTONE = registerBlock("polished_burgundy_siltstone",
            new Block(
                    createSettings("polished_burgundy_siltstone")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BURGUNDY_SILTSTONE_STAIRS = registerBlock("polished_burgundy_siltstone_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_BURGUNDY_SILTSTONE.getDefaultState(),
                    createSettings("polished_burgundy_siltstone_stairs")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BURGUNDY_SILTSTONE_SLAB = registerBlock("polished_burgundy_siltstone_slab",
            new SlabBlock(
                    createSettings("polished_burgundy_siltstone_slab")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_BURGUNDY_SILTSTONE_WALL = registerBlock("polished_burgundy_siltstone_wall",
            new WallBlock(
                    createSettings("polished_burgundy_siltstone_wall")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );

    public static final Block KIMBERLITE = registerBlock("kimberlite",
            new Block(
                    createSettings("kimberlite")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KIMBERLITE_STAIRS = registerBlock("kimberlite_stairs",
            new StairsBlock(
                    ModBlocks.KIMBERLITE.getDefaultState(),
                    createSettings("kimberlite_stairs")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KIMBERLITE_SLAB = registerBlock("kimberlite_slab",
            new SlabBlock(
                    createSettings("kimberlite_slab")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_KIMBERLITE = registerBlock("polished_kimberlite",
            new Block(
                    createSettings("polished_kimberlite")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_KIMBERLITE_STAIRS = registerBlock("polished_kimberlite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_KIMBERLITE.getDefaultState(),
                    createSettings("polished_kimberlite_stairs")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_KIMBERLITE_SLAB = registerBlock("polished_kimberlite_slab",
            new SlabBlock(
                    createSettings("polished_kimberlite_slab")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_KIMBERLITE_WALL = registerBlock("polished_kimberlite_wall",
            new WallBlock(
                    createSettings("polished_kimberlite_wall")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PARRADIO = registerBlockNoItem("parradio",
            new ParradioBlock(
                    createSettings("parradio")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .strength(0.5F, 3.0F)
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLAHAJ = registerBlockNoItem("blahaj",
            new BlahajBlock(
                    createSettings("blahaj")
                            .mapColor(MapColor.WATER_BLUE)
                            .instrument(NoteBlockInstrument.GUITAR)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block AXOLOTL_PLUSHIE_BLUE = registerBlockNoItem("axolotl_plushie_blue",
            new AxolotlBlock(
                    createSettings("axolotl_plushie_blue")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.GUITAR)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block AXOLOTL_PLUSHIE_BROWN = registerBlockNoItem("axolotl_plushie_brown",
            new AxolotlBlock(
                    createSettings("axolotl_plushie_brown")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.GUITAR)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block AXOLOTL_PLUSHIE_CYAN = registerBlockNoItem("axolotl_plushie_cyan",
            new AxolotlBlock(
                    createSettings("axolotl_plushie_cyan")
                            .mapColor(MapColor.DIAMOND_BLUE)
                            .instrument(NoteBlockInstrument.GUITAR)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block AXOLOTL_PLUSHIE_GOLD = registerBlockNoItem("axolotl_plushie_gold",
            new AxolotlBlock(
                    createSettings("axolotl_plushie_gold")
                            .mapColor(MapColor.GOLD)
                            .instrument(NoteBlockInstrument.GUITAR)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block AXOLOTL_PLUSHIE_PINK = registerBlockNoItem("axolotl_plushie_pink",
            new AxolotlBlock(
                    createSettings("axolotl_plushie_pink")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.GUITAR)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block TETO_PLUSHIE = registerBlockNoItem("teto_plushie",
            new TetoHoldingBlock(
                    createSettings("teto_plushie")
                            .mapColor(MapColor.BRIGHT_RED)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PEARTO_PLUSHIE = registerBlockNoItem("pearto_plushie",
            new TetoBlock(
                    createSettings("pearto_plushie")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block MIKU_PLUSHIE = registerBlockNoItem("miku_plushie",
            new TetoHoldingBlock(
                    createSettings("miku_plushie")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block FIREWORK_MIKU_PLUSHIE = registerBlockNoItem("firework_miku_plushie",
            new TetoHoldingBlock(
                    createSettings("firework_miku_plushie")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block CHERRY_MIKU_PLUSHIE = registerBlockNoItem("cherry_miku_plushie",
            new TetoHoldingBlock(
                    createSettings("cherry_miku_plushie")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block AKITA_NERU_PLUSHIE = registerBlockNoItem("akita_neru_plushie",
            new TetoHoldingBlock(
                    createSettings("akita_neru_plushie")
                            .mapColor(MapColor.YELLOW)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LUKA_PLUSHIE = registerBlockNoItem("luka_plushie",
            new TetoHoldingBlock(
                    createSettings("luka_plushie")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block MEIKO_PLUSHIE = registerBlockNoItem("meiko_plushie",
            new TetoHoldingBlock(
                    createSettings("meiko_plushie")
                            .mapColor(MapColor.SPRUCE_BROWN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block KAITO_PLUSHIE = registerBlockNoItem("kaito_plushie",
            new TetoHoldingBlock(
                    createSettings("kaito_plushie")
                            .mapColor(MapColor.LAPIS_BLUE)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block RIN_PLUSHIE = registerBlockNoItem("rin_plushie",
            new TetoHoldingBlock(
                    createSettings("rin_plushie")
                            .mapColor(MapColor.GOLD)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LEN_PLUSHIE = registerBlockNoItem("len_plushie",
            new TetoHoldingBlock(
                    createSettings("len_plushie")
                            .mapColor(MapColor.GOLD)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LEN_FILIPINO_PLUSHIE = registerBlockNoItem("len_filipino_plushie",
            new TetoHoldingBlock(
                    createSettings("len_filipino_plushie")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block GUMI_PLUSHIE = registerBlockNoItem("gumi_plushie",
            new TetoHoldingBlock(
                    createSettings("gumi_plushie")
                            .mapColor(MapColor.EMERALD_GREEN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block OSAGE_CHAN_PLUSHIE = registerBlockNoItem("osage_chan_plushie",
            new TetoHoldingBlock(
                    createSettings("osage_chan_plushie")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block FAUST_PLUSHIE = registerBlockNoItem("faust_plushie",
            new TetoCreatorBlock(
                    createSettings("faust_plushie")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LOPUNNY_PLUSHIE = registerBlockNoItem("lopunny_plushie",
            new TetoCreatorBlock(
                    createSettings("lopunny_plushie")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block OWL_PLUSHIE = registerBlockNoItem("owl_plushie",
            new TetoCreatorBlock(
                    createSettings("owl_plushie")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block FLYNN_PLUSHIE = registerBlockNoItem("flynn_plushie",
            new TetoCreatorBlock(
                    createSettings("flynn_plushie")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block HEATHCLIFF_PLUSHIE = registerBlockNoItem("heathcliff_plushie",
            new TetoCreatorBlock(
                    createSettings("heathcliff_plushie")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block PARRA_PLUSHIE = registerBlockNoItem("parra_plushie",
            new ParraCreatorBlock(
                    createSettings("parra_plushie")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .strength(0.8F)
                            .nonOpaque()
                            .sounds(BlockSoundGroup.WOOL)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block GIANT_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_WHITE_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_white_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_white_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_light_gray_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_light_gray_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_GRAY_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_gray_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_gray_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_BLACK_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_black_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_black_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_PINK_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_pink_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_pink_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_MAGENTA_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_magenta_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_magenta_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_PURPLE_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_purple_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_purple_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_BLUE_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_blue_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_blue_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_light_blue_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_light_blue_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_CYAN_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_cyan_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_cyan_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_GREEN_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_green_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_green_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_LIME_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_lime_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_lime_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_YELLOW_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_yellow_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_yellow_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_ORANGE_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_orange_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_orange_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_RED_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_red_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_red_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_BROWN_HARDENED_KAOLINITE_CLAY_POT = registerBlock("giant_brown_hardened_kaolinite_clay_pot",
            new GiantPotBlock(createSettings("giant_brown_hardened_kaolinite_clay_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );


    public static final Block GIANT_TERRACOTTA_POT = registerBlock("giant_terracotta_pot",
            new GiantPotBlock(createSettings("giant_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_WHITE_TERRACOTTA_POT = registerBlock("giant_white_terracotta_pot",
            new GiantPotBlock(createSettings("giant_white_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_LIGHT_GRAY_TERRACOTTA_POT = registerBlock("giant_light_gray_terracotta_pot",
            new GiantPotBlock(createSettings("giant_light_gray_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_GRAY_TERRACOTTA_POT = registerBlock("giant_gray_terracotta_pot",
            new GiantPotBlock(createSettings("giant_gray_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_BLACK_TERRACOTTA_POT = registerBlock("giant_black_terracotta_pot",
            new GiantPotBlock(createSettings("giant_black_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_PINK_TERRACOTTA_POT = registerBlock("giant_pink_terracotta_pot",
            new GiantPotBlock(createSettings("giant_pink_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_MAGENTA_TERRACOTTA_POT = registerBlock("giant_magenta_terracotta_pot",
            new GiantPotBlock(createSettings("giant_magenta_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_PURPLE_TERRACOTTA_POT = registerBlock("giant_purple_terracotta_pot",
            new GiantPotBlock(createSettings("giant_purple_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_BLUE_TERRACOTTA_POT = registerBlock("giant_blue_terracotta_pot",
            new GiantPotBlock(createSettings("giant_blue_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_LIGHT_BLUE_TERRACOTTA_POT = registerBlock("giant_light_blue_terracotta_pot",
            new GiantPotBlock(createSettings("giant_light_blue_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_CYAN_TERRACOTTA_POT = registerBlock("giant_cyan_terracotta_pot",
            new GiantPotBlock(createSettings("giant_cyan_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_GREEN_TERRACOTTA_POT = registerBlock("giant_green_terracotta_pot",
            new GiantPotBlock(createSettings("giant_green_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_LIME_TERRACOTTA_POT = registerBlock("giant_lime_terracotta_pot",
            new GiantPotBlock(createSettings("giant_lime_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_YELLOW_TERRACOTTA_POT = registerBlock("giant_yellow_terracotta_pot",
            new GiantPotBlock(createSettings("giant_yellow_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_ORANGE_TERRACOTTA_POT = registerBlock("giant_orange_terracotta_pot",
            new GiantPotBlock(createSettings("giant_orange_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_RED_TERRACOTTA_POT = registerBlock("giant_red_terracotta_pot",
            new GiantPotBlock(createSettings("giant_red_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block GIANT_BROWN_TERRACOTTA_POT = registerBlock("giant_brown_terracotta_pot",
            new GiantPotBlock(createSettings("giant_brown_terracotta_pot").sounds(BlockSoundGroup.STONE).requiresTool().strength(1.5F, 6.0F).nonOpaque())
    );
    public static final Block BLOCK_OF_RUBBLE = registerBlock("block_of_rubble",
            new Block(
                    createSettings("block_of_rubble")
                            .mapColor(MapColor.BROWN)
                            .sounds(BlockSoundGroup.WOOD)
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(0.8F, -1.0F)
            )
    );
    public static final Block BRAMBLES = registerBlock("brambles",
            new BramblesBlock(
                    createSettings("brambles")
                            .mapColor(MapColor.BROWN)
                            .strength(2.5F, 1.0F)
                            .sounds(BlockSoundGroup.SWEET_BERRY_BUSH)
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .noCollision()
            )
    );
    public static final Block TRAVERTINE = registerBlock("travertine",
            new Block(
                    createSettings("travertine")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRAVERTINE_STAIRS = registerBlock("travertine_stairs",
            new StairsBlock(
                    ModBlocks.TRAVERTINE.getDefaultState(),
                    createSettings("travertine_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRAVERTINE_SLAB = registerBlock("travertine_slab",
            new SlabBlock(
                    createSettings("travertine_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRAVERTINE_WALL = registerBlock("travertine_wall",
            new WallBlock(
                    createSettings("travertine_wall")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );

    public static final Block POLISHED_TRAVERTINE = registerBlock("polished_travertine",
            new Block(
                    createSettings("polished_travertine")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TRAVERTINE_STAIRS = registerBlock("polished_travertine_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_TRAVERTINE.getDefaultState(),
                    createSettings("polished_travertine_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TRAVERTINE_SLAB = registerBlock("polished_travertine_slab",
            new SlabBlock(
                    createSettings("polished_travertine_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_FORSYTHIA_LOG = registerBlock("small_forsythia_log",
            new TubeBlock(
                    createSettings("small_forsythia_log")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .sounds(BlockSoundGroup.WOOD)
                            .ticksRandomly()
                            .strength(2.0F, 3.0F)
                            .nonOpaque()
            )
    );
    public static final Block FORSYTHIA_FLOWERS = registerBlock("forsythia_flowers",
            new LeavesBlock(
                    createSettings("forsythia_flowers")
                            .mapColor(MapColor.YELLOW)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block FORSYTHIA_SAPLING = registerBlock("forsythia_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.FORSYTHIA,
                    createSettings("forsythia_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_FORSYTHIA_SAPLING = registerBlockNoItem("potted_forsythia_sapling",
            new FlowerPotBlock(FORSYTHIA_SAPLING,
                    createSettings("potted_forsythia_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block BLACK_CLAY_ROOF_TILES = registerBlock("black_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("black_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_CLAY_ROOF_TILES = registerBlock("gray_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("gray_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_CLAY_ROOF_TILES = registerBlock("light_gray_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("light_gray_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_CLAY_ROOF_TILES = registerBlock("white_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("white_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_CLAY_ROOF_TILES = registerBlock("pink_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("pink_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_CLAY_ROOF_TILES = registerBlock("magenta_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("magenta_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_MAGENTA)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_CLAY_ROOF_TILES = registerBlock("purple_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("purple_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_PURPLE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_CLAY_ROOF_TILES = registerBlock("blue_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("blue_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_CLAY_ROOF_TILES = registerBlock("light_blue_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("light_blue_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_CLAY_ROOF_TILES = registerBlock("cyan_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("cyan_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_CLAY_ROOF_TILES = registerBlock("green_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("green_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_CLAY_ROOF_TILES = registerBlock("lime_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("lime_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_LIME)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_CLAY_ROOF_TILES = registerBlock("yellow_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("yellow_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_CLAY_ROOF_TILES = registerBlock("orange_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("orange_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_CLAY_ROOF_TILES = registerBlock("red_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("red_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_CLAY_ROOF_TILES = registerBlock("brown_clay_roof_tiles",
            new GlazedTerracottaBlock(
                    createSettings("brown_clay_roof_tiles")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_CLAY_ROOF_TILE_STAIRS = registerBlock("black_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.BLACK_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("black_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_CLAY_ROOF_TILE_STAIRS = registerBlock("gray_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.GRAY_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("gray_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_CLAY_ROOF_TILE_STAIRS = registerBlock("light_gray_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_GRAY_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("light_gray_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_CLAY_ROOF_TILE_STAIRS = registerBlock("white_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.WHITE_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("white_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_CLAY_ROOF_TILE_STAIRS = registerBlock("pink_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.PINK_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("pink_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_CLAY_ROOF_TILE_STAIRS = registerBlock("magenta_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.MAGENTA_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("magenta_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_MAGENTA)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_CLAY_ROOF_TILE_STAIRS = registerBlock("purple_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.PURPLE_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("purple_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_PURPLE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_CLAY_ROOF_TILE_STAIRS = registerBlock("blue_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.BLUE_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("blue_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_CLAY_ROOF_TILE_STAIRS = registerBlock("light_blue_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_BLUE_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("light_blue_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_CLAY_ROOF_TILE_STAIRS = registerBlock("cyan_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.CYAN_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("cyan_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_CLAY_ROOF_TILE_STAIRS = registerBlock("green_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.GREEN_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("green_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_CLAY_ROOF_TILE_STAIRS = registerBlock("lime_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.LIME_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("lime_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIME)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_CLAY_ROOF_TILE_STAIRS = registerBlock("yellow_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.YELLOW_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("yellow_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_CLAY_ROOF_TILE_STAIRS = registerBlock("orange_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.ORANGE_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("orange_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_CLAY_ROOF_TILE_STAIRS = registerBlock("red_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.RED_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("red_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_CLAY_ROOF_TILE_STAIRS = registerBlock("brown_clay_roof_tile_stairs",
            new StairsBlock(
                    ModBlocks.BROWN_CLAY_ROOF_TILES.getDefaultState(),
                    createSettings("brown_clay_roof_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_CLAY_ROOF_TILE_SLAB = registerBlock("black_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("black_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_CLAY_ROOF_TILE_SLAB = registerBlock("gray_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("gray_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_CLAY_ROOF_TILE_SLAB = registerBlock("light_gray_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("light_gray_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_CLAY_ROOF_TILE_SLAB = registerBlock("white_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("white_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_CLAY_ROOF_TILE_SLAB = registerBlock("pink_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("pink_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_CLAY_ROOF_TILE_SLAB = registerBlock("magenta_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("magenta_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_MAGENTA)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_CLAY_ROOF_TILE_SLAB = registerBlock("purple_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("purple_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_PURPLE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_CLAY_ROOF_TILE_SLAB = registerBlock("blue_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("blue_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_CLAY_ROOF_TILE_SLAB = registerBlock("light_blue_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("light_blue_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_CLAY_ROOF_TILE_SLAB = registerBlock("cyan_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("cyan_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_CLAY_ROOF_TILE_SLAB = registerBlock("green_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("green_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_CLAY_ROOF_TILE_SLAB = registerBlock("lime_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("lime_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_LIME)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_CLAY_ROOF_TILE_SLAB = registerBlock("yellow_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("yellow_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_CLAY_ROOF_TILE_SLAB = registerBlock("orange_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("orange_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_CLAY_ROOF_TILE_SLAB = registerBlock("red_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("red_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_CLAY_ROOF_TILE_SLAB = registerBlock("brown_clay_roof_tile_slab",
            new DirectionalSlabBlock(
                    createSettings("brown_clay_roof_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.DECORATED_POT)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMALL_JAPANESE_MAPLE_LOG = registerBlock("small_japanese_maple_log",
            new TubeBlock(
                    createSettings("small_japanese_maple_log")
                            .mapColor(MapColor.DARK_CRIMSON)
                            .instrument(NoteBlockInstrument.BASS)
                            .sounds(BlockSoundGroup.WOOD)
                            .strength(2.0F, 3.0F)
                            .nonOpaque()
            )
    );
    public static final Block JAPANESE_MAPLE_LEAVES = registerBlock("japanese_maple_leaves",
            new LeavesBlock(
                    createSettings("japanese_maple_leaves")
                            .mapColor(MapColor.DARK_RED)
                            .strength(0.2F)
                            .ticksRandomly()
                            .sounds(BlockSoundGroup.GRASS)
                            .nonOpaque()
                            .allowsSpawning(Blocks::canSpawnOnLeaves)
                            .suffocates(Blocks::never)
                            .blockVision(Blocks::never)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .solidBlock(Blocks::never)
            )
    );
    public static final Block JAPANESE_MAPLE_SAPLING = registerBlock("japanese_maple_sapling",
            new SaplingBlock(
                    ModSaplingGenerators.JAPANESE_MAPLE,
                    createSettings("japanese_maple_sapling")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block POTTED_JAPANESE_MAPLE_SAPLING = registerBlockNoItem("potted_japanese_maple_sapling",
            new FlowerPotBlock(JAPANESE_MAPLE_SAPLING,
                    createSettings("potted_japanese_maple_sapling")
                            .breakInstantly()
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block TRACHYANDESITE = registerBlock("trachyandesite",
            new Block(
                    createSettings("trachyandesite")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRACHYANDESITE_STAIRS = registerBlock("trachyandesite_stairs",
            new StairsBlock(
                    ModBlocks.TRACHYANDESITE.getDefaultState(),
                    createSettings("trachyandesite_stairs")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRACHYANDESITE_SLAB = registerBlock("trachyandesite_slab",
            new SlabBlock(
                    createSettings("trachyandesite_slab")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRACHYANDESITE_WALL = registerBlock("trachyandesite_wall",
            new WallBlock(
                    createSettings("trachyandesite_wall")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TRACHYANDESITE = registerBlock("polished_trachyandesite",
            new Block(
                    createSettings("polished_trachyandesite")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TRACHYANDESITE_STAIRS = registerBlock("polished_trachyandesite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_TRACHYANDESITE.getDefaultState(),
                    createSettings("polished_trachyandesite_stairs")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_TRACHYANDESITE_SLAB = registerBlock("polished_trachyandesite_slab",
            new SlabBlock(
                    createSettings("polished_trachyandesite_slab")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PICRITE_BASALT = registerBlock("picrite_basalt",
            new Block(
                    createSettings("picrite_basalt")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PICRITE_BASALT_STAIRS = registerBlock("picrite_basalt_stairs",
            new StairsBlock(
                    ModBlocks.PICRITE_BASALT.getDefaultState(),
                    createSettings("picrite_basalt_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PICRITE_BASALT_SLAB = registerBlock("picrite_basalt_slab",
            new SlabBlock(
                    createSettings("picrite_basalt_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PICRITE_BASALT_WALL = registerBlock("picrite_basalt_wall",
            new WallBlock(
                    createSettings("picrite_basalt_wall")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PICRITE_BASALT = registerBlock("polished_picrite_basalt",
            new Block(
                    createSettings("polished_picrite_basalt")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PICRITE_BASALT_STAIRS = registerBlock("polished_picrite_basalt_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_PICRITE_BASALT.getDefaultState(),
                    createSettings("polished_picrite_basalt_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PICRITE_BASALT_SLAB = registerBlock("polished_picrite_basalt_slab",
            new SlabBlock(
                    createSettings("polished_picrite_basalt_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_PICRITE_BASALT_WALL = registerBlock("polished_picrite_basalt_wall",
            new WallBlock(
                    createSettings("polished_picrite_basalt_wall")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CATTAILS = registerBlock("cattails",
            new AmphibiousTallPlantBlock(
                    createSettings("cattails")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block CHLORAPATITE = registerBlock("chlorapatite",
            new Block(
                    createSettings("chlorapatite")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHLORAPATITE_STAIRS = registerBlock("chlorapatite_stairs",
            new StairsBlock(
                    ModBlocks.CHLORAPATITE.getDefaultState(),
                    createSettings("chlorapatite_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHLORAPATITE_SLAB = registerBlock("chlorapatite_slab",
            new SlabBlock(
                    createSettings("chlorapatite_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHLORAPATITE = registerBlock("polished_chlorapatite",
            new Block(
                    createSettings("polished_chlorapatite")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHLORAPATITE_STAIRS = registerBlock("polished_chlorapatite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_CHLORAPATITE.getDefaultState(),
                    createSettings("polished_chlorapatite_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHLORAPATITE_SLAB = registerBlock("polished_chlorapatite_slab",
            new SlabBlock(
                    createSettings("polished_chlorapatite_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_CHLORAPATITE_WALL = registerBlock("polished_chlorapatite_wall",
            new WallBlock(
                    createSettings("polished_chlorapatite_wall")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block EXTRA_POLISHED_CHLORAPATITE = registerBlock("extra_polished_chlorapatite",
            new Block(
                    createSettings("extra_polished_chlorapatite")
                            .mapColor(MapColor.LICHEN_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block EXTRA_POLISHED_CHLORAPATITE_STAIRS = registerBlock("extra_polished_chlorapatite_stairs",
            new StairsBlock(
                    ModBlocks.EXTRA_POLISHED_CHLORAPATITE.getDefaultState(),
                    createSettings("extra_polished_chlorapatite_stairs")
                            .mapColor(MapColor.LICHEN_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block EXTRA_POLISHED_CHLORAPATITE_SLAB = registerBlock("extra_polished_chlorapatite_slab",
            new SlabBlock(
                    createSettings("extra_polished_chlorapatite_slab")
                            .mapColor(MapColor.LICHEN_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block EXTRA_POLISHED_CHLORAPATITE_WALL = registerBlock("extra_polished_chlorapatite_wall",
            new WallBlock(
                    createSettings("extra_polished_chlorapatite_wall")
                            .mapColor(MapColor.LICHEN_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FULLY_POLISHED_CHLORAPATITE = registerBlock("fully_polished_chlorapatite",
            new Block(
                    createSettings("fully_polished_chlorapatite")
                            .mapColor(MapColor.DARK_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FULLY_POLISHED_CHLORAPATITE_STAIRS = registerBlock("fully_polished_chlorapatite_stairs",
            new StairsBlock(
                    ModBlocks.FULLY_POLISHED_CHLORAPATITE.getDefaultState(),
                    createSettings("fully_polished_chlorapatite_stairs")
                            .mapColor(MapColor.DARK_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FULLY_POLISHED_CHLORAPATITE_SLAB = registerBlock("fully_polished_chlorapatite_slab",
            new SlabBlock(
                    createSettings("fully_polished_chlorapatite_slab")
                            .mapColor(MapColor.DARK_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FULLY_POLISHED_CHLORAPATITE_WALL = registerBlock("fully_polished_chlorapatite_wall",
            new WallBlock(
                    createSettings("fully_polished_chlorapatite_wall")
                            .mapColor(MapColor.DARK_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SHORT_STINGING_NETTLE = registerBlock("short_stinging_nettle",
            new ShortEffectPlantBlock(
                    createSettings("short_stinging_nettle")
                            .mapColor(MapColor.DARK_GREEN)
                            .replaceable()
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XYZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block TALL_STINGING_NETTLE = registerBlock("tall_stinging_nettle",
            new TallEffectPlantBlock(
                    createSettings("tall_stinging_nettle")
                            .mapColor(MapColor.DARK_GREEN)
                            .replaceable()
                            .noCollision()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.GRASS)
                            .offset(AbstractBlock.OffsetType.XZ)
                            .burnable()
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block FEATHER_BLOCK = registerBlockNoItem("feather_block",
            new NoFallDamageBlock(
                    createSettings("feather_block")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.GUITAR)
                            .sounds(BlockSoundGroup.WOOL)
                            .strength(0.5F)
            )
    );
    public static final Block STONE_SHELL_PAVEMENT = registerBlock("stone_shell_pavement",
            new Block(
                    createSettings("stone_shell_pavement")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRACHYANDESITE_SHELL_PAVEMENT = registerBlock("trachyandesite_shell_pavement",
            new Block(
                    createSettings("trachyandesite_shell_pavement")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PERIDOTITE_SHELL_PAVEMENT = registerBlock("peridotite_shell_pavement",
            new Block(
                    createSettings("peridotite_shell_pavement")
                            .mapColor(MapColor.DIRT_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CHLORAPATITE_SHELL_PAVEMENT = registerBlock("chlorapatite_shell_pavement",
            new Block(
                    createSettings("chlorapatite_shell_pavement")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DACITE = registerBlock("dacite",
            new Block(
                    createSettings("dacite")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block DACITE_STAIRS = registerBlock("dacite_stairs",
            new StairsBlock(
                    ModBlocks.DACITE.getDefaultState(),
                    createSettings("dacite_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DACITE_SLAB = registerBlock("dacite_slab",
            new SlabBlock(
                    createSettings("dacite_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DACITE_WALL = registerBlock("dacite_wall",
            new WallBlock(
                    createSettings("dacite_wall")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_DACITE = registerBlock("polished_dacite",
            new Block(
                    createSettings("polished_dacite")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_DACITE_STAIRS = registerBlock("polished_dacite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_DACITE.getDefaultState(),
                    createSettings("polished_dacite_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_DACITE_SLAB = registerBlock("polished_dacite_slab",
            new SlabBlock(
                    createSettings("polished_dacite_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DACITE_TILES = registerBlock("dacite_tiles",
            new Block(
                    createSettings("dacite_tiles")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DACITE_TILE_STAIRS = registerBlock("dacite_tile_stairs",
            new StairsBlock(
                    ModBlocks.DACITE_TILES.getDefaultState(),
                    createSettings("dacite_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block DACITE_TILE_SLAB = registerBlock("dacite_tile_slab",
            new SlabBlock(
                    createSettings("dacite_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HYDROXYLAPATITE = registerBlock("hydroxylapatite",
            new Block(
                    createSettings("hydroxylapatite")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block HYDROXYLAPATITE_STAIRS = registerBlock("hydroxylapatite_stairs",
            new StairsBlock(
                    ModBlocks.HYDROXYLAPATITE.getDefaultState(),
                    createSettings("hydroxylapatite_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HYDROXYLAPATITE_SLAB = registerBlock("hydroxylapatite_slab",
            new SlabBlock(
                    createSettings("hydroxylapatite_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HYDROXYLAPATITE = registerBlock("polished_hydroxylapatite",
            new Block(
                    createSettings("polished_hydroxylapatite")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HYDROXYLAPATITE_STAIRS = registerBlock("polished_hydroxylapatite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_HYDROXYLAPATITE.getDefaultState(),
                    createSettings("polished_hydroxylapatite_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HYDROXYLAPATITE_SLAB = registerBlock("polished_hydroxylapatite_slab",
            new SlabBlock(
                    createSettings("polished_hydroxylapatite_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HYDROXYLAPATITE_WALL = registerBlock("polished_hydroxylapatite_wall",
            new WallBlock(
                    createSettings("polished_hydroxylapatite_wall")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HYDROXYLAPATITE_TILES = registerBlock("hydroxylapatite_tiles",
            new Block(
                    createSettings("hydroxylapatite_tiles")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HYDROXYLAPATITE_TILE_STAIRS = registerBlock("hydroxylapatite_tile_stairs",
            new StairsBlock(
                    ModBlocks.HYDROXYLAPATITE_TILES.getDefaultState(),
                    createSettings("hydroxylapatite_tile_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HYDROXYLAPATITE_TILE_SLAB = registerBlock("hydroxylapatite_tile_slab",
            new SlabBlock(
                    createSettings("hydroxylapatite_tile_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HYDROXYLAPATITE_SHELL_PAVEMENT = registerBlock("hydroxylapatite_shell_pavement",
            new Block(
                    createSettings("hydroxylapatite_shell_pavement")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WROUGHT_IRON_FENCE = registerBlock("wrought_iron_fence",
            new FenceWithSpikesBlock(
                    createSettings("wrought_iron_fence")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                            .requiresTool()
                            .strength(5.0F, 6.0F)
                            .sounds(BlockSoundGroup.METAL)
                            .nonOpaque()
            )
    );
    public static final Block FOYAITE = registerBlock("foyaite",
            new Block(
                    createSettings("foyaite")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block FOYAITE_STAIRS = registerBlock("foyaite_stairs",
            new StairsBlock(
                    ModBlocks.FOYAITE.getDefaultState(),
                    createSettings("foyaite_stairs")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FOYAITE_SLAB = registerBlock("foyaite_slab",
            new SlabBlock(
                    createSettings("foyaite_slab")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FOYAITE_WALL = registerBlock("foyaite_wall",
            new WallBlock(
                    createSettings("foyaite_wall")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_FOYAITE = registerBlock("polished_foyaite",
            new Block(
                    createSettings("polished_foyaite")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_FOYAITE_STAIRS = registerBlock("polished_foyaite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_FOYAITE.getDefaultState(),
                    createSettings("polished_foyaite_stairs")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_FOYAITE_SLAB = registerBlock("polished_foyaite_slab",
            new SlabBlock(
                    createSettings("polished_foyaite_slab")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FOYAITE_TILES = registerBlock("foyaite_tiles",
            new Block(
                    createSettings("foyaite_tiles")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FOYAITE_TILE_STAIRS = registerBlock("foyaite_tile_stairs",
            new StairsBlock(
                    ModBlocks.FOYAITE_TILES.getDefaultState(),
                    createSettings("foyaite_tile_stairs")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FOYAITE_TILE_SLAB = registerBlock("foyaite_tile_slab",
            new SlabBlock(
                    createSettings("foyaite_tile_slab")
                            .mapColor(MapColor.RAW_IRON_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GABBRO = registerBlock("gabbro",
            new Block(
                    createSettings("gabbro")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GABBRO_STAIRS = registerBlock("gabbro_stairs",
            new StairsBlock(
                    ModBlocks.GABBRO.getDefaultState(),
                    createSettings("gabbro_stairs")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GABBRO_SLAB = registerBlock("gabbro_slab",
            new SlabBlock(
                    createSettings("gabbro_slab")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GABBRO_WALL = registerBlock("gabbro_wall",
            new WallBlock(
                    createSettings("gabbro_wall")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GABBRO = registerBlock("polished_gabbro",
            new Block(
                    createSettings("polished_gabbro")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GABBRO_STAIRS = registerBlock("polished_gabbro_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_GABBRO.getDefaultState(),
                    createSettings("polished_gabbro_stairs")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_GABBRO_SLAB = registerBlock("polished_gabbro_slab",
            new SlabBlock(
                    createSettings("polished_gabbro_slab")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GABBRO_BRICKS = registerBlock("gabbro_bricks",
            new Block(
                    createSettings("gabbro_bricks")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GABBRO_BRICK_STAIRS = registerBlock("gabbro_brick_stairs",
            new StairsBlock(
                    ModBlocks.GABBRO_BRICKS.getDefaultState(),
                    createSettings("gabbro_brick_stairs")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GABBRO_BRICK_SLAB = registerBlock("gabbro_brick_slab",
            new SlabBlock(
                    createSettings("gabbro_brick_slab")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FLOWSTONE = registerBlock("flowstone",
            new FlowstoneBlock(
                    createSettings("flowstone")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
                            .nonOpaque()
            )
    );
    public static final Block FLOWSTONE_BLOCK = registerBlock("flowstone_block",
            new Block(
                    createSettings("flowstone_block")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FLOWSTONE_STAIRS = registerBlock("flowstone_stairs",
            new StairsBlock(
                    ModBlocks.FLOWSTONE_BLOCK.getDefaultState(),
                    createSettings("flowstone_stairs")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FLOWSTONE_SLAB = registerBlock("flowstone_slab",
            new SlabBlock(
                    createSettings("flowstone_slab")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block FLOWSTONE_WALL = registerBlock("flowstone_wall",
            new WallBlock(
                    createSettings("flowstone_wall")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HYDROTHERMAL_VENT = registerBlock("hydrothermal_vent",
            new HydrothermalVentBlock(
                    createSettings("hydrothermal_vent")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sounds(BlockSoundGroup.BASALT)
                            .requiresTool()
                            .strength(0.5F, 3.0F)
                            .noCollision()
            )
    );
    public static final Block HYDROTHERMAL_PLUME = registerBlockNoItem("hydrothermal_plume",
            new HydrothermalPlumeBlock(
                    createSettings("hydrothermal_plume")
                            .mapColor(MapColor.WATER_BLUE)
                            .replaceable()
                            .noCollision()
                            .dropsNothing()
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .liquid()
                            .sounds(BlockSoundGroup.INTENTIONALLY_EMPTY)
            )
    );
    public static final Block MICROCLINE = registerBlock("microcline",
            new Block(
                    createSettings("microcline")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_MICROCLINE = registerBlock("polished_microcline",
            new Block(
                    createSettings("polished_microcline")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_MICROCLINE_STAIRS = registerBlock("polished_microcline_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_MICROCLINE.getDefaultState(),
                    createSettings("polished_microcline_stairs")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_MICROCLINE_SLAB = registerBlock("polished_microcline_slab",
            new SlabBlock(
                    createSettings("polished_microcline_slab")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_MICROCLINE = registerBlock("smooth_microcline",
            new Block(
                    createSettings("smooth_microcline")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_MICROCLINE_STAIRS = registerBlock("smooth_microcline_stairs",
            new StairsBlock(
                    ModBlocks.SMOOTH_MICROCLINE.getDefaultState(),
                    createSettings("smooth_microcline_stairs")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_MICROCLINE_SLAB = registerBlock("smooth_microcline_slab",
            new SlabBlock(
                    createSettings("smooth_microcline_slab")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SMOOTH_MICROCLINE_WALL = registerBlock("smooth_microcline_wall",
            new WallBlock(
                    createSettings("smooth_microcline_wall")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOCLASE_FELDSPAR = registerBlock("orthoclase_feldspar",
            new Block(
                    createSettings("orthoclase_feldspar")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block ORTHOCLASE_FELDSPAR_STAIRS = registerBlock("orthoclase_feldspar_stairs",
            new StairsBlock(
                    ModBlocks.ORTHOCLASE_FELDSPAR.getDefaultState(),
                    createSettings("orthoclase_feldspar_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOCLASE_FELDSPAR_SLAB = registerBlock("orthoclase_feldspar_slab",
            new SlabBlock(
                    createSettings("orthoclase_feldspar_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOCLASE_FELDSPAR_WALL = registerBlock("orthoclase_feldspar_wall",
            new WallBlock(
                    createSettings("orthoclase_feldspar_wall")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ORTHOCLASE_FELDSPAR = registerBlock("polished_orthoclase_feldspar",
            new Block(
                    createSettings("polished_orthoclase_feldspar")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ORTHOCLASE_FELDSPAR_STAIRS = registerBlock("polished_orthoclase_feldspar_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_ORTHOCLASE_FELDSPAR.getDefaultState(),
                    createSettings("polished_orthoclase_feldspar_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_ORTHOCLASE_FELDSPAR_SLAB = registerBlock("polished_orthoclase_feldspar_slab",
            new SlabBlock(
                    createSettings("polished_orthoclase_feldspar_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOCLASE_FELDSPAR_TILES = registerBlock("orthoclase_feldspar_tiles",
            new Block(
                    createSettings("orthoclase_feldspar_tiles")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOCLASE_FELDSPAR_TILE_STAIRS = registerBlock("orthoclase_feldspar_tile_stairs",
            new StairsBlock(
                    ModBlocks.ORTHOCLASE_FELDSPAR_TILES.getDefaultState(),
                    createSettings("orthoclase_feldspar_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORTHOCLASE_FELDSPAR_TILE_SLAB = registerBlock("orthoclase_feldspar_tile_slab",
            new SlabBlock(
                    createSettings("orthoclase_feldspar_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SALT_BLOCK = registerBlock("salt_block",
            new Block(
                    createSettings("salt_block")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SALT_STAIRS = registerBlock("salt_stairs",
            new StairsBlock(
                    ModBlocks.SALT_BLOCK.getDefaultState(),
                    createSettings("salt_stairs")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SALT_SLAB = registerBlock("salt_slab",
            new SlabBlock(
                    createSettings("salt_slab")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SALT_WALL = registerBlock("salt_wall",
            new WallBlock(
                    createSettings("salt_wall")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KHEWRA_SALT_BLOCK = registerBlock("khewra_salt_block",
            new Block(
                    createSettings("khewra_salt_block")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KHEWRA_SALT_STAIRS = registerBlock("khewra_salt_stairs",
            new StairsBlock(
                    ModBlocks.KHEWRA_SALT_BLOCK.getDefaultState(),
                    createSettings("khewra_salt_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KHEWRA_SALT_SLAB = registerBlock("khewra_salt_slab",
            new SlabBlock(
                    createSettings("khewra_salt_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KHEWRA_SALT_WALL = registerBlock("khewra_salt_wall",
            new WallBlock(
                    createSettings("khewra_salt_wall")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KAOLINITE_CLAY = registerBlock("kaolinite_clay",
            new Block(
                    createSettings("kaolinite_clay")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.FLUTE)
                            .sounds(BlockSoundGroup.GRAVEL)
                            .strength(0.6F)
            )
    );
    public static final Block PACKED_KAOLINITE_CLAY = registerBlock("packed_kaolinite_clay",
            new Block(
                    createSettings("packed_kaolinite_clay")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PACKED_KAOLINITE_CLAY_STAIRS = registerBlock("packed_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.PACKED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("packed_kaolinite_clay_stairs")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PACKED_KAOLINITE_CLAY_SLAB = registerBlock("packed_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("packed_kaolinite_clay_slab")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PACKED_KAOLINITE_CLAY_WALL = registerBlock("packed_kaolinite_clay_wall",
            new WallBlock(
                    createSettings("packed_kaolinite_clay_wall")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KAOLINITE_BRICKS = registerBlock("kaolinite_bricks",
            new Block(
                    createSettings("kaolinite_bricks")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_KAOLINITE_BRICKS = registerBlock("white_kaolinite_bricks",
            new Block(
                    createSettings("white_kaolinite_bricks")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_KAOLINITE_BRICKS = registerBlock("light_gray_kaolinite_bricks",
            new Block(
                    createSettings("light_gray_kaolinite_bricks")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_KAOLINITE_BRICKS = registerBlock("gray_kaolinite_bricks",
            new Block(
                    createSettings("gray_kaolinite_bricks")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_KAOLINITE_BRICKS = registerBlock("black_kaolinite_bricks",
            new Block(
                    createSettings("black_kaolinite_bricks")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_KAOLINITE_BRICKS = registerBlock("brown_kaolinite_bricks",
            new Block(
                    createSettings("brown_kaolinite_bricks")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_KAOLINITE_BRICKS = registerBlock("red_kaolinite_bricks",
            new Block(
                    createSettings("red_kaolinite_bricks")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_KAOLINITE_BRICKS = registerBlock("orange_kaolinite_bricks",
            new Block(
                    createSettings("orange_kaolinite_bricks")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_KAOLINITE_BRICKS= registerBlock("yellow_kaolinite_bricks",
            new Block(
                    createSettings("yellow_kaolinite_bricks")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_KAOLINITE_BRICKS = registerBlock("lime_kaolinite_bricks",
            new Block(
                    createSettings("lime_kaolinite_bricks")
                            .mapColor(MapColor.LIME)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_KAOLINITE_BRICKS = registerBlock("green_kaolinite_bricks",
            new Block(
                    createSettings("green_kaolinite_bricks")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_KAOLINITE_BRICKS = registerBlock("cyan_kaolinite_bricks",
            new Block(
                    createSettings("cyan_kaolinite_bricks")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_KAOLINITE_BRICKS = registerBlock("light_blue_kaolinite_bricks",
            new Block(
                    createSettings("light_blue_kaolinite_bricks")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_KAOLINITE_BRICKS = registerBlock("blue_kaolinite_bricks",
            new Block(
                    createSettings("blue_kaolinite_bricks")
                            .mapColor(MapColor.BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_KAOLINITE_BRICKS = registerBlock("purple_kaolinite_bricks",
            new Block(
                    createSettings("purple_kaolinite_bricks")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_KAOLINITE_BRICKS = registerBlock("magenta_kaolinite_bricks",
            new Block(
                    createSettings("magenta_kaolinite_bricks")
                            .mapColor(MapColor.MAGENTA)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_KAOLINITE_BRICKS = registerBlock("pink_kaolinite_bricks",
            new Block(
                    createSettings("pink_kaolinite_bricks")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KAOLINITE_BRICK_STAIRS = registerBlock("kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("kaolinite_brick_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_KAOLINITE_BRICK_STAIRS = registerBlock("white_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.WHITE_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("white_kaolinite_brick_stairs")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_KAOLINITE_BRICK_STAIRS = registerBlock("light_gray_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_GRAY_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("light_gray_kaolinite_brick_stairs")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_KAOLINITE_BRICK_STAIRS = registerBlock("gray_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.GRAY_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("gray_kaolinite_brick_stairs")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_KAOLINITE_BRICK_STAIRS = registerBlock("black_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.BLACK_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("black_kaolinite_brick_stairs")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_KAOLINITE_BRICK_STAIRS = registerBlock("brown_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.BROWN_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("brown_kaolinite_brick_stairs")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_KAOLINITE_BRICK_STAIRS = registerBlock("red_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.RED_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("red_kaolinite_brick_stairs")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_KAOLINITE_BRICK_STAIRS = registerBlock("orange_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.ORANGE_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("orange_kaolinite_brick_stairs")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_KAOLINITE_BRICK_STAIRS = registerBlock("yellow_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.YELLOW_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("yellow_kaolinite_brick_stairs")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_KAOLINITE_BRICK_STAIRS = registerBlock("lime_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.LIME_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("lime_kaolinite_brick_stairs")
                            .mapColor(MapColor.LIME)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_KAOLINITE_BRICK_STAIRS = registerBlock("green_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.GREEN_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("green_kaolinite_brick_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_KAOLINITE_BRICK_STAIRS = registerBlock("cyan_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.CYAN_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("cyan_kaolinite_brick_stairs")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_KAOLINITE_BRICK_STAIRS = registerBlock("light_blue_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_BLUE_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("light_blue_kaolinite_brick_stairs")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_KAOLINITE_BRICK_STAIRS = registerBlock("blue_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.BLUE_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("blue_kaolinite_brick_stairs")
                            .mapColor(MapColor.BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_KAOLINITE_BRICK_STAIRS = registerBlock("purple_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.PURPLE_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("purple_kaolinite_brick_stairs")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_KAOLINITE_BRICK_STAIRS = registerBlock("magenta_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.MAGENTA_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("magenta_kaolinite_brick_stairs")
                            .mapColor(MapColor.MAGENTA)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_KAOLINITE_BRICK_STAIRS = registerBlock("pink_kaolinite_brick_stairs",
            new StairsBlock(
                    ModBlocks.PINK_KAOLINITE_BRICKS.getDefaultState(),
                    createSettings("pink_kaolinite_brick_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KAOLINITE_BRICK_SLAB = registerBlock("kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("kaolinite_brick_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_KAOLINITE_BRICK_SLAB = registerBlock("white_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("white_kaolinite_brick_slab")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_KAOLINITE_BRICK_SLAB = registerBlock("light_gray_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("light_gray_kaolinite_brick_slab")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_KAOLINITE_BRICK_SLAB = registerBlock("gray_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("gray_kaolinite_brick_slab")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_KAOLINITE_BRICK_SLAB = registerBlock("black_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("black_kaolinite_brick_slab")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_KAOLINITE_BRICK_SLAB = registerBlock("brown_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("brown_kaolinite_brick_slab")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_KAOLINITE_BRICK_SLAB = registerBlock("red_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("red_kaolinite_brick_slab")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_KAOLINITE_BRICK_SLAB = registerBlock("orange_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("orange_kaolinite_brick_slab")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_KAOLINITE_BRICK_SLAB = registerBlock("yellow_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("yellow_kaolinite_brick_slab")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_KAOLINITE_BRICK_SLAB = registerBlock("lime_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("lime_kaolinite_brick_slab")
                            .mapColor(MapColor.LIME)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_KAOLINITE_BRICK_SLAB = registerBlock("green_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("green_kaolinite_brick_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_KAOLINITE_BRICK_SLAB = registerBlock("cyan_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("cyan_kaolinite_brick_slab")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_KAOLINITE_BRICK_SLAB = registerBlock("light_blue_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("light_blue_kaolinite_brick_slab")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_KAOLINITE_BRICK_SLAB = registerBlock("blue_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("blue_kaolinite_brick_slab")
                            .mapColor(MapColor.BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_KAOLINITE_BRICK_SLAB = registerBlock("purple_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("purple_kaolinite_brick_slab")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_KAOLINITE_BRICK_SLAB = registerBlock("magenta_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("magenta_kaolinite_brick_slab")
                            .mapColor(MapColor.MAGENTA)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_KAOLINITE_BRICK_SLAB = registerBlock("pink_kaolinite_brick_slab",
            new SlabBlock(
                    createSettings("pink_kaolinite_brick_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block KAOLINITE_BRICK_WALL = registerBlock("kaolinite_brick_wall",
            new WallBlock(
                    createSettings("kaolinite_brick_wall")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_KAOLINITE_BRICK_WALL = registerBlock("white_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("white_kaolinite_brick_wall")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_KAOLINITE_BRICK_WALL = registerBlock("light_gray_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("light_gray_kaolinite_brick_wall")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_KAOLINITE_BRICK_WALL = registerBlock("gray_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("gray_kaolinite_brick_wall")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_KAOLINITE_BRICK_WALL = registerBlock("black_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("black_kaolinite_brick_wall")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_KAOLINITE_BRICK_WALL = registerBlock("brown_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("brown_kaolinite_brick_wall")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_KAOLINITE_BRICK_WALL = registerBlock("red_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("red_kaolinite_brick_wall")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_KAOLINITE_BRICK_WALL = registerBlock("orange_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("orange_kaolinite_brick_wall")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_KAOLINITE_BRICK_WALL = registerBlock("yellow_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("yellow_kaolinite_brick_wall")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_KAOLINITE_BRICK_WALL = registerBlock("lime_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("lime_kaolinite_brick_wall")
                            .mapColor(MapColor.LIME)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_KAOLINITE_BRICK_WALL = registerBlock("green_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("green_kaolinite_brick_wall")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_KAOLINITE_BRICK_WALL = registerBlock("cyan_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("cyan_kaolinite_brick_wall")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_KAOLINITE_BRICK_WALL = registerBlock("light_blue_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("light_blue_kaolinite_brick_wall")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_KAOLINITE_BRICK_WALL = registerBlock("blue_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("blue_kaolinite_brick_wall")
                            .mapColor(MapColor.BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_KAOLINITE_BRICK_WALL = registerBlock("purple_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("purple_kaolinite_brick_wall")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_KAOLINITE_BRICK_WALL = registerBlock("magenta_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("magenta_kaolinite_brick_wall")
                            .mapColor(MapColor.MAGENTA)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_KAOLINITE_BRICK_WALL = registerBlock("pink_kaolinite_brick_wall",
            new WallBlock(
                    createSettings("pink_kaolinite_brick_wall")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARDENED_KAOLINITE_CLAY = registerBlock("hardened_kaolinite_clay",
            new Block(
                    createSettings("hardened_kaolinite_clay")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_HARDENED_KAOLINITE_CLAY = registerBlock("white_hardened_kaolinite_clay",
            new Block(
                    createSettings("white_hardened_kaolinite_clay")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_HARDENED_KAOLINITE_CLAY = registerBlock("light_gray_hardened_kaolinite_clay",
            new Block(
                    createSettings("light_gray_hardened_kaolinite_clay")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_HARDENED_KAOLINITE_CLAY = registerBlock("gray_hardened_kaolinite_clay",
            new Block(
                    createSettings("gray_hardened_kaolinite_clay")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_HARDENED_KAOLINITE_CLAY = registerBlock("black_hardened_kaolinite_clay",
            new Block(
                    createSettings("black_hardened_kaolinite_clay")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_HARDENED_KAOLINITE_CLAY = registerBlock("brown_hardened_kaolinite_clay",
            new Block(
                    createSettings("brown_hardened_kaolinite_clay")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_HARDENED_KAOLINITE_CLAY = registerBlock("red_hardened_kaolinite_clay",
            new Block(
                    createSettings("red_hardened_kaolinite_clay")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_HARDENED_KAOLINITE_CLAY = registerBlock("orange_hardened_kaolinite_clay",
            new Block(
                    createSettings("orange_hardened_kaolinite_clay")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_HARDENED_KAOLINITE_CLAY = registerBlock("yellow_hardened_kaolinite_clay",
            new Block(
                    createSettings("yellow_hardened_kaolinite_clay")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_HARDENED_KAOLINITE_CLAY = registerBlock("lime_hardened_kaolinite_clay",
            new Block(
                    createSettings("lime_hardened_kaolinite_clay")
                            .mapColor(MapColor.LIME)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_HARDENED_KAOLINITE_CLAY = registerBlock("green_hardened_kaolinite_clay",
            new Block(
                    createSettings("green_hardened_kaolinite_clay")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_HARDENED_KAOLINITE_CLAY = registerBlock("cyan_hardened_kaolinite_clay",
            new Block(
                    createSettings("cyan_hardened_kaolinite_clay")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_HARDENED_KAOLINITE_CLAY = registerBlock("light_blue_hardened_kaolinite_clay",
            new Block(
                    createSettings("light_blue_hardened_kaolinite_clay")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_HARDENED_KAOLINITE_CLAY = registerBlock("blue_hardened_kaolinite_clay",
            new Block(
                    createSettings("blue_hardened_kaolinite_clay")
                            .mapColor(MapColor.BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_HARDENED_KAOLINITE_CLAY = registerBlock("purple_hardened_kaolinite_clay",
            new Block(
                    createSettings("purple_hardened_kaolinite_clay")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_HARDENED_KAOLINITE_CLAY = registerBlock("magenta_hardened_kaolinite_clay",
            new Block(
                    createSettings("magenta_hardened_kaolinite_clay")
                            .mapColor(MapColor.MAGENTA)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_HARDENED_KAOLINITE_CLAY = registerBlock("pink_hardened_kaolinite_clay",
            new Block(
                    createSettings("pink_hardened_kaolinite_clay")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("white_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("white_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("light_gray_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("light_gray_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("gray_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("gray_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("black_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("black_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("brown_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("brown_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("red_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.RED_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("red_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("orange_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("orange_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("yellow_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("yellow_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("lime_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.LIME_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("lime_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.LIME)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("green_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("green_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("cyan_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("cyan_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("light_blue_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("light_blue_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("blue_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("blue_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("purple_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("purple_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("magenta_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("magenta_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.MAGENTA)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_HARDENED_KAOLINITE_CLAY_STAIRS = registerBlock("pink_hardened_kaolinite_clay_stairs",
            new StairsBlock(
                    ModBlocks.PINK_HARDENED_KAOLINITE_CLAY.getDefaultState(),
                    createSettings("pink_hardened_kaolinite_clay_stairs")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.OAK_TAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("white_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("white_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("light_gray_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("light_gray_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("gray_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("gray_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.GRAY)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("black_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("black_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.BLACK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("brown_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("brown_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.BROWN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("red_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("red_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.RED)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("orange_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("orange_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("yellow_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("yellow_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.PALE_YELLOW)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("lime_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("lime_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.LIME)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("green_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("green_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.GREEN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("cyan_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("cyan_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.CYAN)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("light_blue_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("light_blue_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("blue_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("blue_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.BLUE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("purple_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("purple_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.PURPLE)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("magenta_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("magenta_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.MAGENTA)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_HARDENED_KAOLINITE_CLAY_SLAB = registerBlock("pink_hardened_kaolinite_clay_slab",
            new SlabBlock(
                    createSettings("pink_hardened_kaolinite_clay_slab")
                            .mapColor(MapColor.PINK)
                            .instrument(NoteBlockInstrument.BASS)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SALT_LAMP = registerBlock("salt_lamp",
            new SaltLampBlock(
                    createSettings("salt_lamp")
                            .mapColor(MapColor.PINK)
                            .solid()
                            .requiresTool()
                            .strength(0.6F)
                            .luminance(state -> 8)
                            .nonOpaque()
                            .pistonBehavior(PistonBehavior.DESTROY)

            )
    );
    public static final Block ROPE = registerBlock("rope",
            new ChainBlock(
                    createSettings("rope")
                            .solid()
                            .strength(0.3F)
                            .sounds(BlockSoundGroup.WOOL)
                            .nonOpaque())
    );
    public static final Block CRUMBLING_STONE_BRICKS = registerBlock("crumbling_stone_bricks",
            new WeakBlock(
                    new ColorCode(Colors.LIGHT_GRAY),
                    createSettings("crumbling_stone_bricks")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.SNARE)
                            .strength(0.5F)
            )
    );
    public static final Block RAW_SUNSTONE = registerBlock("raw_sunstone",
            new Block(
                    createSettings("raw_sunstone")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_SUNSTONE_STAIRS = registerBlock("raw_sunstone_stairs",
            new StairsBlock(
                    ModBlocks.RAW_SUNSTONE.getDefaultState(),
                    createSettings("raw_sunstone_stairs")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_SUNSTONE_SLAB = registerBlock("raw_sunstone_slab",
            new SlabBlock(
                    createSettings("raw_sunstone_slab")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_SUNSTONE_WALL = registerBlock("raw_sunstone_wall",
            new WallBlock(
                    createSettings("raw_sunstone_wall")
                            .mapColor(MapColor.OFF_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SUNSTONE = registerBlock("sunstone",
            new Block(
                    createSettings("sunstone")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SUNSTONE_STAIRS = registerBlock("sunstone_stairs",
            new StairsBlock(
                    ModBlocks.SUNSTONE.getDefaultState(),
                    createSettings("sunstone_stairs")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SUNSTONE_SLAB = registerBlock("sunstone_slab",
            new SlabBlock(
                    createSettings("sunstone_slab")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SUNSTONE_WALL = registerBlock("sunstone_wall",
            new WallBlock(
                    createSettings("sunstone_wall")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_MOONSTONE = registerBlock("raw_moonstone",
            new Block(
                    createSettings("raw_moonstone")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_MOONSTONE_STAIRS = registerBlock("raw_moonstone_stairs",
            new StairsBlock(
                    ModBlocks.RAW_MOONSTONE.getDefaultState(),
                    createSettings("raw_moonstone_stairs")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_MOONSTONE_SLAB = registerBlock("raw_moonstone_slab",
            new SlabBlock(
                    createSettings("raw_moonstone_slab")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RAW_MOONSTONE_WALL = registerBlock("raw_moonstone_wall",
            new WallBlock(
                    createSettings("raw_moonstone_wall")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOONSTONE = registerBlock("moonstone",
            new Block(
                    createSettings("moonstone")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOONSTONE_STAIRS = registerBlock("moonstone_stairs",
            new StairsBlock(
                    ModBlocks.MOONSTONE.getDefaultState(),
                    createSettings("moonstone_stairs")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOONSTONE_SLAB = registerBlock("moonstone_slab",
            new SlabBlock(
                    createSettings("moonstone_slab")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MOONSTONE_WALL = registerBlock("moonstone_wall",
            new WallBlock(
                    createSettings("moonstone_wall")
                            .mapColor(MapColor.LIGHT_BLUE_GRAY)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIMBURGITE = registerBlock("limburgite",
            new Block(
                    createSettings("limburgite")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIMBURGITE_STAIRS = registerBlock("limburgite_stairs",
            new StairsBlock(
                    ModBlocks.LIMBURGITE.getDefaultState(),
                    createSettings("limburgite_stairs")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIMBURGITE_SLAB = registerBlock("limburgite_slab",
            new SlabBlock(
                    createSettings("limburgite_slab")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIMBURGITE_WALL = registerBlock("limburgite_wall",
            new WallBlock(
                    createSettings("limburgite_wall")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_LIMBURGITE = registerBlock("polished_limburgite",
            new Block(
                    createSettings("polished_limburgite")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_LIMBURGITE_STAIRS = registerBlock("polished_limburgite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_LIMBURGITE.getDefaultState(),
                    createSettings("polished_limburgite_stairs")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_LIMBURGITE_SLAB = registerBlock("polished_limburgite_slab",
            new SlabBlock(
                    createSettings("polished_limburgite_slab")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIMBURGITE_TILES = registerBlock("limburgite_tiles",
            new Block(
                    createSettings("limburgite_tiles")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIMBURGITE_TILE_STAIRS = registerBlock("limburgite_tile_stairs",
            new StairsBlock(
                    ModBlocks.LIMBURGITE_TILES.getDefaultState(),
                    createSettings("limburgite_tile_stairs")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );    public static final Block LIMBURGITE_TILE_SLAB = registerBlock("limburgite_tile_slab",
            new SlabBlock(
                    createSettings("limburgite_tile_slab")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MIXED_STONE_BRICKS = registerBlock("mixed_stone_bricks",
            new Block(
                    createSettings("mixed_stone_bricks")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MIXED_STONE_BRICK_STAIRS = registerBlock("mixed_stone_brick_stairs",
            new StairsBlock(
                    ModBlocks.MIXED_STONE_BRICKS.getDefaultState(),
                    createSettings("mixed_stone_brick_stairs")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MIXED_STONE_BRICK_SLAB = registerBlock("mixed_stone_brick_slab",
            new SlabBlock(
                    createSettings("mixed_stone_brick_slab")
                            .mapColor(MapColor.STONE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HAWAIITE = registerBlock("hawaiite",
            new Block(
                    createSettings("hawaiite")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HAWAIITE_STAIRS = registerBlock("hawaiite_stairs",
            new StairsBlock(
                    ModBlocks.HAWAIITE.getDefaultState(),
                    createSettings("hawaiite_stairs")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HAWAIITE_SLAB = registerBlock("hawaiite_slab",
            new SlabBlock(
                    createSettings("hawaiite_slab")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block HAWAIITE_WALL = registerBlock("hawaiite_wall",
            new WallBlock(
                    createSettings("hawaiite_wall")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HAWAIITE = registerBlock("polished_hawaiite",
            new Block(
                    createSettings("polished_hawaiite")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HAWAIITE_STAIRS = registerBlock("polished_hawaiite_stairs",
            new StairsBlock(
                    ModBlocks.POLISHED_HAWAIITE.getDefaultState(),
                    createSettings("polished_hawaiite_stairs")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block POLISHED_HAWAIITE_SLAB = registerBlock("polished_hawaiite_slab",
            new SlabBlock(
                    createSettings("polished_hawaiite_slab")
                            .mapColor(MapColor.DEEPSLATE_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SCORIACEOUS_LAPILLI = registerBlock("scoriaceous_lapilli",
            new ColoredFallingBlock(
                    new ColorCode(-8356741),
                    createSettings("scoriaceous_lapilli")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.SNARE)
                            .strength(0.5F)
                            .sounds(BlockSoundGroup.GRAVEL)
            )
    );
    public static final Block SCORIA = registerBlock("scoria",
            new Block(
                    createSettings("scoria")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block SCORIA_STAIRS = registerBlock("scoria_stairs",
            new StairsBlock(
                    ModBlocks.SCORIA.getDefaultState(),
                    createSettings("scoria_stairs")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SCORIA_SLAB = registerBlock("scoria_slab",
            new SlabBlock(
                    createSettings("scoria_slab")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block SCORIA_WALL = registerBlock("scoria_wall",
            new WallBlock(
                    createSettings("scoria_wall")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PUMICEOUS_LAPILLI = registerBlock("pumiceous_lapilli",
            new ColoredFallingBlock(
                    new ColorCode(-8356741),
                    createSettings("pumiceous_lapilli")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.SNARE)
                            .strength(0.5F)
                            .sounds(BlockSoundGroup.GRAVEL)
            )
    );
    public static final Block PUMICE = registerBlock("pumice",
            new Block(
                    createSettings("pumice")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 1.0F)
            )
    );
    public static final Block PUMICE_STAIRS = registerBlock("pumice_stairs",
            new StairsBlock(
                    ModBlocks.PUMICE.getDefaultState(),
                    createSettings("pumice_stairs")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PUMICE_SLAB = registerBlock("pumice_slab",
            new SlabBlock(
                    createSettings("pumice_slab")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PUMICE_WALL = registerBlock("pumice_wall",
            new WallBlock(
                    createSettings("pumice_wall")
                            .mapColor(MapColor.LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANCIENT_BRICKS = registerBlock("ancient_bricks",
            new Block(
                    createSettings("ancient_bricks")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_ANCIENT_BRICKS = registerBlock("white_ancient_bricks",
            new Block(
                    createSettings("white_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_ANCIENT_BRICKS = registerBlock("light_gray_ancient_bricks",
            new Block(
                    createSettings("light_gray_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_ANCIENT_BRICKS = registerBlock("gray_ancient_bricks",
            new Block(
                    createSettings("gray_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_ANCIENT_BRICKS = registerBlock("black_ancient_bricks",
            new Block(
                    createSettings("black_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_ANCIENT_BRICKS = registerBlock("brown_ancient_bricks",
            new Block(
                    createSettings("brown_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_ANCIENT_BRICKS = registerBlock("red_ancient_bricks",
            new Block(
                    createSettings("red_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_ANCIENT_BRICKS = registerBlock("orange_ancient_bricks",
            new Block(
                    createSettings("orange_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_ANCIENT_BRICKS = registerBlock("yellow_ancient_bricks",
            new Block(
                    createSettings("yellow_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_ANCIENT_BRICKS = registerBlock("lime_ancient_bricks",
            new Block(
                    createSettings("lime_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_LIME)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_ANCIENT_BRICKS = registerBlock("green_ancient_bricks",
            new Block(
                    createSettings("green_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_ANCIENT_BRICKS = registerBlock("cyan_ancient_bricks",
            new Block(
                    createSettings("cyan_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_ANCIENT_BRICKS = registerBlock("light_blue_ancient_bricks",
            new Block(
                    createSettings("light_blue_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_ANCIENT_BRICKS = registerBlock("blue_ancient_bricks",
            new Block(
                    createSettings("blue_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_ANCIENT_BRICKS = registerBlock("purple_ancient_bricks",
            new Block(
                    createSettings("purple_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_PURPLE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_ANCIENT_BRICKS = registerBlock("magenta_ancient_bricks",
            new Block(
                    createSettings("magenta_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_MAGENTA)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_ANCIENT_BRICKS = registerBlock("pink_ancient_bricks",
            new Block(
                    createSettings("pink_ancient_bricks")
                            .mapColor(MapColor.TERRACOTTA_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANCIENT_BRICK_STAIRS = registerBlock("ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.ANCIENT_BRICKS.getDefaultState(),
                    createSettings("ancient_brick_stairs")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block WHITE_ANCIENT_BRICK_STAIRS = registerBlock("white_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.WHITE_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("white_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_ANCIENT_BRICK_STAIRS = registerBlock("light_gray_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("light_gray_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_ANCIENT_BRICK_STAIRS = registerBlock("gray_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.GRAY_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("gray_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_ANCIENT_BRICK_STAIRS = registerBlock("black_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.BLACK_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("black_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_ANCIENT_BRICK_STAIRS = registerBlock("brown_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.BROWN_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("brown_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_ANCIENT_BRICK_STAIRS = registerBlock("red_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.RED_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("red_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_ANCIENT_BRICK_STAIRS = registerBlock("orange_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.ORANGE_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("orange_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_ANCIENT_BRICK_STAIRS = registerBlock("yellow_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.YELLOW_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("yellow_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_ANCIENT_BRICK_STAIRS = registerBlock("lime_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.LIME_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("lime_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIME)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_ANCIENT_BRICK_STAIRS = registerBlock("green_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.GREEN_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("green_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_ANCIENT_BRICK_STAIRS = registerBlock("cyan_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.CYAN_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("cyan_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_ANCIENT_BRICK_STAIRS = registerBlock("light_blue_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("light_blue_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_ANCIENT_BRICK_STAIRS = registerBlock("blue_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.BLUE_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("blue_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_ANCIENT_BRICK_STAIRS = registerBlock("purple_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.PURPLE_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("purple_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_PURPLE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_ANCIENT_BRICK_STAIRS = registerBlock("magenta_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.MAGENTA_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("magenta_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_MAGENTA)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_ANCIENT_BRICK_STAIRS = registerBlock("pink_ancient_brick_stairs",
            new StairsBlock(
                    ModBlocks.PINK_ANCIENT_BRICKS.getDefaultState(),
                    createSettings("pink_ancient_brick_stairs")
                            .mapColor(MapColor.TERRACOTTA_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ANCIENT_BRICK_SLAB = registerBlock("ancient_brick_slab",
            new SlabBlock(
                    createSettings("ancient_brick_slab")
                            .mapColor(MapColor.ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RADISH_CROP = registerBlockNoItem("radish_crop",
            new RadishCropBlock(
                    createSettings("radish_crop")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.CROP)
                            .pistonBehavior(PistonBehavior.DESTROY)
            )
    );
    public static final Block LEEK = registerBlockNoItem("leek",
            new LeekCropBlock(
                    createSettings("leek")
                            .mapColor(MapColor.DARK_GREEN)
                            .noCollision()
                            .ticksRandomly()
                            .breakInstantly()
                            .sounds(BlockSoundGroup.CROP)
                            .pistonBehavior(PistonBehavior.DESTROY)
                            .offset(AbstractBlock.OffsetType.XZ)

            )
    );

    public static final Block GIANT_RED_RADISH = registerBlock("giant_red_radish",
            new GiantRadishBlock(
                    createSettings("giant_red_radish")
                            .mapColor(MapColor.RED)
                            .sounds(BlockSoundGroup.MOSS_BLOCK)
                            .pistonBehavior(PistonBehavior.NORMAL)
                            .nonOpaque()
            )
    );
    public static final Block GIANT_BLACK_RADISH = registerBlock("giant_black_radish",
            new GiantRadishBlock(
                    createSettings("giant_black_radish")
                            .mapColor(MapColor.BLACK)
                            .sounds(BlockSoundGroup.MOSS_BLOCK)
                            .pistonBehavior(PistonBehavior.NORMAL)
                            .nonOpaque()
            )
    );
    public static final Block GIANT_WHITE_RADISH = registerBlock("giant_white_radish",
            new GiantRadishBlock(
                    createSettings("giant_white_radish")
                            .mapColor(MapColor.WHITE)
                            .sounds(BlockSoundGroup.MOSS_BLOCK)
                            .pistonBehavior(PistonBehavior.NORMAL)
                            .nonOpaque()
            )
    );


    public static final Block POTTERY_KILN = registerBlock("pottery_kiln",
            new PotteryKilnBlock(
                    createSettings("pottery_kiln")
                            .mapColor(MapColor.WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );

    public static final Block BOTANY_TABLE = registerBlock("botany_table",
            new Block(
                    createSettings("botany_table")
                            .mapColor(MapColor.SPRUCE_BROWN)
            )
    );


    public static final Block WHITE_ANCIENT_BRICK_SLAB = registerBlock("white_ancient_brick_slab",
            new SlabBlock(
                    createSettings("white_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_GRAY_ANCIENT_BRICK_SLAB = registerBlock("light_gray_ancient_brick_slab",
            new SlabBlock(
                    createSettings("light_gray_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GRAY_ANCIENT_BRICK_SLAB = registerBlock("gray_ancient_brick_slab",
            new SlabBlock(
                    createSettings("gray_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLACK_ANCIENT_BRICK_SLAB = registerBlock("black_ancient_brick_slab",
            new SlabBlock(
                    createSettings("black_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BROWN_ANCIENT_BRICK_SLAB = registerBlock("brown_ancient_brick_slab",
            new SlabBlock(
                    createSettings("brown_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_BROWN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block RED_ANCIENT_BRICK_SLAB = registerBlock("red_ancient_brick_slab",
            new SlabBlock(
                    createSettings("red_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block ORANGE_ANCIENT_BRICK_SLAB = registerBlock("orange_ancient_brick_slab",
            new SlabBlock(
                    createSettings("orange_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block YELLOW_ANCIENT_BRICK_SLAB = registerBlock("yellow_ancient_brick_slab",
            new SlabBlock(
                    createSettings("yellow_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_YELLOW)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIME_ANCIENT_BRICK_SLAB = registerBlock("lime_ancient_brick_slab",
            new SlabBlock(
                    createSettings("lime_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_LIME)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block GREEN_ANCIENT_BRICK_SLAB = registerBlock("green_ancient_brick_slab",
            new SlabBlock(
                    createSettings("green_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block CYAN_ANCIENT_BRICK_SLAB = registerBlock("cyan_ancient_brick_slab",
            new SlabBlock(
                    createSettings("cyan_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_CYAN)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block LIGHT_BLUE_ANCIENT_BRICK_SLAB = registerBlock("light_blue_ancient_brick_slab",
            new SlabBlock(
                    createSettings("light_blue_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block BLUE_ANCIENT_BRICK_SLAB = registerBlock("blue_ancient_brick_slab",
            new SlabBlock(
                    createSettings("blue_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_BLUE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PURPLE_ANCIENT_BRICK_SLAB = registerBlock("purple_ancient_brick_slab",
            new SlabBlock(
                    createSettings("purple_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_PURPLE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block MAGENTA_ANCIENT_BRICK_SLAB = registerBlock("magenta_ancient_brick_slab",
            new SlabBlock(
                    createSettings("magenta_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_MAGENTA)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block PINK_ANCIENT_BRICK_SLAB = registerBlock("pink_ancient_brick_slab",
            new SlabBlock(
                    createSettings("pink_ancient_brick_slab")
                            .mapColor(MapColor.TERRACOTTA_PINK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresTool()
                            .strength(1.5F, 6.0F)
            )
    );
    public static final Block TRIPLE_FLOWER_POT = registerBlock("triple_flower_pot"
            , createTripleFlowerPotBlock(Blocks.AIR, "triple_flower_pot"));

    public static final Block POTTED_HOT_PINK_HYACINTH = registerBlockNoItem("potted_hot_pink_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.HOT_PINK_HYACINTH, "potted_hot_pink_hyacinth"));
    public static final Block POTTED_CORAL_HYACINTH = registerBlockNoItem("potted_coral_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.CORAL_HYACINTH, "potted_coral_hyacinth"));
    public static final Block POTTED_YELLOW_HYACINTH = registerBlockNoItem("potted_yellow_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.YELLOW_HYACINTH, "potted_yellow_hyacinth"));
    public static final Block POTTED_BLUE_HYACINTH = registerBlockNoItem("potted_blue_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.BLUE_HYACINTH, "potted_blue_hyacinth"));
    public static final Block POTTED_PURPLE_HYACINTH = registerBlockNoItem("potted_purple_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.PURPLE_HYACINTH, "potted_purple_hyacinth"));
    public static final Block POTTED_INDIGO_HYACINTH = registerBlockNoItem("potted_indigo_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.INDIGO_HYACINTH, "potted_indigo_hyacinth"));
    public static final Block POTTED_PINK_HYACINTH = registerBlockNoItem("potted_pink_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.PINK_HYACINTH, "potted_pink_hyacinth"));
    public static final Block POTTED_LIGHT_PINK_HYACINTH = registerBlockNoItem("potted_light_pink_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.LIGHT_PINK_HYACINTH, "potted_light_pink_hyacinth"));
    public static final Block POTTED_WHITE_HYACINTH = registerBlockNoItem("potted_white_hyacinth"
            , createTripleFlowerPotBlock(ModBlocks.WHITE_HYACINTH, "potted_white_hyacinth"));

    public static final Block POTTED_RED_NEMESIA = registerBlockNoItem("potted_red_nemesia"
            , createTripleFlowerPotBlock(ModBlocks.RED_NEMESIA, "potted_red_nemesia"));

    public static final Block CAMOUFLAGED_FLOWER_POT = registerBlock("camouflaged_flower_pot"
            , createCamouflagedFlowerPotBlock(Blocks.AIR, "camouflaged_flower_pot"));

    public static final Block CAMOUFLAGED_POTTED_SMALL_BUSH = registerBlockNoItem("camouflaged_potted_small_bush"
            , createCamouflagedFlowerPotBlock(ModBlocks.SMALL_BUSH, "camouflaged_potted_small_bush"));
    public static final Block CAMOUFLAGED_POTTED_LARGE_BUSH = registerBlockNoItem("camouflaged_potted_large_bush"
            , createCamouflagedFlowerPotBlock(ModBlocks.LARGE_BUSH, "camouflaged_potted_large_bush"));
    public static final Block CAMOUFLAGED_POTTED_SHORT_STINGING_NETTLE = registerBlockNoItem("camouflaged_potted_short_stinging_nettle"
            , createCamouflagedFlowerPotBlock(ModBlocks.SHORT_STINGING_NETTLE, "camouflaged_potted_short_stinging_nettle"));
    public static final Block CAMOUFLAGED_POTTED_DARK_WILD_GRASS = registerBlockNoItem("camouflaged_potted_dark_wild_grass"
            , createCamouflagedFlowerPotBlock(ModBlocks.DARK_WILD_GRASS, "camouflaged_potted_dark_wild_grass"));
    public static final Block CAMOUFLAGED_POTTED_LIGHT_WILD_GRASS = registerBlockNoItem("camouflaged_potted_light_wild_grass"
            , createCamouflagedFlowerPotBlock(ModBlocks.LIGHT_WILD_GRASS, "camouflaged_potted_light_wild_grass"));
    public static final Block CAMOUFLAGED_POTTED_OXYRIA = registerBlockNoItem("camouflaged_potted_oxyria"
            , createCamouflagedFlowerPotBlock(ModBlocks.OXYRIA, "camouflaged_potted_oxyria"));
    public static final Block CAMOUFLAGED_POTTED_SUGAR_MAPLE_SAPLING = registerBlockNoItem("camouflaged_potted_sugar_maple_sapling"
            , createCamouflagedFlowerPotBlock(ModBlocks.SUGAR_MAPLE_SAPLING, "camouflaged_potted_sugar_maple_sapling"));
    public static final Block CAMOUFLAGED_POTTED_WHITE_PINE_SAPLING = registerBlockNoItem("camouflaged_potted_white_pine_sapling"
            , createCamouflagedFlowerPotBlock(ModBlocks.WHITE_PINE_SAPLING, "camouflaged_potted_white_pine_sapling"));
    public static final Block CAMOUFLAGED_POTTED_YEW_SAPLING = registerBlockNoItem("camouflaged_potted_yew_sapling"
            , createCamouflagedFlowerPotBlock(ModBlocks.YEW_SAPLING, "camouflaged_potted_yew_sapling"));
    public static final Block CAMOUFLAGED_POTTED_FORSYTHIA_SAPLING = registerBlockNoItem("camouflaged_potted_forsythia_sapling"
            , createCamouflagedFlowerPotBlock(ModBlocks.FORSYTHIA_SAPLING, "camouflaged_potted_forsythia_sapling"));
    public static final Block CAMOUFLAGED_POTTED_JAPANESE_MAPLE_SAPLING = registerBlockNoItem("camouflaged_potted_japanese_maple_sapling"
            , createCamouflagedFlowerPotBlock(ModBlocks.JAPANESE_MAPLE_SAPLING, "camouflaged_potted_japanese_maple_sapling"));


    public static final Block CAMOUFLAGED_POTTED_FERN = registerBlockNoItem("camouflaged_potted_fern"
            , createCamouflagedFlowerPotBlock(Blocks.FERN, "camouflaged_potted_fern"));
    public static final Block CAMOUFLAGED_POTTED_CACTUS = registerBlockNoItem("camouflaged_potted_cactus"
            , createCamouflagedFlowerPotBlock(Blocks.CACTUS, "camouflaged_potted_cactus"));
    public static final Block CAMOUFLAGED_POTTED_DEAD_BUSH = registerBlockNoItem("camouflaged_potted_dead_bush"
            , createCamouflagedFlowerPotBlock(Blocks.DEAD_BUSH, "camouflaged_potted_dead_bush"));
    public static final Block CAMOUFLAGED_POTTED_BAMBOO = registerBlockNoItem("camouflaged_potted_bamboo"
            , createCamouflagedFlowerPotBlock(Blocks.BAMBOO, "camouflaged_potted_bamboo"));
    public static final Block CAMOUFLAGED_POTTED_AZALEA_BUSH = registerBlockNoItem("camouflaged_potted_azalea_bush"
            , createCamouflagedFlowerPotBlock(Blocks.AZALEA, "camouflaged_potted_azalea_bush"));
    public static final Block CAMOUFLAGED_POTTED_OAK_SAPLING = registerBlockNoItem("camouflaged_potted_oak_sapling"
            , createCamouflagedFlowerPotBlock(Blocks.OAK_SAPLING, "camouflaged_potted_oak_sapling"));
    public static final Block CAMOUFLAGED_POTTED_SPRUCE_SAPLING = registerBlockNoItem("camouflaged_potted_spruce_sapling"
            , createCamouflagedFlowerPotBlock(Blocks.SPRUCE_SAPLING, "camouflaged_potted_spruce_sapling"));
    public static final Block CAMOUFLAGED_POTTED_BIRCH_SAPLING = registerBlockNoItem("camouflaged_potted_birch_sapling"
            , createCamouflagedFlowerPotBlock(Blocks.BIRCH_SAPLING, "camouflaged_potted_birch_sapling"));
    public static final Block CAMOUFLAGED_POTTED_JUNGLE_SAPLING = registerBlockNoItem("camouflaged_potted_jungle_sapling"
            , createCamouflagedFlowerPotBlock(Blocks.JUNGLE_SAPLING, "camouflaged_potted_jungle_sapling"));
    public static final Block CAMOUFLAGED_POTTED_ACACIA_SAPLING = registerBlockNoItem("camouflaged_potted_acacia_sapling"
            , createCamouflagedFlowerPotBlock(Blocks.ACACIA_SAPLING, "camouflaged_potted_acacia_sapling"));
    public static final Block CAMOUFLAGED_POTTED_DARK_OAK_SAPLING = registerBlockNoItem("camouflaged_potted_dark_oak_sapling"
            , createCamouflagedFlowerPotBlock(Blocks.DARK_OAK_SAPLING, "camouflaged_potted_dark_oak_sapling"));
    public static final Block CAMOUFLAGED_POTTED_MANGROVE_PROPAGULE = registerBlockNoItem("camouflaged_potted_mangrove_propagule"
            , createCamouflagedFlowerPotBlock(Blocks.MANGROVE_PROPAGULE, "camouflaged_potted_mangrove_propagule"));
    public static final Block CAMOUFLAGED_POTTED_CHERRY_SAPLING = registerBlockNoItem("camouflaged_potted_cherry_sapling"
            , createCamouflagedFlowerPotBlock(Blocks.CHERRY_SAPLING, "camouflaged_potted_cherry_sapling"));

    public static final Block FANCY_LAVENDER_BALL_POT = registerBlock("fancy_lavender_ball_pot"
            , createFancyFlowerPot_LVD(Blocks.AIR, "fancy_lavender_ball_pot"));
    public static final Block FANCY_POTTED_LAVENDER_BALL = registerBlockNoItem("fancy_potted_lavender_ball"
            , createFancyFlowerPot_LVD(ModBlocks.LAVENDER_BALL, "fancy_potted_lavender_ball"));

    public static final Block FANCY_DOG_ROSE_BUSH_POT = registerBlock("fancy_dog_rose_bush_pot"
            , createFancyFlowerPot_DRB(Blocks.AIR, "fancy_dog_rose_bush_pot"));
    public static final Block FANCY_POTTED_DOG_ROSE_BUSH = registerBlockNoItem("fancy_potted_dog_rose_bush"
            , createFancyFlowerPot_DRB(ModBlocks.DOG_ROSE_BUSH, "fancy_potted_dog_rose_bush"));

    public static final Block FANCY_DARK_WILD_GRASS_POT = registerBlock("fancy_dark_wild_grass_pot"
            , createFancyFlowerPot_DWG(Blocks.AIR, "fancy_dark_wild_grass_pot"));
    public static final Block FANCY_POTTED_DARK_WILD_GRASS = registerBlockNoItem("fancy_potted_dark_wild_grass"
            , createFancyFlowerPot_DWG(ModBlocks.DARK_WILD_GRASS, "fancy_potted_dark_wild_grass"));

    public static final Block FANCY_SKY_BLUE_WALL_IRIS_POT = registerBlock("fancy_sky_blue_wall_iris_pot"
            , createFancyFlowerPot_SWI(Blocks.AIR, "fancy_sky_blue_wall_iris_pot"));
    public static final Block FANCY_POTTED_SKY_BLUE_WALL_IRIS = registerBlockNoItem("fancy_potted_sky_blue_wall_iris"
            , createFancyFlowerPot_SWI(ModBlocks.SKY_BLUE_WALL_IRIS, "fancy_potted_sky_blue_wall_iris"));

    public static final Block FANCY_JAPANESE_QUINCE_POT = registerBlock("fancy_japanese_quince_pot"
            , createFancyFlowerPot_JPQ(Blocks.AIR, "fancy_japanese_quince_pot"));
    public static final Block FANCY_POTTED_JAPANESE_QUINCE = registerBlockNoItem("fancy_potted_japanese_quince"
            , createFancyFlowerPot_JPQ(ModBlocks.JAPANESE_QUINCE, "fancy_potted_japanese_quince"));

    public static final Block FANCY_YELLOW_VIOLA_TRICOLOR_POT = registerBlock("fancy_yellow_viola_tricolor_pot"
            , createFancyFlowerPot_YLV(Blocks.AIR, "fancy_yellow_viola_tricolor_pot"));
    public static final Block FANCY_POTTED_YELLOW_VIOLA_TRICOLOR = registerBlockNoItem("fancy_potted_yellow_viola_tricolor"
            , createFancyFlowerPot_YLV(ModBlocks.YELLOW_VIOLA_TRICOLOR, "fancy_potted_yellow_viola_tricolor"));

    public static final Block FANCY_LIGHT_PINK_VIOLA_TRICOLOR_POT = registerBlock("fancy_light_pink_viola_tricolor_pot"
            , createFancyFlowerPot_LPV(Blocks.AIR, "fancy_light_pink_viola_tricolor_pot"));
    public static final Block FANCY_POTTED_LIGHT_PINK_VIOLA_TRICOLOR = registerBlockNoItem("fancy_potted_light_pink_viola_tricolor"
            , createFancyFlowerPot_LPV(ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR, "fancy_potted_light_pink_viola_tricolor"));

    public static final Block FANCY_PURPLE_CROWN_VIOLA_TRICOLOR_POT = registerBlock("fancy_purple_crown_viola_tricolor_pot"
            , createFancyFlowerPot_PCV(Blocks.AIR, "fancy_purple_crown_viola_tricolor_pot"));
    public static final Block FANCY_POTTED_PURPLE_CROWN_VIOLA_TRICOLOR = registerBlockNoItem("fancy_potted_purple_crown_viola_tricolor"
            , createFancyFlowerPot_PCV(ModBlocks.PURPLE_CROWN_VIOLA_TRICOLOR, "fancy_potted_purple_crown_viola_tricolor"));

    public static final Block FANCY_BLUE_HYACINTH_POT = registerBlock("fancy_blue_hyacinth_pot"
            , createFancyFlowerPot_BHY(Blocks.AIR, "fancy_blue_hyacinth_pot"));
    public static final Block FANCY_POTTED_BLUE_HYACINTH = registerBlockNoItem("fancy_potted_blue_hyacinth"
            , createFancyFlowerPot_BHY(ModBlocks.BLUE_HYACINTH, "fancy_potted_blue_hyacinth"));

    public static final Block FANCY_INDIGO_HYACINTH_POT = registerBlock("fancy_indigo_hyacinth_pot"
            , createFancyFlowerPot_IHY(Blocks.AIR, "fancy_indigo_hyacinth_pot"));
    public static final Block FANCY_POTTED_INDIGO_HYACINTH = registerBlockNoItem("fancy_potted_indigo_hyacinth"
            , createFancyFlowerPot_IHY(ModBlocks.INDIGO_HYACINTH, "fancy_potted_indigo_hyacinth"));

    public static final Block FANCY_WHITE_HYACINTH_POT = registerBlock("fancy_white_hyacinth_pot"
            , createFancyFlowerPot_WHY(Blocks.AIR, "fancy_white_hyacinth_pot"));
    public static final Block FANCY_POTTED_WHITE_HYACINTH = registerBlockNoItem("fancy_potted_white_hyacinth"
            , createFancyFlowerPot_WHY(ModBlocks.WHITE_HYACINTH, "fancy_potted_white_hyacinth"));

    public static final Block FANCY_BLANKET_FLOWER_POT = registerBlock("fancy_blanket_flower_pot"
            , createFancyFlowerPot_0BF(Blocks.AIR, "fancy_blanket_flower_pot"));
    public static final Block FANCY_POTTED_BLANKET_FLOWER = registerBlockNoItem("fancy_potted_blanket_flower"
            , createFancyFlowerPot_0BF(ModBlocks.BLANKET_FLOWER, "fancy_potted_blanket_flower"));

    public static final Block FANCY_RED_BLANKET_FLOWER_POT = registerBlock("fancy_red_blanket_flower_pot"
            , createFancyDirectionalFlowerPotBlock_RBF(Blocks.AIR, "fancy_red_blanket_flower_pot"));
    public static final Block FANCY_POTTED_RED_BLANKET_FLOWER = registerBlockNoItem("fancy_potted_red_blanket_flower"
            , createFancyDirectionalFlowerPotBlock_RBF(ModBlocks.RED_BLANKET_FLOWER, "fancy_potted_red_blanket_flower"));

    public static final Block FANCY_EUPHORBIA_X_MARTINI_POT = registerBlock("fancy_euphorbia_x_martini_pot"
            , createFancyFlowerPot_EXM(Blocks.AIR, "fancy_euphorbia_x_martini_pot"));
    public static final Block FANCY_POTTED_EUPHORBIA_X_MARTINI = registerBlockNoItem("fancy_potted_euphorbia_x_martini"
            , createFancyFlowerPot_EXM(ModBlocks.EUPHORBIA_X_MARTINI, "fancy_potted_euphorbia_x_martini"));

    public static final Block FANCY_SILVER_VASE_POT = registerBlock("fancy_silver_vase_pot"
            , createFancyFlowerPot_SIV(Blocks.AIR, "fancy_silver_vase_pot"));
    public static final Block FANCY_POTTED_SILVER_VASE = registerBlockNoItem("fancy_potted_silver_vase"
            , createFancyFlowerPot_SIV(ModBlocks.SILVER_VASE, "fancy_potted_silver_vase"));

    public static final Block FANCY_WILD_COSMOS_AND_BACHELOR_BUTTONS_POT = registerBlock("fancy_wild_cosmos_and_bachelor_buttons_pot"
            , createFancyFlowerPot_WAB(Blocks.AIR, "fancy_wild_cosmos_and_bachelor_buttons_pot"));
    public static final Block FANCY_POTTED_WILD_COSMOS_AND_BACHELOR_BUTTONS = registerBlockNoItem("fancy_potted_wild_cosmos_and_bachelor_buttons"
            , createFancyFlowerPot_WAB(ModBlocks.WILD_COSMOS_AND_BACHELOR_BUTTONS, "fancy_potted_wild_cosmos_and_bachelor_buttons"));

    public static final Block FANCY_AZALEA_POT = registerBlock("fancy_azalea_pot"
            , createFancyFlowerPot_AZA(Blocks.AIR, "fancy_azalea_pot"));
    public static final Block FANCY_POTTED_AZALEA = registerBlockNoItem("fancy_potted_azalea"
            , createFancyFlowerPot_AZA(Blocks.AZALEA, "fancy_potted_azalea"));

    public static final Block FANCY_FLOWERING_AZALEA_POT = registerBlock("fancy_flowering_azalea_pot"
            , createFancyFlowerPot_FLA(Blocks.AIR, "fancy_flowering_azalea_pot"));
    public static final Block FANCY_POTTED_FLOWERING_AZALEA = registerBlockNoItem("fancy_potted_flowering_azalea"
            , createFancyFlowerPot_FLA(Blocks.FLOWERING_AZALEA, "fancy_potted_flowering_azalea"));

    public static final Block FANCY_RED_MUSHROOM_POT = registerBlock("fancy_red_mushroom_pot"
            , createFancyDirectionalFlowerPotBlock_RMH(Blocks.AIR, "fancy_red_mushroom_pot"));
    public static final Block FANCY_POTTED_RED_MUSHROOM = registerBlockNoItem("fancy_potted_red_mushroom"
            , createFancyDirectionalFlowerPotBlock_RMH(Blocks.RED_MUSHROOM, "fancy_potted_red_mushroom"));

    public static final Block FANCY_DEAD_BUSH_POT = registerBlock("fancy_dead_bush_pot"
            , createFancyFlowerPot_DDB(Blocks.AIR, "fancy_dead_bush_pot"));
    public static final Block FANCY_POTTED_DEAD_BUSH = registerBlockNoItem("fancy_potted_dead_bush"
            , createFancyFlowerPot_DDB(Blocks.DEAD_BUSH, "fancy_potted_dead_bush"));

    public static final Block FANCY_ALLIUM_POT = registerBlock("fancy_allium_pot"
            , createFancyFlowerPot_AUM(Blocks.AIR, "fancy_allium_pot"));
    public static final Block FANCY_POTTED_ALLIUM = registerBlockNoItem("fancy_potted_allium"
            , createFancyFlowerPot_AUM(Blocks.ALLIUM, "fancy_potted_allium"));

    public static final Block FANCY_RED_TULIP_POT = registerBlock("fancy_red_tulip_pot"
            , createFancyFlowerPot_RTL(Blocks.AIR, "fancy_red_tulip_pot"));
    public static final Block FANCY_POTTED_RED_TULIP = registerBlockNoItem("fancy_potted_red_tulip"
            , createFancyFlowerPot_RTL(Blocks.RED_TULIP, "fancy_potted_red_tulip"));

    public static final Block FANCY_ORANGE_TULIP_POT = registerBlock("fancy_orange_tulip_pot"
            , createFancyFlowerPot_OTL(Blocks.AIR, "fancy_orange_tulip_pot"));
    public static final Block FANCY_POTTED_ORANGE_TULIP = registerBlockNoItem("fancy_potted_orange_tulip"
            , createFancyFlowerPot_OTL(Blocks.ORANGE_TULIP, "fancy_potted_orange_tulip"));

    public static final Block FANCY_PINK_TULIP_POT = registerBlock("fancy_pink_tulip_pot"
            , createFancyDirectionalFlowerPotBlock_PTL(Blocks.AIR, "fancy_pink_tulip_pot"));
    public static final Block FANCY_POTTED_PINK_TULIP = registerBlockNoItem("fancy_potted_pink_tulip"
            , createFancyDirectionalFlowerPotBlock_PTL(Blocks.PINK_TULIP, "fancy_potted_pink_tulip"));

    public static final Block FANCY_CORNFLOWER_POT = registerBlock("fancy_cornflower_pot"
            , createFancyFlowerPot_CRN(Blocks.AIR, "fancy_cornflower_pot"));
    public static final Block FANCY_POTTED_CORNFLOWER = registerBlockNoItem("fancy_potted_cornflower"
            , createFancyFlowerPot_CRN(Blocks.CORNFLOWER, "fancy_potted_cornflower"));

    public static final Block FANCY_LILY_OF_THE_VALLEY_POT = registerBlock("fancy_lily_of_the_valley_pot"
            , createFancyFlowerPot_LOV(Blocks.AIR, "fancy_lily_of_the_valley_pot"));
    public static final Block FANCY_POTTED_LILY_OF_THE_VALLEY = registerBlockNoItem("fancy_potted_lily_of_the_valley"
            , createFancyFlowerPot_LOV(Blocks.LILY_OF_THE_VALLEY, "fancy_potted_lily_of_the_valley"));

    public static final Block FANCY_WITHER_ROSE_POT = registerBlock("fancy_wither_rose_pot"
            , createFancyDirectionalFlowerPotBlock_WIR(Blocks.AIR, "fancy_wither_rose_pot"));
    public static final Block FANCY_POTTED_WITHER_ROSE = registerBlockNoItem("fancy_potted_wither_rose"
            , createFancyDirectionalFlowerPotBlock_WIR(Blocks.WITHER_ROSE, "fancy_potted_wither_rose"));

    public static final Block FANCY_SUNFLOWER_POT = registerBlock("fancy_sunflower_pot"
            , createFancyFlowerPot_SNF(Blocks.AIR, "fancy_sunflower_pot"));
    public static final Block FANCY_POTTED_SUNFLOWER = registerBlockNoItem("fancy_potted_sunflower"
            , createFancyFlowerPot_SNF(Blocks.SUNFLOWER, "fancy_potted_sunflower"));

    public static final Block FANCY_ROSE_BUSH_POT = registerBlock("fancy_rose_bush_pot"
            , createFancyFlowerPot_ROB(Blocks.AIR, "fancy_rose_bush_pot"));
    public static final Block FANCY_POTTED_ROSE_BUSH = registerBlockNoItem("fancy_potted_rose_bush"
            , createFancyFlowerPot_ROB(Blocks.ROSE_BUSH, "fancy_potted_rose_bush"));

    public static final Block FANCY_POPPY_POT = registerBlock("fancy_poppy_pot"
            , createFancyFlowerPot_POP(Blocks.AIR, "fancy_poppy_pot"));
    public static final Block FANCY_POTTED_POPPY = registerBlockNoItem("fancy_potted_poppy"
            , createFancyFlowerPot_POP(Blocks.POPPY, "fancy_potted_poppy"));


    public static Block createTripleFlowerPotBlock(Block flower, String name) {
        return new TripleFlowerPotBlock(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createCamouflagedFlowerPotBlock(Block flower, String name) {
        return new CamouflagedFlowerPotBlock(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyDirectionalFlowerPotBlock_RBF(Block flower, String name) {
        return new FancyDirectionalFlowerPotBlock_RBF(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyDirectionalFlowerPotBlock_WIR(Block flower, String name) {
        return new FancyDirectionalFlowerPotBlock_WIR(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyDirectionalFlowerPotBlock_RMH(Block flower, String name) {
        return new FancyDirectionalFlowerPotBlock_RMH(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_CRN(Block flower, String name) {
        return new FancyFlowerPot_CRN(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_SNF(Block flower, String name) {
        return new FancyFlowerPot_SNF(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_WHY(Block flower, String name) {
        return new FancyFlowerPot_WHY(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_PCV(Block flower, String name) {
        return new FancyFlowerPot_PCV(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_LPV(Block flower, String name) {
        return new FancyFlowerPot_LPV(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY).allowsSpawning(Blocks::never).solidBlock(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never).sounds(BlockSoundGroup.GLASS));
    }

    public static Block createFancyFlowerPot_DRB(Block flower, String name) {
        return new FancyFlowerPot_DRB(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_LVD(Block flower, String name) {
        return new FancyFlowerPot_LVD(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_EXM(Block flower, String name) {
        return new FancyFlowerPot_EXM(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_0BF(Block flower, String name) {
        return new FancyFlowerPot_0BF(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_DWG(Block flower, String name) {
        return new FancyFlowerPot_DWG(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_JPQ(Block flower, String name) {
        return new FancyFlowerPot_JPQ(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_WAB(Block flower, String name) {
        return new FancyFlowerPot_WAB(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_DDB(Block flower, String name) {
        return new FancyFlowerPot_DDB(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_SWI(Block flower, String name) {
        return new FancyFlowerPot_SWI(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_LOV(Block flower, String name) {
        return new FancyFlowerPot_LOV(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_AUM(Block flower, String name) {
        return new FancyFlowerPot_AUM(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_ROB(Block flower, String name) {
        return new FancyFlowerPot_ROB(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_YLV(Block flower, String name) {
        return new FancyFlowerPot_YLV(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_FLA(Block flower, String name) {
        return new FancyFlowerPot_FLA(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_BHY(Block flower, String name) {
        return new FancyFlowerPot_BHY(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_IHY(Block flower, String name) {
        return new FancyFlowerPot_IHY(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_RTL(Block flower, String name) {
        return new FancyFlowerPot_RTL(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_OTL(Block flower, String name) {
        return new FancyFlowerPot_OTL(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_POP(Block flower, String name) {
        return new FancyFlowerPot_POP(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_AZA(Block flower, String name) {
        return new FancyFlowerPot_AZA(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyDirectionalFlowerPotBlock_PTL(Block flower, String name) {
        return new FancyDirectionalFlowerPotBlock_PTL(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_SIV(Block flower, String name) {
        return new FancyFlowerPot_SIV(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    public static Block createFancyFlowerPot_BOX(Block flower, String name) {
        return new FancyFlowerPot_BOX(flower, createSettings(name).breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    }

    private static AbstractBlock.Settings createSettings(String name) {
        return AbstractBlock.Settings.create().registryKey(
                RegistryKey.of(
                        RegistryKeys.BLOCK,
                        Identifier.of(AntisolarBlocks.MOD_ID, name)
                )
        );
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(AntisolarBlocks.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(AntisolarBlocks.MOD_ID, name),
                new BlockItem(block, new Item.Settings().registryKey(
                        RegistryKey.of(RegistryKeys.ITEM, Identifier.of(AntisolarBlocks.MOD_ID, name))
                )));
    }

    private static Block registerBlockNoItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(AntisolarBlocks.MOD_ID, name), block);
    }

    public static void registerModBlocks() {
        AntisolarBlocks.LOGGER.info("Registering Mod Blocks for " + AntisolarBlocks.MOD_ID);
    }
}
