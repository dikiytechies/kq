package com.dikiytechies.ripples_kq.init;

import com.dikiytechies.ripples_kq.RipplesAddon;
import com.dikiytechies.ripples_kq.jojo_impl.stands.ability.DetonateBombAbility;
import com.github.standobyte.jojo.init.ModCustomExplosions;
import net.minecraft.resources.ResourceLocation;

public class AddonCustomExplosions {
    public static final ResourceLocation KQ_BOMB = RipplesAddon.resLoc("kq_bomb");

    static {
        ModCustomExplosions.REGISTER.put(KQ_BOMB, DetonateBombAbility.BombExplosion::new);
    }
    
    public static void init() {}
}
