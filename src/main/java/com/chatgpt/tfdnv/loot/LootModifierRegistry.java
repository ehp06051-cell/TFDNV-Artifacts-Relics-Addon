package com.chatgpt.tfdnv.loot;

import com.chatgpt.tfdnv.TFDNVArtifactsRelicsAddon;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LootModifierRegistry {

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(
                    net.neoforged.neoforge.registries.NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS,
                    TFDNVArtifactsRelicsAddon.MODID
            );

}