/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.emi.emi.api.recipe.EmiRecipe
 *  dev.emi.emi.api.recipe.EmiRecipeCategory
 *  dev.emi.emi.api.render.EmiTexture
 *  dev.emi.emi.api.stack.EmiIngredient
 *  dev.emi.emi.api.stack.EmiStack
 *  dev.emi.emi.api.widget.WidgetHolder
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.compat.emi.altar;

import com.github.tartaricacid.touhoulittlemaid.compat.emi.MaidEmiPlugin;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class EmiAltarRecipe
implements EmiRecipe {
    private static final EmiTexture POWER_ICON = new EmiTexture(new ResourceLocation("touhou_little_maid", "textures/entity/power_point.png"), 32, 0, 16, 16, 16, 16, 64, 64);
    private final ResourceLocation id;
    private final List<EmiStack> outputs;
    private final List<EmiIngredient> inputs;
    private final float powerCost;
    private final String langKey;

    public EmiAltarRecipe(ResourceLocation id, List<EmiIngredient> inputs, List<EmiStack> outputs, float powerCost, String langKey) {
        this.id = id;
        this.inputs = inputs;
        this.outputs = outputs;
        this.powerCost = powerCost;
        this.langKey = langKey;
    }

    public EmiRecipeCategory getCategory() {
        return MaidEmiPlugin.ALTAR;
    }

    @Nullable
    public ResourceLocation getId() {
        return this.id;
    }

    public List<EmiIngredient> getInputs() {
        return this.inputs;
    }

    public List<EmiStack> getOutputs() {
        return this.outputs;
    }

    public int getDisplayWidth() {
        return 160;
    }

    public int getDisplayHeight() {
        return 125;
    }

    public boolean supportsRecipeTree() {
        return true;
    }

    public void addWidgets(WidgetHolder widgets) {
        int darkGray = 0x555555;
        Font font = Minecraft.m_91087_().f_91062_;
        String result = I18n.m_118938_((String)"jei.touhou_little_maid.altar_craft.result", (Object[])new Object[]{I18n.m_118938_((String)this.langKey, (Object[])new Object[0])});
        widgets.addSlot(this.getInput(this.inputs, 0), 40, 35);
        widgets.addSlot(this.getInput(this.inputs, 1), 40, 55);
        widgets.addSlot(this.getInput(this.inputs, 2), 60, 15);
        widgets.addSlot(this.getInput(this.inputs, 3), 80, 15);
        widgets.addSlot(this.getInput(this.inputs, 4), 100, 35);
        widgets.addSlot(this.getInput(this.inputs, 5), 100, 55);
        widgets.addSlot((EmiIngredient)this.outputs.get(0), 140, 5);
        widgets.addTexture(POWER_ICON, 72, 38);
        widgets.addText((Component)Component.m_237113_((String)result), (int)((float)(widgets.getWidth() - font.m_92895_(result)) / 2.0f), 85, darkGray, false);
        widgets.addText((Component)Component.m_237113_((String)String.format("\u00d7%.2f", Float.valueOf(this.powerCost))), 65, 55, darkGray, false);
    }

    private EmiIngredient getInput(List<EmiIngredient> inputs, int index) {
        if (index < inputs.size()) {
            return inputs.get(index);
        }
        return EmiStack.EMPTY;
    }
}

