package com.dikiytechies.ripples_kq.jojo_impl.stands.ability;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.dikiytechies.ripples_kq.jojo_impl.stands.effect.BombEffect;
import com.github.standobyte.jojo.powersystem.Power;
import com.github.standobyte.jojo.powersystem.ability.AbilityId;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;
import com.github.standobyte.jojo.powersystem.ability.condition.ConditionCheck;
import com.github.standobyte.jojo.powersystem.entityaction.EntityActionInstance;
import com.github.standobyte.jojo.powersystem.entityaction.type.EntityActionType;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntityAbility;

public class DetonateBombAbility extends StandEntityAbility {
    public DetonateBombAbility(AbilityType<?> abilityType, AbilityId abilityId) {
        super(abilityType, abilityId, DetonateBomb::new);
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

                BombEffect effect = power.userStandEffects.getEffectsOfType(AddonStandEffects.EFFECT_KQ_BOMB.get()).findAny().orElse(null);
                if (effect != null) effect.explode();
            }
        }
    }
}
