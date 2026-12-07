package com.dikiytechies.ripples_kq.jojo_impl.stands.effect;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class BombEffect extends StandEffectInstance {
    // todo find a way to give effects to Entity.class

    public BombEffect(@NotNull EntityCustomEffectType<?> effectType) {
        super(effectType);
        this.needsTarget = true;
    }

    public BombEffect() {
        this(AddonStandEffects.EFFECT_KQ_BOMB.get());
    }

    @Override
    protected void start() {

    }

    @Override
    protected void tick() {

    }

    @Override
    protected void stop() {

    }
    // fixme doesn't damage the owner
    public void explode() {
        if (this.getTarget() instanceof Entity entity && !entity.level().isClientSide()) {
            Vec3 pos = entity.position();
            entity.level().explode(entity, pos.x, pos.y, pos.z, 3, Level.ExplosionInteraction.MOB);
            this.remove();
        }
    }
}
