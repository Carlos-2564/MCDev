package com.maidsurvivalai;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(MaidSurvivalAI.MODID)
public class MaidSurvivalAI {

    public static final String MODID = "maidsurvivalai";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MaidSurvivalAI() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SurvivalConfig.SPEC, "maidsurvivalai-common.toml");
        LOGGER.info("Maid Survival AI initialized.");
    }
}