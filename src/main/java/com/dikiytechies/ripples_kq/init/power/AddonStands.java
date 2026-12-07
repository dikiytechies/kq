package com.dikiytechies.ripples_kq.init.power;

import com.dikiytechies.ripples_kq.RipplesAddon;
import com.dikiytechies.ripples_kq.jojo_impl.stands.StandInitKQ;
import com.dikiytechies.ripples_kq.powersystem.standpower.killer_queen.type.KillerQueenPowerType;
import com.github.standobyte.jojo.client.ui.StandStatsRenderer;
import com.github.standobyte.jojo.core.JojoRegistries;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.StandStats;
import com.github.standobyte.jojo.powersystem.standpower.type.StandType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

public class AddonStands {
    public static final DeferredRegister<StandType> STANDS = DeferredRegister.create(JojoRegistries.DEFAULT_STANDS_REG, RipplesAddon.MOD_ID);

    public static final DeferredHolder<StandType, KillerQueenPowerType> KILLER_QUEEN = STANDS.register("killer_queen", StandInitKQ::create);

    static {
        StandStatsRenderer.overrideCosmeticStats(KILLER_QUEEN.getId(), new StandStatsRenderer.CosmeticStandStats() {
            @Override
            public float statConvertedValue(StandStatsRenderer.HexagonStandStat stat, @Nullable StandPower standData, StandStats stats, float statLeveling) {
                float adder = 0.0f;
                if (stat == StandStatsRenderer.HexagonStandStat.RANGE) {
                    adder = 0.6f;
                }
                return super.statConvertedValue(stat, standData, stats, statLeveling) + adder;
            }
        });
    }
}
