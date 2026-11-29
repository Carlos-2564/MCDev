/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.item;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ServantBellSetMessage;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.apache.commons.lang3.StringUtils;

public class ServantBellSetScreen
extends Screen {
    private final int maidId;
    private final UUID maidUuid;
    private EditBox textField;

    public ServantBellSetScreen(EntityMaid maid) {
        super((Component)Component.m_237119_());
        this.maidId = maid.m_19879_();
        this.maidUuid = maid.m_20148_();
    }

    protected void m_7856_() {
        this.m_169413_();
        int middleX = this.f_96543_ / 2;
        int middleY = this.f_96544_ / 2;
        this.textField = new EditBox(this.getMinecraft().f_91062_, middleX - 99, middleY - 26, 200, 20, (Component)Component.m_237115_((String)"gui.touhou_little_maid.servant_bell.edit_box"));
        this.m_7787_((GuiEventListener)this.textField);
        this.m_264313_((GuiEventListener)this.textField);
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)Component.m_237115_((String)"gui.done"), this::sendDoneMessage).m_252794_(middleX - 100, middleY + 10).m_253046_(98, 20).m_253136_());
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)Component.m_237115_((String)"gui.cancel"), b -> this.m_7379_()).m_252794_(middleX + 4, middleY + 10).m_253046_(98, 20).m_253136_());
    }

    public void m_6574_(Minecraft minecraft, int width, int height) {
        String value = this.textField.m_94155_();
        super.m_6574_(minecraft, width, height);
        this.textField.m_94144_(value);
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        int middleX = this.f_96543_ / 2;
        int middleY = this.f_96544_ / 2;
        this.m_280273_(graphics);
        this.textField.m_88315_(graphics, mouseX, mouseY, partialTicks);
        if (this.textField.m_94155_().isEmpty()) {
            graphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.touhou_little_maid.servant_bell.edit_box").m_130940_(ChatFormatting.ITALIC), middleX - 94, middleY - 20, ChatFormatting.DARK_GRAY.m_126665_().intValue(), false);
        }
        graphics.m_280653_(this.f_96547_, (Component)Component.m_237110_((String)"tooltips.touhou_little_maid.servant_bell.uuid", (Object[])new Object[]{this.maidUuid.toString()}), middleX, middleY - 50, 0xFFFFFF);
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
    }

    public void m_86600_() {
        this.textField.m_94120_();
    }

    public boolean m_6375_(double mouseX, double mouseY, int button) {
        if (this.textField.m_6375_(mouseX, mouseY, button)) {
            this.m_7522_((GuiEventListener)this.textField);
            return true;
        }
        return super.m_6375_(mouseX, mouseY, button);
    }

    protected void m_6697_(String text, boolean overwrite) {
        if (overwrite) {
            this.textField.m_94144_(text);
        } else {
            this.textField.m_94164_(text);
        }
    }

    private void sendDoneMessage(Button button) {
        if (StringUtils.isNotBlank((CharSequence)this.textField.m_94155_())) {
            NetworkHandler.CHANNEL.sendToServer((Object)new ServantBellSetMessage(this.maidId, this.textField.m_94155_()));
        }
        this.m_7379_();
    }
}

