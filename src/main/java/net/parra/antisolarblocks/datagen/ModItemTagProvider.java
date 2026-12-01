package net.parra.antisolarblocks.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.parra.antisolarblocks.AntisolarBlocks;
import net.parra.antisolarblocks.block.ModBlocks;
import net.parra.antisolarblocks.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

        var tagBuilder1 = getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN);
        tagBuilder1.add(ModBlocks.SUGAR_MAPLE_LOG.asItem());
        tagBuilder1.add(ModBlocks.SUGAR_MAPLE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_SUGAR_MAPLE_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.WHITE_PINE_LOG.asItem());
        tagBuilder1.add(ModBlocks.WHITE_PINE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_WHITE_PINE_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_WHITE_PINE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.YEW_LOG.asItem());
        tagBuilder1.add(ModBlocks.YEW_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_YEW_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_YEW_WOOD.asItem());
        tagBuilder1.add(ModBlocks.PEAR_LOG.asItem());
        tagBuilder1.add(ModBlocks.PEAR_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_PEAR_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_PEAR_WOOD.asItem());
        tagBuilder1.add(ModBlocks.MUSA_LOG.asItem());
        tagBuilder1.add(ModBlocks.MUSA_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_MUSA_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_MUSA_WOOD.asItem());
        tagBuilder1.add(ModBlocks.ORANGE_LOG.asItem());
        tagBuilder1.add(ModBlocks.LICHENOUS_ORANGE_LOG.asItem());
        tagBuilder1.add(ModBlocks.ORANGE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.LICHENOUS_ORANGE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_ORANGE_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_ORANGE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.ROWAN_LOG.asItem());
        tagBuilder1.add(ModBlocks.ROWAN_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_ROWAN_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_ROWAN_WOOD.asItem());
        tagBuilder1.add(ModBlocks.BLUE_MAHOE_LOG.asItem());
        tagBuilder1.add(ModBlocks.BLUE_MAHOE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_BLUE_MAHOE_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_BLUE_MAHOE_WOOD.asItem());
        tagBuilder1.add(ModBlocks.MANGO_LOG.asItem());
        tagBuilder1.add(ModBlocks.MANGO_WOOD.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_MANGO_LOG.asItem());
        tagBuilder1.add(ModBlocks.STRIPPED_MANGO_WOOD.asItem());


        var tagBuilder2 = getOrCreateTagBuilder(ItemTags.PLANKS);
        tagBuilder2.add(ModBlocks.SUGAR_MAPLE_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.WHITE_PINE_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.YEW_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.PEAR_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.MUSA_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.ORANGE_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.ROWAN_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.BLUE_MAHOE_PLANKS.asItem());
        tagBuilder2.add(ModBlocks.MANGO_PLANKS.asItem());

        var tagBuilder3 = getOrCreateTagBuilder(ItemTags.WOODEN_SLABS);
        tagBuilder3.add(ModBlocks.SUGAR_MAPLE_SLAB.asItem());
        tagBuilder3.add(ModBlocks.WHITE_PINE_SLAB.asItem());
        tagBuilder3.add(ModBlocks.YEW_SLAB.asItem());
        tagBuilder3.add(ModBlocks.PEAR_SLAB.asItem());
        tagBuilder3.add(ModBlocks.MUSA_SLAB.asItem());
        tagBuilder3.add(ModBlocks.ORANGE_SLAB.asItem());
        tagBuilder3.add(ModBlocks.ROWAN_SLAB.asItem());
        tagBuilder3.add(ModBlocks.BLUE_MAHOE_SLAB.asItem());
        tagBuilder3.add(ModBlocks.MANGO_SLAB.asItem());

        var tagBuilder4 = getOrCreateTagBuilder(ConventionalItemTags.WOODEN_RODS);
        tagBuilder4.add(ModItems.TWIG);

        var tagBuilder5 = getOrCreateTagBuilder(ConventionalItemTags.BRICKS);
        tagBuilder5.add(ModItems.ANCIENT_BRICK);
        tagBuilder5.add(ModItems.KAOLINITE_BRICK);
        tagBuilder5.add(ModItems.COBBLE_BRICK);

        var tagBuilder6 = getOrCreateTagBuilder(ConventionalItemTags.ORES);
        tagBuilder6.add(ModBlocks.CHAROITE_ORE.asItem());
        tagBuilder6.add(ModBlocks.JADE_ORE.asItem());
        tagBuilder6.add(ModBlocks.ROSE_QUARTZ_ORE.asItem());

        var tagBuilder7 = getOrCreateTagBuilder(ConventionalItemTags.GEMS);
        tagBuilder7.add(ModItems.CHAROITE);
        tagBuilder7.add(ModItems.JADE);
        tagBuilder7.add(ModItems.ROSE_QUARTZ);

        var tagBuilder8 = getOrCreateTagBuilder(ItemTags.LEAVES);
        tagBuilder8.add(ModBlocks.JAPANESE_MAPLE_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.FORSYTHIA_FLOWERS.asItem());
        tagBuilder8.add(ModBlocks.SUGAR_MAPLE_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.WHITE_PINE_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.YEW_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.PEAR_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.PEAR_BEARING_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.MUSA_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.ORANGE_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.ORANGE_BEARING_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.RED_ROWAN_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.RED_ROWAN_BEARING_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.YELLOW_ROWAN_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.YELLOW_ROWAN_BEARING_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.BLUE_MAHOE_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.MANGO_LEAVES.asItem());
        tagBuilder8.add(ModBlocks.MANGO_BEARING_LEAVES.asItem());

        var tagBuilder9 = getOrCreateTagBuilder(ItemTags.EQUIPPABLE_ENCHANTABLE);
        tagBuilder9.add(ModBlocks.GIANT_PASSIFLORA_INCARNATA.asItem());
        tagBuilder9.add(ModBlocks.GIANT_PASSIFLORA_CAERULEA.asItem());
        tagBuilder9.add(ModBlocks.BLAHAJ.asItem());

        tagBuilder9.add(ModBlocks.AXOLOTL_PLUSHIE_BLUE.asItem());
        tagBuilder9.add(ModBlocks.AXOLOTL_PLUSHIE_BROWN.asItem());
        tagBuilder9.add(ModBlocks.AXOLOTL_PLUSHIE_CYAN.asItem());
        tagBuilder9.add(ModBlocks.AXOLOTL_PLUSHIE_GOLD.asItem());
        tagBuilder9.add(ModBlocks.AXOLOTL_PLUSHIE_PINK.asItem());

        tagBuilder9.add(ModBlocks.TETO_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.PEARTO_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.MIKU_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.FIREWORK_MIKU_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.CHERRY_MIKU_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.AKITA_NERU_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.LUKA_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.MEIKO_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.KAITO_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.RIN_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.LEN_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.LEN_FILIPINO_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.GUMI_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.OSAGE_CHAN_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.FAUST_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.LOPUNNY_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.OWL_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.FLYNN_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.HEATHCLIFF_PLUSHIE.asItem());
        tagBuilder9.add(ModBlocks.PARRA_PLUSHIE.asItem());

        var tagBuilder10 = getOrCreateTagBuilder(ConventionalItemTags.FOODS);
        tagBuilder10.add(ModItems.SALT);
        tagBuilder10.add(ModItems.HIMALAYAN_SALT);
        tagBuilder10.add(ModItems.KAOLINITE_CLAY_CHUNK);

        var tagBuilder11 = getOrCreateTagBuilder(ItemTags.BEE_FOOD);
        tagBuilder11.add(ModBlocks.PINK_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.INDIGO_WHITE_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.WHITE_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.HONEY_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.YELLOW_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.PURPLE_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.PURPLE_CROWN_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.PEARL_VIOLET_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.HONEY_VIOLET_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.LIGHT_PINK_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.LIGHT_BLUE_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.BLUE_VIOLA_TRICOLOR.asItem());
        tagBuilder11.add(ModBlocks.COBALT_VIOLA_TRICOLOR.asItem());

        tagBuilder11.add(ModBlocks.HOT_PINK_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.CORAL_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.YELLOW_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.BLUE_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.PURPLE_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.INDIGO_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.PINK_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.LIGHT_PINK_HYACINTH.asItem());
        tagBuilder11.add(ModBlocks.WHITE_HYACINTH.asItem());

        tagBuilder11.add(ModBlocks.BLUE_STARS.asItem());
        tagBuilder11.add(ModBlocks.LAVENDER_BLUE_WALL_IRIS.asItem());
        tagBuilder11.add(ModBlocks.WHITE_WALL_IRIS.asItem());
        tagBuilder11.add(ModBlocks.BLUE_LILAC_WALL_IRIS.asItem());
        tagBuilder11.add(ModBlocks.PURPLE_BLUE_WALL_IRIS.asItem());
        tagBuilder11.add(ModBlocks.SKY_BLUE_WALL_IRIS.asItem());
        tagBuilder11.add(ModBlocks.BLUISH_VIOLET_WALL_IRIS.asItem());
        tagBuilder11.add(ModBlocks.STAR_JASMINE.asItem());
        tagBuilder11.add(ModBlocks.BASKET_OF_GOLD.asItem());
        tagBuilder11.add(ModBlocks.JAPANESE_QUINCE.asItem());
        tagBuilder11.add(ModBlocks.VIRGINIA_CREEPER.asItem());
        tagBuilder11.add(ModBlocks.FLOWERING_OXYRIA.asItem());
        tagBuilder11.add(ModBlocks.LUMINESCENT_BRIAR.asItem());
        tagBuilder11.add(ModBlocks.BLANKET_FLOWER.asItem());
        tagBuilder11.add(ModBlocks.RED_BLANKET_FLOWER.asItem());
        tagBuilder11.add(ModBlocks.RED_NEMESIA.asItem());
        tagBuilder11.add(ModBlocks.EUPHORBIA_X_MARTINI.asItem());
        tagBuilder11.add(ModBlocks.SILVER_VASE.asItem());
        tagBuilder11.add(ModBlocks.HUMMINGBIRD_FUCHSIA.asItem());
        tagBuilder11.add(ModBlocks.ASIAN_BLEEDING_HEART.asItem());
        tagBuilder11.add(ModBlocks.WEAVERS_BROOM.asItem());
        tagBuilder11.add(ModBlocks.LAVENDER_BALL.asItem());
        tagBuilder11.add(ModBlocks.DOG_ROSE_BUSH.asItem());
        tagBuilder11.add(ModBlocks.GIANT_PASSIFLORA_INCARNATA.asItem());
        tagBuilder11.add(ModBlocks.GIANT_PASSIFLORA_CAERULEA.asItem());

        tagBuilder11.add(ModBlocks.WILD_COSMOS_AND_BACHELOR_BUTTONS.asItem());

        var tagBuilder12 = getOrCreateTagBuilder(ConventionalItemTags.SOUP_FOODS);
        tagBuilder12.add(ModItems.LEEK_SOUP);

        var tagBuilder13 = getOrCreateTagBuilder(ConventionalItemTags.STONES);
        tagBuilder13.add(ModBlocks.PERIDOTITE.asItem());
        tagBuilder13.add(ModBlocks.CHERT.asItem());
        tagBuilder13.add(ModBlocks.GNEISS.asItem());
        tagBuilder13.add(ModBlocks.GYPSUM_ALABASTER.asItem());
        tagBuilder13.add(ModBlocks.BLUESCHIST.asItem());
        tagBuilder13.add(ModBlocks.OLIVINE.asItem());
        tagBuilder13.add(ModBlocks.HARZBURGITE.asItem());
        tagBuilder13.add(ModBlocks.ORTHOPYROXENE.asItem());
        tagBuilder13.add(ModBlocks.LIGHT_SHALE.asItem());
        tagBuilder13.add(ModBlocks.DARK_SHALE.asItem());
        tagBuilder13.add(ModBlocks.OIL_SHALE.asItem());
        tagBuilder13.add(ModBlocks.MIXED_SHALE.asItem());
        tagBuilder13.add(ModBlocks.TEPHRITE.asItem());
        tagBuilder13.add(ModBlocks.ARKOSE.asItem());
        tagBuilder13.add(ModBlocks.SODALITE.asItem());
        tagBuilder13.add(ModBlocks.PEGMATITE.asItem());
        tagBuilder13.add(ModBlocks.RAPAKIVI.asItem());
        tagBuilder13.add(ModBlocks.LATERITE_ROCK.asItem());
        tagBuilder13.add(ModBlocks.GREENSCHIST.asItem());
        tagBuilder13.add(ModBlocks.RHYOLITE.asItem());
        tagBuilder13.add(ModBlocks.OOLITE.asItem());
        tagBuilder13.add(ModBlocks.PORPHYRY.asItem());
        tagBuilder13.add(ModBlocks.PIGEONITE.asItem());
        tagBuilder13.add(ModBlocks.GRAY_SILTSTONE.asItem());
        tagBuilder13.add(ModBlocks.BUFF_SILTSTONE.asItem());
        tagBuilder13.add(ModBlocks.RED_SILTSTONE.asItem());
        tagBuilder13.add(ModBlocks.BURGUNDY_SILTSTONE.asItem());
        tagBuilder13.add(ModBlocks.KIMBERLITE.asItem());
        tagBuilder13.add(ModBlocks.TRAVERTINE.asItem());
        tagBuilder13.add(ModBlocks.TRACHYANDESITE.asItem());
        tagBuilder13.add(ModBlocks.PICRITE_BASALT.asItem());
        tagBuilder13.add(ModBlocks.DACITE.asItem());
        tagBuilder13.add(ModBlocks.FOYAITE.asItem());
        tagBuilder13.add(ModBlocks.GABBRO.asItem());
        tagBuilder13.add(ModBlocks.FLOWSTONE.asItem());
        tagBuilder13.add(ModBlocks.LIMBURGITE.asItem());
        tagBuilder13.add(ModBlocks.HAWAIITE.asItem());
        tagBuilder13.add(ModBlocks.SCORIA.asItem());
        tagBuilder13.add(ModBlocks.PUMICE.asItem());

        var tagBuilder14 = getOrCreateTagBuilder(ModTags.Items.SUGAR_MAPLE_LOGS);
        tagBuilder14.add(ModBlocks.SUGAR_MAPLE_LOG.asItem());
        tagBuilder14.add(ModBlocks.SUGAR_MAPLE_WOOD.asItem());
        tagBuilder14.add(ModBlocks.STRIPPED_SUGAR_MAPLE_LOG.asItem());
        tagBuilder14.add(ModBlocks.STRIPPED_SUGAR_MAPLE_WOOD.asItem());

        var tagBuilder15 = getOrCreateTagBuilder(ModTags.Items.WHITE_PINE_LOGS);
        tagBuilder15.add(ModBlocks.WHITE_PINE_LOG.asItem());
        tagBuilder15.add(ModBlocks.WHITE_PINE_WOOD.asItem());
        tagBuilder15.add(ModBlocks.STRIPPED_WHITE_PINE_LOG.asItem());
        tagBuilder15.add(ModBlocks.STRIPPED_WHITE_PINE_WOOD.asItem());

        var tagBuilder16 = getOrCreateTagBuilder(ModTags.Items.YEW_LOGS);
        tagBuilder16.add(ModBlocks.YEW_LOG.asItem());
        tagBuilder16.add(ModBlocks.YEW_WOOD.asItem());
        tagBuilder16.add(ModBlocks.STRIPPED_YEW_LOG.asItem());
        tagBuilder16.add(ModBlocks.STRIPPED_YEW_WOOD.asItem());

        var tagBuilder17 = getOrCreateTagBuilder(ModTags.Items.PEAR_LOGS);
        tagBuilder17.add(ModBlocks.PEAR_LOG.asItem());
        tagBuilder17.add(ModBlocks.PEAR_WOOD.asItem());
        tagBuilder17.add(ModBlocks.STRIPPED_PEAR_LOG.asItem());
        tagBuilder17.add(ModBlocks.STRIPPED_PEAR_WOOD.asItem());

        var tagBuilder18 = getOrCreateTagBuilder(ModTags.Items.MUSA_LOGS);
        tagBuilder18.add(ModBlocks.MUSA_LOG.asItem());
        tagBuilder18.add(ModBlocks.MUSA_WOOD.asItem());
        tagBuilder18.add(ModBlocks.STRIPPED_MUSA_LOG.asItem());
        tagBuilder18.add(ModBlocks.STRIPPED_MUSA_WOOD.asItem());

        var tagBuilder19 = getOrCreateTagBuilder(ModTags.Items.ORANGE_LOGS);
        tagBuilder19.add(ModBlocks.ORANGE_LOG.asItem());
        tagBuilder19.add(ModBlocks.LICHENOUS_ORANGE_LOG.asItem());
        tagBuilder19.add(ModBlocks.ORANGE_WOOD.asItem());
        tagBuilder19.add(ModBlocks.LICHENOUS_ORANGE_WOOD.asItem());
        tagBuilder19.add(ModBlocks.STRIPPED_ORANGE_LOG.asItem());
        tagBuilder19.add(ModBlocks.STRIPPED_ORANGE_WOOD.asItem());

        var tagBuilder20 = getOrCreateTagBuilder(ModTags.Items.ROWAN_LOGS);
        tagBuilder20.add(ModBlocks.ROWAN_LOG.asItem());
        tagBuilder20.add(ModBlocks.ROWAN_WOOD.asItem());
        tagBuilder20.add(ModBlocks.STRIPPED_ROWAN_LOG.asItem());
        tagBuilder20.add(ModBlocks.STRIPPED_ROWAN_WOOD.asItem());

        var tagBuilder21 = getOrCreateTagBuilder(ModTags.Items.BLUE_MAHOE_LOGS);
        tagBuilder21.add(ModBlocks.BLUE_MAHOE_LOG.asItem());
        tagBuilder21.add(ModBlocks.BLUE_MAHOE_WOOD.asItem());
        tagBuilder21.add(ModBlocks.STRIPPED_BLUE_MAHOE_LOG.asItem());
        tagBuilder21.add(ModBlocks.STRIPPED_BLUE_MAHOE_WOOD.asItem());

        var tagBuilder22 = getOrCreateTagBuilder(ModTags.Items.MANGO_LOGS);
        tagBuilder22.add(ModBlocks.MANGO_LOG.asItem());
        tagBuilder22.add(ModBlocks.MANGO_WOOD.asItem());
        tagBuilder22.add(ModBlocks.STRIPPED_MANGO_LOG.asItem());
        tagBuilder22.add(ModBlocks.STRIPPED_MANGO_WOOD.asItem());

        var tagBuilder23 = getOrCreateTagBuilder(ConventionalItemTags.WHITE_DYED);
        tagBuilder23.add(ModBlocks.WHITE_ANCIENT_BRICKS.asItem());
        tagBuilder23.add(ModBlocks.WHITE_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder23.add(ModBlocks.WHITE_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder24 = getOrCreateTagBuilder(ConventionalItemTags.LIGHT_GRAY_DYED);
        tagBuilder24.add(ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS.asItem());
        tagBuilder24.add(ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder24.add(ModBlocks.LIGHT_GRAY_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder25 = getOrCreateTagBuilder(ConventionalItemTags.GRAY_DYED);
        tagBuilder25.add(ModBlocks.GRAY_ANCIENT_BRICKS.asItem());
        tagBuilder25.add(ModBlocks.GRAY_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder25.add(ModBlocks.GRAY_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder26 = getOrCreateTagBuilder(ConventionalItemTags.BLACK_DYED);
        tagBuilder26.add(ModBlocks.BLACK_ANCIENT_BRICKS.asItem());
        tagBuilder26.add(ModBlocks.BLACK_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder26.add(ModBlocks.BLACK_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder27 = getOrCreateTagBuilder(ConventionalItemTags.BROWN_DYED);
        tagBuilder27.add(ModBlocks.BROWN_ANCIENT_BRICKS.asItem());
        tagBuilder27.add(ModBlocks.BROWN_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder27.add(ModBlocks.BROWN_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder28 = getOrCreateTagBuilder(ConventionalItemTags.RED_DYED);
        tagBuilder28.add(ModBlocks.RED_ANCIENT_BRICKS.asItem());
        tagBuilder28.add(ModBlocks.RED_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder28.add(ModBlocks.RED_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder29 = getOrCreateTagBuilder(ConventionalItemTags.ORANGE_DYED);
        tagBuilder29.add(ModBlocks.ORANGE_ANCIENT_BRICKS.asItem());
        tagBuilder29.add(ModBlocks.ORANGE_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder29.add(ModBlocks.ORANGE_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder30 = getOrCreateTagBuilder(ConventionalItemTags.YELLOW_DYED);
        tagBuilder30.add(ModBlocks.YELLOW_ANCIENT_BRICKS.asItem());
        tagBuilder30.add(ModBlocks.YELLOW_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder30.add(ModBlocks.YELLOW_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder31 = getOrCreateTagBuilder(ConventionalItemTags.LIME_DYED);
        tagBuilder31.add(ModBlocks.LIME_ANCIENT_BRICKS.asItem());
        tagBuilder31.add(ModBlocks.LIME_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder31.add(ModBlocks.LIME_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder32 = getOrCreateTagBuilder(ConventionalItemTags.GREEN_DYED);
        tagBuilder32.add(ModBlocks.GREEN_ANCIENT_BRICKS.asItem());
        tagBuilder32.add(ModBlocks.GREEN_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder32.add(ModBlocks.GREEN_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder33 = getOrCreateTagBuilder(ConventionalItemTags.CYAN_DYED);
        tagBuilder33.add(ModBlocks.CYAN_ANCIENT_BRICKS.asItem());
        tagBuilder33.add(ModBlocks.CYAN_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder33.add(ModBlocks.CYAN_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder34 = getOrCreateTagBuilder(ConventionalItemTags.LIGHT_BLUE_DYED);
        tagBuilder34.add(ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS.asItem());
        tagBuilder34.add(ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder34.add(ModBlocks.LIGHT_BLUE_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder35 = getOrCreateTagBuilder(ConventionalItemTags.BLUE_DYED);
        tagBuilder35.add(ModBlocks.BLUE_ANCIENT_BRICKS.asItem());
        tagBuilder35.add(ModBlocks.BLUE_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder35.add(ModBlocks.BLUE_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder36 = getOrCreateTagBuilder(ConventionalItemTags.PURPLE_DYED);
        tagBuilder36.add(ModBlocks.PURPLE_ANCIENT_BRICKS.asItem());
        tagBuilder36.add(ModBlocks.PURPLE_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder36.add(ModBlocks.PURPLE_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder37 = getOrCreateTagBuilder(ConventionalItemTags.MAGENTA_DYED);
        tagBuilder37.add(ModBlocks.MAGENTA_ANCIENT_BRICKS.asItem());
        tagBuilder37.add(ModBlocks.MAGENTA_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder37.add(ModBlocks.MAGENTA_ANCIENT_BRICK_SLAB.asItem());
        var tagBuilder38 = getOrCreateTagBuilder(ConventionalItemTags.PINK_DYED);
        tagBuilder38.add(ModBlocks.PINK_ANCIENT_BRICKS.asItem());
        tagBuilder38.add(ModBlocks.PINK_ANCIENT_BRICK_STAIRS.asItem());
        tagBuilder38.add(ModBlocks.PINK_ANCIENT_BRICK_SLAB.asItem());

        var tagBuilder39 = getOrCreateTagBuilder(ModTags.Items.ANCIENT_BRICKS);
        tagBuilder39.add(ModBlocks.ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.WHITE_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.LIGHT_GRAY_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.GRAY_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.BLACK_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.BROWN_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.RED_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.ORANGE_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.YELLOW_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.LIME_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.GREEN_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.CYAN_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.LIGHT_BLUE_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.BLUE_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.PURPLE_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.MAGENTA_ANCIENT_BRICKS.asItem());
        tagBuilder39.add(ModBlocks.PINK_ANCIENT_BRICKS.asItem());


        var tagBuilder40 = getOrCreateTagBuilder(ModTags.Items.HARDENED_KAOLINITE_CLAY);
        tagBuilder40.add(ModBlocks.HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.WHITE_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.LIGHT_GRAY_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.GRAY_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.BLACK_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.BROWN_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.RED_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.ORANGE_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.YELLOW_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.LIME_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.GREEN_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.CYAN_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.LIGHT_BLUE_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.BLUE_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.PURPLE_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.MAGENTA_HARDENED_KAOLINITE_CLAY.asItem());
        tagBuilder40.add(ModBlocks.PINK_HARDENED_KAOLINITE_CLAY.asItem());

        var tagBuilder41 = getOrCreateTagBuilder(ModTags.Items.KILN_CRAFT);
        //--------------MODDED------------
        tagBuilder41.add(ModBlocks.PERIDOTITE.asItem());
        tagBuilder41.add(ModBlocks.CHERT.asItem());
        tagBuilder41.add(ModBlocks.GNEISS.asItem());
        tagBuilder41.add(ModBlocks.GYPSUM_ALABASTER.asItem());
        tagBuilder41.add(ModBlocks.BLUESCHIST.asItem());
        tagBuilder41.add(ModBlocks.POTASSIUM_FELDSPAR.asItem());
        tagBuilder41.add(ModBlocks.HARZBURGITE.asItem());
        tagBuilder41.add(ModBlocks.ORTHOPYROXENE.asItem());
        tagBuilder41.add(ModBlocks.MIXED_SHALE.asItem());
        tagBuilder41.add(ModBlocks.ALBITE_FELDSPAR.asItem());
        tagBuilder41.add(ModBlocks.ANORTHITE_FELDSPAR.asItem());
        tagBuilder41.add(ModBlocks.TEPHRITE.asItem());
        tagBuilder41.add(ModBlocks.ARKOSE.asItem());
        tagBuilder41.add(ModBlocks.SODALITE.asItem());
        tagBuilder41.add(ModBlocks.PEGMATITE.asItem());
        tagBuilder41.add(ModBlocks.RAPAKIVI.asItem());
        tagBuilder41.add(ModBlocks.DUMORTIERITE.asItem());
        tagBuilder41.add(ModBlocks.GREENSCHIST.asItem());
        tagBuilder41.add(ModBlocks.RHYOLITE.asItem());
        tagBuilder41.add(ModBlocks.OOLITE.asItem());
        tagBuilder41.add(ModBlocks.PORPHYRY.asItem());
        tagBuilder41.add(ModBlocks.PIGEONITE.asItem());
        tagBuilder41.add(ModBlocks.KIMBERLITE.asItem());
        tagBuilder41.add(ModBlocks.TRAVERTINE.asItem());
        tagBuilder41.add(ModBlocks.TRACHYANDESITE.asItem());
        tagBuilder41.add(ModBlocks.PICRITE_BASALT.asItem());
        tagBuilder41.add(ModBlocks.CHLORAPATITE.asItem());
        tagBuilder41.add(ModBlocks.DACITE.asItem());
        tagBuilder41.add(ModBlocks.HYDROXYLAPATITE.asItem());
        tagBuilder41.add(ModBlocks.FOYAITE.asItem());
        tagBuilder41.add(ModBlocks.GABBRO.asItem());
        tagBuilder41.add(ModBlocks.ORTHOCLASE_FELDSPAR.asItem());
        //--------------VANILLA------------
        tagBuilder41.add(Blocks.STONE.asItem());
        tagBuilder41.add(Blocks.COBBLESTONE.asItem());
        tagBuilder41.add(Blocks.GRANITE.asItem());
        tagBuilder41.add(Blocks.DIORITE.asItem());
        tagBuilder41.add(Blocks.ANDESITE.asItem());
        tagBuilder41.add(Blocks.DEEPSLATE.asItem());
        tagBuilder41.add(Blocks.COBBLED_DEEPSLATE.asItem());
        tagBuilder41.add(Blocks.TUFF.asItem());
        tagBuilder41.add(Blocks.SANDSTONE.asItem());
        tagBuilder41.add(Blocks.RED_SANDSTONE.asItem());
        tagBuilder41.add(Blocks.NETHERRACK.asItem());
        tagBuilder41.add(Blocks.BASALT.asItem());
        tagBuilder41.add(Blocks.SMOOTH_BASALT.asItem());
        tagBuilder41.add(Blocks.BLACKSTONE.asItem());
        tagBuilder41.add(Blocks.END_STONE.asItem());
        tagBuilder41.add(Blocks.CALCITE.asItem());
    }
    public class ModTags {
        public static class Items {
            public static final TagKey<Item> SUGAR_MAPLE_LOGS = createTag("sugar_maple_logs");
            public static final TagKey<Item> WHITE_PINE_LOGS = createTag("white_pine_logs");
            public static final TagKey<Item> YEW_LOGS = createTag("yew_logs");
            public static final TagKey<Item> PEAR_LOGS = createTag("pear_logs");
            public static final TagKey<Item> MUSA_LOGS = createTag("musa_logs");
            public static final TagKey<Item> ORANGE_LOGS = createTag("orange_logs");
            public static final TagKey<Item> ROWAN_LOGS = createTag("rowan_logs");
            public static final TagKey<Item> BLUE_MAHOE_LOGS = createTag("blue_mahoe_logs");
            public static final TagKey<Item> MANGO_LOGS = createTag("mango_logs");
            public static final TagKey<Item> ANCIENT_BRICKS = createTag("ancient_bricks");
            public static final TagKey<Item> HARDENED_KAOLINITE_CLAY = createTag("hardened_kaolinite_clay");
            public static final TagKey<Item> KILN_CRAFT = createTag("kiln_craft");

            private static TagKey<Item> createTag(String name) {
                return TagKey.of(RegistryKeys.ITEM, Identifier.of(AntisolarBlocks.MOD_ID, name));
            }
        }
    }
}
