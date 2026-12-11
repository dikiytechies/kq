package com.dikiytechies.ripples_kq.jojo_impl.stands.ability;

import com.dikiytechies.ripples_kq.init.AddonDataAttachmentTypes;
import com.dikiytechies.ripples_kq.jojo_impl.stands.KillerQueenUtil;
import com.github.standobyte.jojo.client.input.AbilityInputState;
import com.github.standobyte.jojo.config.core.types.ConfigBool;
import com.github.standobyte.jojo.config.stand.AbilityConfigField;
import com.github.standobyte.jojo.init.ModItemDataComponents;
import com.github.standobyte.jojo.powersystem.Power;
import com.github.standobyte.jojo.powersystem.ability.AbilityId;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;
import com.github.standobyte.jojo.powersystem.ability.AbilityUsageGroup;
import com.github.standobyte.jojo.powersystem.ability.condition.ConditionCheck;
import com.github.standobyte.jojo.powersystem.entityaction.EntityActionInstance;
import com.github.standobyte.jojo.powersystem.entityaction.type.EntityActionType;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntityAbility;
import com.github.standobyte.jojo.subsystems.itemtracking.ItemTracker;
import com.github.standobyte.jojo.subsystems.itemtracking.ItemTracking;
import com.github.standobyte.jojo.util.functions_network.NetworkUtil;
import com.github.standobyte.jojo.util.objects_mc.ContainerSlotInput;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

public class PlantItemAbility extends StandEntityAbility {
    @AbilityConfigField
    public static ConfigBool DESTROY_BOMB_ITEM;

    public PlantItemAbility(AbilityType<?> abilityType, AbilityId abilityId) {
        super(abilityType, abilityId, PlantItem::new);
        usageGroup = AbilityUsageGroup.INVENTORY;

        DESTROY_BOMB_ITEM = new ConfigBool(false);
    }

    @Override
    public AbilityInputState cl_abilityInputState(Power<?> context) {
        AbilityInputState state = AbilityInputState.init();
        state.setFlag(AbilityInputState.ONLY_IN_CONTAINER, true);
        return state;
    }

    @Override
    public ConditionCheck checkSpecificConditions(Power<?> context) {
        if (context instanceof StandPower power && power.getUser() instanceof Player player && player.level().isClientSide()) {
            ContainerSlotInput hoveredItem = ContainerSlotInput.cl_HoveredSlot();
            if (hoveredItem != null && hoveredItem.getItem(player).getCount() == 1) {
                return ConditionCheck.POSITIVE;
            }
            return ConditionCheck.NEGATIVE;
        }
        return super.checkSpecificConditions(context);
    }

    @Override
    public void writeExtraInput(FriendlyByteBuf serverboundBuf, LivingEntity user, boolean isClientPlayer) {
        if (isClientPlayer) {
            ContainerSlotInput hoveredItem = ContainerSlotInput.cl_HoveredSlot();
            NetworkUtil.writeOptionally(hoveredItem, serverboundBuf, ContainerSlotInput.STREAM_CODEC);
        }
    }

    public static class PlantItem extends EntityActionInstance {
        private Optional<ContainerSlotInput> inputInvSlot = Optional.empty();
        private ItemStack plantedStack = ItemStack.EMPTY;

        public PlantItem(EntityActionType ability) {
            super(ability);
        }

        @Override
        public void extraClientInput(FriendlyByteBuf input) {
            inputInvSlot = NetworkUtil.readOptional(input, ContainerSlotInput.STREAM_CODEC);
        }

        @Override
        public void onActionSet(@Nullable EntityActionInstance prevAction) {
            if (level().isClientSide())
                inputInvSlot = Optional.ofNullable(ContainerSlotInput.cl_HoveredSlot());
            if (inputInvSlot != null && inputInvSlot.isPresent() && powerUser.getEntity(level()) instanceof Player player)
                plantedStack = inputInvSlot.get().getItem(player);
        }

        @Override
        public void actionPerformStart() {
            if (getPowerUser() instanceof Player player) {
                if (level().isClientSide()) {

                } else {
                    plantBombOnStack(player, plantedStack);
                }
            }
        }
    }

    public static void plantBombOnStack(Player player, ItemStack stack) {
        if (stack.getCount() != 1) return;

        ItemTracking trackingSystem = ItemTracking.getItemTracking(player.level());
        UUID trackerUUID = null;
        ItemTracker bombTracker = null;
        if (ItemTracking.isProbablyTracked(stack)) {
            bombTracker = trackingSystem.clComputeIfAbsent(stack.get(ModItemDataComponents.TRACKER_ID));
        } else {
            if (player.level() instanceof ServerLevel serverLevel) {
                trackerUUID = Mth.createInsecureUUID();
                bombTracker = trackingSystem.startTracking(stack, serverLevel, trackerUUID);
                StandPower.getOptional(player).ifPresent(KillerQueenUtil::removeBombs);
            }
        }
        if (bombTracker == null) return;

        bombTracker.context = "kq_bomb";
        bombTracker.setTrackedByPlayer(player);

        if (trackerUUID != null)
            player.setData(AddonDataAttachmentTypes.TRACKING_ITEM_BOMB.get(), trackerUUID);
    }
}
