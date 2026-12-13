package com.github.iunius118.orefarmingdevice.inventory;

import com.github.iunius118.orefarmingdevice.OreFarmingDevice;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypeRegistry {
    private static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, OreFarmingDevice.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<OFDeviceMenu>> DEVICE =
            MENU_TYPES.register("device", () -> ModMenuTypes.DEVICE);
    public static final DeferredHolder<MenuType<?>, MenuType<CobblestoneDeviceMenu>> COBBLESTONE_DEVICE =
            MENU_TYPES.register("cobblestone_device", () -> ModMenuTypes.COBBLESTONE_DEVICE);

    public static void register(IEventBus modEventBus) {
        OreFarmingDevice.LOGGER.debug("Register mod menu types");
        MENU_TYPES.register(modEventBus);
    }
}
