package com.dikiytechies.ripples_kq.jojo_impl.stands.effect;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.powersystem.playerpower.PlayerPower;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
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
    protected void tick() {}

    @Override
    protected void stop() {}

    public void explode() {
        if (this.getTarget() instanceof Entity entity && !entity.level().isClientSide()) {
            Vec3 pos = entity.position();
            Explosion explosion = level.explode(entity, pos.x, pos.y + entity.getBbHeight() / 2, pos.z, 3.0f, Level.ExplosionInteraction.NONE);

            float multiplier = 1.0f;
            if (entity instanceof LivingEntity living && (StandPower.get(living) != null || PlayerPower.get(living) != null))
                multiplier /= 2;

            entity.hurt(explosion.damageSource, explosion.damageCalculator.getEntityDamageAmount(explosion, entity) * multiplier);
            this.remove();
        }
    }
}
