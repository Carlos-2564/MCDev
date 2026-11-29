/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.ChatClientInfo;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatSerializable;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.ClientAvailableSitesSync;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.DefaultLLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.Role;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.SupportLanguage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.system.TTSSystemSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.HistoryAIChatScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.SettingEditScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SendUserChatMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.OpenAIConfigMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SaveMaidAIDataMessage;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class AIChatScreen
extends Screen {
    private static final int POPUP_ROW_HEIGHT = 16;
    private final EntityMaid maid;
    private final MaidAIChatManager manager;
    private int currentTokens = 0;
    private int maxTokens = Integer.MAX_VALUE;
    private EditBox input;
    private FlatColorButton configButton;
    private FlatColorButton historyButton;
    private FlatColorButton settingButton;
    private FlatColorButton llmButton;
    private FlatColorButton ttsButton;
    private FlatColorButton langButton;
    private PopupType openPopup;
    private int popupScrollOffset;
    @Nullable
    private PopupGeometry popupGeometry;
    private int inputHistoryIndex;
    private int tickCounter = 0;

    public AIChatScreen(EntityMaid maid) {
        super((Component)Component.m_237113_((String)"Maid AI Chat Screen"));
        this.maid = maid;
        this.manager = maid.getAiChatManager();
    }

    public void updateTokens(int current, int max) {
        this.currentTokens = current;
        this.maxTokens = max;
    }

    protected void m_7856_() {
        String currentInput = this.input != null ? this.input.m_94155_() : "";
        this.m_169413_();
        int posX = this.f_96543_ / 2;
        int posY = this.f_96544_ / 2;
        int inputX = posX - 165;
        int inputY = posY + 58;
        int inputWidth = 330;
        this.addInputWidget(inputX, inputY, inputWidth, currentInput);
        this.ensureValidSelections();
        int y = inputY - 28;
        int size = 18;
        int gap = 2;
        this.addLeftButtons(inputX - 8, y, size, gap);
        this.addRightButtons(inputX + inputWidth - size * 3 + gap * 2, y, size, gap);
        this.refreshSelectorButtons();
    }

    private void addInputWidget(int inputX, int inputY, int inputWidth, String currentInput) {
        this.input = new EditBox(this.getMinecraft().f_243022_, inputX, inputY, inputWidth, 20, (Component)Component.m_237115_((String)"chat.editBox"));
        this.input.m_94199_(128);
        this.input.m_94182_(false);
        this.input.m_94144_(currentInput);
        this.input.m_94190_(false);
        this.m_7787_((GuiEventListener)this.input);
        this.m_264313_((GuiEventListener)this.input);
        this.inputHistoryIndex = 0;
    }

    private void addLeftButtons(int leftX, int y, int size, int gap) {
        this.historyButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(leftX, y, size, size, (Component)Component.m_237113_((String)"\ud83d\udd51"), b -> {
            HistoryAIChatScreen screen = new HistoryAIChatScreen(this, this.maid);
            this.getMinecraft().m_91152_((Screen)screen);
        }).setTooltips("ai.touhou_little_maid.chat.button.history.tip"));
        leftX = leftX + size + gap;
        this.settingButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(leftX, y, size, size, (Component)Component.m_237113_((String)"\u270e"), b -> {
            SettingEditScreen editScreen = new SettingEditScreen(this, this.maid);
            this.getMinecraft().m_91152_((Screen)editScreen);
        }).setTooltips("ai.touhou_little_maid.chat.button.setting.tip"));
        leftX = leftX + size + gap;
        this.configButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(leftX, y, size, size, (Component)Component.m_237113_((String)"\u2699"), b -> OpenAIConfigMessage.sendToServer()).setTooltips("ai.touhou_little_maid.chat.button.config.tip"));
    }

    private void addRightButtons(int rightX, int y, int size, int gap) {
        this.llmButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(rightX, y, size, size, (Component)Component.m_237113_((String)"\u2726"), b -> this.togglePopup(PopupType.LLM)).setTooltips("ai.touhou_little_maid.chat.button.llm.tip"));
        rightX = rightX + size + gap;
        this.ttsButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(rightX, y, size, size, (Component)Component.m_237113_((String)"\ud83d\udd0a"), b -> this.togglePopup(PopupType.TTS)).setTooltips("ai.touhou_little_maid.chat.button.tts.tip"));
        rightX = rightX + size + gap;
        this.langButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(rightX, y, size, size, (Component)Component.m_237113_((String)"\ud83c\udf10"), b -> this.togglePopup(PopupType.LANGUAGE)).setTooltips("ai.touhou_little_maid.chat.button.language.tip"));
    }

    private void togglePopup(PopupType type) {
        this.openPopup = this.openPopup == type ? null : type;
        this.refreshSelectorButtons();
    }

    private void refreshSelectorButtons() {
        this.llmButton.setSelect(this.openPopup == PopupType.LLM);
        this.ttsButton.setSelect(this.openPopup == PopupType.TTS);
        this.langButton.setSelect(this.openPopup == PopupType.LANGUAGE);
        this.llmButton.f_93623_ = !ClientAvailableSitesSync.getClientLLMSites().isEmpty();
        this.ttsButton.f_93623_ = !this.getPopupEntries(PopupType.TTS).isEmpty();
        boolean bl = this.langButton.f_93623_ = !SupportLanguage.SUPPORTED_LANGUAGES.isEmpty();
        if (this.openPopup == null) {
            this.popupGeometry = null;
            this.popupScrollOffset = 0;
        } else {
            this.popupGeometry = this.getPopupGeometry(this.openPopup);
            this.popupScrollOffset = this.getInitialPopupOffset(this.openPopup);
        }
    }

    private void applyPopupSelection(PopupType type, PopupEntry entry) {
        if (entry.header()) {
            return;
        }
        switch (type) {
            case LLM: {
                this.manager.llmSite = entry.site();
                this.manager.llmModel = entry.model();
                break;
            }
            case TTS: {
                this.manager.ttsSite = entry.site();
                this.manager.ttsModel = entry.model();
                break;
            }
            case LANGUAGE: {
                this.manager.ttsLanguage = entry.language();
            }
        }
        this.ensureValidSelections();
        NetworkHandler.CHANNEL.sendToServer((Object)new SaveMaidAIDataMessage(this.maid.m_19879_(), this.manager));
        this.openPopup = null;
        this.refreshSelectorButtons();
    }

    private List<PopupEntry> getPopupEntries(PopupType type) {
        ArrayList entries = Lists.newArrayList();
        if (Objects.requireNonNull(type) == PopupType.LLM) {
            Map<String, Map<String, String>> llmSites = ClientAvailableSitesSync.getClientLLMSites();
            this.addSiteModelEntries(entries, llmSites, this.manager.llmSite, this.manager.llmModel);
            return entries;
        }
        if (type == PopupType.TTS) {
            boolean selected = MaidAIChatSerializable.isNoTTSSite(this.manager.ttsSite);
            MutableComponent noneName = Component.m_237115_((String)"ai.touhou_little_maid.chat.site.none.name");
            entries.add(new PopupEntry((Component)noneName, false, selected, "__none__", "", null));
            Map<String, Map<String, String>> ttsSites = ClientAvailableSitesSync.getClientTTSSites();
            String selectedSite = StringUtils.isBlank((CharSequence)this.manager.ttsSite) ? TTSSystemSite.API_TYPE : this.manager.ttsSite;
            this.addSiteModelEntries(entries, ttsSites, selectedSite, this.manager.ttsModel);
            return entries;
        }
        SupportLanguage.SUPPORTED_LANGUAGES.forEach(language -> {
            Component name = SupportLanguage.getLanguageName(language);
            boolean selected = language.equals(this.manager.ttsLanguage);
            PopupEntry entry = new PopupEntry(name, false, selected, null, null, (String)language);
            entries.add(entry);
        });
        return entries;
    }

    private void addSiteModelEntries(List<PopupEntry> entries, Map<String, Map<String, String>> sites, String selectedSite, String selectedModel) {
        sites.forEach((site, models) -> {
            MutableComponent siteName = Component.m_237113_((String)site);
            PopupEntry entry = new PopupEntry((Component)siteName, true, false, (String)site, null, null);
            entries.add(entry);
            if (models == null || models.isEmpty()) {
                boolean selected = site.equals(selectedSite) && StringUtils.isBlank((CharSequence)selectedModel);
                MutableComponent name = Component.m_237113_((String)"*");
                PopupEntry popupEntry = new PopupEntry((Component)name, false, selected, (String)site, "", null);
                entries.add(popupEntry);
                return;
            }
            models.forEach((modelId, modelName) -> {
                MutableComponent name = Component.m_237113_((String)modelName);
                boolean selected = site.equals(selectedSite) && modelId.equals(selectedModel);
                PopupEntry popupEntry = new PopupEntry((Component)name, false, selected, (String)site, (String)modelId, null);
                entries.add(popupEntry);
            });
        });
    }

    private int getInitialPopupOffset(PopupType type) {
        int popupMaxVisible = this.getPopupMaxVisible();
        List<PopupEntry> entries = this.getPopupEntries(type);
        if (entries.size() <= popupMaxVisible) {
            return 0;
        }
        int selectedIndex = this.getSelectedPopupIndex(entries);
        if (selectedIndex < 0) {
            return 0;
        }
        int anchorIndex = selectedIndex;
        if (0 < selectedIndex && entries.get(selectedIndex - 1).header()) {
            anchorIndex = selectedIndex - 1;
        }
        return Math.max(0, Math.min(anchorIndex, entries.size() - popupMaxVisible));
    }

    private int getPopupMaxVisible() {
        return this.f_96544_ / 2 / 16;
    }

    private int getSelectedPopupIndex(List<PopupEntry> entries) {
        for (int i = 0; i < entries.size(); ++i) {
            if (!entries.get(i).selected()) continue;
            return i;
        }
        return -1;
    }

    private FlatColorButton getPopupAnchor(PopupType type) {
        return switch (type) {
            default -> throw new IncompatibleClassChangeError();
            case PopupType.LLM -> this.llmButton;
            case PopupType.TTS -> this.ttsButton;
            case PopupType.LANGUAGE -> this.langButton;
        };
    }

    private void ensureValidSelections() {
        Map<String, Map<String, String>> llmSites = ClientAvailableSitesSync.getClientLLMSites();
        Map<String, Map<String, String>> ttsSites = ClientAvailableSitesSync.getClientTTSSites();
        if (StringUtils.isBlank((CharSequence)this.manager.llmSite) || !llmSites.containsKey(this.manager.llmSite)) {
            this.manager.llmSite = this.getDefaultLLMSite(llmSites);
        }
        if (MaidAIChatSerializable.isNoTTSSite(this.manager.ttsSite)) {
            this.manager.ttsModel = "";
        } else if (StringUtils.isNotBlank((CharSequence)this.manager.ttsSite) && !ttsSites.containsKey(this.manager.ttsSite)) {
            this.manager.ttsSite = ttsSites.keySet().stream().findFirst().orElse("");
        }
        Map<String, String> llmModels = llmSites.get(this.manager.llmSite);
        this.manager.llmModel = this.ensureExistingModel(llmModels, this.manager.llmModel);
        if (MaidAIChatSerializable.isNoTTSSite(this.manager.ttsSite)) {
            this.manager.ttsModel = "";
        } else {
            String effectiveTtsSite = StringUtils.isBlank((CharSequence)this.manager.ttsSite) ? TTSSystemSite.API_TYPE : this.manager.ttsSite;
            Map<String, String> ttsModels = ttsSites.get(effectiveTtsSite);
            this.manager.ttsModel = this.ensureExistingModel(ttsModels, this.manager.ttsModel);
        }
        if (SupportLanguage.SUPPORTED_LANGUAGES.isEmpty() || StringUtils.isBlank((CharSequence)this.manager.ttsLanguage)) {
            this.manager.ttsLanguage = "en_us";
            return;
        }
        if (!SupportLanguage.SUPPORTED_LANGUAGES.contains(this.manager.ttsLanguage)) {
            this.manager.ttsLanguage = "en_us";
        }
    }

    private String ensureExistingModel(Map<String, String> models, String current) {
        if (models == null || models.isEmpty()) {
            return "";
        }
        if (StringUtils.isBlank((CharSequence)current) || !models.containsKey(current)) {
            return models.keySet().iterator().next();
        }
        return current;
    }

    private String getDefaultLLMSite(Map<String, Map<String, String>> llmSites) {
        if (llmSites.containsKey(DefaultLLMSite.DEEPSEEK.id())) {
            return DefaultLLMSite.DEEPSEEK.id();
        }
        return llmSites.keySet().stream().findFirst().orElse("");
    }

    public void m_6574_(Minecraft mc, int pWidth, int pHeight) {
        String chatText = this.input.m_94155_();
        super.m_6574_(mc, pWidth, pHeight);
        this.input.m_94144_(chatText);
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        if (this.input != null) {
            int x = this.input.m_252754_();
            int y = this.input.m_252907_();
            int w = this.input.m_94210_();
            int h = this.input.m_93694_();
            String value = this.input.m_94155_();
            graphics.m_280509_(x - 8, y - 8, x + w + 8, y + h - 6, -1089926903);
            this.input.m_88315_(graphics, mouseX, mouseY, partialTicks);
            if (StringUtils.isEmpty((CharSequence)value)) {
                MutableComponent text = Component.m_237115_((String)"ai.touhou_little_maid.chat.input.tip").m_130944_(new ChatFormatting[]{ChatFormatting.GRAY, ChatFormatting.ITALIC});
                graphics.m_280653_(this.f_96547_, (Component)text, x + w / 2, y + (h - 22) / 2, 0xFFFFFF);
            }
        }
        this.renderSelectionSummaries(graphics);
        this.renderTokenUsage(graphics);
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
        if (this.openPopup != null) {
            this.renderPopup(graphics, mouseX, mouseY);
        } else {
            this.historyButton.renderToolTip(graphics, this, mouseX, mouseY);
            this.settingButton.renderToolTip(graphics, this, mouseX, mouseY);
            this.configButton.renderToolTip(graphics, this, mouseX, mouseY);
            this.llmButton.renderToolTip(graphics, this, mouseX, mouseY);
            this.ttsButton.renderToolTip(graphics, this, mouseX, mouseY);
            this.langButton.renderToolTip(graphics, this, mouseX, mouseY);
        }
    }

    private void renderSelectionSummaries(GuiGraphics graphics) {
        String ttsModelSummary;
        int left = this.input.m_252754_() - 6;
        int right = this.input.m_252754_() + this.input.m_94210_() + 6;
        int summaryY = this.input.m_252907_() + 16;
        int halfWidth = (right - left) / 2;
        float scale = 0.5f;
        graphics.m_280168_().m_85836_();
        graphics.m_280168_().m_85841_(scale, scale, 1.0f);
        int scaledLeft = Math.round((float)left / scale);
        int scaledRight = Math.round((float)right / scale);
        int scaledY = Math.round((float)summaryY / scale);
        int scaledHalfWidth = Math.round((float)halfWidth / scale);
        String llmModelSummary = "%s / %s".formatted(StringUtils.defaultIfEmpty((CharSequence)this.manager.llmSite, (CharSequence)"*"), ClientAvailableSitesSync.getLLMModelName(this.manager.llmSite, this.manager.llmModel));
        MutableComponent llmSummary = Component.m_237110_((String)"ai.touhou_little_maid.chat.summary.llm", (Object[])new Object[]{llmModelSummary});
        String trimmedLeft = this.trimToWidth(llmSummary.getString(), scaledHalfWidth);
        graphics.m_280488_(this.f_96547_, trimmedLeft, scaledLeft, scaledY, -5395027);
        if (MaidAIChatSerializable.isNoTTSSite(this.manager.ttsSite)) {
            ttsModelSummary = Component.m_237115_((String)"ai.touhou_little_maid.chat.site.none.name").getString();
        } else {
            String effectiveTtsSite = StringUtils.isBlank((CharSequence)this.manager.ttsSite) ? TTSSystemSite.API_TYPE : this.manager.ttsSite;
            ttsModelSummary = "%s / %s".formatted(effectiveTtsSite, ClientAvailableSitesSync.getTTSModelName(effectiveTtsSite, this.manager.ttsModel));
        }
        MutableComponent ttsSummary = Component.m_237110_((String)"ai.touhou_little_maid.chat.summary.tts", (Object[])new Object[]{ttsModelSummary, SupportLanguage.getLanguageName(this.manager.ttsLanguage)});
        String trimmedRight = this.trimToWidth(ttsSummary.getString(), scaledHalfWidth);
        int rightX = scaledRight - this.f_96547_.m_92895_(trimmedRight);
        graphics.m_280488_(this.f_96547_, trimmedRight, rightX, scaledY, -5395027);
        graphics.m_280168_().m_85849_();
    }

    private void renderTokenUsage(GuiGraphics graphics) {
        String text;
        int left = this.input.m_252754_() - 6;
        int right = this.input.m_252754_() + this.input.m_94210_() + 6;
        int tokenY = this.input.m_252907_() - 14;
        float scale = 0.5f;
        String currentStr = AIChatScreen.formatTokenCount(this.currentTokens);
        if (this.maxTokens == Integer.MAX_VALUE) {
            text = "Token: %s / \u221e".formatted(currentStr);
        } else {
            String maxStr = AIChatScreen.formatTokenCount(this.maxTokens);
            double percent = this.maxTokens > 0 ? (double)this.currentTokens / (double)this.maxTokens * 100.0 : 0.0;
            text = "Token: %s / %s (%.1f%%)".formatted(currentStr, maxStr, percent);
        }
        graphics.m_280168_().m_85836_();
        graphics.m_280168_().m_85841_(scale, scale, 1.0f);
        int scaledX = Math.round((float)(left + right) / 2.0f / scale) - this.f_96547_.m_92895_(text) / 2;
        int scaledY = Math.round((float)tokenY / scale);
        graphics.m_280056_(this.f_96547_, text, scaledX, scaledY, -5395027, false);
        graphics.m_280168_().m_85849_();
    }

    private static String formatTokenCount(int count) {
        if (count < 1000) {
            return String.valueOf(count);
        }
        if (count < 1000000) {
            return "%.1fK".formatted((double)count / 1000.0);
        }
        if (count < 1000000000) {
            return "%.1fM".formatted((double)count / 1000000.0);
        }
        return "%.1fG".formatted((double)count / 1.0E9);
    }

    private String trimToWidth(String text, int maxWidth) {
        if (maxWidth <= 0 || this.f_96547_.m_92895_(text) <= maxWidth) {
            return text;
        }
        String ellipsis = "\u2026";
        int trimWidth = Math.max(0, maxWidth - this.f_96547_.m_92895_(ellipsis));
        return this.f_96547_.m_92834_(text, trimWidth) + ellipsis;
    }

    public void m_86600_() {
        this.input.m_94120_();
        ++this.tickCounter;
    }

    public boolean m_6375_(double mouseX, double mouseY, int button) {
        if (this.openPopup != null) {
            if (button == 0 && this.tryClickPopup(mouseX, mouseY)) {
                return true;
            }
            if (this.isPopupTriggerHovered(mouseX, mouseY)) {
                return super.m_6375_(mouseX, mouseY, button);
            }
            this.openPopup = null;
            this.refreshSelectorButtons();
        }
        if (this.input.m_6375_(mouseX, mouseY, button)) {
            this.m_7522_((GuiEventListener)this.input);
            return true;
        }
        return super.m_6375_(mouseX, mouseY, button);
    }

    private boolean isPopupTriggerHovered(double mouseX, double mouseY) {
        return this.isButtonHovered(this.llmButton, mouseX, mouseY) || this.isButtonHovered(this.ttsButton, mouseX, mouseY) || this.isButtonHovered(this.langButton, mouseX, mouseY);
    }

    private boolean isButtonHovered(FlatColorButton button, double mouseX, double mouseY) {
        return button != null && button.m_5953_(mouseX, mouseY);
    }

    public boolean m_5534_(char pCodePoint, int pModifiers) {
        if (this.tickCounter < 5) {
            return false;
        }
        return super.m_5534_(pCodePoint, pModifiers);
    }

    protected void m_6697_(String text, boolean overwrite) {
        if (overwrite) {
            this.input.m_94144_(text);
        } else {
            this.input.m_94164_(text);
        }
    }

    public boolean m_7933_(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 257) {
            this.sendDoneMessage();
            return true;
        }
        if (keyCode == 265) {
            return this.recallHistory(-1);
        }
        if (keyCode == 264) {
            return this.recallHistory(1);
        }
        return super.m_7933_(keyCode, scanCode, modifiers);
    }

    public boolean m_6050_(double mouseX, double mouseY, double delta) {
        if (this.openPopup == null) {
            return super.m_6050_(mouseX, mouseY, delta);
        }
        if (this.popupGeometry != null && this.popupGeometry.contains(mouseX, mouseY)) {
            int maxOffset = Math.max(0, this.popupGeometry.totalCount() - this.popupGeometry.visibleCount());
            if (delta < 0.0 && this.popupScrollOffset < maxOffset) {
                ++this.popupScrollOffset;
                return true;
            }
            if (delta > 0.0 && this.popupScrollOffset > 0) {
                --this.popupScrollOffset;
                return true;
            }
        }
        return super.m_6050_(mouseX, mouseY, delta);
    }

    public boolean m_7043_() {
        return false;
    }

    private void sendDoneMessage() {
        String value = this.input.m_94155_();
        LocalPlayer player = this.getMinecraft().f_91074_;
        if (StringUtils.isNotBlank((CharSequence)value) && player != null) {
            ChatClientInfo clientInfo = ChatClientInfo.fromMaid(this.maid);
            NetworkHandler.CHANNEL.sendToServer((Object)new SendUserChatMessage(this.maid.m_19879_(), value, clientInfo));
            String format = "<%s> %s".formatted(player.m_6302_(), value);
            player.m_213846_((Component)Component.m_237113_((String)format).m_130940_(ChatFormatting.GRAY));
        }
        this.m_7379_();
    }

    private void renderPopup(GuiGraphics graphics, int mouseX, int mouseY) {
        if (this.popupGeometry == null || this.popupGeometry.entries().isEmpty()) {
            return;
        }
        List<PopupEntry> entries = this.popupGeometry.entries();
        int x = this.popupGeometry.x();
        int y = this.popupGeometry.y();
        int width = this.popupGeometry.width();
        int height = this.popupGeometry.height();
        int visible = this.popupGeometry.visibleCount();
        int endIndex = Math.min(entries.size(), this.popupScrollOffset + visible);
        graphics.m_280509_(x, y, x + width, y + height, -267382768);
        for (int i = this.popupScrollOffset; i < endIndex; ++i) {
            boolean hover;
            PopupEntry entry = entries.get(i);
            int renderIndex = i - this.popupScrollOffset;
            int top = y + renderIndex * 16;
            boolean bl = hover = x <= mouseX && mouseX < x + width && top <= mouseY && mouseY < top + 16;
            if (entry.header()) {
                this.drawPopupText(graphics, entry.label().getString(), x + 6, top + 4, width - 12, -855310);
                continue;
            }
            if (entry.selected()) {
                graphics.m_280509_(x + 1, top + 1, x + width - 1, top + 16 - 1, 0x1F55FF55);
                graphics.m_280509_(x + 1, top + 1, x + 3, top + 16 - 1, -11141291);
            } else if (hover) {
                graphics.m_280509_(x + 1, top + 1, x + width - 1, top + 16 - 1, -12829636);
            }
            int textColor = entry.selected() ? -11141291 : (hover ? -790560 : -6776680);
            this.drawPopupText(graphics, entry.label().getString(), x + 12, top + 4, width - 28, textColor);
        }
        if (entries.size() > visible) {
            int barX = x + width - 4;
            int thumbHeight = Math.max(10, visible * visible * 16 / entries.size());
            int scrollRange = Math.max(1, entries.size() - visible);
            int thumbOffset = (height - thumbHeight) * this.popupScrollOffset / scrollRange;
            graphics.m_280509_(barX - 1, y + thumbOffset + 1, barX + 2, y + thumbOffset + thumbHeight - 1, -11141291);
        }
    }

    private void drawPopupText(GuiGraphics graphics, String text, int x, int y, int maxWidth, int color) {
        graphics.m_280056_(this.f_96547_, this.trimToWidth(text, maxWidth), x, y, color, false);
    }

    private boolean tryClickPopup(double mouseX, double mouseY) {
        int scrollbarLeft;
        if (this.popupGeometry == null || !this.popupGeometry.contains(mouseX, mouseY) || this.popupGeometry.entries().isEmpty()) {
            return false;
        }
        List<PopupEntry> entries = this.popupGeometry.entries();
        int x = this.popupGeometry.x();
        int y = this.popupGeometry.y();
        int w = this.popupGeometry.width();
        int visibleCount = this.popupGeometry.visibleCount();
        if (entries.size() > visibleCount && mouseX >= (double)(scrollbarLeft = x + w - 6)) {
            return true;
        }
        int index = this.popupScrollOffset + (int)((mouseY - (double)y) / 16.0);
        if (index < 0 || index >= entries.size()) {
            return true;
        }
        PopupEntry entry = entries.get(index);
        if (!entry.header()) {
            this.applyPopupSelection(this.openPopup, entry);
        }
        return true;
    }

    @Nullable
    private PopupGeometry getPopupGeometry(@Nullable PopupType type) {
        if (type == null) {
            return null;
        }
        FlatColorButton anchor = this.getPopupAnchor(type);
        List<PopupEntry> entries = this.getPopupEntries(type);
        if (anchor == null || entries.isEmpty()) {
            return null;
        }
        int popupMaxVisible = this.getPopupMaxVisible();
        int visible = Math.min(popupMaxVisible, entries.size());
        int width = this.getPopupWidth(type, anchor, entries);
        int height = visible * 16;
        int x = anchor.m_252754_() + anchor.m_5711_() - width;
        int y = anchor.m_252907_() - height - 4;
        if (x < 8) {
            x = 8;
        }
        if (x + width > this.f_96543_ - 8) {
            x = this.f_96543_ - 8 - width;
        }
        if (y < 8) {
            y = 8;
        }
        return new PopupGeometry(x, y, width, visible, entries);
    }

    private int getPopupWidth(PopupType type, FlatColorButton anchor, List<PopupEntry> entries) {
        int contentWidth = anchor.m_5711_();
        for (PopupEntry entry : entries) {
            int rowWidth = this.f_96547_.m_92852_((FormattedText)entry.label());
            contentWidth = Math.max(contentWidth, rowWidth += entry.header() ? 12 : 26);
        }
        int minWidth = type == PopupType.LANGUAGE ? 96 : 150;
        int maxWidth = type == PopupType.LANGUAGE ? 152 : 220;
        return Math.max(minWidth, Math.min(maxWidth, contentWidth));
    }

    private boolean recallHistory(int direction) {
        List<String> history = this.getSentInputHistory();
        if (history.isEmpty()) {
            return false;
        }
        if (this.inputHistoryIndex < 0 || this.inputHistoryIndex > history.size()) {
            this.inputHistoryIndex = 0;
        }
        if (direction < 0) {
            if (this.inputHistoryIndex < history.size() - 1) {
                ++this.inputHistoryIndex;
                this.input.m_94144_(history.get(this.inputHistoryIndex));
                this.input.m_94201_();
                return true;
            }
            return false;
        }
        if (0 < this.inputHistoryIndex) {
            --this.inputHistoryIndex;
            this.input.m_94144_(history.get(this.inputHistoryIndex));
            this.input.m_94201_();
            return true;
        }
        return false;
    }

    private List<String> getSentInputHistory() {
        ArrayList output = Lists.newArrayList((Object[])new String[]{""});
        output.addAll(this.manager.getHistory().getDeque().stream().filter(msg -> msg.role() == Role.USER).map(LLMMessage::message).toList());
        return output;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    private static enum PopupType {
        LLM,
        TTS,
        LANGUAGE;

    }

    private record PopupGeometry(int x, int y, int width, int visibleCount, List<PopupEntry> entries) {
        private int height() {
            return this.visibleCount * 16;
        }

        private int totalCount() {
            return this.entries.size();
        }

        private boolean contains(double mouseX, double mouseY) {
            return (double)this.x <= mouseX && mouseX < (double)(this.x + this.width) && (double)this.y <= mouseY && mouseY < (double)(this.y + this.height());
        }
    }

    private record PopupEntry(Component label, boolean header, boolean selected, String site, String model, String language) {
    }
}

