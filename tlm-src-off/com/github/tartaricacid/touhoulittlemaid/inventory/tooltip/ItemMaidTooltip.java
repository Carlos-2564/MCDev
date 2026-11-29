/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.inventory.tooltip.TooltipComponent
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.tooltip;

import com.github.tartaricacid.touhoulittlemaid.inventory.tooltip.YsmMaidInfo;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public record ItemMaidTooltip(String modelId, String customName, YsmMaidInfo ysmMaidInfo) implements TooltipComponent
{
}

