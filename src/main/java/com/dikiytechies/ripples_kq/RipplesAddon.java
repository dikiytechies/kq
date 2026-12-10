package com.dikiytechies.ripples_kq;

import com.dikiytechies.ripples_kq.init.power.AddonStandAbilities;
import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.dikiytechies.ripples_kq.init.power.AddonStands;
import com.github.standobyte.jojo.config.core.RegisterRotpConfigEvent;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(RipplesAddon.MOD_ID)
public class RipplesAddon {
    public static final String MOD_ID = "ripples_kq";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RipplesAddon(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.register(this);

        AddonStandAbilities.ABILITIES.register(modEventBus);
        AddonStands.STANDS.register(modEventBus);
        AddonStandEffects.STAND_EFFECTS.register(modEventBus);
    }

    @SubscribeEvent
    private void registerConfig(RegisterRotpConfigEvent event) {
        AddonStands.addStandConfigs(event);
    }

    public static ResourceLocation resLoc(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }
}
