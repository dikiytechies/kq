package com.dikiytechies.ripples_kq.init.power.stands;

import com.dikiytechies.ripples_kq.powersystem.standpower.killer_queen.type.KillerQueenPowerType;
import com.github.standobyte.jojo.init.power.ModStandAbilities;
import com.github.standobyte.jojo.powersystem.MovesetBuilder;
import com.github.standobyte.jojo.powersystem.ability.Ability;
import com.github.standobyte.jojo.powersystem.ability.controls.InputKey;
import com.github.standobyte.jojo.powersystem.ability.controls.InputMethod;
import com.github.standobyte.jojo.powersystem.entityaction.ActionPhase;
import com.github.standobyte.jojo.powersystem.standpower.StandStats;
import com.github.standobyte.jojo.powersystem.standpower.StandUnlockableSkill;
import net.minecraft.resources.ResourceLocation;

public class StandInitKQ {
    public static KillerQueenPowerType create(ResourceLocation id) {
        return new KillerQueenPowerType(
                new StandStats(
                        16,
                        13,
                        2, 2,
                        13,
                        12),

                new MovesetBuilder()
                        .addHumanoidStandStuff()
                        .addItemUsage()
                        .addAbility("punch", ModStandAbilities.PUNCH,
                                punch -> {
                                    punch.setDefaultPhaseLength(ActionPhase.WINDUP, 10);
                                    punch.setDefaultPhaseLength(ActionPhase.RECOVERY, 10);
                                })
                        .addAbility("punch2", ModStandAbilities.PUNCH)
                        .addAbility("punch3", ModStandAbilities.PUNCH,
                                punch -> punch.setDefaultPhaseLength(ActionPhase.RECOVERY, 15))
                        .addAbility("barrage", ModStandAbilities.BARRAGE)
                        .addAbility("heavy_punch", ModStandAbilities.HEAVY_PUNCH)
                        .addAbility("finisher", ModStandAbilities.HEAVY_PUNCH, Ability::initIsFinisher)
                        .addAbility("heavy_charged", ModStandAbilities.HEAVY_CHARGED)

                        .addAbility("guard", ModStandAbilities.GUARD)
                        .addAbility("grab", ModStandAbilities.GRAB)

                        .makeControlScheme("hotbar")
                        .bind("punch", InputMethod.CLICK, InputKey.LMB)
                        .bind("barrage", InputMethod.HOLD, InputKey.LMB)
                        .bind("heavy_punch", InputMethod.CLICK, InputKey.RMB)
                        .bind("heavy_charged", InputMethod.HOLD, InputKey.RMB)
                        .bind("guard", InputMethod.CLICK, InputKey.MMB)
                        .bind("grab", InputMethod.CLICK, InputKey.RMB.withModifier(InputKey.Modifier.CONTROL))
                        .finalizeControlScheme()

                        .addSkill(StandUnlockableSkill.startingAbility("punch"))
                        .addSkill(StandUnlockableSkill.startingAbility("barrage"))
                        .addSkill(StandUnlockableSkill.startingAbility("heavy_punch"))
                        .addSkill(StandUnlockableSkill.startingAbility("finisher"))
                        .addSkill(StandUnlockableSkill.startingAbility("heavy_charged"))
                        .addSkill(StandUnlockableSkill.startingAbility("guard"))
                        .addSkill(StandUnlockableSkill.startingAbility("grab").setIncomplete())
                , id)

                .discTooltipWIP()
                .init(stand -> stand.discCategoryPriority = 10);
    }
}
