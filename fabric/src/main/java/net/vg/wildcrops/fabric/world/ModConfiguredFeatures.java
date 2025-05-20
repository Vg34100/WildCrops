package net.vg.wildcrops.fabric.world;

import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.vg.wildcrops.registry.ObjectRegistry;
import net.vg.wildcrops.util.WildcropsIdentifier;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ModConfiguredFeatures {
    //  EXAMPLE: Wild Carrot (Single)
    //  public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_CARROTS_PATCH_CONFIGURED_KEY = registerKey("wild_carrots");

    // Map of crop name to its configured feature key
    public static final Map<String, ResourceKey<ConfiguredFeature<?, ?>>> WILD_CROP_KEYS = new HashMap<>();

    // Initialize all configured feature keys
    static {
        for (var crop : ObjectRegistry.WILD_CROPS) {
            String cropName = crop.getId().getPath();
            WILD_CROP_KEYS.put(cropName, registerKey(cropName));
        }
    }


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        //  EXAMPLE: Wild Carrot (Single)
        //    SimpleBlockConfiguration simpleBlockConfig = new SimpleBlockConfiguration(
        //            SimpleStateProvider.simple(ObjectRegistry.WILD_CARROTS.get())
        //    );
        //
        //    // Create block predicates: check for air at placement position and grass block below
        //    BlockPredicate airPredicate = BlockPredicate.matchesBlocks(Blocks.AIR);
        //    BlockPredicate grassBelowPredicate = BlockPredicate.matchesBlocks(
        //            new Vec3i(0, -1, 0), // offset
        //            Blocks.GRASS_BLOCK
        //    );
        //
        //    // Combine predicates with "all of"
        //    BlockPredicate allOfPredicate = BlockPredicate.allOf(airPredicate, grassBelowPredicate);
        //
        //    // Create the block predicate filter placement
        //    BlockPredicateFilter blockPredicateFilter = BlockPredicateFilter.forPredicate(allOfPredicate);
        //
        //    // Create a placed feature for the inner configuration
        //    PlacedFeature innerPlacedFeature = new PlacedFeature(
        //            Holder.direct(new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, simpleBlockConfig)),
        //            List.of(blockPredicateFilter)
        //    );
        //
        //    // Create the random patch configuration
        //    RandomPatchConfiguration randomPatchConfig = new RandomPatchConfiguration(
        //            25,   // tries
        //            3,    // xz_spread
        //            1,    // y_spread
        //            Holder.direct(innerPlacedFeature)
        //    );
        //
        //    register(context, WILD_CARROTS_PATCH_CONFIGURED_KEY, Feature.RANDOM_PATCH, randomPatchConfig);

        // Generate configured features for all wild crops
        for (var crop : ObjectRegistry.WILD_CROPS) {
            String cropName = crop.getId().getPath();
            registerWildCropFeature(context, cropName, crop.get());
        }
    }

    private static void registerWildCropFeature(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            String cropName,
            Block cropBlock) {

        SimpleBlockConfiguration simpleBlockConfig = new SimpleBlockConfiguration(
                SimpleStateProvider.simple(cropBlock)
        );

        // Create block predicates: check for air at placement position and grass block below
        BlockPredicate airPredicate = BlockPredicate.matchesBlocks(Blocks.AIR);
        BlockPredicate grassBelowPredicate = BlockPredicate.matchesBlocks(
                new Vec3i(0, -1, 0), // offset
                Blocks.GRASS_BLOCK
        );

        // Combine predicates with "all of"
        BlockPredicate allOfPredicate = BlockPredicate.allOf(airPredicate, grassBelowPredicate);

        // Create the block predicate filter placement
        BlockPredicateFilter blockPredicateFilter = BlockPredicateFilter.forPredicate(allOfPredicate);

        // Create a placed feature for the inner configuration
        PlacedFeature innerPlacedFeature = new PlacedFeature(
                Holder.direct(new ConfiguredFeature<>(Feature.SIMPLE_BLOCK, simpleBlockConfig)),
                List.of(blockPredicateFilter)
        );

        // Create the random patch configuration
        RandomPatchConfiguration randomPatchConfig = new RandomPatchConfiguration(
                25,   // tries
                3,    // xz_spread
                1,    // y_spread
                Holder.direct(innerPlacedFeature)
        );

        register(context, WILD_CROP_KEYS.get(cropName), Feature.RANDOM_PATCH, randomPatchConfig);
    }

    public static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, WildcropsIdentifier.of(name));
    }
}