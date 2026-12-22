package com.xm666.ironspelltweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.xm666.ironspelltweaks.TweaksConfig;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractSpell.class)
public class SpellMixin {
    @ModifyReturnValue(method = "isLearned", at = @At(value = "RETURN", ordinal = 1))
    private static boolean modifyLearned(boolean original) {
        return TweaksConfig.ALL_SPELLS_LEARNED.get() || original;
    }
}
