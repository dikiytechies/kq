package com.dikiytechies.ripples_kq.init;

import com.dikiytechies.ripples_kq.RipplesAddon;
import com.github.standobyte.jojo.init.ModDamageTypes;
import com.github.standobyte.jojo.init.TagHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.neoforged.neoforge.common.Tags;

public class AddonDamageTypes {
    public static final TagHelper<DamageType> DAMAGE_TYPES = new TagHelper<>(RipplesAddon.MOD_ID, Registries.DAMAGE_TYPE);

    public static final ResourceKey<DamageType> STAND_EXPLOSION = DAMAGE_TYPES.withTags(RipplesAddon.resLoc("stand_explosion"),
            ModDamageTypes.CAN_HURT_STANDS,
            ModDamageTypes.ARMOR_BREAK_COOLDOWN,
            ModDamageTypes.ADDS_RESOLVE,
            DamageTypeTags.BYPASSES_COOLDOWN,
            DamageTypeTags.ALWAYS_HURTS_ENDER_DRAGONS,
            DamageTypeTags.PANIC_CAUSES,
            DamageTypeTags.IS_EXPLOSION,
            Tags.DamageTypes.IS_ENVIRONMENT);
}
