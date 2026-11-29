/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.Validate
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.render.built;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class GeoVertex {
    public final Vector3f position;
    public final float textureU;
    public final float textureV;

    public GeoVertex(float x, float y, float z) {
        this.position = new Vector3f(x, y, z);
        this.textureU = 0.0f;
        this.textureV = 0.0f;
    }

    public GeoVertex(double x, double y, double z) {
        this.position = new Vector3f((float)x, (float)y, (float)z);
        this.textureU = 0.0f;
        this.textureV = 0.0f;
    }

    public GeoVertex(Vector3f posIn, float texU, float texV) {
        this.position = new Vector3f((Vector3fc)posIn);
        this.textureU = texU;
        this.textureV = texV;
    }

    public GeoVertex setTextureUV(float texU, float texV) {
        return new GeoVertex(this.position, texU, texV);
    }

    public GeoVertex setTextureUV(double[] array) {
        Validate.validIndex((Object[])ArrayUtils.toObject((double[])array), (int)1);
        return new GeoVertex(this.position, (float)array[0], (float)array[1]);
    }
}

