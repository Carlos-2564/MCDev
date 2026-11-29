/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.AvailableSites;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor.STTSiteEditorScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsHubScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai.STTSiteButton;
import com.github.tartaricacid.touhoulittlemaid.util.Rectangle;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;

public class AIChatSettingsSTTSiteScreen
extends AIChatSettingsHubScreen {
    private static final int ROW_HEIGHT = 26;

    public AIChatSettingsSTTSiteScreen(Screen parent, AIChatSettingsHubScreen.SharedState state, boolean insufficientPermissions) {
        super(parent, state, insufficientPermissions);
        this.listScrollOffset = state.sttSiteListScrollOffset;
    }

    @Override
    protected AIChatSettingsHubScreen.Type getType() {
        return AIChatSettingsHubScreen.Type.STT_SITE;
    }

    @Override
    protected void initContent() {
        int contentX = this.getContentX();
        int contentWidth = this.getContentWidth();
        this.listArea = new Rectangle(contentX, this.getContentY(), contentWidth, this.getFooterTop() - this.getContentY() - 8);
        ArrayList sites = Lists.newArrayList(this.state.sttSites.values());
        int visibleCount = this.getVisibleListCount(26);
        int maxOffset = Math.max(0, sites.size() - visibleCount);
        if (this.listScrollOffset > maxOffset) {
            this.listScrollOffset = maxOffset;
        }
        int endIndex = Math.min(sites.size(), this.listScrollOffset + visibleCount);
        for (int i = this.listScrollOffset; i < endIndex; ++i) {
            int rowY = (int)this.listArea.y + (i - this.listScrollOffset) * 26;
            this.addRenderableWidget((GuiEventListener)new STTSiteButton((STTSite)sites.get(i), this, contentX, rowY, contentWidth));
        }
    }

    @Override
    protected void persistTransientState() {
        this.state.sttSiteListScrollOffset = this.listScrollOffset;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderListScrollbar(graphics, this.state.sttSites.size(), this.getVisibleListCount(26));
    }

    public void openSTTSiteEditor(String siteId) {
        STTSite site = this.state.sttSites.get(siteId);
        if (site == null || this.minecraft == null) {
            return;
        }
        this.state.selectedSttSiteId = siteId;
        this.minecraft.setScreen((Screen)new STTSiteEditorScreen(this, site));
    }

    public void toggleSTTSite(String siteId) {
        STTSite site = this.state.sttSites.get(siteId);
        if (site == null) {
            return;
        }
        site.setEnabled(!site.enabled());
        this.saveLocalSTTSite(site);
        this.init();
    }

    public void saveLocalSTTSite(STTSite site) {
        this.state.sttSites.put(site.id(), site);
        this.state.selectedSttSiteId = site.id();
        AvailableSites.STT_SITES.clear();
        AvailableSites.STT_SITES.putAll(this.state.sttSites);
        AvailableSites.saveSTTSitesOnly();
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        if (this.handleListScroll(mouseX, mouseY, delta, this.state.sttSites.size(), this.getVisibleListCount(26))) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, delta);
    }
}

