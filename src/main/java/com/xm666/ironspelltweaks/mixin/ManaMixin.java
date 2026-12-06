package com.xm666.ironspelltweaks.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MagicData.class)
public class ManaMixin {
    @WrapMethod(method = "getMana")
    private float wrapMana(Operation<Float> original) {
        return Float.POSITIVE_INFINITY;
    }

    @WrapMethod(method = "setMana")
    private void wrapMana(float mana, Operation<Void> original) {
    }

    @WrapWithCondition(method = "saveNBTData", at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/CompoundTag;putInt(Ljava/lang/String;I)V"))
    private boolean wrapInt(CompoundTag instance, String key, int value) {
        return false;
    }
}
