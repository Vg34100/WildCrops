package net.vg.wildcrops.util;

import net.minecraft.resources.ResourceLocation;
import net.vg.wildcrops.Wildcrops;

@SuppressWarnings("unused")
public class WildcropsIdentifier {
    public static ResourceLocation of(String path) {
        return ResourceLocation.fromNamespaceAndPath(Wildcrops.MOD_ID, path);
    }

    public static ResourceLocation of(String namespace, String path) {
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
    }
}
