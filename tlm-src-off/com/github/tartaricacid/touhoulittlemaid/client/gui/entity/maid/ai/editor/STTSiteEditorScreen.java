/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.FormattedCharSequence
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor;

import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.FormField;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiteFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsSTTSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.google.common.collect.Lists;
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

public class STTSiteEditorScreen
extends Screen {
    private static final int BASE_WIDTH = 400;
    private static final int BASE_HEIGHT = 230;
    private static final int FIELD_ROW_HEIGHT = 35;
    private final AIChatSettingsSTTSiteScreen parent;
    private final STTSiteFormLayout layout;
    private final String siteDisplayName;
    private final List<FormField> fields = Lists.newArrayList();
    private int startX;
    private int startY;
    private long tipTimestamp = -1L;
    private Component statusMessage = Component.empty();

    public STTSiteEditorScreen(AIChatSettingsSTTSiteScreen parent, STTSite sourceSite) {
        super((Component)Component.literal((String)"STT Site Editor"));
        this.parent = parent;
        this.layout = sourceSite.formLayout();
        String nameKey = sourceSite.getNameKey();
        this.siteDisplayName = I18n.exists((String)nameKey) ? I18n.get((String)nameKey, (Object[])new Object[0]) : sourceSite.id();
        this.initStateFromLayout();
    }

    private void initStateFromLayout() {
        this.fields.clear();
        for (FieldDescriptor desc : this.layout.getFieldDescriptors()) {
            this.fields.add(new FormField(desc.label(), desc.value(), desc.editable(), desc.secret()));
        }
    }

    protected void init() {
        this.fields.forEach(FormField::syncFromBox);
        this.clearWidgets();
        this.startX = (this.width - 400) / 2;
        this.startY = (this.height - 230) / 2;
        int left = this.startX + 12;
        int contentWidth = 376;
        int fieldY = this.startY + 28;
        int fieldMaxSize = this.fields.size();
        boolean isOdd = fieldMaxSize % 2 == 1;
        for (int i = 0; i < fieldMaxSize; ++i) {
            FormField field = this.fields.get(i);
            if (isOdd && i == fieldMaxSize - 1) {
                this.createFieldWidget(field, left, fieldY, contentWidth);
                fieldY += 35;
                continue;
            }
            boolean isLeft = i % 2 == 0;
            int fieldWidth = (contentWidth - 6) / 2;
            this.createFieldWidget(field, left + (isLeft ? 0 : fieldWidth + 6), fieldY, fieldWidth);
            if (isLeft) continue;
            fieldY += 35;
        }
        int bottomY = this.startY + 230 - 24;
        this.addRenderableWidget((GuiEventListener)new FlatColorButton(this.startX + 400 - 200, bottomY, 90, 20, (Component)Translations.SAVE_NAME, b -> this.saveSite()));
        this.addRenderableWidget((GuiEventListener)new FlatColorButton(this.startX + 400 - 102, bottomY, 90, 20, CommonComponents.GUI_BACK, b -> this.onClose()));
    }

    private void createFieldWidget(FormField field, int left, int y, int width) {
        EditBox box = new EditBox(this.font, left + 6, y + 14, width - 12, 16, (Component)field.i18nName());
        box.setMaxLength(512);
        box.setBordered(false);
        box.active = field.editable;
        box.setValue(field.value);
        if (field.secret) {
            box.setFormatter((text, pos) -> FormattedCharSequence.forward((String)"\u00b7".repeat(text.length()), (Style)Style.EMPTY));
        }
        this.addWidget((GuiEventListener)box);
        field.box = box;
    }

    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fillGradient(0, 0, this.width, this.height, -1072689136, -1072689136);
        graphics.drawCenteredString(this.font, (Component)Translations.sttEditorTitle(this.siteDisplayName), this.startX + 200, this.startY + 4, -790560);
        for (FormField field : this.fields) {
            this.renderInputField(graphics, field.box, mouseX, mouseY, partialTick);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
        if (System.currentTimeMillis() - this.tipTimestamp < 2000L) {
            int x = this.startX + 400 - 155;
            int y = this.startY + 230 - 35;
            graphics.drawCenteredString(this.font, this.statusMessage, x, y, -34953);
        }
    }

    private void renderInputField(GuiGraphics graphics, EditBox box, int mouseX, int mouseY, float partialTick) {
        if (box == null) {
            return;
        }
        int x = box.getX() - 6;
        int y = box.getY() - 6;
        int width = box.getWidth() + 12;
        int height = box.getHeight() + 3;
        graphics.drawString(this.font, box.getMessage(), x + 2, y - 12, -8947849, false);
        graphics.fill(x, y, x + width, y + height, -1441722095);
        box.render(graphics, mouseX, mouseY, partialTick);
    }

    public void tick() {
        this.fields.stream().map(f -> f.box).filter(Objects::nonNull).forEach(EditBox::tick);
        super.tick();
    }

    public boolean isPauseScreen() {
        return false;
    }

    public void onClose() {
        if (this.minecraft != null) {
            this.minecraft.setScreen((Screen)this.parent);
        }
    }

    private void saveSite() {
        STTSite site = this.layout.buildSite(this::getFieldValue, this::showStatus);
        if (site == null) {
            return;
        }
        this.parent.saveLocalSTTSite(site);
        this.onClose();
    }

    private String getFieldValue(String label) {
        return this.fields.stream().filter(field -> field.label.equals(label)).findFirst().map(FormField::value).orElse("");
    }

    private void showStatus(Component message) {
        this.statusMessage = message;
        this.tipTimestamp = System.currentTimeMillis();
    }
}

