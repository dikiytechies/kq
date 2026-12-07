package com.dikiytechies.ripples_kq.jojo_impl.stands;

import com.github.standobyte.jojo.powersystem.MovesetBuilder;
import com.github.standobyte.jojo.powersystem.standpower.StandStats;
import com.github.standobyte.jojo.powersystem.standpower.entity.EntityStandType;
import net.minecraft.resources.ResourceLocation;

public class StandInitKQ {
    public static EntityStandType create(ResourceLocation id) {
        return new EntityStandType(
                new StandStats(
                        16,
                        13,
                        2, 2,
                        13,
                        12),
                new MovesetBuilder(), id)
                .discTooltipWIP()
                .init(stand -> stand.discCategoryPriority = 10);
    }
}
