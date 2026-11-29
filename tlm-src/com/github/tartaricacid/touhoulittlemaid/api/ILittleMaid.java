/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.util.VisibleForDebug
 *  net.minecraft.world.entity.Mob
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.api;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ToolRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializerRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.FunctionCallRegister;
import com.github.tartaricacid.touhoulittlemaid.block.multiblock.MultiBlockManager;
import com.github.tartaricacid.touhoulittlemaid.client.animation.HardcodedAnimationManger;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.magic.MagicCastingAnimationManager;
import com.github.tartaricacid.touhoulittlemaid.client.overlay.MaidTipsOverlay;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityMaidRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.GeckoEntityMaidRenderer;
import com.github.tartaricacid.touhoulittlemaid.debug.target.DebugTarget;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.ExtraMaidBrainManager;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.edible.MaidEdibleBlockManager;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.BackpackManager;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.ChatBubbleRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.data.TaskDataRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.item.control.BroomControlManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskManager;
import com.github.tartaricacid.touhoulittlemaid.entity.task.crop.SpecialCropManager;
import com.github.tartaricacid.touhoulittlemaid.entity.task.meal.MaidMealManager;
import com.github.tartaricacid.touhoulittlemaid.inventory.chest.ChestManager;
import com.github.tartaricacid.touhoulittlemaid.item.bauble.BaubleManager;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.VisibleForDebug;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.ApiStatus;

public interface ILittleMaid {
    default public void bindMaidBauble(BaubleManager manager) {
    }

    default public void addMaidTask(TaskManager manager) {
    }

    default public void addMaidBackpack(BackpackManager manager) {
    }

    default public void addMultiBlock(MultiBlockManager manager) {
    }

    default public void addChestType(ChestManager manager) {
    }

    default public void addMaidMeal(MaidMealManager manager) {
    }

    default public void registerTaskData(TaskDataRegister register) {
    }

    default public void addExtraMaidBrain(ExtraMaidBrainManager manager) {
    }

    default public void registerChatBubble(ChatBubbleRegister register) {
    }

    default public void registerAIChatSerializer(SerializerRegister register) {
    }

    @ApiStatus.AvailableSince(value="1.5.1")
    default public void registerAITool(ToolRegister register) {
    }

    @ApiStatus.AvailableSince(value="1.5.1")
    default public void registerAIMaidContext(GameContextRegister register) {
    }

    @Deprecated(since="1.5.1", forRemoval=true)
    default public void registerAIFunctionCall(FunctionCallRegister register) {
    }

    default public void registerBroomControl(BroomControlManager register) {
    }

    default public void registerSpecialCropHandler(SpecialCropManager register) {
    }

    default public void registerMaidEdibleBlock(MaidEdibleBlockManager manager) {
    }

    @OnlyIn(value=Dist.CLIENT)
    default public void addMaidTips(MaidTipsOverlay maidTipsOverlay) {
    }

    @OnlyIn(value=Dist.CLIENT)
    default public void addAdditionMaidLayer(EntityMaidRenderer renderer, EntityRendererProvider.Context context) {
    }

    @OnlyIn(value=Dist.CLIENT)
    default public void addAdditionGeckoMaidLayer(GeckoEntityMaidRenderer<? extends Mob> renderer, EntityRendererProvider.Context context) {
    }

    @OnlyIn(value=Dist.CLIENT)
    default public void addHardcodeAnimation(HardcodedAnimationManger manger) {
    }

    @OnlyIn(value=Dist.CLIENT)
    @ApiStatus.AvailableSince(value="1.4.7")
    default public void registerMagicCastingAnimation(MagicCastingAnimationManager manager) {
    }

    @VisibleForDebug
    default public Collection<? extends Function<EntityMaid, List<DebugTarget>>> getMaidDebugTargets() {
        return List.of();
    }
}

