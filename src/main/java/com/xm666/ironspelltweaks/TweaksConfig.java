package com.xm666.ironspelltweaks;

import net.minecraftforge.common.ForgeConfigSpec;

public final class TweaksConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ALL_SPELLS_LEARNED;
    public static final ForgeConfigSpec.BooleanValue INFINITE_MANA;
    public static final ForgeConfigSpec.BooleanValue PREVENT_DAMAGE_CAST_CANCEL;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        ALL_SPELLS_LEARNED = builder
                .comment("Treat all spells as learned.")
                .define("allSpellsLearned", true);
        INFINITE_MANA = builder
                .comment("Provide infinite mana and skip mana updates and persistence.")
                .define("infiniteMana", true);
        PREVENT_DAMAGE_CAST_CANCEL = builder
                .comment("Prevent incoming damage from interrupting a spell cast.")
                .define("preventDamageCastCancel", true);
        SPEC = builder.build();
    }

    private TweaksConfig() {
    }
}
