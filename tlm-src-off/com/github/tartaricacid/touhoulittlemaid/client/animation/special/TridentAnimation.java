/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.item.TridentItem
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.special;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.api.animation.ICustomAnimation;
import com.github.tartaricacid.touhoulittlemaid.api.animation.IModelRenderer;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.TridentItem;

public class TridentAnimation
implements ICustomAnimation<Mob> {
    @Override
    public void setRotationAngles(Mob mob, HashMap<String, ? extends IModelRenderer> models, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!mob.isSleeping() && mob.isUsingItem() && mob.getUsedItemHand() == InteractionHand.MAIN_HAND && mob.getMainHandItem().getItem() instanceof TridentItem) {
            int tick = mob.getTicksUsingItem();
            BedrockPart armRight = ICustomAnimation.getPartOrNull(models, "armRight");
            if (armRight != null) {
                float partialTick = Minecraft.getInstance().getPartialTick();
                float rot = ((float)tick + partialTick) / 10.0f;
                armRight.xRot = armRight.getInitRotX() - 80.0f - Math.min(rot, 1.5707964f) - 10.0f;
                armRight.zRot = -Math.min(rot, 0.5235988f);
            }
        }
    }
}

