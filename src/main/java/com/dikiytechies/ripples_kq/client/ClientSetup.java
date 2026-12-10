package com.dikiytechies.ripples_kq.client;

import com.dikiytechies.ripples_kq.RipplesAddon;
import com.dikiytechies.ripples_kq.config.AddonConfig;
import com.dikiytechies.ripples_kq.jojo_impl.stands.client.BombMarkerRenderer;
import com.github.standobyte.jojo.client.ui.StandStatsRenderer;
import com.github.standobyte.jojo.client.ui.marker.MarkerRenderer;
import com.github.standobyte.jojo.config.client.ConfigGuiHelper;
import com.github.standobyte.jojo.config.client.RegisterRotpConfigScreenTabEvent;
import com.github.standobyte.jojo.config.core.ModConfig;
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

    @SubscribeEvent
    public static void registerConfigScreenTab(RegisterRotpConfigScreenTabEvent event) {
        event.register(RipplesAddon.MOD_ID, ((screen, tab, standInStandTab) -> {
            switch (tab) {
                case CLIENT -> {
//                    ConfigGuiHelper helper = new ConfigGuiHelper(screen, AddonConfig.ID);
//                    helper.addModSettingsList(RipplesAddon.config);
                }
                case COMMON -> {

                }
                case STANDS -> {
                    ConfigGuiHelper helper = new ConfigGuiHelper(screen, AddonConfig.ID);
                    ModConfig<?, ?, ?> standConfig = ConfigGuiHelper.getStandConfig(standInStandTab);
                    helper.generateStandConfigUI(AddonConfig.ID, standInStandTab, standConfig);
                }
            }
        }));
        event.registerIcon(RipplesAddon.MOD_ID, RipplesAddon.resLoc("textures/gui/addon_icon.png"));
    }

//    private static void addStandsList(ClientModSettingsScreen screen, String modId) {
//        Minecraft mc = Minecraft.getInstance();
//        ScrolleableButtonList standsList = new ScrolleableButtonList(mc, screen.width - 50, 33, 50, screen.height - 66, 18);
//        for (ResourceLocation standId : ConfigEventHandler.ALL_CONFIGS.getAllConfigsFromMod(modId).standConfigs.keySet()) {
//            StandType standType = JojoRegistries.DEFAULT_STANDS_REG.get(standId);
//            if (standType == null) continue;
//            StandSkin standSkin = StandSkinsLoader.getInstance().getDefaultSkin(standId);
//            standsList.addEntry(new ScrolleableButtonList.EntryWithButtons().add(new ClientModSettingsScreen.StandSelectionButton(screen, standType, standSkin), 20, 0));
//        }
//        screen.addConfigWidget(standsList);
//    }
}
