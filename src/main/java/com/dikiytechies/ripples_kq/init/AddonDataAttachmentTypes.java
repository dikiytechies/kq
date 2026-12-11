package com.dikiytechies.ripples_kq.init;

import com.dikiytechies.ripples_kq.RipplesAddon;
import net.minecraft.core.UUIDUtil;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.UUID;
import java.util.function.Supplier;

public class AddonDataAttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, RipplesAddon.MOD_ID);

    public static final Supplier<AttachmentType<UUID>> TRACKING_ITEM_BOMB = ATTACHMENT_TYPES.register("tracking_item_bomb",
            () -> AttachmentType.<UUID>builder(obj -> obj instanceof Player? RipplesAddon.DEFAULT_UUID: null).serialize(UUIDUtil.CODEC).sync(UUIDUtil.STREAM_CODEC).build());
}
