/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.Util
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Renderable
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.ConfirmScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.resources.DefaultPlayerSkin
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.FormattedCharSequence
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.UserPromptContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.response.ResponseChat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.Role;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.ToolCall;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.AIChatScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.HistoryChatWidget;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.ClearMaidAIDataMessage;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.stream.Collectors;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class HistoryAIChatScreen
extends Screen {
    private static final MutableComponent HISTORY_TITLE = Component.m_237115_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.history_chat.title");
    private static final MutableComponent HISTORY_EMPTY = Component.m_237115_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.history_chat_is_empty");
    private static final MutableComponent SUMMARY_TITLE = Component.m_237115_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.history_chat.summary_title");
    private static final MutableComponent SUMMARY_EMPTY = Component.m_237115_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.history_chat.summary_empty");
    private static final int CHAT_TEXT_WIDTH = 140;
    private static final int TOOL_TEXT_WIDTH = 180;
    private static final int SUMMARY_WIDTH = 120;
    private static final float SUMMARY_TEXT_SCALE = 0.5f;
    private static final int SUMMARY_TOP = 24;
    private static final int RIGHT_COLUMN_BOTTOM_MARGIN = 24;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_GAP = 6;
    private static final int SUMMARY_BUTTON_GAP = 12;
    private static final int SUMMARY_MIN_HEIGHT = 48;
    private final EntityMaid maid;
    @Nullable
    private final Screen parent;
    private final ResourceLocation playerSkin;
    private final List<LLMMessage> history = Lists.newArrayList();
    private final List<Renderable> historyWidgets = Lists.newArrayList();
    private String summaryText = "";
    private double scroll = 0.0;
    private int maxHeight = 0;
    private int posX = 0;
    private int summaryTop = 0;
    private int summaryBottom = 0;
    private int historyTop = 0;
    private int historyBottom = 0;
    @Nullable
    private List<String> linesCache = null;

    public HistoryAIChatScreen(EntityMaid maid) {
        this(null, maid);
    }

    public HistoryAIChatScreen(@Nullable Screen parent, EntityMaid maid) {
        super((Component)Component.m_237113_((String)"Maid History AI Chat Screen"));
        this.parent = parent;
        this.maid = maid;
        this.playerSkin = this.getPlayerSkin();
        this.summaryText = maid.getAiChatManager().getCompressedSummary();
        this.transformMessage();
    }

    protected void m_7856_() {
        this.m_169413_();
        this.historyWidgets.clear();
        this.linesCache = null;
        this.posX = this.f_96543_ / 2 - 75;
        this.summaryTop = 24;
        this.summaryBottom = this.summaryTop + this.getSummaryPanelHeight();
        this.historyTop = 24;
        this.historyBottom = this.f_96544_ - 5;
        this.maxHeight = this.historyTop;
        for (LLMMessage message : this.history) {
            int lineHeight = this.addHistoryWidget(message, this.posX);
            this.maxHeight += lineHeight + 5;
        }
        this.addButtons();
        int visibleHeight = this.historyBottom - this.historyTop;
        int contentHeight = Math.max(0, this.maxHeight - this.historyTop);
        if (contentHeight < visibleHeight) {
            this.scroll = (double)(visibleHeight - contentHeight) / 2.0;
        } else {
            double topMax = this.historyTop;
            double bottomMax = this.historyBottom;
            double scrollBottom = this.scroll + (double)this.maxHeight;
            if (this.scroll > topMax) {
                this.scroll = topMax;
            }
            if (bottomMax > scrollBottom) {
                this.scroll = bottomMax - (double)this.maxHeight;
            }
        }
    }

    private void addButtons() {
        MutableComponent clearName = Component.m_237115_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.clear_history_chat");
        MutableComponent clearMsg = Component.m_237115_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.clear_history_chat.confirm");
        this.m_142416_((GuiEventListener)new FlatColorButton(this.getRightColumnLeft(), this.getClearButtonY(), 120, 20, (Component)clearName, button -> this.getMinecraft().m_91152_((Screen)new ConfirmScreen(yes -> {
            if (yes) {
                this.history.clear();
                this.historyWidgets.clear();
                this.summaryText = "";
                this.maid.getAiChatManager().clearAllChatMemory();
                NetworkHandler.CHANNEL.sendToServer((Object)new ClearMaidAIDataMessage(this.maid.m_19879_()));
                this.m_7856_();
            }
            this.getMinecraft().m_91152_((Screen)this);
        }, (Component)clearName, (Component)clearMsg))));
        this.m_142416_((GuiEventListener)new FlatColorButton(this.getRightColumnLeft(), this.getBackButtonY(), 120, 20, CommonComponents.f_130660_, button -> this.m_7379_()));
    }

    private int addHistoryWidget(LLMMessage message, int posX) {
        boolean isTool = message.role() == Role.TOOL;
        boolean isLeft = message.role() != Role.USER;
        Component msg = this.getDisplayMessage(message);
        int lineHeight = this.getHistoryLineHeight(msg, isTool);
        if (isTool) {
            this.historyWidgets.add((Renderable)new HistoryChatWidget(posX - 90, this.maxHeight, 180, lineHeight, msg, this.playerSkin, message.gameTime(), true, true));
            return lineHeight;
        }
        int width = Math.min(this.f_96547_.m_92852_((FormattedText)msg), 140) + 10;
        if (isLeft) {
            this.historyWidgets.add((Renderable)new HistoryChatWidget(posX - 100, this.maxHeight, width, lineHeight, msg, this.playerSkin, message.gameTime(), true, false));
        } else {
            this.historyWidgets.add((Renderable)new HistoryChatWidget(posX + 100 - width, this.maxHeight, width, lineHeight, msg, this.playerSkin, message.gameTime(), false, false));
        }
        return lineHeight;
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        this.m_280273_(graphics);
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
        graphics.m_280653_(this.f_96547_, (Component)HISTORY_TITLE, this.posX + 210, 8, 0xFFFFFF);
        this.renderSummaryPanel(graphics);
        if (this.historyWidgets.isEmpty()) {
            List split = this.f_96547_.m_92923_((FormattedText)HISTORY_EMPTY, 150);
            for (int i = 0; i < split.size(); ++i) {
                Objects.requireNonNull(this.f_96547_);
                int height = i * 9;
                graphics.m_280364_(this.f_96547_, (FormattedCharSequence)split.get(i), this.posX, this.historyTop + 15 + height, 0xFF5555);
            }
        } else {
            graphics.m_280588_(this.posX - 128, this.historyTop, this.posX + 128, this.historyBottom);
            graphics.m_280168_().m_85836_();
            graphics.m_280168_().m_85837_(0.0, this.scroll, 0.0);
            for (Renderable renderable : this.historyWidgets) {
                renderable.m_88315_(graphics, mouseX, mouseY, partialTicks);
            }
            graphics.m_280168_().m_85849_();
            graphics.m_280618_();
        }
    }

    public boolean m_6050_(double pMouseX, double pMouseY, double delta) {
        if (delta != 0.0) {
            double topMax = this.historyTop;
            double bottomMax = this.historyBottom;
            double scrollBottom = this.scroll + (double)this.maxHeight;
            if (delta < 0.0 && bottomMax < scrollBottom) {
                this.scroll += delta * 15.0;
            }
            if (0.0 < delta && this.scroll < topMax) {
                this.scroll += delta * 15.0;
            }
        }
        return super.m_6050_(pMouseX, pMouseY, delta);
    }

    public boolean m_7043_() {
        return false;
    }

    public void m_7379_() {
        if (this.f_96541_ != null) {
            Screen screen = Objects.requireNonNullElse(this.parent, new AIChatScreen(this.maid));
            this.f_96541_.m_91152_(screen);
        }
    }

    private void transformMessage() {
        LinkedBlockingDeque<LLMMessage> deque = this.maid.getAiChatManager().getHistory().getDeque();
        deque.descendingIterator().forEachRemaining(message -> {
            if (message.role() == Role.USER) {
                this.history.add((LLMMessage)message);
                return;
            }
            if (message.role() == Role.ASSISTANT) {
                String chatText;
                List<ToolCall> toolCalls = message.toolCalls();
                if (toolCalls != null && !toolCalls.isEmpty()) {
                    LLMMessage msg = new LLMMessage(Role.TOOL, this.getToolCallNames(toolCalls), message.gameTime());
                    this.history.add(msg);
                    return;
                }
                String text = message.message();
                if (StringUtils.isNotBlank((CharSequence)text) && StringUtils.isNotBlank((CharSequence)(chatText = new ResponseChat(text).getChatText()))) {
                    LLMMessage msg = new LLMMessage(Role.ASSISTANT, chatText, message.gameTime());
                    this.history.add(msg);
                }
            }
        });
    }

    private String getToolCallNames(List<ToolCall> toolCalls) {
        return toolCalls.stream().map(tool -> tool.getFunction().getName()).filter(StringUtils::isNotBlank).distinct().collect(Collectors.joining(", "));
    }

    private Component getDisplayMessage(LLMMessage message) {
        if (message.role() == Role.TOOL) {
            if (StringUtils.isBlank((CharSequence)message.message())) {
                return Component.m_237115_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.history_chat.tool_call.generic");
            }
            return Component.m_237110_((String)"gui.touhou_little_maid.button.maid_ai_chat_config.history_chat.tool_call.named", (Object[])new Object[]{message.message()});
        }
        if (message.role() == Role.USER) {
            String content = UserPromptContexts.removeContext(message.message());
            return Component.m_237113_((String)content);
        }
        return Component.m_237113_((String)message.message());
    }

    private int getHistoryLineHeight(Component message, boolean isTool) {
        if (isTool) {
            int lineCount = this.f_96547_.m_92923_((FormattedText)message, 180).size();
            Objects.requireNonNull(this.f_96547_);
            return lineCount * 9 / 5;
        }
        int lineCount = this.f_96547_.m_92923_((FormattedText)message, 140).size();
        Objects.requireNonNull(this.f_96547_);
        return 10 + lineCount * 9;
    }

    private void renderSummaryPanel(GuiGraphics graphics) {
        int left = this.getRightColumnLeft();
        int right = left + 120;
        graphics.m_280509_(left, this.summaryTop, right, this.summaryBottom, -1441722095);
        graphics.m_280509_(left, this.summaryTop, right, this.summaryTop + 1, 0x66FFFFFF);
        graphics.m_280509_(left, this.summaryBottom - 1, right, this.summaryBottom, 0x66FFFFFF);
        graphics.m_280653_(this.f_96547_, (Component)SUMMARY_TITLE, left + 60, this.summaryTop + 6, 0xFFFFFF);
        if (this.linesCache == null) {
            MutableComponent content = StringUtils.isBlank((CharSequence)this.summaryText) ? SUMMARY_EMPTY : Component.m_237113_((String)this.summaryText);
            this.linesCache = this.getSummaryDisplayLines((Component)content);
        }
        graphics.m_280168_().m_85836_();
        graphics.m_280168_().m_85841_(0.5f, 0.5f, 1.0f);
        int color = StringUtils.isBlank((CharSequence)this.summaryText) ? 0x999999 : 0xDDDDDD;
        float x = (float)(left + 6) / 0.5f;
        float y = (float)(this.summaryTop + 22) / 0.5f;
        for (int i = 0; i < this.linesCache.size(); ++i) {
            int n = (int)x;
            Objects.requireNonNull(this.f_96547_);
            graphics.m_280056_(this.f_96547_, this.linesCache.get(i), n, (int)(y + (float)(i * 9)), color, false);
        }
        graphics.m_280168_().m_85849_();
    }

    private int getSummaryPanelHeight() {
        return Math.max(48, this.getClearButtonY() - 12 - this.summaryTop);
    }

    private int getRightColumnLeft() {
        return this.posX + 150;
    }

    private int getClearButtonY() {
        return this.f_96544_ - 24 - 40 - 6;
    }

    private int getBackButtonY() {
        return this.f_96544_ - 24 - 20;
    }

    private List<String> getSummaryDisplayLines(Component content) {
        int logicalWidth = Math.max(1, 216);
        float f = this.summaryBottom - this.summaryTop - 28;
        Objects.requireNonNull(this.f_96547_);
        int maxLines = Math.max(1, (int)(f / (9.0f * 0.5f)));
        ArrayList lines = Lists.newArrayList();
        String[] paragraphs = content.getString().replace("\r", "").split("\n", -1);
        boolean truncated = false;
        block0: for (String paragraph : paragraphs) {
            String remaining = paragraph;
            if (remaining.isEmpty()) {
                if (lines.size() >= maxLines) {
                    truncated = true;
                    break;
                }
                lines.add("");
                continue;
            }
            while (!remaining.isEmpty()) {
                if (lines.size() >= maxLines) {
                    truncated = true;
                    break block0;
                }
                String part = this.f_96547_.m_92834_(remaining, logicalWidth);
                if (part.isEmpty()) {
                    truncated = true;
                    break block0;
                }
                lines.add(part);
                remaining = remaining.substring(part.length()).trim();
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        if (truncated) {
            int lastIndex = lines.size() - 1;
            String ellipsis = "\u2026";
            String last = (String)lines.get(lastIndex);
            String clipped = this.f_96547_.m_92834_(last, Math.max(1, logicalWidth - this.f_96547_.m_92895_(ellipsis)));
            lines.set(lastIndex, clipped + ellipsis);
        }
        return lines;
    }

    private ResourceLocation getPlayerSkin() {
        Minecraft mc = Minecraft.m_91087_();
        LocalPlayer player = mc.f_91074_;
        if (player == null) {
            return DefaultPlayerSkin.m_118627_((UUID)Util.f_137441_);
        }
        return mc.m_91109_().m_240306_(player.m_36316_());
    }
}

