/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.implement;

import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.IChatBubbleRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.implement.WaitingChatBubbleRenderer;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.IChatBubbleData;
import javax.annotation.Nullable;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class WaitingChatBubbleData
implements IChatBubbleData {
    public static final ResourceLocation ID = new ResourceLocation("touhou_little_maid", "waiting");
    private final int existTick;
    private final ResourceLocation bg;
    private final int priority;
    private final Component text;
    @Nullable
    private final Component secondaryText;
    private final ResourceLocation icon;
    @OnlyIn(value=Dist.CLIENT)
    private IChatBubbleRenderer renderer;

    private WaitingChatBubbleData(int existTick, ResourceLocation bg, int priority, Component text, @Nullable Component secondaryText, ResourceLocation icon) {
        this.existTick = existTick;
        this.bg = bg;
        this.priority = priority;
        this.text = text;
        this.secondaryText = secondaryText;
        this.icon = icon;
    }

    public static WaitingChatBubbleData create(int existTick, ResourceLocation bg, int priority, Component text, ResourceLocation icon) {
        return new WaitingChatBubbleData(existTick, bg, priority, text, null, icon);
    }

    public static WaitingChatBubbleData create(int existTick, ResourceLocation bg, int priority, Component text, @Nullable Component secondaryText, ResourceLocation icon) {
        return new WaitingChatBubbleData(existTick, bg, priority, text, secondaryText, icon);
    }

    public static WaitingChatBubbleData create(Component text, ResourceLocation icon) {
        return new WaitingChatBubbleData(300, TYPE_2, 0, text, null, icon);
    }

    public static WaitingChatBubbleData create(Component text, @Nullable Component secondaryText, ResourceLocation icon) {
        return new WaitingChatBubbleData(300, TYPE_2, 0, text, secondaryText, icon);
    }

    @Override
    public int existTick() {
        return this.existTick;
    }

    @Override
    public ResourceLocation id() {
        return ID;
    }

    @Override
    public int priority() {
        return this.priority;
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public IChatBubbleRenderer getRenderer(IChatBubbleRenderer.Position position) {
        if (this.renderer == null) {
            this.renderer = new WaitingChatBubbleRenderer(this.bg, this.text, this.secondaryText, this.icon);
        }
        return this.renderer;
    }

    @Nullable
    public Component getSecondaryText() {
        return this.secondaryText;
    }

    public static class WaitingChatSerializer
    implements IChatBubbleData.ChatSerializer {
        @Override
        public IChatBubbleData readFromBuff(FriendlyByteBuf buf) {
            ResourceLocation bg = buf.readResourceLocation();
            Component text = buf.readComponent();
            Component secondaryText = null;
            if (buf.readBoolean()) {
                secondaryText = buf.readComponent();
            }
            return new WaitingChatBubbleData(300, bg, 0, text, secondaryText, buf.readResourceLocation());
        }

        @Override
        public void writeToBuff(FriendlyByteBuf buf, IChatBubbleData data) {
            WaitingChatBubbleData textChat = (WaitingChatBubbleData)data;
            buf.writeResourceLocation(textChat.bg);
            buf.writeComponent(textChat.text);
            buf.writeBoolean(textChat.secondaryText != null);
            if (textChat.secondaryText != null) {
                buf.writeComponent(textChat.secondaryText);
            }
            buf.writeResourceLocation(textChat.icon);
        }
    }
}

