/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.item;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SendNameTagMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.lang3.StringUtils;

public class NameTagGui
extends Screen {
    private static final ResourceLocation TEXTURES = new ResourceLocation("textures/gui/container/beacon.png");
    private final EntityMaid maid;
    private EditBox textField;
    private Button alwaysShowButton;
    private boolean alwaysShow = false;

    public NameTagGui(EntityMaid maid) {
        super((Component)Component.m_237119_());
        this.maid = maid;
    }

    protected void m_7856_() {
        this.m_169413_();
        int middleX = this.f_96543_ / 2;
        int middleY = this.f_96544_ / 2;
        this.textField = new EditBox(this.getMinecraft().f_91062_, middleX - 99, middleY - 26, 176, 20, (Component)Component.m_237115_((String)"gui.touhou_little_maid.name_tag.edit_box"));
        this.m_7787_((GuiEventListener)this.textField);
        this.m_264313_((GuiEventListener)this.textField);
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)Component.m_237115_((String)"gui.done"), this::sendDoneMessage).m_252794_(middleX - 100, middleY).m_253046_(98, 20).m_253136_());
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)Component.m_237115_((String)"gui.cancel"), b -> this.m_7379_()).m_252794_(middleX + 2, middleY).m_253046_(98, 20).m_253136_());
        this.alwaysShowButton = Button.m_253074_((Component)Component.m_237119_(), b -> {
            this.alwaysShow = !this.alwaysShow;
        }).m_252794_(middleX + 80, middleY - 26).m_253046_(20, 20).m_253136_();
        this.m_142416_((GuiEventListener)this.alwaysShowButton);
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
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
        graphics.m_280218_(TEXTURES, middleX + 80, middleY - 26, this.alwaysShow ? 88 : 110, 220, 20, 20);
        if (this.alwaysShowButton.m_274382_()) {
            graphics.m_280557_(this.f_96547_, (Component)Component.m_237115_((String)"gui.touhou_little_maid.tag.always_show"), mouseX, mouseY);
        }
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
            NetworkHandler.CHANNEL.sendToServer((Object)new SendNameTagMessage(this.maid.m_19879_(), this.textField.m_94155_(), this.alwaysShow));
        }
        this.m_7379_();
    }
}

