package net.vg.wildcrops.registry;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.Registrar;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.vg.wildcrops.Wildcrops;
import net.vg.wildcrops.util.RecipeSystem;
import net.vg.wildcrops.util.Util;
import net.vg.wildcrops.util.WildcropsIdentifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ObjectRegistry {
    // Lists and Registries
    public static final List<Util.ModItem> MOD_ITEMS = new ArrayList<>();
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Wildcrops.MOD_ID, Registries.ITEM);
    public static final Registrar<Item> ITEM_REGISTRAR = ITEMS.getRegistrar();
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Wildcrops.MOD_ID, Registries.BLOCK);
    public static final Registrar<Block> BLOCK_REGISTRAR = BLOCKS.getRegistrar();

    //  EXAMPLE: Wild Carrot (Single)
    //    public static final RegistrySupplier<Block> WILD_CARROTS = registerBlock("wild_carrots",
    //            () -> {
    //                // Create a ResourceKey for the block
    //                ResourceKey<Block> blockKey = Util.createBlockKey("wild_carrots");
    //
    //                // Create the block with the ID property set
    //                return new TallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION)
    //                        .setId(blockKey));
    //            });

    // Wild Crops data structure
    public static final List<RegistrySupplier<Block>> WILD_CROPS = new ArrayList<>();

    // Mapping of wild crops to their configurations (for data generation)
    public static final Map<String, WildCropConfig> WILD_CROP_CONFIGS = new HashMap<>();

    // Blocks
    // Available Wild Crops (register all here!)
//    public static final RegistrySupplier<Block> WILD_CARROTS = registerWildCrop("wild_carrots", Items.CARROT);
//    public static final RegistrySupplier<Block> WILD_POTATOES = registerWildCrop("wild_potatoes", Items.POTATO);
//    public static final RegistrySupplier<Block> WILD_BEETROOTS = registerWildCrop("wild_beetroots", Items.BEETROOT);
//    public static final RegistrySupplier<Block> WILD_WHEAT = registerWildCrop("wild_wheat", Items.WHEAT);

    public static final RegistrySupplier<Block> WILD_CARROTS = registerWildCrop(
            WildCropConfig.builder("wild_carrots", Items.CARROT)
                    .rarity(32)  // More common
                    .biomes(List.of(
                            Biomes.FOREST,
                            Biomes.FLOWER_FOREST,
                            Biomes.BIRCH_FOREST,
                            Biomes.OLD_GROWTH_BIRCH_FOREST,
                            Biomes.MEADOW,
                            Biomes.WINDSWEPT_FOREST,
                            Biomes.TAIGA
                    ))
                    .cropRange(1, 2)
                    .build()
    );

    public static final RegistrySupplier<Block> WILD_POTATOES = registerWildCrop(
            WildCropConfig.builder("wild_potatoes", Items.POTATO)
                    .rarity(40)
                    .biomes(List.of(
                            Biomes.PLAINS,
                            Biomes.TAIGA,
                            Biomes.OLD_GROWTH_PINE_TAIGA,
                            Biomes.OLD_GROWTH_SPRUCE_TAIGA,
                            Biomes.MEADOW,
                            Biomes.SNOWY_PLAINS,
                            Biomes.GROVE
                    ))
                    .cropRange(1, 2)
                    .build()
    );

    public static final RegistrySupplier<Block> WILD_BEETROOTS = registerWildCrop(
            WildCropConfig.builder("wild_beetroots", Items.BEETROOT)
                    .rarity(50)
                    .biomes(List.of(
                            Biomes.SWAMP,
                            Biomes.MANGROVE_SWAMP,
                            Biomes.DARK_FOREST,
                            Biomes.PLAINS,
                            Biomes.RIVER,
                            Biomes.FOREST
                    ))
                    .cropRange(1, 2)
                    .biomes(List.of(Biomes.JUNGLE, Biomes.BIRCH_FOREST))
                    .seedItem(Items.BEETROOT_SEEDS, 0, 2)
                    .build()
    );

    public static final RegistrySupplier<Block> WILD_WHEAT = registerWildCrop(
            WildCropConfig.builder("wild_wheat", Items.WHEAT)
                    .rarity(45)
                    .biomes(List.of(
                            Biomes.PLAINS,
                            Biomes.SUNFLOWER_PLAINS,
                            Biomes.MEADOW,
                            Biomes.SAVANNA,
                            Biomes.SAVANNA_PLATEAU,
                            Biomes.WINDSWEPT_SAVANNA
                    ))
                    .cropRange(1, 1)
                    .seedItem(Items.WHEAT_SEEDS, 0, 3)
                    .build()
    );

//    private static RegistrySupplier<Block> registerWildCrop(String name, Item dropItem) {
//        // Store mapping for loot table generation
//        WILD_CROP_DROPS.put(name, dropItem);
//
//        // Create a ResourceKey for the block
//        ResourceKey<Block> blockKey = Util.createBlockKey(name);
//
//        // Register the block with item
//        RegistrySupplier<Block> crop = Util.registerWithItem(
//                BLOCKS, BLOCK_REGISTRAR,
//                ITEMS, ITEM_REGISTRAR,
//                WildcropsIdentifier.of(name),
//                () -> new TallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION)
//                        .setId(blockKey)));
//
//        // Add to our list of wild crops
//        WILD_CROPS.add(crop);
//
//        return crop;
//    }
private static RegistrySupplier<Block> registerWildCrop(WildCropConfig config) {
    // Store configuration for data generation
    WILD_CROP_CONFIGS.put(config.getName(), config);

    // Create a ResourceKey for the block
    ResourceKey<Block> blockKey = Util.createBlockKey(config.getName());

    // Register the block with item
    RegistrySupplier<Block> crop = Util.registerWithItem(
            BLOCKS, BLOCK_REGISTRAR,
            ITEMS, ITEM_REGISTRAR,
            WildcropsIdentifier.of(config.getName()),
            () -> new TallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION)
                    .setId(blockKey)));

    // Add to our list of wild crops
    WILD_CROPS.add(crop);

    return crop;
}

    // Helper methods
    private static <T extends Block> RegistrySupplier<T> registerBlock(String name, java.util.function.Supplier<T> block) {
        return Util.registerWithItem(BLOCKS, BLOCK_REGISTRAR, ITEMS, ITEM_REGISTRAR, WildcropsIdentifier.of(name), block);
    }

    private static Util.ModItem registerModItem(String name, java.util.function.Supplier<Item> item,
                                                net.minecraft.client.data.models.model.ModelTemplate model,
                                                RecipeSystem.RecipeData recipe) {
        return Util.registerModItem(name, item, model, recipe);
    }

    public static void init() {
        BLOCKS.register();
        ITEMS.register();
    }
}