/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.client.model;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.SimpleBedrockModel;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import java.io.InputStream;

public class BroomModel
extends SimpleBedrockModel<EntityBroom> {
    private final BedrockPart all = this.getPart("all");

    public BroomModel(InputStream stream) {
        super(stream);
    }

    @Override
    public void setupAnim(EntityBroom broom, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.all.yRot = netHeadYaw * ((float)Math.PI / 180);
        if (broom.isVehicle()) {
            this.all.xRot = headPitch * ((float)Math.PI / 180) / 10.0f;
        }
    }
}

