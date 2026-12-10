package com.dikiytechies.ripples_kq.jojo_impl.stands.effect;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.github.standobyte.jojo.customobjects.explosion.CustomExplosionPacket;
import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

import static com.dikiytechies.ripples_kq.jojo_impl.stands.ability.DetonateBombAbility.BombExplosion;

public class BombEffect extends StandEffectInstance {
    public BombEffect(@NotNull EntityCustomEffectType<?> effectType) {
        super(effectType);
        this.needsTarget = true;
    }

    public BombEffect() {
        this(AddonStandEffects.EFFECT_KQ_BOMB.get());
    }

    @Override
    protected void start() {}

    @Override
    protected void tick() {
        if (userPower == null || getTarget() == null) {
            this.remove();
            return;
        }
    }

    @Override
    protected void stop() {}

    @Override
    public void updateTarget(Level level) {
        if (getTarget() != null && !getTarget().isAlive() && !getTarget().isRemoved()) return;
        super.updateTarget(level);
    }

    public void explode() {
        if (this.getTarget() instanceof Entity entity && this.userPower != null) {
            if (!entity.level().isClientSide()) {
                Vec3 pos = entity.position();
                StandEntity stand = this.userPower.getSummonedStandEntity();

                pos = pos.add(0.0, entity.getBbHeight() / 2, 0.0);
                BombExplosion explosion = new BombExplosion(level, null, level.damageSources().explosion(stand, entity), pos.x, pos.y, pos.z,
                        5.0f, false, Explosion.BlockInteraction.KEEP);

                PacketDistributor.sendToPlayersTrackingEntity(entity, new CustomExplosionPacket(explosion, pos.x, pos.y, pos.z, null)); // the fuck knockback is not calculated if wa already have explosion in args
                explosion.explode();
                this.remove();
            }
        }
    }
}
