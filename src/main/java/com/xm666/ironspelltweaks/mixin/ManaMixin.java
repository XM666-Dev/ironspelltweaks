package com.xm666.ironspelltweaks.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.xm666.ironspelltweaks.TweaksConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = MagicData.class, remap = false)
public class ManaMixin {
    @WrapMethod(method = "getMana")
    private float wrapMana(Operation<Float> original) {
        return TweaksConfig.INFINITE_MANA.get() ? Float.POSITIVE_INFINITY : original.call();
    }

    @WrapMethod(method = "setMana")
    private void wrapMana(float mana, Operation<Void> original) {
        if (!TweaksConfig.INFINITE_MANA.get()) {
            original.call(mana);
        }
    }

    @WrapWithCondition(method = "saveNBTData", remap = true, at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/CompoundTag;putInt(Ljava/lang/String;I)V"))
    private boolean wrapInt(CompoundTag instance, String key, int value) {
        return !TweaksConfig.INFINITE_MANA.get();
    }
}
