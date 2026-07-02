package com.chatgpt.tfdnv.compat;

import com.chatgpt.tfdnv.TFDNVArtifactsRelicsAddon;
import com.chatgpt.tfdnv.util.ItemCollector;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public class RelicsCompat {

    public static void collectRelics() {

        int count = 0;

        for (Item item : BuiltInRegistries.ITEM) {

            ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);

            if ("relics".equals(id.getNamespace())) {
                ItemCollector.registerRelic(item);
                count++;
            }
        }

        TFDNVArtifactsRelicsAddon.LOGGER.info(
                "Collected {} Relics items.",
                count
        );
    }
}