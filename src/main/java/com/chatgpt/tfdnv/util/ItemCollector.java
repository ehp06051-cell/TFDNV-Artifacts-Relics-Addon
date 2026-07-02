package com.chatgpt.tfdnv.util;

import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;

public class ItemCollector {

    private static final List<Item> ARTIFACT_ITEMS = new ArrayList<>();
    private static final List<Item> RELIC_ITEMS = new ArrayList<>();

    public static void registerArtifact(Item item) {
        if (!ARTIFACT_ITEMS.contains(item)) {
            ARTIFACT_ITEMS.add(item);
        }
    }

    public static void registerRelic(Item item) {
        if (!RELIC_ITEMS.contains(item)) {
            RELIC_ITEMS.add(item);
        }
    }

    public static List<Item> getArtifacts() {
        return ARTIFACT_ITEMS;
    }

    public static List<Item> getRelics() {
        return RELIC_ITEMS;
    }

    public static List<Item> getAllItems() {
        List<Item> list = new ArrayList<>();

        list.addAll(ARTIFACT_ITEMS);
        list.addAll(RELIC_ITEMS);

        return list;
    }
}