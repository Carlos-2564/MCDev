/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  immersive_melodies.client.animation.EntityModelAnimator
 *  immersive_melodies.client.animation.accessors.ModelAccessor
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.compat.immersivemelodies.client;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.api.animation.ICustomAnimation;
import com.github.tartaricacid.touhoulittlemaid.api.animation.IModelRenderer;
import com.github.tartaricacid.touhoulittlemaid.compat.immersivemelodies.client.MaidArmsAndHeadAccessor;
import immersive_melodies.client.animation.EntityModelAnimator;
import immersive_melodies.client.animation.accessors.ModelAccessor;
import java.util.HashMap;
import net.minecraft.world.entity.Mob;

public class CompatAnimation
implements ICustomAnimation<Mob> {
    @Override
    public void setRotationAngles(Mob maid, HashMap<String, ? extends IModelRenderer> models, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BedrockPart head = ICustomAnimation.getPartOrNull(models, "head");
        BedrockPart hat = ICustomAnimation.getPartOrNull(models, "hat");
        BedrockPart armLeft = ICustomAnimation.getPartOrNull(models, "armLeft");
        BedrockPart armRight = ICustomAnimation.getPartOrNull(models, "armRight");
        EntityModelAnimator.setAngles((ModelAccessor)new MaidArmsAndHeadAccessor(maid, head, hat, armLeft, armRight));
    }
}

