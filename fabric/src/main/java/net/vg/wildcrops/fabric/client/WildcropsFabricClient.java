package net.vg.wildcrops.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.vg.wildcrops.client.WildcropsClient;

public final class WildcropsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        WildcropsClient.init();
    }
}
