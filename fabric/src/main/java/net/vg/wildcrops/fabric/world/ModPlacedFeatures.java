package net.vg.wildcrops.fabric.world;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;
import net.vg.wildcrops.registry.ObjectRegistry;
import net.vg.wildcrops.registry.WildCropConfig;
import net.vg.wildcrops.util.WildcropsIdentifier;
import net.vg.wildcrops.world.feature.WildcropsPlacedFeature;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ModPlacedFeatures {
    // Map of crop name to its placed feature key
    public static final Map<String, ResourceKey<PlacedFeature>> WILD_CROP_PLACED_KEYS = new HashMap<>();

    // Initialize all placed feature keys
    static {
        for (var crop : ObjectRegistry.WILD_CROPS) {
            String cropName = crop.getId().getPath();
            WILD_CROP_PLACED_KEYS.put(cropName, registerKey(cropName));

            // Also register in the common module for cross-platform support
            WildcropsPlacedFeature.registerKey(cropName);
        }
    }

    //  EXAMPLE: Wild Carrot (Single)
    //  public static final ResourceKey<PlacedFeature> WILD_CARROTS_PATCH_CHANCE_KEY = registerKey("wild_carrots");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        //  EXAMPLE: Wild Carrot (Single)
        //    Holder<ConfiguredFeature<?, ?>> wildCarrots = configuredFeatures.getOrThrow(WILD_CARROTS_PATCH_CONFIGURED_KEY);
        //
        //    register(context, WILD_CARROTS_PATCH_CHANCE_KEY, wildCarrots,
        //            RarityFilter.onAverageOnceEvery(44),
        //            InSquarePlacement.spread(),
        //            PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
        //            BiomeFilter.biome()
        //    );

        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        // Generate placed features for all wild crops
        for (var crop : ObjectRegistry.WILD_CROPS) {
            String cropName = crop.getId().getPath();

            // Get the crop config to use its rarity
            WildCropConfig config = ObjectRegistry.WILD_CROP_CONFIGS.get(cropName);
            int rarity = config.getRarity();

            // Get the configured feature for this crop
            Holder<ConfiguredFeature<?, ?>> configuredFeature =
                    configuredFeatures.getOrThrow(ModConfiguredFeatures.WILD_CROP_KEYS.get(cropName));

            // Register the placed feature
            register(context, WILD_CROP_PLACED_KEYS.get(cropName), configuredFeature,
                    RarityFilter.onAverageOnceEvery(rarity),
                    InSquarePlacement.spread(),
                    PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                    BiomeFilter.biome()
            );
        }
    }

    public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, WildcropsIdentifier.of("wildcrops", name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                                                                          Holder<ConfiguredFeature<?, ?>> configuration,
                                                                                          PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }
}