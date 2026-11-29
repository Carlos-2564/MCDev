/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.jei.altar;

import java.util.List;
import net.minecraft.world.item.ItemStack;

public class AltarRecipeWrapper {
    private final List<List<ItemStack>> inputs;
    private final ItemStack output;
    private final float powerCost;
    private final String langKey;

    AltarRecipeWrapper(List<List<ItemStack>> inputs, ItemStack output, float powerCost, String langKey) {
        this.inputs = inputs;
        this.output = output;
        this.powerCost = powerCost;
        this.langKey = langKey;
    }

    public List<List<ItemStack>> getInputs() {
        return this.inputs;
    }

    public ItemStack getOutput() {
        return this.output;
    }

    public float getPowerCost() {
        return this.powerCost;
    }

    public String getLangKey() {
        return this.langKey;
    }
}

