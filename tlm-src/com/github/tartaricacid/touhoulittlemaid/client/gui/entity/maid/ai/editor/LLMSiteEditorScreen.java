/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.FormattedCharSequence
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.LLMOpenAISite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsHubScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsLLMSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SaveLLMSiteMessage;
import com.github.tartaricacid.touhoulittlemaid.util.Rectangle;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class LLMSiteEditorScreen
extends Screen {
    private static final int LABEL_COLOR = -8947849;
    private static final int BASE_WIDTH = 400;
    private static final int BASE_HEIGHT = 230;
    private final AIChatSettingsLLMSiteScreen parent;
    private final LLMSite sourceSite;
    private final String siteDisplayName;
    private final boolean createMode;
    private final boolean supportsReasoning;
    private final List<ModelRow> modelRows = Lists.newArrayList();
    private int startX;
    private int startY;
    private EditBox siteIdInput;
    private EditBox urlInput;
    private EditBox secretInput;
    private int modelScrollOffset;
    private Rectangle modelArea;
    private long tipTimestamp = -1L;
    private Component statusMessage = Component.m_237119_();

    public LLMSiteEditorScreen(AIChatSettingsLLMSiteScreen parent, LLMSite sourceSite, boolean createMode, boolean supportsReasoning) {
        super((Component)Component.m_237113_((String)"LLM OpenAI Site Editor"));
        LLMSite lLMSite;
        this.parent = parent;
        this.sourceSite = sourceSite;
        this.createMode = createMode;
        this.supportsReasoning = supportsReasoning;
        String nameKey = sourceSite.getNameKey();
        String string = this.siteDisplayName = I18n.m_118936_((String)nameKey) ? I18n.m_118938_((String)nameKey, (Object[])new Object[0]) : sourceSite.id();
        if (!this.createMode && (lLMSite = this.sourceSite) instanceof LLMOpenAISite) {
            LLMOpenAISite site = (LLMOpenAISite)lLMSite;
            site.modelEntries().forEach((id, entry) -> {
                ModelRow modelRow = new ModelRow(entry.name(), entry.isReasoning());
                this.modelRows.add(modelRow);
            });
        }
    }

    public LLMSiteEditorScreen(AIChatSettingsLLMSiteScreen parent, LLMSite sourceSite, boolean createMode) {
        this(parent, sourceSite, createMode, false);
    }

    protected void m_7856_() {
        String string;
        String siteIdValue = this.getEditBoxInitValue(this.siteIdInput, this.sourceSite.id());
        String urlValue = this.getEditBoxInitValue(this.urlInput, this.sourceSite.url());
        LLMSite lLMSite = this.sourceSite;
        if (lLMSite instanceof LLMOpenAISite) {
            LLMOpenAISite site = (LLMOpenAISite)lLMSite;
            string = site.secretKey();
        } else {
            string = "";
        }
        String secretValue = this.getEditBoxInitValue(this.secretInput, string);
        this.m_169413_();
        this.startX = (this.f_96543_ - 400) / 2;
        this.startY = (this.f_96544_ - 230) / 2;
        int left = this.startX + 12;
        int contentWidth = 376;
        this.siteIdInput = this.addInput(left, this.startY + 30, 124, (Component)Translations.SITE_ID_NAME, siteIdValue);
        this.siteIdInput.f_93623_ = this.createMode;
        this.urlInput = this.addInput(left + 132, this.startY + 30, contentWidth - 132, (Component)Translations.URL_NAME, urlValue);
        this.secretInput = this.addInput(left, this.startY + 65, contentWidth, (Component)Translations.SECRET_KEY_NAME, secretValue);
        this.secretInput.m_94149_((text, pos) -> FormattedCharSequence.m_13714_((String)"\u00b7".repeat(text.length()), (Style)Style.f_131099_));
        this.modelArea = new Rectangle(left, this.startY + 104, contentWidth, 93.0);
        this.createRows();
        int bottomY = this.startY + 230 - 24;
        this.m_142416_((GuiEventListener)new FlatColorButton(left, bottomY, 96, 20, (Component)Translations.ADD_MODEL_NAME, b -> {
            this.modelRows.add(new ModelRow("", false));
            int visibleCount = this.getVisibleModelCount();
            this.modelScrollOffset = Math.max(0, this.modelRows.size() - visibleCount);
            this.m_7856_();
        }));
        this.m_142416_((GuiEventListener)new FlatColorButton(this.startX + 400 - 200, bottomY, 90, 20, (Component)Translations.SAVE_NAME, b -> this.saveSite()));
        this.m_142416_((GuiEventListener)new FlatColorButton(this.startX + 400 - 102, bottomY, 90, 20, CommonComponents.f_130660_, b -> this.m_7379_()));
    }

    private String getEditBoxInitValue(@Nullable EditBox editBox, String initValue) {
        if (editBox != null) {
            return editBox.m_94155_();
        }
        if (this.createMode) {
            return "";
        }
        return initValue;
    }

    private EditBox addInput(int x, int y, int width, Component title, String value) {
        EditBox box = new EditBox(this.f_96547_, x + 6, y + 8, width - 12, 16, title);
        box.m_94199_(512);
        box.m_94182_(false);
        box.m_94144_(value);
        this.m_7787_((GuiEventListener)box);
        return box;
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.m_280024_(0, 0, this.f_96543_, this.f_96544_, -1072689136, -1072689136);
        graphics.m_280653_(this.f_96547_, (Component)Translations.llmEditorTitle(this.siteDisplayName), this.startX + 200, this.startY + 4, -790560);
        this.renderInputField(graphics, this.siteIdInput, mouseX, mouseY, partialTick);
        this.renderInputField(graphics, this.urlInput, mouseX, mouseY, partialTick);
        this.renderInputField(graphics, this.secretInput, mouseX, mouseY, partialTick);
        this.renderModelArea(graphics, mouseX, mouseY, partialTick);
        super.m_88315_(graphics, mouseX, mouseY, partialTick);
        if (System.currentTimeMillis() - this.tipTimestamp < 2000L) {
            int x = this.startX + 400 - 155;
            int y = this.startY + 230 - 35;
            graphics.m_280653_(this.f_96547_, this.statusMessage, x, y, -34953);
        }
    }

    private void renderInputField(GuiGraphics graphics, EditBox box, int mouseX, int mouseY, float partialTick) {
        int x = box.m_252754_() - 6;
        int y = box.m_252907_() - 6;
        int width = box.m_94210_() + 12;
        int height = box.m_93694_() + 3;
        graphics.m_280614_(this.f_96547_, box.m_6035_(), x + 2, y - 10, -8947849, false);
        graphics.m_280509_(x, y, x + width, y + height, -1441722095);
        box.m_88315_(graphics, mouseX, mouseY, partialTick);
    }

    private void renderModelArea(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int left = (int)this.modelArea.x;
        int top = (int)this.modelArea.y;
        graphics.m_280430_(this.f_96547_, (Component)Translations.MODELS_NAME, left + 2, top - 12, -8947849);
        int visibleCount = this.getVisibleModelCount();
        int maxOffset = Math.max(0, this.modelRows.size() - visibleCount);
        if (this.modelScrollOffset > maxOffset) {
            this.modelScrollOffset = maxOffset;
        }
        graphics.m_280588_(left, top - 2, (int)this.modelArea.right(), (int)this.modelArea.bottom() + 2);
        int startIndex = this.modelScrollOffset;
        int endIndex = Math.min(this.modelRows.size(), startIndex + visibleCount);
        for (int i = startIndex; i < endIndex; ++i) {
            ModelRow row = this.modelRows.get(i);
            int rowY = top + 2 + (i - startIndex) * 22;
            if (row.nameBox == null) continue;
            int rowLeft = (int)this.modelArea.x;
            graphics.m_280509_(rowLeft, rowY - 4, rowLeft + row.nameBox.m_94210_(), rowY + 20 - 4, -1441722095);
            row.nameBox.m_88315_(graphics, mouseX, mouseY, partialTick);
        }
        graphics.m_280618_();
        if (this.modelRows.size() > visibleCount) {
            int trackTop = top - 1;
            int trackHeight = (int)this.modelArea.h - 9;
            int thumbHeight = Math.max(12, visibleCount * trackHeight / this.modelRows.size());
            int scrollRange = Math.max(1, this.modelRows.size() - visibleCount);
            int thumbOffset = (trackHeight - thumbHeight) * this.modelScrollOffset / scrollRange;
            graphics.m_280509_((int)this.modelArea.right() - 4, trackTop + thumbOffset, (int)this.modelArea.right() - 2, trackTop + thumbOffset + thumbHeight, -11141291);
        }
    }

    public boolean m_6050_(double mouseX, double mouseY, double delta) {
        if (this.modelArea.contains(mouseX, mouseY)) {
            int visibleCount = this.getVisibleModelCount();
            int maxOffset = Math.max(0, this.modelRows.size() - visibleCount);
            if (delta < 0.0 && this.modelScrollOffset < maxOffset) {
                ++this.modelScrollOffset;
                this.m_7856_();
                return true;
            }
            if (delta > 0.0 && this.modelScrollOffset > 0) {
                --this.modelScrollOffset;
                this.m_7856_();
                return true;
            }
        }
        return super.m_6050_(mouseX, mouseY, delta);
    }

    public void m_86600_() {
        this.siteIdInput.m_94120_();
        this.urlInput.m_94120_();
        this.secretInput.m_94120_();
        this.modelRows.stream().map(row -> row.nameBox).filter(Objects::nonNull).forEach(EditBox::m_94120_);
        super.m_86600_();
    }

    public boolean m_7043_() {
        return false;
    }

    public AIChatSettingsHubScreen getParentHub() {
        return this.parent;
    }

    public void m_7379_() {
        if (this.f_96541_ != null) {
            this.f_96541_.m_91152_((Screen)this.parent);
        }
    }

    private void saveSite() {
        LLMSite site = this.buildSite();
        if (site == null) {
            return;
        }
        SaveLLMSiteMessage message = this.createMode ? SaveLLMSiteMessage.create(site) : SaveLLMSiteMessage.update(site);
        NetworkHandler.CHANNEL.sendToServer((Object)message);
    }

    private LLMSite buildSite() {
        LLMSite lLMSite = this.sourceSite;
        if (!(lLMSite instanceof LLMOpenAISite)) {
            return null;
        }
        LLMOpenAISite site = (LLMOpenAISite)lLMSite;
        String siteId = StringUtils.trim((String)this.siteIdInput.m_94155_());
        if (StringUtils.isBlank((CharSequence)siteId)) {
            this.showStatus((Component)Translations.SITE_ID_IS_EMPTY);
            return null;
        }
        if (this.createMode && this.parent.hasLLMSite(siteId)) {
            this.showStatus((Component)Translations.SITE_ID_ALREADY_EXISTS);
            return null;
        }
        String url = StringUtils.trim((String)this.urlInput.m_94155_());
        if (StringUtils.isBlank((CharSequence)url)) {
            this.showStatus((Component)Translations.URL_IS_EMPTY);
            return null;
        }
        List<ModelRow> rows = this.modelRows;
        boolean hasModel = rows.stream().anyMatch(row -> StringUtils.isNotBlank((CharSequence)row.name()));
        if (this.createMode && !hasModel) {
            this.showStatus((Component)Translations.MODEL_IS_EMPTY);
            return null;
        }
        String secretKey = this.secretInput.m_94155_();
        ArrayList models = Lists.newArrayList();
        HashSet seen = Sets.newHashSet();
        for (ModelRow row2 : rows) {
            String modelName = row2.name();
            if (StringUtils.isBlank((CharSequence)modelName) || !seen.add(modelName)) continue;
            models.add(new LLMOpenAISite.ModelEntry(modelName, row2.reasoning()));
        }
        return new LLMOpenAISite(siteId, site.icon(), url, site.enabled(), secretKey, site.headers(), models);
    }

    private void createRows() {
        int visibleCount = this.getVisibleModelCount();
        int maxOffset = Math.max(0, this.modelRows.size() - visibleCount);
        if (this.modelScrollOffset > maxOffset) {
            this.modelScrollOffset = maxOffset;
        }
        int startIndex = this.modelScrollOffset;
        int endIndex = Math.min(this.modelRows.size(), startIndex + visibleCount);
        int left = (int)this.modelArea.x;
        int top = (int)this.modelArea.y;
        int right = (int)this.modelArea.right();
        int i = startIndex;
        while (i < endIndex) {
            int rowY = top + 3 + (i - startIndex) * 22;
            int inputWidth = this.supportsReasoning ? 300 : 362;
            ModelRow row = this.modelRows.get(i);
            String preValue = row.name();
            row.nameBox = new EditBox(this.f_96547_, left + 6, rowY + 2, inputWidth - 12, 16, (Component)Component.m_237119_());
            row.nameBox.m_94199_(512);
            row.nameBox.m_94182_(false);
            row.nameBox.m_94144_(preValue);
            this.m_7787_((GuiEventListener)row.nameBox);
            if (this.supportsReasoning) {
                String key = row.reasoning ? "ai.touhou_little_maid.chat.settings.hub.model.reasoning" : "ai.touhou_little_maid.chat.settings.hub.model.normal";
                row.toggleButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(right - 86, rowY - 4, 60, 18, (Component)Component.m_237115_((String)key), b -> {
                    row.reasoning = !row.reasoning;
                    this.m_7856_();
                }));
            } else {
                row.toggleButton = null;
            }
            int index = i++;
            row.deleteButton = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(right - 24, rowY - 4, 18, 18, (Component)Component.m_237113_((String)"\u2715"), b -> {
                this.modelRows.remove(index);
                this.m_7856_();
            }));
        }
    }

    private int getVisibleModelCount() {
        return (int)Math.max(1.0, (this.modelArea.h - 4.0) / 22.0);
    }

    private void showStatus(Component message) {
        this.statusMessage = message;
        this.tipTimestamp = System.currentTimeMillis();
    }

    private static final class ModelRow {
        private final String initialName;
        private boolean reasoning;
        private EditBox nameBox;
        private FlatColorButton toggleButton;
        private FlatColorButton deleteButton;

        private ModelRow(String name, boolean reasoning) {
            this.initialName = name;
            this.reasoning = reasoning;
        }

        private String name() {
            return this.nameBox != null ? this.nameBox.m_94155_() : this.initialName;
        }

        private boolean reasoning() {
            return this.reasoning;
        }
    }
}

