package com.dikiytechies.ripples_kq;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(RipplesAddon.MODID)
public class RipplesAddon {
    public static final String MODID = "ripples_kq";
    private static final Logger LOGGER = LogUtils.getLogger();

    public RipplesAddon(IEventBus modEventBus, ModContainer modContainer) {}
}
