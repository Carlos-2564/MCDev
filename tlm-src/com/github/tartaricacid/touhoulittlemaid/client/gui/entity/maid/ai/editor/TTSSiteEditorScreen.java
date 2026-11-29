/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.Renderable
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.FormattedCharSequence
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor;

import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.FormField;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsHubScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsTTSSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SaveTTSSiteMessage;
import com.github.tartaricacid.touhoulittlemaid.util.Rectangle;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import org.apache.commons.lang3.StringUtils;

public class TTSSiteEditorScreen
extends Screen {
    private static final int LABEL_COLOR = -8947849;
    private static final int BASE_WIDTH = 400;
    private static final int BASE_HEIGHT = 230;
    private static final int FIELD_ROW_HEIGHT = 35;
    private static final int MODEL_ROW_HEIGHT = 22;
    private final AIChatSettingsTTSSiteScreen parent;
    private final TTSSiteFormLayout layout;
    private final String siteDisplayName;
    private final List<FormField> fields = Lists.newArrayList();
    private final List<ModelRow> modelRows = Lists.newArrayList();
    private int startX;
    private int startY;
    private Rectangle modelArea;
    private int modelScrollOffset;
    private long tipTimestamp = -1L;
    private Component statusMessage = Component.m_237119_();

    public TTSSiteEditorScreen(AIChatSettingsTTSSiteScreen parent, TTSSite sourceSite) {
        super((Component)Component.m_237113_((String)"TTS Site Editor"));
        this.parent = parent;
        this.layout = sourceSite.formLayout();
        String nameKey = sourceSite.getNameKey();
        this.siteDisplayName = I18n.m_118936_((String)nameKey) ? I18n.m_118938_((String)nameKey, (Object[])new Object[0]) : sourceSite.id();
        this.initStateFromLayout();
    }

    private void initStateFromLayout() {
        this.fields.clear();
        this.modelRows.clear();
        for (FieldDescriptor desc : this.layout.getFieldDescriptors()) {
            this.fields.add(new FormField(desc.label(), desc.value(), desc.editable(), desc.secret()));
        }
        if (this.layout.supportsModelRows()) {
            Map<String, String> initialModels = this.layout.getInitialModels();
            initialModels.forEach((id, name) -> this.modelRows.add(new ModelRow((String)id, (String)name)));
        }
    }

    public <T extends GuiEventListener & Renderable> T m_142416_(T pWidget) {
        return (T)super.m_142416_(pWidget);
    }

    protected void m_7856_() {
        this.fields.forEach(FormField::syncFromBox);
        this.modelRows.forEach(ModelRow::syncFromBox);
        this.m_169413_();
        this.startX = (this.f_96543_ - 400) / 2;
        this.startY = (this.f_96544_ - 230) / 2;
        int left = this.startX + 12;
        int contentWidth = 376;
        int bottomY = this.startY + 230 - 24;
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
        fieldY += this.layout.extraInit(left, fieldY, contentWidth, this);
        if (this.layout.supportsModelRows()) {
            int modelTop = fieldY + 14;
            int modelBottom = this.startY + 230 - 48;
            this.modelArea = new Rectangle(left, modelTop, contentWidth, modelBottom - modelTop);
            this.createModelRows(left, contentWidth);
            this.m_142416_(new FlatColorButton(left, bottomY, 96, 20, (Component)Translations.ADD_MODEL_NAME, b -> {
                this.modelRows.add(new ModelRow("", ""));
                int visibleCount = this.getVisibleModelCount();
                this.modelScrollOffset = Math.max(0, this.modelRows.size() - visibleCount);
                this.m_7856_();
            }));
        }
        this.m_142416_(new FlatColorButton(this.startX + 400 - 200, bottomY, 90, 20, (Component)Translations.SAVE_NAME, b -> this.saveSite()));
        this.m_142416_(new FlatColorButton(this.startX + 400 - 102, bottomY, 90, 20, CommonComponents.f_130660_, b -> this.m_7379_()));
    }

    private void createFieldWidget(FormField field, int left, int y, int width) {
        EditBox box = new EditBox(this.f_96547_, left + 6, y + 14, width - 12, 16, (Component)field.i18nName());
        box.m_94199_(512);
        box.m_94182_(false);
        box.f_93623_ = field.editable;
        box.m_94144_(field.value);
        if (field.secret) {
            box.m_94149_((text, pos) -> FormattedCharSequence.m_13714_((String)"\u00b7".repeat(text.length()), (Style)Style.f_131099_));
        }
        this.m_7787_((GuiEventListener)box);
        field.box = box;
    }

    private void createModelRows(int left, int contentWidth) {
        int visibleCount = this.getVisibleModelCount();
        int maxOffset = Math.max(0, this.modelRows.size() - visibleCount);
        if (this.modelScrollOffset > maxOffset) {
            this.modelScrollOffset = maxOffset;
        }
        int top = (int)this.modelArea.y;
        int gap = 6;
        int inputWidth = contentWidth - 18 - gap;
        int idWidth = (inputWidth - gap) * 2 / 3;
        int nameWidth = inputWidth - gap - idWidth;
        int startIndex = this.modelScrollOffset;
        int endIndex = Math.min(this.modelRows.size(), startIndex + visibleCount);
        int i = startIndex;
        while (i < endIndex) {
            int rowY = top + 2 + (i - startIndex) * 22;
            ModelRow row = this.modelRows.get(i);
            String preId = row.id();
            String preName = row.name();
            row.idBox = new EditBox(this.f_96547_, left + 6, rowY + 2, idWidth, 16, (Component)Component.m_237113_((String)"Model Id"));
            row.idBox.m_94199_(512);
            row.idBox.m_94182_(false);
            row.idBox.m_94144_(preId);
            this.m_7787_((GuiEventListener)row.idBox);
            row.nameBox = new EditBox(this.f_96547_, left + 16 + idWidth + gap, rowY + 2, nameWidth - 26, 16, (Component)Component.m_237113_((String)"Display Name"));
            row.nameBox.m_94199_(512);
            row.nameBox.m_94182_(false);
            row.nameBox.m_94144_(preName);
            this.m_7787_((GuiEventListener)row.nameBox);
            int index = i++;
            this.m_142416_(new FlatColorButton(left - 6 + inputWidth + gap, rowY - 4, 18, 18, (Component)Component.m_237113_((String)"\u2715"), b -> {
                this.modelRows.remove(index);
                this.m_7856_();
            }));
        }
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.m_280024_(0, 0, this.f_96543_, this.f_96544_, -1072689136, -1072689136);
        graphics.m_280653_(this.f_96547_, (Component)Translations.ttsEditorTitle(this.siteDisplayName), this.startX + 200, this.startY + 4, -790560);
        for (FormField field : this.fields) {
            this.renderInputField(graphics, field.box, mouseX, mouseY, partialTick);
        }
        if (this.modelArea != null) {
            this.renderModelArea(graphics, mouseX, mouseY, partialTick);
        }
        super.m_88315_(graphics, mouseX, mouseY, partialTick);
        if (System.currentTimeMillis() - this.tipTimestamp < 2000L) {
            int x = this.startX + 400 - 155;
            int y = this.startY + 230 - 35;
            graphics.m_280653_(this.f_96547_, this.statusMessage, x, y, -5395027);
        }
    }

    private void renderInputField(GuiGraphics graphics, EditBox box, int mouseX, int mouseY, float partialTick) {
        if (box == null) {
            return;
        }
        int x = box.m_252754_() - 6;
        int y = box.m_252907_() - 6;
        int width = box.m_5711_() + 12;
        int height = box.m_93694_() + 3;
        graphics.m_280614_(this.f_96547_, box.m_6035_(), x + 2, y - 12, -8947849, false);
        graphics.m_280509_(x, y, x + width, y + height, -1441722095);
        box.m_88315_(graphics, mouseX, mouseY, partialTick);
    }

    private void renderModelArea(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int left = (int)this.modelArea.x;
        int top = (int)this.modelArea.y;
        graphics.m_280614_(this.f_96547_, (Component)this.layout.modelsTitle(), left + 2, top - 14, -8947849, false);
        int visibleCount = this.getVisibleModelCount();
        int startIndex = this.modelScrollOffset;
        int endIndex = Math.min(this.modelRows.size(), startIndex + visibleCount);
        graphics.m_280588_(left, top - 2, (int)this.modelArea.right(), (int)this.modelArea.bottom() + 2);
        for (int i = startIndex; i < endIndex; ++i) {
            ModelRow row = this.modelRows.get(i);
            if (row.idBox == null || row.nameBox == null) continue;
            graphics.m_280509_(row.idBox.m_252754_() - 6, row.idBox.m_252907_() - 6, row.idBox.m_252754_() + row.idBox.m_94210_() + 8, row.idBox.m_252907_() + row.idBox.m_93694_() - 3, -1441722095);
            graphics.m_280509_(row.nameBox.m_252754_() - 6, row.nameBox.m_252907_() - 6, row.nameBox.m_252754_() + row.nameBox.m_94210_() + 8, row.nameBox.m_252907_() + row.nameBox.m_93694_() - 3, -1441722095);
            row.idBox.m_88315_(graphics, mouseX, mouseY, partialTick);
            row.nameBox.m_88315_(graphics, mouseX, mouseY, partialTick);
        }
        graphics.m_280618_();
        if (this.modelRows.size() > visibleCount) {
            int trackTop = top - 2;
            int trackHeight = (int)this.modelArea.h - 8;
            int thumbHeight = Math.max(12, visibleCount * trackHeight / this.modelRows.size());
            int scrollRange = Math.max(1, this.modelRows.size() - visibleCount);
            int thumbOffset = (trackHeight - thumbHeight) * this.modelScrollOffset / scrollRange;
            graphics.m_280509_((int)this.modelArea.right() - 4, trackTop + thumbOffset, (int)this.modelArea.right() - 2, trackTop + thumbOffset + thumbHeight, -11141291);
        }
    }

    public boolean m_6050_(double mouseX, double mouseY, double delta) {
        if (this.modelArea != null && this.modelArea.contains(mouseX, mouseY)) {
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
        this.fields.stream().map(field -> field.box).filter(Objects::nonNull).forEach(EditBox::m_94120_);
        this.modelRows.stream().map(row -> row.idBox).filter(Objects::nonNull).forEach(EditBox::m_94120_);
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

    private int getVisibleModelCount() {
        return Math.max(1, (int)((this.modelArea.h - 4.0) / 22.0));
    }

    private void saveSite() {
        Map<String, String> models = this.buildModels();
        TTSSite site = this.layout.buildSite(this::getFieldValue, models, this::showStatus);
        if (site == null) {
            return;
        }
        NetworkHandler.CHANNEL.sendToServer((Object)SaveTTSSiteMessage.update(site));
    }

    private Map<String, String> buildModels() {
        LinkedHashMap models = Maps.newLinkedHashMap();
        for (ModelRow row : this.modelRows) {
            String id = StringUtils.trimToEmpty((String)row.id());
            String name = StringUtils.trimToEmpty((String)row.name());
            if (StringUtils.isBlank((CharSequence)id) || StringUtils.isBlank((CharSequence)name) || models.containsKey(id)) continue;
            models.put(id, name);
        }
        return models;
    }

    private String getFieldValue(String label) {
        return this.fields.stream().filter(field -> field.label.equals(label)).findFirst().map(FormField::value).orElse("");
    }

    private void showStatus(Component message) {
        this.statusMessage = message;
        this.tipTimestamp = System.currentTimeMillis();
    }

    private static final class ModelRow {
        private String id;
        private String name;
        private EditBox idBox;
        private EditBox nameBox;

        private ModelRow(String id, String name) {
            this.id = id;
            this.name = name;
        }

        private void syncFromBox() {
            if (this.idBox != null) {
                this.id = this.idBox.m_94155_();
            }
            if (this.nameBox != null) {
                this.name = this.nameBox.m_94155_();
            }
        }

        private String id() {
            return this.idBox != null ? this.idBox.m_94155_() : this.id;
        }

        private String name() {
            return this.nameBox != null ? this.nameBox.m_94155_() : this.name;
        }
    }
}

