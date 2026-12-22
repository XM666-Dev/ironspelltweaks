package com.xm666.ironspelltweaks;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class TweaksConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue ALL_SPELLS_LEARNED;
    public static final ModConfigSpec.BooleanValue INFINITE_MANA;
    public static final ModConfigSpec.BooleanValue PREVENT_DAMAGE_CAST_CANCEL;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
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
