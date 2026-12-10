package com.dikiytechies.ripples_kq.jojo_impl.stands;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class KillerQueenUtil {
    public static void removeBombs(StandPower power) {
        power.userStandEffects.getEffectsOfType(AddonStandEffects.EFFECT_KQ_BOMB.get()).forEach(StandEffectInstance::remove);
    }

    public static void addSmokeParticles(Entity entity, Vec3 moveVec) {
        Vec3 pos = entity.position();
        // todo move it to client & do cubes mapping
        if (!entity.level().isClientSide()) {
            ((ServerLevel) entity.level()).sendParticles(ParticleTypes.SMOKE,
                    pos.x, pos.y, pos.z, (int) entity.getBoundingBox().getSize() * 100,
                    entity.getBoundingBox().getXsize() / 2, entity.getBoundingBox().getYsize() / 2, entity.getBoundingBox().getZsize() / 2, 0.1);
        }
    }
}
