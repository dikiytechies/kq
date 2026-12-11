package com.dikiytechies.ripples_kq.jojo_impl.stands.ability;

import com.dikiytechies.ripples_kq.init.AddonCustomExplosions;
import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.dikiytechies.ripples_kq.jojo_impl.stands.KillerQueenUtil;
import com.dikiytechies.ripples_kq.jojo_impl.stands.effect.BombEffect;
import com.github.standobyte.jojo.customobjects.explosion.CustomExplosion;
import com.github.standobyte.jojo.powersystem.Power;
import com.github.standobyte.jojo.powersystem.ability.AbilityId;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;
import com.github.standobyte.jojo.powersystem.ability.AbilityUsageGroup;
import com.github.standobyte.jojo.powersystem.ability.condition.ConditionCheck;
import com.github.standobyte.jojo.powersystem.entityaction.ActionPhase;
import com.github.standobyte.jojo.powersystem.entityaction.EntityActionInstance;
import com.github.standobyte.jojo.powersystem.entityaction.type.EntityActionType;
import com.github.standobyte.jojo.powersystem.playerpower.PlayerPower;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntityAbility;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class DetonateBombAbility extends StandEntityAbility {
    public DetonateBombAbility(AbilityType<?> abilityType, AbilityId abilityId) {
        super(abilityType, abilityId, DetonateBomb::new);
        usageGroup = AbilityUsageGroup.COMBAT;
        setDefaultPhaseLength(ActionPhase.BUTTON_CHARGE, 10);
    }

    @Override
    public ConditionCheck checkSpecificConditions(Power<?> context) {
        if (context instanceof StandPower power &&
                power.userStandEffects.getEffectsOfType(AddonStandEffects.EFFECT_KQ_BOMB.get()).findAny().isEmpty()) {
            return ConditionCheck.NEGATIVE;
        }
        return super.checkSpecificConditions(context);
    }

    public static class DetonateBomb extends EntityActionInstance {
        public DetonateBomb(EntityActionType ability) { super(ability); }

        @Override
        public void actionPerformStart() {
            if (performer instanceof StandEntity stand) {
                StandPower power = stand.getUserPower();
                if (power == null) return;

                power.userStandEffects.getEffectsOfType(AddonStandEffects.EFFECT_KQ_BOMB.get()).findAny().ifPresent(BombEffect::explode);
            }
        }
    }

    public static class BombExplosion extends CustomExplosion {
        public BombExplosion(Level level, @Nullable Entity source, @Nullable DamageSource damageSource, double x, double y, double z, float radius, boolean fire, BlockInteraction blockInteraction) {
            super(level, source, damageSource, x, y, z, radius, fire, blockInteraction);
        }

        public BombExplosion(Level level, double pToBlowX, double pToBlowY, double pToBlowZ, float pRadius) {
            super(level, pToBlowX, pToBlowY, pToBlowZ, pRadius);
        }

        @Override
        public float getEntityDamageAmount(Entity entity, double impact) {
            float multiplier = 1.0f;
            if (entity instanceof LivingEntity living && (StandPower.get(living) != null || PlayerPower.get(living) != null))
                multiplier /= 2;
            return (float) Math.pow(super.getEntityDamageAmount(entity, impact), 1 / 1.4f) * multiplier;
        }

        @Override
        protected void hurtEntity(Entity entity, float damage, Vec3 knockbackVec) {
            super.hurtEntity(entity, damage, knockbackVec);
            if (entity instanceof LivingEntity livingEntity && !livingEntity.isAlive()) {
                // todo mobs & player drops config
                livingEntity.remove(Entity.RemovalReason.KILLED);
                KillerQueenUtil.addSmokeParticles(entity);
            }
        }

        @Override
        public float getKnockbackMultiplier(Entity entity) {
            return 0.3f;
        }

        @Override
        public ResourceLocation getExplosionType() {
            return AddonCustomExplosions.KQ_BOMB;
        }
    }
}
