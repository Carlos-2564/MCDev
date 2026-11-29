/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent;

import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent.STTTencentSite;
import com.google.gson.annotations.SerializedName;
import java.util.Base64;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;

public record RequestMessage(@SerializedName(value="EngSerViceType") String engSerViceType, @SerializedName(value="SourceType") int sourceType, @SerializedName(value="VoiceFormat") String voiceFormat, @SerializedName(value="Data") String data, @SerializedName(value="DataLen") int dataLen, @Nullable @SerializedName(value="HotwordList") String hotWord) {
    private static final int SOURCE_TYPE_POST_BODY = 1;

    public static RequestMessage createWav(STTTencentSite site, byte[] data) {
        int dataLen = data.length;
        String dataBase64 = Base64.getEncoder().encodeToString(data);
        String type = site.getEngSerViceType();
        String hotWord = StringUtils.trimToNull((String)site.getHotWord());
        return new RequestMessage(type, 1, "wav", dataBase64, dataLen, hotWord);
    }
}

