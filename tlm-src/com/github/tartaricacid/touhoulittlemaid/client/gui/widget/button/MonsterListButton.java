/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.task.AttackTaskConfigGui;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class MonsterListButton
extends Button {
    private static final ResourceLocation ICON = new ResourceLocation("touhou_little_maid", "textures/gui/attack_task_config.png");
    private final AttackTaskConfigGui parents;
    private final ResourceLocation entityId;

    public MonsterListButton(Component entityName, int x, int y, ResourceLocation entityId, AttackTaskConfigGui parents) {
        super(Button.m_253074_((Component)entityName, b -> {}).m_252794_(x, y).m_253046_(164, 13));
        this.parents = parents;
        this.entityId = entityId;
    }

    protected void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float pPartialTick) {
        Minecraft mc = Minecraft.m_91087_();
        RenderSystem.enableDepthTest();
        if (this.deleteClick(mouseX, mouseY)) {
            graphics.m_280163_(ICON, this.m_252754_(), this.m_252907_(), 0.0f, 163.0f, this.f_93618_, this.f_93619_, 256, 256);
        } else if (this.leftClick(mouseX, mouseY) || this.rightClick(mouseX, mouseY)) {
            graphics.m_280163_(ICON, this.m_252754_(), this.m_252907_(), 0.0f, 150.0f, this.f_93618_, this.f_93619_, 256, 256);
        } else {
            graphics.m_280163_(ICON, this.m_252754_(), this.m_252907_(), 0.0f, 137.0f, this.f_93618_, this.f_93619_, 256, 256);
        }
        graphics.m_280614_(mc.f_91062_, this.m_6035_(), this.m_252754_() + 5, this.m_252907_() + 3, 0x444444, false);
        graphics.m_280653_(mc.f_91062_, (Component)this.parents.getAttackGroups().get(this.entityId).getComponent(), this.m_252754_() + 142, this.m_252907_() + 3, 0xFFFFFF);
    }

    public void m_5716_(double mouseX, double mouseY) {
        if (this.deleteClick(mouseX, mouseY)) {
            this.parents.removeMonsterType(this.entityId);
        } else if (this.leftClick(mouseX, mouseY)) {
            this.parents.getAttackGroups().computeIfPresent(this.entityId, (k, monsterType) -> monsterType.getPrevious());
        } else if (this.rightClick(mouseX, mouseY)) {
            this.parents.getAttackGroups().computeIfPresent(this.entityId, (k, monsterType) -> monsterType.getNext());
        }
    }

    private boolean deleteClick(double mouseX, double mouseY) {
        boolean clickY = (double)this.m_252907_() <= mouseY && mouseY <= (double)(this.m_252907_() + this.m_93694_());
        boolean deleteClickX = (double)(this.m_252754_() + 107) <= mouseX && mouseX <= (double)(this.m_252754_() + 120);
        return clickY && deleteClickX;
    }

    private boolean leftClick(double mouseX, double mouseY) {
        boolean clickY = (double)this.m_252907_() <= mouseY && mouseY <= (double)(this.m_252907_() + this.m_93694_());
        boolean leftClickX = (double)(this.m_252754_() + 120) <= mouseX && mouseX <= (double)(this.m_252754_() + 130);
        return clickY && leftClickX;
    }

    private boolean rightClick(double mouseX, double mouseY) {
        boolean clickY = (double)this.m_252907_() <= mouseY && mouseY <= (double)(this.m_252907_() + this.m_93694_());
        boolean rightClickX = (double)(this.m_252754_() + 154) <= mouseX && mouseX <= (double)(this.m_252754_() + 164);
        return clickY && rightClickX;
    }
}

