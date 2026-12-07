package com.dikiytechies.ripples_kq.jojo_impl.stands;

import com.dikiytechies.ripples_kq.RipplesAddon;
import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.dikiytechies.ripples_kq.init.power.AddonStands;
import com.dikiytechies.ripples_kq.jojo_impl.stands.effect.BombEffect;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityInvulnerabilityCheckEvent;

@EventBusSubscriber(modid = RipplesAddon.MOD_ID)
public class KillerQueenEventHandler {

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void plantBomb(EntityInvulnerabilityCheckEvent event) {
        if (!event.isInvulnerable()) {
            if (event.getSource().getEntity() instanceof StandEntity standEntity &&
                    standEntity.getUserPower().getPowerType() == AddonStands.KILLER_QUEEN.get()) {
                StandPower power = standEntity.getUserPower();
                power.userStandEffects.getEffectsOfType(AddonStandEffects.EFFECT_KQ_BOMB.get()).forEach(StandEffectInstance::remove);
                power.userStandEffects.addEffect(new BombEffect().withTarget(event.getEntity()).withStand(power));
            }
        }
    }
}
