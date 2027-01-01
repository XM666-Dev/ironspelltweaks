package com.xm666.ironspelltweaks.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.xm666.ironspelltweaks.TweaksConfig;
import io.redspace.ironsspellbooks.player.ServerPlayerEvents;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ServerPlayerEvents.class, remap = false)
public class DamageMixin {
    @WrapWithCondition(
            method = "onLivingIncomingDamage(Lnet/minecraftforge/event/entity/living/LivingAttackEvent;)V",
            at = @At(value = "INVOKE", target = "Lio/redspace/ironsspellbooks/api/util/Utils;serverSideCancelCast(Lnet/minecraft/server/level/ServerPlayer;)V")
    )
    private static boolean wrapCancel(ServerPlayer serverPlayer) {
        return !TweaksConfig.PREVENT_DAMAGE_CAST_CANCEL.get();
    }
}
