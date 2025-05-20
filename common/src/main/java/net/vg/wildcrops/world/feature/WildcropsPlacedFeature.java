package net.vg.wildcrops.world.feature;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.vg.wildcrops.registry.ObjectRegistry;
import net.vg.wildcrops.util.WildcropsIdentifier;

import java.util.HashMap;
import java.util.Map;

public class WildcropsPlacedFeature {
    //  EXAMPLE: Wild Carrot (Single)
    //  public static final ResourceKey<PlacedFeature> WILD_CARROTS_PATCH_CHANCE_KEY = registerKey("wild_carrots");

    private static final Map<String, ResourceKey<PlacedFeature>> PLACED_FEATURE_KEYS = new HashMap<>();

    // Static initializer to create keys for all wild crops
    static {
        // Create keys for all registered wild crops
        for (var crop : ObjectRegistry.WILD_CROPS) {
            String cropName = crop.getId().getPath();
            PLACED_FEATURE_KEYS.put(cropName, registerKey(cropName));
        }
    }

    // Method to get a key by crop name
    public static ResourceKey<PlacedFeature> getKeyByName(String cropName) {
        return PLACED_FEATURE_KEYS.get(cropName);
    }

    public static ResourceKey<PlacedFeature> registerKey(String name) {
        ResourceKey<PlacedFeature> key = ResourceKey.create(
                Registries.PLACED_FEATURE, WildcropsIdentifier.of(name)
        );
        PLACED_FEATURE_KEYS.put(name, key);
        return key;
    }
}
