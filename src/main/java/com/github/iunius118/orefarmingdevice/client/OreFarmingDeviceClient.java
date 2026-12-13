package com.github.iunius118.orefarmingdevice.client;

import com.github.iunius118.orefarmingdevice.OreFarmingDevice;
import com.github.iunius118.orefarmingdevice.client.gui.CobblestoneDeviceScreen;
import com.github.iunius118.orefarmingdevice.client.gui.OFDeviceScreen;
import com.github.iunius118.orefarmingdevice.inventory.ModMenuTypeRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = OreFarmingDevice.MOD_ID, dist = Dist.CLIENT)
public class OreFarmingDeviceClient {
    public OreFarmingDeviceClient(IEventBus modEventBus, ModContainer modContainer) {
        registerMenuScreens(modEventBus);
    }

    private void registerMenuScreens(IEventBus modEventBus) {
        DependentDeferredRegister.MenuScreen menuScreens =
                DependentDeferredRegister.createMenuScreens(OreFarmingDevice.MOD_ID);

        menuScreens.registerScreen(ModMenuTypeRegistry.DEVICE, OFDeviceScreen::new);
        menuScreens.registerScreen(ModMenuTypeRegistry.COBBLESTONE_DEVICE, CobblestoneDeviceScreen::new);

        menuScreens.register(modEventBus);
    }
}
