package com.xm666.ironspelltweaks;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(IronSpellTweaks.MODID)
public class IronSpellTweaks {
    public static final String MODID = "ironspelltweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public IronSpellTweaks(ModContainer container) {
        container.registerConfig(ModConfig.Type.SERVER, TweaksConfig.SPEC);
    }
}
