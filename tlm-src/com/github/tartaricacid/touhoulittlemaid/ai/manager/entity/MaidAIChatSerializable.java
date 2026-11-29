/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.FriendlyByteBuf
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;

public class MaidAIChatSerializable {
    public static final String NO_TTS_SITE = "__none__";
    public String llmSite = "";
    public String llmModel = "";
    public String ttsSite = "";
    public String ttsModel = "";
    public String ttsLanguage = "";
    public String chatLanguage = "";
    public String ownerName = "";
    public String customSetting = "";

    public static boolean isNoTTSSite(String siteId) {
        return NO_TTS_SITE.equals(siteId);
    }

    public void decode(FriendlyByteBuf buf) {
        this.llmSite = buf.m_130277_();
        this.llmModel = buf.m_130277_();
        this.ttsSite = buf.m_130277_();
        this.ttsModel = buf.m_130277_();
        this.ttsLanguage = buf.m_130277_();
        this.chatLanguage = buf.m_130277_();
        this.ownerName = buf.m_130277_();
        this.customSetting = buf.m_130277_();
    }

    public void encode(FriendlyByteBuf buf) {
        buf.m_130070_(this.llmSite);
        buf.m_130070_(this.llmModel);
        buf.m_130070_(this.ttsSite);
        buf.m_130070_(this.ttsModel);
        buf.m_130070_(this.ttsLanguage);
        buf.m_130070_(this.chatLanguage);
        buf.m_130070_(this.ownerName);
        buf.m_130070_(this.customSetting);
    }

    public void copyFrom(MaidAIChatSerializable data) {
        this.llmSite = data.llmSite;
        this.llmModel = data.llmModel;
        this.ttsSite = data.ttsSite;
        this.ttsModel = data.ttsModel;
        this.ttsLanguage = data.ttsLanguage;
        this.chatLanguage = data.chatLanguage;
        this.ownerName = data.ownerName;
        this.customSetting = data.customSetting;
    }

    public CompoundTag readFromTag(CompoundTag tag) {
        if (tag.m_128441_("MaidAIChat")) {
            CompoundTag data = tag.m_128469_("MaidAIChat");
            this.llmSite = data.m_128461_("LLMSite");
            this.llmModel = data.m_128461_("LLMModel");
            this.ttsSite = data.m_128461_("TTSSiteName");
            this.ttsModel = data.m_128461_("TTSModel");
            this.ttsLanguage = data.m_128461_("TTSLanguage");
            this.chatLanguage = data.m_128461_("ChatLanguage");
            this.ownerName = data.m_128461_("OwnerName");
            this.customSetting = data.m_128461_("CustomSetting");
        }
        return tag;
    }

    public CompoundTag writeToTag(CompoundTag tag) {
        CompoundTag data = new CompoundTag();
        data.m_128359_("LLMSite", this.llmSite);
        data.m_128359_("LLMModel", this.llmModel);
        data.m_128359_("TTSSiteName", this.ttsSite);
        data.m_128359_("TTSModel", this.ttsModel);
        data.m_128359_("TTSLanguage", this.ttsLanguage);
        data.m_128359_("ChatLanguage", this.chatLanguage);
        data.m_128359_("OwnerName", this.ownerName);
        data.m_128359_("CustomSetting", this.customSetting);
        tag.m_128365_("MaidAIChat", (Tag)data);
        return tag;
    }
}

