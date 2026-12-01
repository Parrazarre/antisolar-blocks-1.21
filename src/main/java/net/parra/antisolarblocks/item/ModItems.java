package net.parra.antisolarblocks.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.parra.antisolarblocks.AntisolarBlocks;
import net.parra.antisolarblocks.block.ModBlocks;
import net.parra.antisolarblocks.item.custom.CobbleItem;
import net.parra.antisolarblocks.item.custom.FeatherEmittingItem;

public class ModItems {

    public static final Item COBBLE = registerItem("cobble", new CobbleItem(createSettings("cobble").maxCount(64)));
    public static final Item COBBLE_BRICK = registerItem("cobble_brick", new Item(createSettings("cobble_brick")));
    public static final Item TWIG = registerItem("twig", new Item(createSettings("twig")));
    public static final Item ANCIENT_CLAY_BALL = registerItem("ancient_clay_ball", new Item(createSettings("ancient_clay_ball")));
    public static final Item ANCIENT_BRICK = registerItem("ancient_brick", new Item(createSettings("ancient_brick")));
    public static final Item JADE = registerItem("jade", new Item(createSettings("jade")));
    public static final Item ROSE_QUARTZ = registerItem("rose_quartz", new Item(createSettings("rose_quartz")));
    public static final Item CHAROITE = registerItem("charoite", new Item(createSettings("charoite")));
    public static final Item KAOLINITE_BRICK = registerItem("kaolinite_brick", new Item(createSettings("kaolinite_brick")));
    public static final Item TUFFACIOUS_CLAY_BALL = registerItem("tuffacious_clay_ball", new Item(createSettings("tuffacious_clay_ball")));



    public static final Item SALT = registerItem("salt", new Item(createSettings("salt").food(ModFoodComponents.SALT)));
    public static final Item HIMALAYAN_SALT = registerItem("himalayan_salt", new Item(createSettings("himalayan_salt").food(ModFoodComponents.HIMALAYAN_SALT)));
    public static final Item KAOLINITE_CLAY_CHUNK = registerItem("kaolinite_clay_chunk", new Item(createSettings("kaolinite_clay_chunk").food(ModFoodComponents.KAOLINITE_CLAY_CHUNK)));
    public static final Item RED_RADISH = registerItem("red_radish", new Item(createSettings("red_radish").food(ModFoodComponents.RADISH)));
    public static final Item BLACK_RADISH = registerItem("black_radish", new Item(createSettings("black_radish").food(ModFoodComponents.RADISH)));
    public static final Item WHITE_RADISH = registerItem("white_radish", new Item(createSettings("white_radish").food(ModFoodComponents.RADISH)));
    public static final Item MIXED_RADISH_SEEDS = registerItem("mixed_radish_seeds", new BlockItem(ModBlocks.RADISH_CROP, createSettings("mixed_radish_seeds")));
    public static final Item RADISH_TOAST = registerItem("radish_toast", new Item(createSettings("radish_toast").food(ModFoodComponents.RADISH_TOAST)));
    public static final Item PEAR = registerItem("pear", new Item(createSettings("pear").food(ModFoodComponents.PEAR)));
    public static final Item BANANA = registerItem("banana", new Item(createSettings("banana").food(ModFoodComponents.BANANA)));
    public static final Item ORANGE = registerItem("orange", new Item(createSettings("orange").food(ModFoodComponents.ORANGE)));
    public static final Item RED_ROWAN_BERRIES = registerItem("red_rowan_berries", new Item(createSettings("red_rowan_berries").food(ModFoodComponents.RED_ROWAN_BERRIES)));
    public static final Item YELLOW_ROWAN_BERRIES = registerItem("yellow_rowan_berries", new Item(createSettings("yellow_rowan_berries").food(ModFoodComponents.YELLOW_ROWAN_BERRIES)));
    public static final Item LEEK = registerItem("leek", new BlockItem(ModBlocks.LEEK, createSettings("leek").food(ModFoodComponents.LEEK)));
    public static final Item LEEK_SOUP = registerItem("leek_soup", new Item(createSettings("leek_soup").food(ModFoodComponents.LEEK_SOUP).maxCount(1)));
    public static final Item MANGO = registerItem("mango", new Item(createSettings("mango").food(ModFoodComponents.MANGO)));



    public static final Item WHITE_LOTUS_FLOWER = registerItem("white_lotus_flower", new PlaceableOnWaterItem(ModBlocks.WHITE_LOTUS_FLOWER, createSettings("white_lotus_flower")));
    public static final Item PINK_LOTUS_FLOWER = registerItem("pink_lotus_flower", new PlaceableOnWaterItem(ModBlocks.PINK_LOTUS_FLOWER, createSettings("pink_lotus_flower")));
    public static final Item DUCKWEEDS = registerItem("duckweeds", new PlaceableOnWaterItem(ModBlocks.DUCKWEEDS, createSettings("duckweeds")));



    public static final Item FEATHER_BLOCK = registerItem("feather_block", new FeatherEmittingItem(ModBlocks.FEATHER_BLOCK, createSettings("feather_block")));



    public static final Item PARRADIO = registerItem("parradio", new BlockItem(ModBlocks.PARRADIO, createSettings("parradio").equippable(EquipmentSlot.HEAD)));



    public static final Item GIANT_PASSIFLORA_INCARNATA = registerItem("giant_passiflora_incarnata", new BlockItem(ModBlocks.GIANT_PASSIFLORA_INCARNATA, createSettings("giant_passiflora_incarnata").equippable(EquipmentSlot.HEAD)));
    public static final Item GIANT_PASSIFLORA_CAERULEA = registerItem("giant_passiflora_caerulea", new BlockItem(ModBlocks.GIANT_PASSIFLORA_CAERULEA, createSettings("giant_passiflora_caerulea").equippable(EquipmentSlot.HEAD)));



    public static final Item BLAHAJ = registerItem("blahaj", new FeatherEmittingItem(ModBlocks.BLAHAJ, createSettings("blahaj").equippable(EquipmentSlot.HEAD)));



    public static final Item AXOLOTL_PLUSHIE_BLUE = registerItem("axolotl_plushie_blue", new FeatherEmittingItem(ModBlocks.AXOLOTL_PLUSHIE_BLUE, createSettings("axolotl_plushie_blue").equippable(EquipmentSlot.HEAD)));
    public static final Item AXOLOTL_PLUSHIE_BROWN = registerItem("axolotl_plushie_brown", new FeatherEmittingItem(ModBlocks.AXOLOTL_PLUSHIE_BROWN, createSettings("axolotl_plushie_brown").equippable(EquipmentSlot.HEAD)));
    public static final Item AXOLOTL_PLUSHIE_CYAN = registerItem("axolotl_plushie_cyan", new FeatherEmittingItem(ModBlocks.AXOLOTL_PLUSHIE_CYAN, createSettings("axolotl_plushie_cyan").equippable(EquipmentSlot.HEAD)));
    public static final Item AXOLOTL_PLUSHIE_GOLD = registerItem("axolotl_plushie_gold", new FeatherEmittingItem(ModBlocks.AXOLOTL_PLUSHIE_GOLD, createSettings("axolotl_plushie_gold").equippable(EquipmentSlot.HEAD)));
    public static final Item AXOLOTL_PLUSHIE_PINK = registerItem("axolotl_plushie_pink", new FeatherEmittingItem(ModBlocks.AXOLOTL_PLUSHIE_PINK, createSettings("axolotl_plushie_pink").equippable(EquipmentSlot.HEAD)));



    public static final Item TETO_PLUSHIE = registerItem("teto_plushie", new FeatherEmittingItem(ModBlocks.TETO_PLUSHIE, createSettings("teto_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item MIKU_PLUSHIE = registerItem("miku_plushie", new FeatherEmittingItem(ModBlocks.MIKU_PLUSHIE, createSettings("miku_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item FIREWORK_MIKU_PLUSHIE = registerItem("firework_miku_plushie", new FeatherEmittingItem(ModBlocks.FIREWORK_MIKU_PLUSHIE, createSettings("firework_miku_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item CHERRY_MIKU_PLUSHIE = registerItem("cherry_miku_plushie", new FeatherEmittingItem(ModBlocks.CHERRY_MIKU_PLUSHIE, createSettings("cherry_miku_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item AKITA_NERU_PLUSHIE = registerItem("akita_neru_plushie", new FeatherEmittingItem(ModBlocks.AKITA_NERU_PLUSHIE, createSettings("akita_neru_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item LUKA_PLUSHIE = registerItem("luka_plushie", new FeatherEmittingItem(ModBlocks.LUKA_PLUSHIE, createSettings("luka_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item MEIKO_PLUSHIE = registerItem("meiko_plushie", new FeatherEmittingItem(ModBlocks.MEIKO_PLUSHIE, createSettings("meiko_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item KAITO_PLUSHIE = registerItem("kaito_plushie", new FeatherEmittingItem(ModBlocks.KAITO_PLUSHIE, createSettings("kaito_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item RIN_PLUSHIE = registerItem("rin_plushie", new FeatherEmittingItem(ModBlocks.RIN_PLUSHIE, createSettings("rin_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item LEN_PLUSHIE = registerItem("len_plushie", new FeatherEmittingItem(ModBlocks.LEN_PLUSHIE, createSettings("len_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item LEN_FILIPINO_PLUSHIE = registerItem("len_filipino_plushie", new FeatherEmittingItem(ModBlocks.LEN_FILIPINO_PLUSHIE, createSettings("len_filipino_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item GUMI_PLUSHIE = registerItem("gumi_plushie", new FeatherEmittingItem(ModBlocks.GUMI_PLUSHIE, createSettings("gumi_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item OSAGE_CHAN_PLUSHIE = registerItem("osage_chan_plushie", new FeatherEmittingItem(ModBlocks.OSAGE_CHAN_PLUSHIE, createSettings("osage_chan_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item FAUST_PLUSHIE = registerItem("faust_plushie", new FeatherEmittingItem(ModBlocks.FAUST_PLUSHIE, createSettings("faust_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item PEARTO_PLUSHIE = registerItem("pearto_plushie", new FeatherEmittingItem(ModBlocks.PEARTO_PLUSHIE, createSettings("pearto_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item LOPUNNY_PLUSHIE = registerItem("lopunny_plushie", new FeatherEmittingItem(ModBlocks.LOPUNNY_PLUSHIE, createSettings("lopunny_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item OWL_PLUSHIE = registerItem("owl_plushie", new FeatherEmittingItem(ModBlocks.OWL_PLUSHIE, createSettings("owl_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item FLYNN_PLUSHIE = registerItem("flynn_plushie", new FeatherEmittingItem(ModBlocks.FLYNN_PLUSHIE, createSettings("flynn_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item HEATHCLIFF_PLUSHIE = registerItem("heathcliff_plushie", new FeatherEmittingItem(ModBlocks.HEATHCLIFF_PLUSHIE, createSettings("heathcliff_plushie").equippable(EquipmentSlot.HEAD)));
    public static final Item PARRA_PLUSHIE = registerItem("parra_plushie", new FeatherEmittingItem(ModBlocks.PARRA_PLUSHIE, createSettings("parra_plushie").equippable(EquipmentSlot.HEAD)));

    private static Item.Settings createSettings(String name) {
        return new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(AntisolarBlocks.MOD_ID, name)));}

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(AntisolarBlocks.MOD_ID, name), item);}

    private static FoodComponent.Builder createStew(int hunger) {
        return new FoodComponent.Builder().nutrition(hunger).saturationModifier(0.6F);}

    public static class ModFoodComponents {
        public static final FoodComponent SALT = new FoodComponent.Builder().nutrition(1).saturationModifier(0.3F).build();
        public static final FoodComponent HIMALAYAN_SALT = new FoodComponent.Builder().nutrition(1).saturationModifier(0.3F).build();
        public static final FoodComponent KAOLINITE_CLAY_CHUNK = new FoodComponent.Builder().nutrition(2).saturationModifier(2.0F).build();
        public static final FoodComponent RADISH = new FoodComponent.Builder().nutrition(3).saturationModifier(3.6F).build();
        public static final FoodComponent RADISH_TOAST = new FoodComponent.Builder().nutrition(6).saturationModifier(10.0F).build();
        public static final FoodComponent PEAR = new FoodComponent.Builder().nutrition(4).saturationModifier(2.4F).build();
        public static final FoodComponent BANANA = new FoodComponent.Builder().nutrition(4).saturationModifier(4.8F).build();
        public static final FoodComponent ORANGE = new FoodComponent.Builder().nutrition(4).saturationModifier(2.4F).build();
        public static final FoodComponent RED_ROWAN_BERRIES = new FoodComponent.Builder().nutrition(1).saturationModifier(1F).build();
        public static final FoodComponent YELLOW_ROWAN_BERRIES = new FoodComponent.Builder().nutrition(1).saturationModifier(1F).build();
        public static final FoodComponent LEEK = new FoodComponent.Builder().nutrition(4).saturationModifier(2.4F).build();
        public static final FoodComponent MANGO = new FoodComponent.Builder().nutrition(4).saturationModifier(2.4F).build();
        public static final FoodComponent LEEK_SOUP = createStew(10).saturationModifier(12.0F).build();
    }

    public static void registerModItems() {
        AntisolarBlocks.LOGGER.info("Registering Mod Items for " + AntisolarBlocks.MOD_ID);
    }
}
