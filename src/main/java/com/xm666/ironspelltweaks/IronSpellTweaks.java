package com.xm666.ironspelltweaks;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(IronSpellTweaks.MODID)
public class IronSpellTweaks {
    public static final String MODID = "ironspelltweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public IronSpellTweaks() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, TweaksConfig.SPEC);
    }
}
