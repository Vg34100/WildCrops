package net.vg.wildcrops.fabric.world;

import net.fabricmc.fabric.api.biome.v1.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.GenerationStep;

import net.vg.wildcrops.registry.ObjectRegistry;
import net.vg.wildcrops.util.WildcropsIdentifier;
import net.vg.wildcrops.world.feature.WildcropsPlacedFeature;

import java.util.function.Predicate;

public class WildcropsBiomeModification {
    public static void init() {
        //  EXAMPLE: Wild Carrot (Single)
        //    Predicate<BiomeSelectionContext> spawnsWildCarrots = getFarm_And_CharmSelector("spawns_wild_carrot");
        //
        //    world.add(ModificationPhase.ADDITIONS, spawnsWildCarrots, ctx -> ctx.getGenerationSettings()
        //            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.WILD_CARROTS_PATCH_CHANCE_KEY));

        BiomeModification world = BiomeModifications.create(WildcropsIdentifier.of("world_features"));

        // Add biome modifications for all wild crops
        for (var crop : ObjectRegistry.WILD_CROPS) {
            String cropName = crop.getId().getPath();
            String tagName = "spawns_" + cropName.substring(5); // Remove "wild_" prefix

            Predicate<BiomeSelectionContext> selector = getBiomeSelector(tagName);

            world.add(ModificationPhase.ADDITIONS, selector, ctx -> ctx.getGenerationSettings()
                    .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                            WildcropsPlacedFeature.getKeyByName(cropName)));
        }
    }

    private static Predicate<BiomeSelectionContext> getBiomeSelector(String path) {
        return BiomeSelectors.tag(TagKey.create(Registries.BIOME, WildcropsIdentifier.of(path)));
    }
}
