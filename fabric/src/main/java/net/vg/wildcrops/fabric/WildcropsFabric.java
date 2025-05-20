package net.vg.wildcrops.fabric;

import net.vg.wildcrops.Wildcrops;
import net.fabricmc.api.ModInitializer;
import net.vg.wildcrops.fabric.world.WildcropsBiomeModification;

public final class WildcropsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Wildcrops.init();
        WildcropsBiomeModification.init();
    }
}
