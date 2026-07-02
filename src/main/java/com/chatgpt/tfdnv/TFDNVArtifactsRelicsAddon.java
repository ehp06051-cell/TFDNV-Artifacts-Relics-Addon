package com.chatgpt.tfdnv;

import com.chatgpt.tfdnv.compat.RelicsCompat;
import com.chatgpt.tfdnv.compat.ArtifactsCompat;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import net.neoforged.fml.common.Mod;

@Mod(TFDNVArtifactsRelicsAddon.MODID)
public class TFDNVArtifactsRelicsAddon {

    public static final String MODID = "tfdnvartifactsrelicsaddon";
    public static final Logger LOGGER = LogUtils.getLogger();

    public TFDNVArtifactsRelicsAddon() {

        LOGGER.info("TFDNV Artifacts + Relics Addon Loaded!");

        ArtifactsCompat.collectArtifacts();
        RelicsCompat.collectRelics();
    }}