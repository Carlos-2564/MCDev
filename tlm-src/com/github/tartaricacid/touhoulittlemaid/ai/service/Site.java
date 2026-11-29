/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  net.minecraft.Util
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service;

import com.github.tartaricacid.touhoulittlemaid.ai.service.Client;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializerRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ServiceType;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import net.minecraft.Util;
import net.minecraft.resources.ResourceLocation;

public interface Site {
    public static final String ID = "id";
    public static final String API_TYPE = "api_type";
    public static final String ENABLED = "enabled";
    public static final String ICON = "icon";
    public static final String URL = "url";
    public static final String SECRET_ID = "secret_id";
    public static final String SECRET_KEY = "secret_key";
    public static final String HEADERS = "headers";
    public static final String MODELS = "models";
    public static final String HAS_THINKING_FIELD = "has_thinking_field";
    public static final String SITE_MODEL = "site_model";
    public static final String ENG_SER_VICE_TYPE = "eng_ser_vice_type";
    public static final String HOT_WORD = "hot_word";
    public static final ToIntFunction<String> FIXED_ORDER_FIELDS = (ToIntFunction)Util.m_137469_((Object)new Object2IntOpenHashMap(), map -> {
        map.put((Object)ID, 0);
        map.put((Object)API_TYPE, 1);
        map.put((Object)ENABLED, 2);
        map.put((Object)ICON, 3);
        map.put((Object)URL, 4);
        map.put((Object)SECRET_KEY, 5);
        map.put((Object)HEADERS, 6);
        map.defaultReturnValue(100);
        map.put((Object)MODELS, Integer.MAX_VALUE);
    });
    public static final Comparator<String> KEY_COMPARATOR = Comparator.comparingInt(FIXED_ORDER_FIELDS).thenComparing(Function.identity());

    public String id();

    public boolean enabled();

    public void setEnabled(boolean var1);

    public ResourceLocation icon();

    public String url();

    public Map<String, String> headers();

    public ServiceType getServiceType();

    public String getApiType();

    public Client client();

    default public SerializableSite<? extends Site> serializer() {
        return SerializerRegister.getSerializer(this.getServiceType(), this.getApiType());
    }

    default public String getNameKey() {
        return "ai.touhou_little_maid.chat.site.%s.name".formatted(this.id());
    }
}

