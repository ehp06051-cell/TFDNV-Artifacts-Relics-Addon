package com.chatgpt.tfdnv.util;

import net.minecraft.world.item.Item;

import java.util.List;
import java.util.Random;

public class RandomItemSelector {

    private static final Random RANDOM = new Random();

    public static Item getRandomItem(List<Item> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }

        return items.get(RANDOM.nextInt(items.size()));
    }
}