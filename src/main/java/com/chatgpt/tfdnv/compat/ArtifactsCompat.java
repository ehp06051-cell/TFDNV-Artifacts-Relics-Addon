package com.chatgpt.tfdnv.compat;

import com.chatgpt.tfdnv.TFDNVArtifactsRelicsAddon;
import com.chatgpt.tfdnv.util.ItemCollector;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public class ArtifactsCompat {

    public static void collectArtifacts() {

        int count = 0;

        for (Item item : BuiltInRegistries.ITEM) {

            ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);

            if ("artifacts".equals(id.getNamespace())) {
                ItemCollector.registerArtifact(item);
                count++;
            }
        }

        TFDNVArtifactsRelicsAddon.LOGGER.info(
                "Collected {} Artifacts items.",
                count
        );
    }
}