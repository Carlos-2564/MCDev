/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.network.NetworkEvent$Context
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.network.message.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializerRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ServiceType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.Site;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.AIChatScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor.LLMSiteEditorScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor.TTSSiteEditorScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsHubScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsLLMSiteScreen;
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.Nullable;

public record SyncAISitesMessage(Map<String, LLMSite> llmSites, Map<String, TTSSite> ttsSites, boolean insufficientPermissions) {
    public static void encode(SyncAISitesMessage message, FriendlyByteBuf buf) {
        buf.writeInt(message.llmSites.size());
        message.llmSites.forEach((key, value) -> {
            buf.m_130070_(key);
            buf.m_130070_(value.getApiType());
            SyncAISitesMessage.writeSiteToNetwork(value, buf);
        });
        buf.writeInt(message.ttsSites.size());
        message.ttsSites.forEach((key, value) -> {
            buf.m_130070_(key);
            buf.m_130070_(value.getApiType());
            SyncAISitesMessage.writeSiteToNetwork(value, buf);
        });
        buf.writeBoolean(message.insufficientPermissions);
    }

    public static SyncAISitesMessage decode(FriendlyByteBuf buf) {
        int llmSize = buf.readInt();
        HashMap llmSites = Maps.newHashMap();
        for (int i = 0; i < llmSize; ++i) {
            String key = buf.m_130277_();
            String apiType = buf.m_130277_();
            LLMSite site = (LLMSite)SyncAISitesMessage.readSiteFromNetwork(ServiceType.LLM, apiType, buf);
            if (site == null) continue;
            llmSites.put(key, site);
        }
        int ttsSize = buf.readInt();
        HashMap ttsSites = Maps.newHashMap();
        for (int i = 0; i < ttsSize; ++i) {
            String key = buf.m_130277_();
            String apiType = buf.m_130277_();
            TTSSite site = (TTSSite)SyncAISitesMessage.readSiteFromNetwork(ServiceType.TTS, apiType, buf);
            if (site == null) continue;
            ttsSites.put(key, site);
        }
        boolean insufficientPermissions = buf.readBoolean();
        return new SyncAISitesMessage(llmSites, ttsSites, insufficientPermissions);
    }

    public static void handle(SyncAISitesMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> SyncAISitesMessage.onHandle(message));
        }
        context.setPacketHandled(true);
    }

    @OnlyIn(value=Dist.CLIENT)
    private static void onHandle(SyncAISitesMessage message) {
        Minecraft mc = Minecraft.m_91087_();
        Screen screen = mc.f_91080_;
        if (screen instanceof LLMSiteEditorScreen) {
            LLMSiteEditorScreen editor = (LLMSiteEditorScreen)screen;
            editor.getParentHub().reopenSelf(message.llmSites, message.ttsSites);
        } else {
            screen = mc.f_91080_;
            if (screen instanceof TTSSiteEditorScreen) {
                TTSSiteEditorScreen editor = (TTSSiteEditorScreen)screen;
                editor.getParentHub().reopenSelf(message.llmSites, message.ttsSites);
            } else {
                screen = mc.f_91080_;
                if (screen instanceof AIChatSettingsHubScreen) {
                    AIChatSettingsHubScreen hubScreen = (AIChatSettingsHubScreen)screen;
                    hubScreen.reopenSelf(message.llmSites, message.ttsSites);
                } else {
                    screen = mc.f_91080_;
                    if (screen instanceof AIChatScreen) {
                        AIChatScreen screen2 = (AIChatScreen)screen;
                        mc.m_91152_((Screen)new AIChatSettingsLLMSiteScreen(screen2, message.llmSites, message.ttsSites, message.insufficientPermissions));
                    } else {
                        mc.m_91152_((Screen)AIChatSettingsHubScreen.openDefault(null, message.llmSites, message.ttsSites, message.insufficientPermissions));
                    }
                }
            }
        }
    }

    private static <T extends Site> void writeSiteToNetwork(T site, FriendlyByteBuf buf) {
        site.serializer().writeToNetwork(site, buf);
    }

    @Nullable
    private static <T extends Site> T readSiteFromNetwork(ServiceType type, String apiType, FriendlyByteBuf buf) {
        SerializableSite<? extends Site> serializer = SerializerRegister.getSerializer(type, apiType);
        if (serializer == null) {
            return null;
        }
        return (T)serializer.fromNetwork(buf);
    }
}

