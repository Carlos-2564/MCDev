/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.github.tartaricacid.touhoulittlemaid.entity.chatbubble;

import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.IChatBubbleRenderer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public interface IChatBubbleData {
    public static final ResourceLocation TYPE_1 = new ResourceLocation("touhou_little_maid", "textures/entity/chat_bubble/type1.png");
    public static final ResourceLocation TYPE_2 = new ResourceLocation("touhou_little_maid", "textures/entity/chat_bubble/type2.png");
    public static final int DEFAULT_EXIST_TICK = 300;
    public static final int DEFAULT_PRIORITY = 0;

    public int existTick();

    public ResourceLocation id();

    default public int priority() {
        return 0;
    }

    @OnlyIn(value=Dist.CLIENT)
    public IChatBubbleRenderer getRenderer(IChatBubbleRenderer.Position var1);

    public static interface ChatSerializer {
        public IChatBubbleData readFromBuff(FriendlyByteBuf var1);

        public void writeToBuff(FriendlyByteBuf var1, IChatBubbleData var2);
    }
}

