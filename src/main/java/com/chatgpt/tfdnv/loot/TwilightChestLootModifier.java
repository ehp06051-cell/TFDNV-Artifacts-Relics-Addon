package com.chatgpt.tfdnv.loot;

import java.util.List;

public class TwilightChestLootModifier {

    private static final List<String> TWILIGHT_LOOT_TABLES = List.of(
            "twilightforest:chests/hollow_hill",
            "twilightforest:chests/hedge_maze",
            "twilightforest:chests/labyrinth_room",
            "twilightforest:chests/labyrinth_dead_end",
            "twilightforest:chests/dark_tower_cache",
            "twilightforest:chests/dark_tower_key",
            "twilightforest:chests/stronghold_cache",
            "twilightforest:chests/aurora_cache",
            "twilightforest:chests/troll_garden",
            "twilightforest:chests/troll_vault",
            "twilightforest:chests/final_castle"
    );

    private static boolean isTwilightLootTable(String lootTableId) {

        for (String id : TWILIGHT_LOOT_TABLES) {
            if (lootTableId.equals(id)) {
                return true;
            }
        }

        return false;
    }

}