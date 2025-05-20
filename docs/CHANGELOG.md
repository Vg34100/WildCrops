 # CHANGELOG
 
In `1.21.5`: <br> 
Registering items/blocks now require a `setID` property to properly register

For example:
```java
    Block block = new TallGrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION)
        .setId(blockKey));
```

Where `blockKey` would be created as so
```java
    // Helper method to create resource locations with the mod namespace
    public static ResourceLocation createResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(Wildcrops.MOD_ID, path);
    }

    // Helper method to create a ResourceKey for a block
    public static ResourceKey<Block> createBlockKey(String path) {
        ResourceLocation resourceLocation = createResource(path);
        return ResourceKey.create(Registries.BLOCK, resourceLocation);
    }
```