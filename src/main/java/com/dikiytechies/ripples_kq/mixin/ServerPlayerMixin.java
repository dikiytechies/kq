package com.dikiytechies.ripples_kq.mixin;

import com.dikiytechies.ripples_kq.init.AddonDamageTypes;
import com.github.standobyte.jojo.util.functions.DamageUtil;
import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends Player {
    public ServerPlayerMixin(Level l, BlockPos b, float f, GameProfile g) { super(l, b, f, g); }

    // todo do the same with tamable entities
    @ModifyVariable(method = "die", at = @At("STORE"))
    private boolean dontSendDeathMessage(boolean flag, DamageSource causing) {
        if (causing.type().equals(DamageUtil.type(this.level(), AddonDamageTypes.STAND_EXPLOSION).value()))
            return false;
        return flag;
    }
}
