/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings;

import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTApiType;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsHubScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai.MaidChatDistanceSlider;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.client.sound.record.MicrophoneManager;
import com.github.tartaricacid.touhoulittlemaid.config.GeneralConfig;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class AIChatSettingsSTTConfigScreen
extends AIChatSettingsHubScreen {
    private static final int LABEL_COLOR = -8947849;
    private String[] microphoneNames = new String[0];
    private FlatColorButton enableBtn;
    private FlatColorButton typeBtn;
    private FlatColorButton microphoneBtn;
    private MaidChatDistanceSlider distanceSlider;
    private EditBox proxyInput;

    public AIChatSettingsSTTConfigScreen(@Nullable Screen parent, AIChatSettingsHubScreen.SharedState state, boolean insufficientPermissions) {
        super(parent, state, insufficientPermissions);
    }

    @Override
    protected AIChatSettingsHubScreen.Type getType() {
        return AIChatSettingsHubScreen.Type.STT_CONFIG;
    }

    @Override
    protected void m_7856_() {
        this.syncInputsToState();
        super.m_7856_();
    }

    @Override
    protected void initContent() {
        int x = this.getContentX();
        int width = this.getContentWidth();
        this.enableBtn = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(x, this.getContentY() + 12, 96, 20, (Component)Translations.sttEnable(this.state.sttEnabled), b -> {
            this.state.sttEnabled = !this.state.sttEnabled;
            this.m_7856_();
        }));
        MutableComponent siteName = Component.m_237115_((String)"ai.touhou_little_maid.chat.site.%s.name".formatted(this.state.sttType.getName()));
        this.typeBtn = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(x + 104, this.getContentY() + 12, width - 104, 20, (Component)siteName, b -> {
            STTApiType[] values = STTApiType.values();
            int ordinal = this.state.sttType.ordinal();
            this.state.sttType = values[(ordinal + 1) % values.length];
            this.m_7856_();
        }));
        MutableComponent microphoneName = Component.m_237113_((String)this.normalizeMicrophone(this.state.sttMicrophone));
        this.microphoneBtn = (FlatColorButton)this.m_142416_((GuiEventListener)new FlatColorButton(x, this.getContentY() + 50, width, 20, (Component)microphoneName, b -> {
            this.state.sttMicrophone = this.getNextMicrophone(this.state.sttMicrophone);
            this.m_7856_();
        }));
        this.distanceSlider = new MaidChatDistanceSlider(x, this.getContentY() + 86, width, 20, this.state);
        this.m_142416_((GuiEventListener)this.distanceSlider);
        MutableComponent proxyTitle = Component.m_237115_((String)"config.touhou_little_maid.global_ai.stt_proxy_address");
        this.proxyInput = this.addInput(x, this.getContentY() + 122, width, (Component)proxyTitle, this.state.sttProxyAddress);
    }

    @Override
    protected void addFooterButtons() {
        super.addFooterButtons();
        int x = this.getContentX();
        int y = this.getFooterY();
        this.m_142416_((GuiEventListener)new FlatColorButton(x, y, 80, 20, (Component)Translations.SAVE_NAME, b -> this.saveChanges()));
        this.m_142416_((GuiEventListener)new FlatColorButton(x + 82, y, 80, 20, (Component)Translations.SAVE_QUIT_NAME, b -> {
            this.saveChanges();
            this.m_7379_();
        }));
    }

    private void saveChanges() {
        this.syncInputsToState();
        AIConfig.STT_ENABLED.set((Object)this.state.sttEnabled);
        AIConfig.STT_TYPE.set((Object)this.state.sttType);
        AIConfig.STT_MICROPHONE.set((Object)this.state.sttMicrophone);
        AIConfig.MAID_CAN_CHAT_DISTANCE.set((Object)this.state.maidCanChatDistance);
        AIConfig.STT_PROXY_ADDRESS.set((Object)this.state.sttProxyAddress);
        if (GeneralConfig.CONFIG != null) {
            GeneralConfig.CONFIG.save();
        }
    }

    @Override
    protected void persistTransientState() {
        this.syncInputsToState();
    }

    private void syncInputsToState() {
        this.microphoneNames = MicrophoneManager.getAllMicrophoneName();
        this.state.sttMicrophone = this.normalizeMicrophone(this.state.sttMicrophone);
        if (this.distanceSlider != null) {
            this.state.maidCanChatDistance = this.distanceSlider.getDistanceValue();
        }
        if (this.proxyInput != null) {
            this.state.sttProxyAddress = StringUtils.trimToEmpty((String)this.proxyInput.m_94155_());
        }
    }

    private EditBox addInput(int x, int y, int width, Component title, String value) {
        EditBox box = new EditBox(this.f_96547_, x + 6, y + 8, width - 12, 16, title);
        box.m_94199_(512);
        box.m_94182_(false);
        box.m_94144_(value);
        this.m_7787_((GuiEventListener)box);
        return box;
    }

    public void m_86600_() {
        if (this.proxyInput != null) {
            this.proxyInput.m_94120_();
        }
        super.m_86600_();
    }

    @Override
    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.m_88315_(graphics, mouseX, mouseY, partialTick);
        MutableComponent enable = Component.m_237115_((String)"config.touhou_little_maid.global_ai.stt_enable");
        graphics.m_280614_(this.f_96547_, (Component)enable, this.enableBtn.m_252754_() + 2, this.enableBtn.m_252907_() - 12, -8947849, false);
        MutableComponent type = Component.m_237115_((String)"config.touhou_little_maid.global_ai.stt_type");
        graphics.m_280614_(this.f_96547_, (Component)type, this.typeBtn.m_252754_() + 2, this.typeBtn.m_252907_() - 12, -8947849, false);
        MutableComponent microphone = Component.m_237115_((String)"config.touhou_little_maid.global_ai.stt_microphone");
        graphics.m_280614_(this.f_96547_, (Component)microphone, this.microphoneBtn.m_252754_() + 2, this.microphoneBtn.m_252907_() - 12, -8947849, false);
        MutableComponent distance = Component.m_237115_((String)"config.touhou_little_maid.global_ai.maid_can_chat_distance");
        graphics.m_280614_(this.f_96547_, (Component)distance, this.distanceSlider.m_252754_() + 2, this.distanceSlider.m_252907_() - 12, -8947849, false);
        this.renderInputField(graphics, this.proxyInput, mouseX, mouseY, partialTick);
    }

    private void renderInputField(GuiGraphics graphics, @Nullable EditBox box, int mouseX, int mouseY, float partialTick) {
        if (box == null) {
            return;
        }
        int x = box.m_252754_() - 6;
        int y = box.m_252907_() - 6;
        int width = box.m_94210_() + 12;
        int height = box.m_93694_() + 3;
        graphics.m_280614_(this.f_96547_, box.m_6035_(), x + 2, y - 12, -8947849, false);
        graphics.m_280509_(x, y, x + width, y + height, -1441722095);
        box.m_88315_(graphics, mouseX, mouseY, partialTick);
    }

    private String normalizeMicrophone(String current) {
        if (this.microphoneNames.length == 0) {
            return "";
        }
        for (String microphoneName : this.microphoneNames) {
            if (!microphoneName.equals(current)) continue;
            return microphoneName;
        }
        return this.microphoneNames[0];
    }

    private String getNextMicrophone(String current) {
        if (this.microphoneNames.length == 0) {
            return "";
        }
        String normalized = this.normalizeMicrophone(current);
        for (int i = 0; i < this.microphoneNames.length; ++i) {
            if (!this.microphoneNames[i].equals(normalized)) continue;
            return this.microphoneNames[(i + 1) % this.microphoneNames.length];
        }
        return this.microphoneNames[0];
    }
}

