package com.maidsurvivalai.event;

import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.maidsurvivalai.MaidSurvivalAI;
import com.maidsurvivalai.survival.SurvivalData;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.SurvivalState;
import com.maidsurvivalai.task.MaidSurvivalTask;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Lets the owner reset a maid back to automatic survival by sneaking and right clicking her
 * with an empty hand.
 * <p>
 * Touhou Little Maid posts {@link InteractMaidEvent} before it opens the maid GUI, and cancelling
 * the event stops the GUI from opening. Only the owned maid, main hand, empty stack path reaches
 * here, so no other interaction is affected.
 */
@Mod.EventBusSubscriber(modid = MaidSurvivalAI.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MaidInteractHandler {

    @SubscribeEvent
    public static void onInteractMaid(InteractMaidEvent event) {
        Player player = event.getPlayer();
        EntityMaid maid = event.getMaid();
        if (event.getWorld().isClientSide() || !player.isShiftKeyDown()) {
            return;
        }
        // Keep item interactions (feeding, equipping, taming) untouched.
        if (!event.getStack().isEmpty()) {
            return;
        }
        // The sneaking reset used to require the survival task, which made it useless
        // exactly when it was needed most: after the language model switched her to
        // another work task (often idle) and every survival behaviour went silent.
        boolean onSurvivalTask = maid.getTask() instanceof MaidSurvivalTask;
        boolean knowsSurvival = SurvivalData.peek(maid) != null;
        if (!onSurvivalTask && !knowsSurvival) {
            return;
        }

        SurvivalLogic.ensureSurvivalTask(maid);
        // A reset must also put back a home mode restriction that a mining shaft lifted.
        SurvivalLogic.forceRestoreHomeMode(maid);

        SurvivalState state = SurvivalData.get(maid);
        boolean wasForced = state.isForced();
        SurvivalGoal previous = state.getGoal();
        String interrupted = state.getPendingTool();

        state.setForced(false);
        state.setGoal(SurvivalGoal.IDLE);
        state.setStartedAt(0L);
        state.setPendingGoal(SurvivalGoal.IDLE);
        state.setPendingTool("");
        SurvivalData.sync(maid, state);

        // Drop the current work target so she re-picks a goal right away instead of
        // finishing whatever she was walking to.
        maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());

        player.sendSystemMessage(Component.translatable("message.maidsurvivalai.auto_restored",
                maid.getName()).withStyle(ChatFormatting.GREEN));
        SurvivalLogic.log(maid, "automatic survival restored by " + player.getName().getString()
                + " (was forced=" + wasForced + ", previous goal=" + previous + ", pending tool=" + interrupted + ")");
        event.setCanceled(true);
    }

    private MaidInteractHandler() {
    }
}