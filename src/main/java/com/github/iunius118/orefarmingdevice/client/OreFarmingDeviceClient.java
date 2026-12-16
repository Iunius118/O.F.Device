package com.github.iunius118.orefarmingdevice.client;

import com.github.iunius118.orefarmingdevice.OreFarmingDevice;
import com.github.iunius118.orefarmingdevice.client.gui.CobblestoneDeviceScreen;
import com.github.iunius118.orefarmingdevice.client.gui.OFDeviceScreen;
import com.github.iunius118.orefarmingdevice.inventory.CobblestoneDeviceMenu;
import com.github.iunius118.orefarmingdevice.inventory.OFDeviceMenu;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;

public class OreFarmingDeviceClient {
    public static void initClient(FMLJavaModLoadingContext context) {
        final var modBusGroup = context.getModBusGroup();

        registerMenuScreens(modBusGroup);
    }

    private static void registerMenuScreens(BusGroup modBusGroup) {
        var menuScreens = DeferredRegister.create(ClientRegistries.MENU_SCREEN, OreFarmingDevice.MOD_ID);

        menuScreens.register("device",
                () -> (MenuScreens.ScreenConstructor<OFDeviceMenu, OFDeviceScreen>) OFDeviceScreen::new);
        menuScreens.register("cobblestone_device",
                () -> (MenuScreens.ScreenConstructor<CobblestoneDeviceMenu, CobblestoneDeviceScreen>) CobblestoneDeviceScreen::new);

        menuScreens.register(modBusGroup);
    }
}
