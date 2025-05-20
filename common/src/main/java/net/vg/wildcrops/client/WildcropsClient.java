package net.vg.wildcrops.client;

import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.minecraft.client.renderer.RenderType;
import net.vg.wildcrops.registry.ObjectRegistry;


public class WildcropsClient {
    public static void init() {
        //  EXAMPLE: Wild Carrot (Single)
        //  RenderTypeRegistry.register(RenderType.cutout(), WILD_CARROTS.get());

        ObjectRegistry.WILD_CROPS.forEach(crop ->
                RenderTypeRegistry.register(RenderType.cutout(), crop.get()));
    }
}
