/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.script;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.api.animation.IModelRenderer;

public class ModelRendererWrapper
implements IModelRenderer {
    private final BedrockPart modelRenderer;

    public ModelRendererWrapper(BedrockPart modelRenderer) {
        this.modelRenderer = modelRenderer;
    }

    @Override
    public BedrockPart getModelRenderer() {
        return this.modelRenderer;
    }

    @Override
    public float getRotateAngleX() {
        return this.modelRenderer.xRot;
    }

    @Override
    public void setRotateAngleX(float xRot) {
        this.modelRenderer.xRot = xRot;
    }

    @Override
    public float getRotateAngleY() {
        return this.modelRenderer.yRot;
    }

    @Override
    public void setRotateAngleY(float yRot) {
        this.modelRenderer.yRot = yRot;
    }

    @Override
    public float getRotateAngleZ() {
        return this.modelRenderer.zRot;
    }

    @Override
    public void setRotateAngleZ(float zRot) {
        this.modelRenderer.zRot = zRot;
    }

    @Override
    public float getOffsetX() {
        return this.modelRenderer.offsetX;
    }

    @Override
    public void setOffsetX(float offsetX) {
        this.modelRenderer.offsetX = offsetX;
    }

    @Override
    public float getOffsetY() {
        return this.modelRenderer.offsetY;
    }

    @Override
    public void setOffsetY(float offsetY) {
        this.modelRenderer.offsetY = offsetY;
    }

    @Override
    public float getOffsetZ() {
        return this.modelRenderer.offsetZ;
    }

    @Override
    public void setOffsetZ(float offsetZ) {
        this.modelRenderer.offsetZ = offsetZ;
    }

    @Override
    public float getRotationPointX() {
        return this.modelRenderer.x;
    }

    @Override
    public float getRotationPointY() {
        return this.modelRenderer.y;
    }

    @Override
    public float getRotationPointZ() {
        return this.modelRenderer.z;
    }

    @Override
    public boolean isHidden() {
        return !this.modelRenderer.visible;
    }

    @Override
    public void setHidden(boolean hidden) {
        this.modelRenderer.visible = !hidden;
    }

    @Override
    public float getInitRotateAngleX() {
        return this.modelRenderer.getInitRotX();
    }

    @Override
    public float getInitRotateAngleY() {
        return this.modelRenderer.getInitRotY();
    }

    @Override
    public float getInitRotateAngleZ() {
        return this.modelRenderer.getInitRotZ();
    }
}

