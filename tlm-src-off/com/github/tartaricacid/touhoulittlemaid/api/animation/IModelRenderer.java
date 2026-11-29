/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.api.animation;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;

public interface IModelRenderer {
    public BedrockPart getModelRenderer();

    public float getRotateAngleX();

    public void setRotateAngleX(float var1);

    public float getInitRotateAngleX();

    public float getRotateAngleY();

    public void setRotateAngleY(float var1);

    public float getInitRotateAngleY();

    public float getRotateAngleZ();

    public void setRotateAngleZ(float var1);

    public float getInitRotateAngleZ();

    public float getOffsetX();

    public void setOffsetX(float var1);

    public float getOffsetY();

    public void setOffsetY(float var1);

    public float getOffsetZ();

    public void setOffsetZ(float var1);

    public float getRotationPointX();

    public float getRotationPointY();

    public float getRotationPointZ();

    public boolean isHidden();

    public void setHidden(boolean var1);
}

