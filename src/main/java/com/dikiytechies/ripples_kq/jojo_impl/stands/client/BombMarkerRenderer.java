package com.dikiytechies.ripples_kq.jojo_impl.stands.client;

import com.dikiytechies.ripples_kq.init.power.AddonStandEffects;
import com.github.standobyte.jojo.client.ui.marker.MarkerRenderer;
import net.minecraft.client.Minecraft;

import java.util.List;

public class BombMarkerRenderer extends MarkerRenderer {
    public BombMarkerRenderer(Minecraft mc) {
        super("kq_bomb", mc);
        useStandSkinColor = true;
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
