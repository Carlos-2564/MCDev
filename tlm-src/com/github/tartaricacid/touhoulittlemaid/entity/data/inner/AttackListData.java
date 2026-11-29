/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.entity.data.inner;

import com.github.tartaricacid.touhoulittlemaid.entity.misc.MonsterType;
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;

public record AttackListData(Map<ResourceLocation, MonsterType> attackGroups) {
    private static final Codec<Map<ResourceLocation, MonsterType>> LIST_CODEC = Codec.unboundedMap((Codec)ResourceLocation.f_135803_, MonsterType.CODEC).xmap(HashMap::new, Function.identity());
    public static final Codec<AttackListData> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)LIST_CODEC.fieldOf("attack_groups").forGetter(AttackListData::attackGroups)).apply((Applicative)instance, AttackListData::new));

    public static AttackListData empty() {
        return new AttackListData(Maps.newHashMap());
    }
}

