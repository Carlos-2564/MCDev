/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.network.FriendlyByteBuf
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.site;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.AvailableSites;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SupportModelSelect;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.network.FriendlyByteBuf;

public class ClientAvailableSitesSync {
    private static volatile Map<String, Map<String, String>> CLIENT_LLM_SITES = Collections.emptyMap();
    private static volatile Map<String, Map<String, String>> CLIENT_TTS_SITES = Collections.emptyMap();

    private static void init(Map<String, LLMSite> llmSites, Map<String, TTSSite> ttsSites) {
        LinkedHashMap llmSnapshot = Maps.newLinkedHashMap();
        for (String key : llmSites.keySet()) {
            LLMSite llmSite = llmSites.get(key);
            if (!llmSite.enabled()) continue;
            if (llmSite instanceof SupportModelSelect) {
                SupportModelSelect select = (SupportModelSelect)((Object)llmSite);
                llmSnapshot.put(key, ClientAvailableSitesSync.copyModelMap(select.models()));
                continue;
            }
            llmSnapshot.put(key, Collections.emptyMap());
        }
        LinkedHashMap ttsSnapshot = Maps.newLinkedHashMap();
        for (String key : ttsSites.keySet()) {
            TTSSite ttsSite = ttsSites.get(key);
            if (!ttsSite.enabled()) continue;
            if (ttsSite instanceof SupportModelSelect) {
                SupportModelSelect select = (SupportModelSelect)((Object)ttsSite);
                ttsSnapshot.put(key, ClientAvailableSitesSync.copyModelMap(select.models()));
                continue;
            }
            ttsSnapshot.put(key, Collections.emptyMap());
        }
        CLIENT_LLM_SITES = Collections.unmodifiableMap(llmSnapshot);
        CLIENT_TTS_SITES = Collections.unmodifiableMap(ttsSnapshot);
    }

    public static void readFromNetwork(FriendlyByteBuf buf) {
        LinkedHashMap llmSnapshot = Maps.newLinkedHashMap();
        int llmSize = buf.readInt();
        for (int i = 0; i < llmSize; ++i) {
            String key = buf.m_130277_();
            Map<String, String> models = ClientAvailableSitesSync.readMapFromNetwork(buf);
            llmSnapshot.put(key, ClientAvailableSitesSync.copyModelMap(models));
        }
        LinkedHashMap ttsSnapshot = Maps.newLinkedHashMap();
        int ttsSize = buf.readInt();
        for (int i = 0; i < ttsSize; ++i) {
            String key = buf.m_130277_();
            Map<String, String> models = ClientAvailableSitesSync.readMapFromNetwork(buf);
            ttsSnapshot.put(key, ClientAvailableSitesSync.copyModelMap(models));
        }
        CLIENT_LLM_SITES = Collections.unmodifiableMap(llmSnapshot);
        CLIENT_TTS_SITES = Collections.unmodifiableMap(ttsSnapshot);
    }

    public static void writeToNetwork(FriendlyByteBuf buf) {
        ClientAvailableSitesSync.init(AvailableSites.LLM_SITES, AvailableSites.TTS_SITES);
        buf.writeInt(CLIENT_LLM_SITES.size());
        for (Map.Entry<String, Map<String, String>> entry : CLIENT_LLM_SITES.entrySet()) {
            buf.m_130070_(entry.getKey());
            ClientAvailableSitesSync.writeMapToNetwork(buf, entry.getValue());
        }
        buf.writeInt(CLIENT_TTS_SITES.size());
        for (Map.Entry<String, Map<String, String>> entry : CLIENT_TTS_SITES.entrySet()) {
            buf.m_130070_(entry.getKey());
            ClientAvailableSitesSync.writeMapToNetwork(buf, entry.getValue());
        }
    }

    public static Map<String, Map<String, String>> getClientLLMSites() {
        return CLIENT_LLM_SITES;
    }

    public static Map<String, Map<String, String>> getClientTTSSites() {
        return CLIENT_TTS_SITES;
    }

    public static String getLLMModelName(String site, String modelId) {
        Map<String, String> models;
        if (CLIENT_LLM_SITES.containsKey(site) && (models = CLIENT_LLM_SITES.get(site)).containsKey(modelId)) {
            return models.get(modelId);
        }
        return "*";
    }

    public static String getTTSModelName(String site, String modelId) {
        Map<String, String> models;
        if (CLIENT_TTS_SITES.containsKey(site) && (models = CLIENT_TTS_SITES.get(site)).containsKey(modelId)) {
            return models.get(modelId);
        }
        return "*";
    }

    private static Map<String, String> readMapFromNetwork(FriendlyByteBuf buf) {
        LinkedHashMap map = Maps.newLinkedHashMap();
        int size = buf.readInt();
        for (int i = 0; i < size; ++i) {
            String key = buf.m_130277_();
            String value = buf.m_130277_();
            map.put(key, value);
        }
        return map;
    }

    private static Map<String, String> copyModelMap(Map<String, String> source) {
        return Collections.unmodifiableMap(Maps.newLinkedHashMap(source));
    }

    private static void writeMapToNetwork(FriendlyByteBuf buf, Map<String, String> map) {
        buf.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            buf.m_130070_(entry.getKey());
            buf.m_130070_(entry.getValue());
        }
    }
}

