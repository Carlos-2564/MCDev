/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.shedaniel.math.Point
 *  me.shedaniel.math.Rectangle
 *  me.shedaniel.rei.api.client.gui.Renderer
 *  me.shedaniel.rei.api.client.gui.widgets.Widget
 *  me.shedaniel.rei.api.client.gui.widgets.Widgets
 *  me.shedaniel.rei.api.client.registry.display.DisplayCategory
 *  me.shedaniel.rei.api.common.category.CategoryIdentifier
 *  me.shedaniel.rei.api.common.entry.EntryIngredient
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.compat.rei.altar;

import com.github.tartaricacid.touhoulittlemaid.compat.rei.MaidREIClientPlugin;
import com.github.tartaricacid.touhoulittlemaid.compat.rei.altar.ReiAltarRecipeDisplay;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class ReiAltarRecipeCategory
implements DisplayCategory<ReiAltarRecipeDisplay> {
    private static final MutableComponent TITLE = Component.m_237115_((String)"jei.touhou_little_maid.altar_craft.title");
    private static final ResourceLocation ALTAR_ICON = new ResourceLocation("touhou_little_maid", "textures/gui/altar_icon.png");
    private static final ResourceLocation POWER_ICON = new ResourceLocation("touhou_little_maid", "textures/entity/power_point.png");
    private final Renderer icon = (graphics, bounds, mouseX, mouseY, delta) -> graphics.m_280163_(ALTAR_ICON, bounds.x, bounds.y, 0.0f, 0.0f, 16, 16, 16, 16);

    public CategoryIdentifier<? extends ReiAltarRecipeDisplay> getCategoryIdentifier() {
        return MaidREIClientPlugin.ALTAR;
    }

    public Component getTitle() {
        return TITLE;
    }

    public Renderer getIcon() {
        return this.icon;
    }

    public int getDisplayHeight() {
        return 125;
    }

    public int getDisplayWidth(ReiAltarRecipeDisplay display) {
        return 160;
    }

    public List<Widget> setupDisplay(ReiAltarRecipeDisplay display, Rectangle bounds) {
        int darkGray = 0x555555;
        Font font = Minecraft.m_91087_().f_91062_;
        String result = I18n.m_118938_((String)"jei.touhou_little_maid.altar_craft.result", (Object[])new Object[]{I18n.m_118938_((String)display.getLangKey(), (Object[])new Object[0])});
        int startX = bounds.x;
        int startY = bounds.y + 5;
        ArrayList<Widget> widgets = new ArrayList<Widget>();
        widgets.add((Widget)Widgets.createRecipeBase((Rectangle)bounds));
        widgets.add((Widget)Widgets.createSlot((Point)new Point(startX + 40, startY + 35)).entries((Collection)this.getInput(display.getInputEntries(), 0)).markInput());
        widgets.add((Widget)Widgets.createSlot((Point)new Point(startX + 40, startY + 55)).entries((Collection)this.getInput(display.getInputEntries(), 1)).markInput());
        widgets.add((Widget)Widgets.createSlot((Point)new Point(startX + 60, startY + 15)).entries((Collection)this.getInput(display.getInputEntries(), 2)).markInput());
        widgets.add((Widget)Widgets.createSlot((Point)new Point(startX + 80, startY + 15)).entries((Collection)this.getInput(display.getInputEntries(), 3)).markInput());
        widgets.add((Widget)Widgets.createSlot((Point)new Point(startX + 100, startY + 35)).entries((Collection)this.getInput(display.getInputEntries(), 4)).markInput());
        widgets.add((Widget)Widgets.createSlot((Point)new Point(startX + 100, startY + 55)).entries((Collection)this.getInput(display.getInputEntries(), 5)).markInput());
        widgets.add((Widget)Widgets.createSlot((Point)new Point(startX + 140 - 5, startY + 5)).entries((Collection)display.getOutputEntries().get(0)).markOutput());
        widgets.add(Widgets.createTexturedWidget((ResourceLocation)POWER_ICON, (int)(startX + 72), (int)(startY + 38), (float)32.0f, (float)0.0f, (int)16, (int)16, (int)64, (int)64));
        widgets.add((Widget)Widgets.withTranslate((Widget)Widgets.createDrawableWidget((guiGraphics, mouseX, mouseY, v) -> guiGraphics.m_280056_(font, result, 0, 0, darkGray, false)), (double)(startX + (int)((float)(bounds.getWidth() - font.m_92895_(result)) / 2.0f)), (double)(startY + 85), (double)0.0));
        widgets.add((Widget)Widgets.withTranslate((Widget)Widgets.createDrawableWidget((guiGraphics, mouseX, mouseY, v) -> guiGraphics.m_280056_(font, String.format("\u00d7%.2f", Float.valueOf(display.getPowerCost())), 0, 0, darkGray, false)), (double)(startX + 65), (double)(startY + 55), (double)0.0));
        return widgets;
    }

    private EntryIngredient getInput(List<EntryIngredient> inputs, int index) {
        if (index < inputs.size()) {
            return inputs.get(index);
        }
        return EntryIngredient.empty();
    }
}

