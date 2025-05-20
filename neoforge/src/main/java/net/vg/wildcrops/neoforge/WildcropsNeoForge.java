package net.vg.wildcrops.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.vg.wildcrops.Wildcrops;
import net.neoforged.fml.common.Mod;
import net.vg.wildcrops.client.WildcropsClient;

@Mod(Wildcrops.MOD_ID)
public final class WildcropsNeoForge {
    public WildcropsNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        // Run our common setup.
        Wildcrops.init();

        if (FMLEnvironment.dist.isClient()) {
            modEventBus.addListener(this::clientSetup);
        }
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(WildcropsClient::init);
    }
}
