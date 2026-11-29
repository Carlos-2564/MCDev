/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.AvailableSites;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.AIChatScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsLLMSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsSTTConfigScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsSTTSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsTTSSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai.SideButton;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai.SideGroupWidget;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.OpenMaidAIChatMessage;
import com.github.tartaricacid.touhoulittlemaid.util.Rectangle;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public abstract class AIChatSettingsHubScreen
extends Screen {
    protected static final int BASE_WIDTH = 400;
    protected static final int BASE_HEIGHT = 230;
    protected static final int SIDE_WIDTH = 100;
    protected static final int CONTENT_X_OFFSET = 105;
    protected static final int CONTENT_WIDTH = 295;
    @Nullable
    protected final Screen parent;
    protected final boolean insufficientPermissions;
    protected final SharedState state;
    protected int startX;
    protected int startY;
    protected Rectangle listArea;
    protected int listScrollOffset;

    protected AIChatSettingsHubScreen(@Nullable Screen parent, SharedState state, boolean insufficientPermissions) {
        super((Component)Component.literal((String)"AI Chat Settings Hub"));
        this.parent = parent;
        this.state = state;
        this.insufficientPermissions = insufficientPermissions;
    }

    protected AIChatSettingsHubScreen(@Nullable Screen parent, Map<String, LLMSite> llmSites, Map<String, TTSSite> ttsSites, boolean insufficientPermissions) {
        this(parent, SharedState.create(llmSites, ttsSites), insufficientPermissions);
    }

    protected void init() {
        this.clearWidgets();
        this.startX = (this.width - 400) / 2;
        this.startY = (this.height - 230) / 2;
        int sideY = this.startY + 5;
        sideY = this.addSiteSideButtons(sideY);
        this.addSTTSideButtons(sideY);
        this.initContent();
        this.addFooterButtons();
        this.children().stream().filter(w -> w instanceof SideButton).forEach(w -> ((SideButton)((Object)w)).updateSelect(this.getType()));
    }

    protected abstract Type getType();

    protected abstract void initContent();

    protected void persistTransientState() {
    }

    protected int getContentX() {
        return this.startX + 105;
    }

    protected int getContentY() {
        return this.startY + 5;
    }

    protected int getContentWidth() {
        return 295;
    }

    protected int getFooterY() {
        return this.startY + 230 - 24;
    }

    protected int getFooterTop() {
        return this.startY + 230 - 28;
    }

    protected int getVisibleListCount(int rowHeight) {
        return Math.max(1, (int)(this.listArea.h / (double)rowHeight));
    }

    protected void renderListScrollbar(GuiGraphics graphics, int totalCount, int visibleCount) {
        if (this.listArea == null || totalCount <= visibleCount) {
            return;
        }
        int trackTop = (int)this.listArea.y;
        int trackHeight = (int)this.listArea.h - 5;
        int thumbHeight = Math.max(12, visibleCount * trackHeight / totalCount);
        int scrollRange = Math.max(1, totalCount - visibleCount);
        int thumbOffset = (trackHeight - thumbHeight) * this.listScrollOffset / scrollRange;
        graphics.fill((int)this.listArea.right() + 2, trackTop + thumbOffset, (int)this.listArea.right() + 4, trackTop + thumbOffset + thumbHeight, -11141291);
    }

    protected void renderInsufficientPermissions(GuiGraphics graphics) {
        if (this.insufficientPermissions) {
            MutableComponent text = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.insufficient_permissions");
            graphics.drawWordWrap(this.font, (FormattedText)text, this.getContentX() + 20, this.getContentY() + 20, this.getContentWidth() - 60, -43691);
        }
    }

    protected boolean handleListScroll(double mouseX, double mouseY, double delta, int totalCount, int visibleCount) {
        if (this.listArea == null || !this.listArea.contains(mouseX, mouseY)) {
            return false;
        }
        int maxOffset = Math.max(0, totalCount - visibleCount);
        if (delta < 0.0 && this.listScrollOffset < maxOffset) {
            ++this.listScrollOffset;
            this.init();
            return true;
        }
        if (delta > 0.0 && this.listScrollOffset > 0) {
            --this.listScrollOffset;
            this.init();
            return true;
        }
        return false;
    }

    protected void switchTo(Type type) {
        if (this.minecraft == null) {
            return;
        }
        this.persistTransientState();
        this.minecraft.setScreen((Screen)this.createTabScreen(type));
    }

    protected AIChatSettingsHubScreen createTabScreen(Type type) {
        return switch (type) {
            default -> throw new IncompatibleClassChangeError();
            case Type.LLM_SITE -> new AIChatSettingsLLMSiteScreen(this.parent, this.state, this.insufficientPermissions);
            case Type.TTS_SITE -> new AIChatSettingsTTSSiteScreen(this.parent, this.state, this.insufficientPermissions);
            case Type.STT_CONFIG -> new AIChatSettingsSTTConfigScreen(this.parent, this.state, this.insufficientPermissions);
            case Type.STT_SITE -> new AIChatSettingsSTTSiteScreen(this.parent, this.state, this.insufficientPermissions);
        };
    }

    public void reopenSelf(Map<String, LLMSite> llmSites, Map<String, TTSSite> ttsSites) {
        if (this.minecraft == null) {
            return;
        }
        this.persistTransientState();
        this.state.llmSites.clear();
        this.state.llmSites.putAll(llmSites);
        this.state.ttsSites.clear();
        this.state.ttsSites.putAll(ttsSites);
        this.minecraft.setScreen((Screen)this.createTabScreen(this.getType()));
    }

    private int addSiteSideButtons(int sideY) {
        this.addRenderableOnly(new SideGroupWidget(this.startX, sideY, (Component)Translations.SITE_NAME));
        this.addRenderableWidget((GuiEventListener)new SideButton(Type.LLM_SITE, this.startX, sideY += 20, (Component)Translations.SITE_LLM_NAME, b -> this.switchTo(Type.LLM_SITE)));
        this.addRenderableWidget((GuiEventListener)new SideButton(Type.TTS_SITE, this.startX, sideY += 20, (Component)Translations.SITE_TTS_NAME, b -> this.switchTo(Type.TTS_SITE)));
        return sideY;
    }

    private void addSTTSideButtons(int sideY) {
        this.addRenderableOnly(new SideGroupWidget(this.startX, sideY += 30, (Component)Translations.STT_NAME));
        this.addRenderableWidget((GuiEventListener)new SideButton(Type.STT_CONFIG, this.startX, sideY += 20, (Component)Translations.STT_CONFIG_NAME, b -> this.switchTo(Type.STT_CONFIG)));
        this.addRenderableWidget((GuiEventListener)new SideButton(Type.STT_SITE, this.startX, sideY += 20, (Component)Translations.STT_SITE_NAME, b -> this.switchTo(Type.STT_SITE)));
    }

    protected void addFooterButtons() {
        int x = this.getContentX();
        int y = this.getFooterY();
        this.addRenderableWidget((GuiEventListener)new FlatColorButton(x + this.getContentWidth() - 80, y, 80, 20, CommonComponents.GUI_BACK, b -> this.onClose()));
    }

    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    public void onClose() {
        AIChatScreen chatScreen;
        Screen screen = this.parent;
        if (screen instanceof AIChatScreen && (chatScreen = (AIChatScreen)screen).getMaid().isAlive()) {
            NetworkHandler.CHANNEL.sendToServer((Object)new OpenMaidAIChatMessage(chatScreen.getMaid()));
        } else {
            this.getMinecraft().setScreen(null);
        }
    }

    public boolean isPauseScreen() {
        return false;
    }

    public static AIChatSettingsHubScreen openDefault(@Nullable Screen parent, Map<String, LLMSite> llmSites, Map<String, TTSSite> ttsSites, boolean insufficientPermissions) {
        return new AIChatSettingsLLMSiteScreen(parent, llmSites, ttsSites, insufficientPermissions);
    }

    public static final class SharedState {
        public final Map<String, LLMSite> llmSites;
        public final Map<String, TTSSite> ttsSites;
        public final Map<String, STTSite> sttSites;
        public boolean sttEnabled;
        public STTApiType sttType;
        public String sttMicrophone;
        public int maidCanChatDistance;
        public String sttProxyAddress;
        public int llmListScrollOffset;
        public int ttsListScrollOffset;
        public int sttSiteListScrollOffset;
        @Nullable
        public String selectedSttSiteId;

        private SharedState(Map<String, LLMSite> llmSites, Map<String, TTSSite> ttsSites, Map<String, STTSite> sttSites, boolean sttEnabled, STTApiType sttType, String sttMicrophone, int maidCanChatDistance, String sttProxyAddress, int llmListScrollOffset, int ttsListScrollOffset, int sttSiteListScrollOffset, @Nullable String selectedSttSiteId) {
            this.llmSites = llmSites;
            this.ttsSites = ttsSites;
            this.sttSites = sttSites;
            this.sttEnabled = sttEnabled;
            this.sttType = sttType;
            this.sttMicrophone = sttMicrophone;
            this.maidCanChatDistance = maidCanChatDistance;
            this.sttProxyAddress = sttProxyAddress;
            this.llmListScrollOffset = llmListScrollOffset;
            this.ttsListScrollOffset = ttsListScrollOffset;
            this.sttSiteListScrollOffset = sttSiteListScrollOffset;
            this.selectedSttSiteId = selectedSttSiteId;
        }

        private static SharedState create(Map<String, LLMSite> llmSites, Map<String, TTSSite> ttsSites) {
            return new SharedState(Maps.newLinkedHashMap(llmSites), Maps.newLinkedHashMap(ttsSites), Maps.newLinkedHashMap(AvailableSites.STT_SITES), (Boolean)AIConfig.STT_ENABLED.get(), (STTApiType)((Object)AIConfig.STT_TYPE.get()), (String)AIConfig.STT_MICROPHONE.get(), (Integer)AIConfig.MAID_CAN_CHAT_DISTANCE.get(), (String)AIConfig.STT_PROXY_ADDRESS.get(), 0, 0, 0, null);
        }
    }

    public static enum Type {
        LLM_SITE,
        TTS_SITE,
        STT_CONFIG,
        STT_SITE;

    }
}

