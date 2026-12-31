package com.xm666.ironspelltweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.xm666.ironspelltweaks.TweaksConfig;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = AbstractSpell.class, remap = false)
public class SpellMixin {
    @WrapMethod(method = "isLearned(Lnet/minecraft/world/entity/player/Player;)Z")
    private boolean wrapIsLearned(Player player, Operation<Boolean> original) {
        return (player != null && TweaksConfig.ALL_SPELLS_LEARNED.get()) || original.call(player);
    }
}
