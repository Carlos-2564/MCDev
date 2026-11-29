/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.Validate
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.util;

import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.joml.Vector3f;

public class VectorUtils {
    public static Vec3 fromArray(double[] array) {
        Validate.validIndex((Object[])ArrayUtils.toObject((double[])array), (int)2);
        return new Vec3(array[0], array[1], array[2]);
    }

    public static Vector3f fromArray(float[] array) {
        Validate.validIndex((Object[])ArrayUtils.toObject((float[])array), (int)2);
        return new Vector3f(array[0], array[1], array[2]);
    }

    public static Vector3f convertDoubleToFloat(Vec3 vector) {
        return new Vector3f((float)vector.f_82479_, (float)vector.f_82480_, (float)vector.f_82481_);
    }

    public static Vec3 convertFloatToDouble(Vector3f vector) {
        return new Vec3((double)vector.x(), (double)vector.y(), (double)vector.z());
    }
}

