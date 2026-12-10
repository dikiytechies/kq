package com.dikiytechies.ripples_kq.jojo_impl.stands.client;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.github.standobyte.jojo.client.standskin.StandSkin;
import com.github.standobyte.jojo.client.ui.marker.MarkerRenderer;
import com.github.standobyte.jojo.client.ui.utils.GuiIcon;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class BombMarkerRenderer extends MarkerRenderer {
    public BombMarkerRenderer(Minecraft mc) {
        super((String) null, mc);
        useStandSkinColor = true;
    }

    @Override
    protected void renderIcon(PoseStack poseStack, MarkerInstance marker, float partialTick, StandSkin standSkin) {
        ResourceLocation iconLoc = standSkin.getTexture(standSkin.skinId.withPath("textures/marker/rigged.png"));
        this.icon = new GuiIcon(iconLoc, 16, 16);
        super.renderIcon(poseStack, marker, partialTick, standSkin);
    }

    @Override
    protected boolean shouldRender() {
        return true;
    }

    @Override
    protected void updatePositions(List<MarkerInstance> list, float partialTick) {
        fillWithStandEffectTargets(list, partialTick, AddonStandEffects.EFFECT_KQ_BOMB.get(), 32, mc, false);
    }
}
