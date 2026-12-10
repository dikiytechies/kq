package com.dikiytechies.ripples_kq.init.power;

import com.dikiytechies.ripples_kq.RipplesAddon;
import com.dikiytechies.ripples_kq.init.power.stands.StandInitKQ;
import com.dikiytechies.ripples_kq.powersystem.standpower.killer_queen.type.KillerQueenPowerType;
import com.github.standobyte.jojo.config.core.RegisterRotpConfigEvent;
import com.github.standobyte.jojo.core.JojoRegistries;
import com.github.standobyte.jojo.powersystem.standpower.type.StandType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AddonStands {
    public static final DeferredRegister<StandType> STANDS = DeferredRegister.create(JojoRegistries.DEFAULT_STANDS_REG, RipplesAddon.MOD_ID);

    public static final DeferredHolder<StandType, KillerQueenPowerType> KILLER_QUEEN = STANDS.register("killer_queen", StandInitKQ::create);

    public static void addStandConfigs(RegisterRotpConfigEvent event) {
        for (var stand : STANDS.getEntries()) {
            event.generateStandConfig(stand.get());
        }
    }
}
