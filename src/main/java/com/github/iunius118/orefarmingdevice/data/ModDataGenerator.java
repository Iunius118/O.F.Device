package com.github.iunius118.orefarmingdevice.data;

import com.github.iunius118.orefarmingdevice.data.experimental.OFCFeederTRecipeDataProvider;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

public final class ModDataGenerator {
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        // Register reloadable data providers
        event.add(Registries.LOOT_TABLE, new ModLootTableProvider());
        event.add(ModRecipeProvider.create());
    }

    public static void gatherData(GatherDataEvent.Client event) {
        // Data
        event.createProvider(ModBlockTagsProvider::new);
        OFCFeederTRecipeDataProvider.addProviders(event);
        // Disable data pack Experimental_1202 since 1.20.2
        // Experimental1202DataProvider.addProviders(event);

        // Assets
        event.createProvider(ModModelProvider::new);
        ModLanguageProvider.addProviders(event);
    }
}
