package com.dikiytechies.ripples_kq.jojo_impl.stands;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;

public class KillerQueenUtil {
    public static void removeBombs(StandPower power) {
        power.userStandEffects.getEffectsOfType(AddonStandEffects.EFFECT_KQ_BOMB.get()).forEach(StandEffectInstance::remove);
    }
}
