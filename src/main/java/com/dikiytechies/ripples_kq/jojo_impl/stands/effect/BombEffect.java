package com.dikiytechies.ripples_kq.jojo_impl.stands.effect;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.dikiytechies.ripples_kq.jojo_impl.stands.ability.DetonateBombAbility;
import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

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
            Vec3 pos = entity.position();
            StandEntity stand = this.userPower.getSummonedStandEntity();

            Explosion explosion = new DetonateBombAbility.
                    BombExplosion(level, stand, level.damageSources().explosion(stand, entity), pos.x, pos.y + entity.getBbHeight() / 2, pos.z,
                    5.0f, false, Explosion.BlockInteraction.KEEP);

            explosion.explode();
            explosion.finalizeExplosion(true);

            if (!entity.level().isClientSide())
                this.remove();
        }
    }
}
