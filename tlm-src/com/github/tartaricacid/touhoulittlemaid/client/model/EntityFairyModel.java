/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.client.model;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.SimpleBedrockModel;
import com.github.tartaricacid.touhoulittlemaid.entity.monster.EntityFairy;
import java.io.InputStream;
import net.minecraft.util.Mth;

public class EntityFairyModel
extends SimpleBedrockModel<EntityFairy> {
    private final BedrockPart head = this.getPart("head");
    private final BedrockPart armRight = this.getPart("armRight");
    private final BedrockPart armLeft = this.getPart("armLeft");
    private final BedrockPart legLeft = this.getPart("legLeft");
    private final BedrockPart legRight = this.getPart("legRight");
    private final BedrockPart wingLeft = this.getPart("wingLeft");
    private final BedrockPart wingRight = this.getPart("wingRight");
    private final BedrockPart blink = this.getPart("blink");

    public EntityFairyModel(InputStream stream) {
        super(stream);
    }

    public void setupAnim(EntityFairy entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.xRot = headPitch * ((float)Math.PI / 180);
        this.head.yRot = netHeadYaw * ((float)Math.PI / 180);
        this.armLeft.zRot = Mth.m_14089_((float)(ageInTicks * 0.05f)) * 0.05f - 0.4f;
        this.armRight.zRot = -Mth.m_14089_((float)(ageInTicks * 0.05f)) * 0.05f + 0.4f;
        if (entityIn.m_20096_()) {
            this.legLeft.xRot = Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.3f * limbSwingAmount;
            this.legRight.xRot = -Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.3f * limbSwingAmount;
            this.armLeft.xRot = -Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.7f * limbSwingAmount;
            this.armRight.xRot = Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.7f * limbSwingAmount;
            this.wingLeft.yRot = -Mth.m_14089_((float)(ageInTicks * 0.3f)) * 0.2f + 1.0f;
            this.wingRight.yRot = Mth.m_14089_((float)(ageInTicks * 0.3f)) * 0.2f - 1.0f;
        } else {
            this.legLeft.xRot = 0.0f;
            this.legRight.xRot = 0.0f;
            this.armLeft.xRot = -0.17453292f;
            this.armRight.xRot = -0.17453292f;
            this.head.xRot -= 0.13962634f;
            this.wingLeft.yRot = -Mth.m_14089_((float)(ageInTicks * 0.5f)) * 0.4f + 1.2f;
            this.wingRight.yRot = Mth.m_14089_((float)(ageInTicks * 0.5f)) * 0.4f - 1.2f;
        }
        float remainder = ageInTicks % 60.0f;
        this.blink.visible = 55.0f < remainder && remainder < 60.0f;
    }
}

