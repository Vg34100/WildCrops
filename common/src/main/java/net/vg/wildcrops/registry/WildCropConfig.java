package net.vg.wildcrops.registry;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

import java.util.List;

public class WildCropConfig {
    private final String name;
    private final Item dropItem;
    private final int rarity;
    private final List<ResourceKey<Biome>> validBiomes;
    private final DropRange cropRange;
    private final Item seedItem;
    private final DropRange seedRange;

    public static class DropRange {
        private final int min;
        private final int max;

        public DropRange(int min, int max) {
            this.min = min;
            this.max = max;
        }

        public DropRange(int fixed) {
            this(fixed, fixed);
        }

        public int getMin() {
            return min;
        }

        public int getMax() {
            return max;
        }

        public boolean isFixed() {
            return min == max;
        }
    }

    private WildCropConfig(String name, Item dropItem, int rarity, List<ResourceKey<Biome>> validBiomes,
                           DropRange cropRange, Item seedItem, DropRange seedRange) {
        this.name = name;
        this.dropItem = dropItem;
        this.rarity = rarity;
        this.validBiomes = validBiomes;
        this.cropRange = cropRange;
        this.seedItem = seedItem;
        this.seedRange = seedRange;
    }

    public String getName() {
        return name;
    }

    public Item getDropItem() {
        return dropItem;
    }

    public int getRarity() {
        return rarity;
    }

    public List<ResourceKey<Biome>> getValidBiomes() {
        return validBiomes;
    }

    public DropRange getCropRange() {
        return cropRange;
    }

    public Item getSeedItem() {
        return seedItem;
    }

    public DropRange getSeedRange() {
        return seedRange;
    }

    public boolean hasSeed() {
        return seedItem != null;
    }

    public static Builder builder(String name, Item dropItem) {
        return new Builder(name, dropItem);
    }

    public static class Builder {
        private final String name;
        private final Item dropItem;
        private int rarity = 44; // Default rarity
        private List<ResourceKey<Biome>> validBiomes = List.of(
                Biomes.FOREST, Biomes.FLOWER_FOREST, Biomes.BIRCH_FOREST,
                Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.DARK_FOREST, Biomes.PLAINS,
                Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW
        ); // Default biomes
        private DropRange cropRange = new DropRange(1);
        private Item seedItem = null;
        private DropRange seedRange = null;

        private Builder(String name, Item dropItem) {
            this.name = name;
            this.dropItem = dropItem;
        }

        public Builder rarity(int rarity) {
            this.rarity = rarity;
            return this;
        }

        public Builder biomes(List<ResourceKey<Biome>> biomes) {
            this.validBiomes = biomes;
            return this;
        }

        public Builder cropRange(int min, int max) {
            this.cropRange = new DropRange(min, max);
            return this;
        }

        public Builder cropCount(int count) {
            this.cropRange = new DropRange(count);
            return this;
        }

        public Builder seedItem(Item seedItem, int min, int max) {
            this.seedItem = seedItem;
            this.seedRange = new DropRange(min, max);
            return this;
        }

        public Builder seedItem(Item seedItem, int count) {
            return seedItem(seedItem, count, count);
        }

        public WildCropConfig build() {
            return new WildCropConfig(name, dropItem, rarity, validBiomes, cropRange, seedItem, seedRange);
        }
    }
}