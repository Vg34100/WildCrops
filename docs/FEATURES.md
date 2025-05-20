# FEATURES

Generating a `WildCrop` object.

```java
    public static final RegistrySupplier<Block> WILD_CARROTS = registerWildCrop("wild_carrots", Items.CARROT);
```

Using `FabricDatagen` the mod automatically creates the *json* resources required for the `WildCrop` objects.

The `FabricDatagen` automatically generates the following:
- `assets/wildcrops/blockstates/wild_'crop's.json` which defines the block variants.
- `assets/wildcrops/items/wild_'crop's.json`
- `assets/wildcrops/models/block/wild_'crop's_{x}.json` where x is `1-3` for the three(3) variant block models.
- `assets/wildcrops/models/item/wild_'crop's.json`
- `data/wildcrops/loot_table/blocks/wild_'crop's.json`
- `data/wildcrops/tags/worldgen/biome/spawns_'crop's.json` for biome tags where `WildCrop`s will spawn
- `data/wildcrops/worldgen/configured_feature/wild_'crop's.json`
- `data/wildcrops/worldgen/placed_feature/wild_'crop's.json`



### NeoForge Compatibility 
NeoForge still needs you to manually define a `data/wildcrops/neoforghe/biome_modifier/add_wild_'crop's.json` file

add_wild_carrots.json
```json
{
  "type": "neoforge:add_features",
  "biomes": "#wildcrops:spawns_carrots",
  "features": "wildcrops:wild_carrots",
  "step": "vegetal_decoration"
}
```