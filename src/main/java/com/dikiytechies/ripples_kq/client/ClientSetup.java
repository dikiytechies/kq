package com.dikiytechies.ripples_kq.client;

import com.dikiytechies.ripples_kq.RipplesAddon;
import com.dikiytechies.ripples_kq.jojo_impl.stands.client.BombMarkerRenderer;
import com.github.standobyte.jojo.client.ui.StandStatsRenderer;
import com.github.standobyte.jojo.client.ui.marker.MarkerRenderer;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.StandStats;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.jetbrains.annotations.Nullable;

import static com.dikiytechies.ripples_kq.init.power.AddonStands.KILLER_QUEEN;

@EventBusSubscriber(modid = RipplesAddon.MOD_ID, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onClientSetup(FMLClientSetupEvent event) {
        Minecraft mc = Minecraft.getInstance();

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

        registerMarkers(mc);
    }

    public static void registerMarkers(Minecraft mc) {
        MarkerRenderer.registerMarkerRenderer(new BombMarkerRenderer(mc));
    }
}
