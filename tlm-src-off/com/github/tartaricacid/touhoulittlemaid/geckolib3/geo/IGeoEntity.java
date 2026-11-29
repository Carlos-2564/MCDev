/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.MaidModelInfo;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.animated.ILocationModel;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;

public interface IGeoEntity {
    public IMaid getMaid();

    public MaidModelInfo getMaidInfo();

    public ILocationModel getGeoModel();

    public void setMaidInfo(MaidModelInfo var1);

    public void setYsmModel(String var1, String var2);

    public void updateRoamingVars(Object2FloatOpenHashMap<String> var1);
}

