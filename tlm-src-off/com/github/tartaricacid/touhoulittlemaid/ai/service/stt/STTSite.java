/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.stream.JsonWriter
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  net.minecraft.util.GsonHelper
 *  org.apache.logging.log4j.Logger
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ConfigProxySelector;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializerRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ServiceType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.Site;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiteFormLayout;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.net.http.HttpClient;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.GsonHelper;
import org.apache.logging.log4j.Logger;

public interface STTSite
extends Site {
    public static final HttpClient STT_HTTP_CLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).proxy(new ConfigProxySelector(AIConfig.STT_PROXY_ADDRESS)).version(HttpClient.Version.HTTP_1_1).build();

    public static Map<String, STTSite> readSites(Path file) {
        HashMap output = Maps.newHashMap();
        try (BufferedReader reader = Files.newBufferedReader(file);){
            JsonObject root = GsonHelper.parse((Reader)reader);
            for (String id : root.keySet()) {
                JsonElement value = root.get(id);
                if (!(value instanceof JsonObject)) continue;
                JsonObject jsonObject = (JsonObject)value;
                String apiType = GsonHelper.getAsString((JsonObject)jsonObject, (String)"api_type");
                SerializableSite<STTSite> serializer = SerializerRegister.getSTTSerializer(apiType);
                if (serializer == null) {
                    TouhouLittleMaid.LOGGER.error("Unknown STT site type: {}", (Object)apiType);
                    continue;
                }
                serializer.codec().decode((DynamicOps)JsonOps.INSTANCE, (Object)value).resultOrPartial(arg_0 -> ((Logger)TouhouLittleMaid.LOGGER).error(arg_0)).ifPresent(site -> output.put(id, (STTSite)site.getFirst()));
            }
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.error("Failed to read sites", (Throwable)e);
        }
        return output;
    }

    public static void writeSites(Path file, Map<String, STTSite> sites) {
        try (JsonWriter writer = new JsonWriter((Writer)Files.newBufferedWriter(file, new OpenOption[0]));){
            JsonObject root = new JsonObject();
            for (String id : sites.keySet()) {
                STTSite site = sites.get(id);
                SerializableSite<STTSite> serializer = SerializerRegister.getSTTSerializer(site.getApiType());
                JsonElement json = (JsonElement)serializer.codec().encodeStart((DynamicOps)JsonOps.INSTANCE, (Object)site).resultOrPartial(arg_0 -> ((Logger)TouhouLittleMaid.LOGGER).error(arg_0)).orElseThrow();
                json.getAsJsonObject().addProperty("api_type", site.getApiType());
                root.add(id, json);
            }
            writer.setSerializeNulls(false);
            writer.setIndent("  ");
            GsonHelper.writeValue((JsonWriter)writer, (JsonElement)root, (Comparator)KEY_COMPARATOR);
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.error("Failed to save sites", (Throwable)e);
        }
    }

    @Override
    public STTClient client();

    @Override
    default public ServiceType getServiceType() {
        return ServiceType.STT;
    }

    public STTSiteFormLayout formLayout();
}

