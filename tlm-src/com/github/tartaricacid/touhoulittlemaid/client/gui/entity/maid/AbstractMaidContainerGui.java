/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.ChatFormatting
 *  net.minecraft.SharedConstants
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.AbstractWidget
 *  net.minecraft.client.gui.components.ImageButton
 *  net.minecraft.client.gui.components.StateSwitchingButton
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.client.renderer.Rect2i
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.util.StringUtil
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.fml.ModList
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid;

import com.github.tartaricacid.touhoulittlemaid.api.client.gui.ITooltipButton;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTaskEnableEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.client.MaidContainerGuiEvent;
import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.cache.CacheIconManager;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.MaidSideTabs;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.MaidTabs;
import com.github.tartaricacid.touhoulittlemaid.client.gui.sound.MaidSoundPackGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.MaidDownloadButton;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.MaidSideTabButton;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.MaidTabButton;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.ScheduleButton;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.TaskButton;
import com.github.tartaricacid.touhoulittlemaid.client.resource.CustomPackLoader;
import com.github.tartaricacid.touhoulittlemaid.compat.ipn.SortButtonScreen;
import com.github.tartaricacid.touhoulittlemaid.compat.ysm.YsmCompat;
import com.github.tartaricacid.touhoulittlemaid.compat.ysm.event.OpenYsmMaidScreenEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.MaidGomokuAI;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.FavorabilityManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskManager;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.AbstractMaidContainer;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.MaidConfigMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.MaidTaskMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.RequestEffectMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.SendEffectMessage;
import com.github.tartaricacid.touhoulittlemaid.util.GuiTools;
import com.github.tartaricacid.touhoulittlemaid.util.ParseI18n;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.util.Pair;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.StateSwitchingButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractMaidContainerGui<T extends AbstractMaidContainer>
extends AbstractContainerScreen<T> {
    private static final ResourceLocation BG = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_main.png");
    private static final ResourceLocation SIDE = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_side.png");
    private static final ResourceLocation BUTTON = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_button.png");
    private static final ResourceLocation TASK = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_task.png");
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("00");
    private static final int TASK_COUNT_PER_PAGE = 12;
    private static int TASK_PAGE = 0;
    private static boolean TASK_LIST_OPEN = false;
    protected final EntityMaid maid;
    protected final IMaidTask task;
    protected final List<IMaidTask> notHiddenTasks;
    private final Map<String, AbstractWidget> eventAddButtons = Maps.newHashMap();
    private StateSwitchingButton home;
    private StateSwitchingButton pick;
    private StateSwitchingButton ride;
    private ImageButton info;
    private ImageButton skin;
    @Nullable
    private ImageButton ysmSkin;
    private ImageButton sound;
    private ImageButton pageDown;
    private ImageButton pageUp;
    private ImageButton pageClose;
    private ImageButton taskSwitch;
    private MaidDownloadButton modelDownload;
    private ScheduleButton<T> scheduleButton;
    private int counterTime = 0;

    public AbstractMaidContainerGui(T screenContainer, Inventory inv, Component titleIn) {
        super(screenContainer, inv, titleIn);
        this.f_97727_ = 256;
        this.f_97726_ = 256;
        this.maid = ((AbstractMaidContainer)this.f_97732_).getMaid();
        this.task = ((AbstractMaidContainer)this.f_97732_).getMaid().getTask();
        this.notHiddenTasks = TaskManager.getNotHiddenTaskList(this.maid);
    }

    protected void m_169413_() {
        super.m_169413_();
        this.eventAddButtons.clear();
    }

    protected void m_7856_() {
        super.m_7856_();
        if (this.maid == null) {
            return;
        }
        this.m_169413_();
        this.initBaseData();
        this.initAdditionData();
        this.initBaseWidgets();
        this.initAdditionWidgets();
        MinecraftForge.EVENT_BUS.post((Event)new MaidContainerGuiEvent.Init(this, this.f_97735_, this.f_97736_, this.eventAddButtons));
        this.eventAddButtons.values().forEach(x$0 -> {
            AbstractWidget cfr_ignored_0 = (AbstractWidget)this.m_142416_((GuiEventListener)x$0);
        });
    }

    protected void initBaseData() {
    }

    protected void initAdditionData() {
    }

    protected void initBaseWidgets() {
        this.addHomeButton();
        this.addPickButton();
        this.addRideButton();
        this.addDownloadButton();
        this.addStateButton();
        this.addTaskSwitchButton();
        this.addTaskControlButton();
        this.addTaskListButton();
        this.addScheduleButton();
        this.addTabsButton();
        this.addSideTabsButton();
    }

    protected void initAdditionWidgets() {
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        if (this.maid == null) {
            return;
        }
        this.drawModInfo(graphics);
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
        this.drawEffectInfo(graphics);
        this.drawCurrentTaskText(graphics);
        this.renderAddition(graphics, mouseX, mouseY, partialTicks);
        MinecraftForge.EVENT_BUS.post((Event)new MaidContainerGuiEvent.Render(this, this.f_97735_, this.f_97736_, this.eventAddButtons, graphics, mouseX, mouseY, partialTicks));
        this.m_280072_(graphics, mouseX, mouseY);
        MinecraftForge.EVENT_BUS.post((Event)new MaidContainerGuiEvent.Tooltip(this, this.f_97735_, this.f_97736_, this.eventAddButtons, graphics, mouseX, mouseY, partialTicks));
    }

    protected void renderAddition(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
    }

    private void drawModInfo(GuiGraphics graphics) {
        String minecraftVersion = SharedConstants.m_183709_().m_132493_();
        String modVersion = ModList.get().getModFileById("touhou_little_maid").versionString();
        String debugInfo = String.format("%s-%s", minecraftVersion, modVersion);
        graphics.m_280137_(this.f_96547_, debugInfo, this.f_97735_ + 40, this.f_97736_ - 4, ChatFormatting.GRAY.m_126665_().intValue());
    }

    private void drawEffectInfo(GuiGraphics graphics) {
        if (TASK_LIST_OPEN) {
            return;
        }
        List<SendEffectMessage.EffectData> effects = this.maid.getEffects();
        if (!effects.isEmpty()) {
            int yOffset = 5;
            for (SendEffectMessage.EffectData effect : effects) {
                MutableComponent text = Component.m_237115_((String)effect.descriptionId);
                if (effect.amplifier >= 1 && effect.amplifier <= 9) {
                    MutableComponent levelText = Component.m_237115_((String)("enchantment.level." + (effect.amplifier + 1)));
                    text = text.m_7220_(CommonComponents.f_263701_).m_7220_((Component)levelText);
                }
                String duration = effect.duration == -1 ? I18n.m_118938_((String)"effect.duration.infinite", (Object[])new Object[0]) : StringUtil.m_14404_((int)effect.duration);
                text = text.m_7220_(CommonComponents.f_263701_).m_130946_(duration);
                graphics.m_280430_(this.f_96547_, (Component)text, this.f_97735_ - this.f_96547_.m_92852_((FormattedText)text) - 3, this.f_97736_ + yOffset + 5, this.getPotionColor(effect.category));
                yOffset += 10;
            }
        }
    }

    private int getPotionColor(int category) {
        switch (category) {
            case 0: {
                return ChatFormatting.GREEN.m_126665_();
            }
            case 1: {
                return ChatFormatting.RED.m_126665_();
            }
        }
        return ChatFormatting.BLUE.m_126665_();
    }

    protected void m_7286_(GuiGraphics graphics, float partialTicks, int x, int y) {
        graphics.m_280168_().m_252880_(0.0f, 0.0f, -100.0f);
        this.m_280273_(graphics);
        graphics.m_280218_(BG, this.f_97735_, this.f_97736_, 0, 0, this.f_97726_, this.f_97727_);
        SortButtonScreen.renderBackground(graphics, this.f_97735_ + 249, this.f_97736_ + 166);
        this.drawMaidCharacter(graphics, x, y);
        this.drawBaseInfoGui(graphics);
        this.drawTaskListBg(graphics);
        this.drawSideTabGui(graphics, partialTicks, x, y);
    }

    protected void m_280072_(GuiGraphics graphics, int x, int y) {
        super.m_280072_(graphics, x, y);
        this.renderTransTooltip(this.home, graphics, x, y, "gui.touhou_little_maid.button.home");
        this.renderTransTooltip(this.pick, graphics, x, y, "gui.touhou_little_maid.button.pickup");
        this.renderTransTooltip(this.ride, graphics, x, y, "gui.touhou_little_maid.button.maid_riding_set");
        this.renderTransTooltip(this.modelDownload, graphics, x, y, "gui.touhou_little_maid.button.model_download");
        this.renderTransTooltip(this.skin, graphics, x, y, "gui.touhou_little_maid.button.skin");
        if (this.ysmSkin != null) {
            this.renderTransTooltip(this.ysmSkin, graphics, x, y, "gui.touhou_little_maid.button.ysm_skin");
        }
        this.renderTransTooltip(this.sound, graphics, x, y, "gui.touhou_little_maid.button.sound");
        this.renderTransTooltip(this.pageUp, graphics, x, y, "gui.touhou_little_maid.task.previous_page");
        this.renderTransTooltip(this.pageDown, graphics, x, y, "gui.touhou_little_maid.task.next_page");
        this.renderTransTooltip(this.pageClose, graphics, x, y, "gui.touhou_little_maid.task.close");
        this.renderTransTooltip(this.taskSwitch, graphics, x, y, "gui.touhou_little_maid.task.switch");
        this.renderAdditionTransTooltip(graphics, x, y);
        this.renderMaidInfo(graphics, x, y);
        this.renderScheduleInfo(graphics, x, y);
        this.renderTaskButtonInfo(graphics, x, y);
        this.modelDownload.renderExtraTips(graphics);
    }

    protected void renderAdditionTransTooltip(GuiGraphics graphics, int x, int y) {
    }

    protected void m_280003_(GuiGraphics graphics, int x, int y) {
        this.drawTaskPageCount(graphics);
    }

    private void addStateButton() {
        this.skin = new ImageButton(this.f_97735_ + 62, this.f_97736_ + 14, 9, 9, 72, 43, 10, BUTTON, b -> CacheIconManager.openMaidModelGui(this.maid));
        this.info = new ImageButton(this.f_97735_ + 8, this.f_97736_ + 14, 9, 9, 72, 65, 10, BUTTON, GuiTools.NO_ACTION);
        this.m_142416_((GuiEventListener)this.skin);
        this.m_142416_((GuiEventListener)this.info);
        if (YsmCompat.isInstalled()) {
            this.ysmSkin = new ImageButton(this.f_97735_ + 52, this.f_97736_ + 14, 9, 9, 144, 65, 10, BUTTON, b -> MinecraftForge.EVENT_BUS.post((Event)new OpenYsmMaidScreenEvent(this.maid)));
            this.sound = new ImageButton(this.f_97735_ + 42, this.f_97736_ + 14, 9, 9, 144, 43, 10, BUTTON, b -> this.getMinecraft().m_91152_((Screen)new MaidSoundPackGui(this.maid)));
            this.m_142416_((GuiEventListener)this.ysmSkin);
            this.m_142416_((GuiEventListener)this.sound);
        } else {
            this.sound = new ImageButton(this.f_97735_ + 52, this.f_97736_ + 14, 9, 9, 144, 43, 10, BUTTON, b -> this.getMinecraft().m_91152_((Screen)new MaidSoundPackGui(this.maid)));
            this.m_142416_((GuiEventListener)this.sound);
        }
    }

    private void addTaskControlButton() {
        this.pageDown = new ImageButton(this.f_97735_ - 72, this.f_97736_ + 9, 16, 13, 93, 0, 14, TASK, b -> this.taskPageDown());
        this.pageUp = new ImageButton(this.f_97735_ - 89, this.f_97736_ + 9, 16, 13, 110, 0, 14, TASK, b -> this.taskPageUp());
        this.pageClose = new ImageButton(this.f_97735_ - 19, this.f_97736_ + 9, 13, 13, 127, 0, 14, TASK, b -> {
            TASK_LIST_OPEN = false;
            this.m_7856_();
        });
        this.m_142416_((GuiEventListener)this.pageUp);
        this.m_142416_((GuiEventListener)this.pageDown);
        this.m_142416_((GuiEventListener)this.pageClose);
        this.pageUp.f_93624_ = TASK_LIST_OPEN;
        this.pageDown.f_93624_ = TASK_LIST_OPEN;
        this.pageClose.f_93624_ = TASK_LIST_OPEN;
    }

    private void taskPageUp() {
        if (TASK_PAGE > 0) {
            --TASK_PAGE;
            this.m_7856_();
        }
    }

    private void taskPageDown() {
        if (TASK_PAGE * 12 + 12 < this.notHiddenTasks.size()) {
            ++TASK_PAGE;
            this.m_7856_();
        }
    }

    private void addTaskListButton() {
        if (TASK_PAGE * 12 >= this.notHiddenTasks.size()) {
            TASK_PAGE = 0;
        }
        for (int count = 0; count < 12; ++count) {
            int index = TASK_PAGE * 12 + count;
            if (index >= this.notHiddenTasks.size()) continue;
            this.drawPerTaskButton(this.notHiddenTasks, count, index);
        }
    }

    private void drawPerTaskButton(List<IMaidTask> tasks, int count, int index) {
        IMaidTask maidTask = tasks.get(index);
        boolean[] enable = new boolean[]{true};
        ArrayList enableConditionDesc = Lists.newArrayList();
        if (maidTask != TaskManager.getIdleTask()) {
            if (MinecraftForge.EVENT_BUS.post((Event)new MaidTaskEnableEvent(maidTask, this.maid, enableConditionDesc))) {
                enable[0] = false;
            } else if (!maidTask.isEnable(this.maid)) {
                enableConditionDesc.addAll(maidTask.getEnableConditionDesc(this.maid));
                enable[0] = false;
            }
        }
        TaskButton button = new TaskButton(maidTask, enable[0], this.f_97735_ - 89, this.f_97736_ + 23 + 19 * count, 83, 19, 93, 28, 20, TASK, 256, 256, b -> this.taskButtonPressed(maidTask, enable[0]), this.getTaskTooltips(maidTask, enable[0], enableConditionDesc), (Component)Component.m_237119_());
        this.m_142416_((GuiEventListener)button);
        button.f_93624_ = TASK_LIST_OPEN;
    }

    protected void taskButtonPressed(IMaidTask maidTask, boolean enable) {
        if (enable && this.maid != null) {
            this.maid.setTask(maidTask);
            NetworkHandler.CHANNEL.sendToServer((Object)new MaidTaskMessage(this.maid.m_19879_(), maidTask.getUid()));
        }
    }

    private List<Component> getTaskTooltips(IMaidTask maidTask, boolean enable, List<Pair<String, Predicate<EntityMaid>>> enableConditionDesc) {
        List<Pair<String, Predicate<EntityMaid>>> conditions;
        List<Component> desc = ParseI18n.keysToTrans(maidTask.getDescription(this.maid), ChatFormatting.GRAY);
        if (!desc.isEmpty()) {
            desc.add(0, (Component)Component.m_237115_((String)"task.touhou_little_maid.desc.title").m_130940_(ChatFormatting.GOLD));
        }
        if (!enable) {
            desc.add((Component)Component.m_237113_((String)" "));
            desc.add((Component)Component.m_237115_((String)"task.touhou_little_maid.desc.enable_condition").m_130940_(ChatFormatting.GOLD));
            for (Pair<String, Predicate<EntityMaid>> line : enableConditionDesc) {
                MutableComponent prefix = Component.m_237113_((String)"- ");
                String key = String.format("task.%s.%s.enable_condition.%s", maidTask.getUid().m_135827_(), maidTask.getUid().m_135815_(), line.getFirst());
                MutableComponent condition = Component.m_237115_((String)key);
                if (((Predicate)line.getSecond()).test(this.maid)) {
                    condition.m_130940_(ChatFormatting.GREEN);
                } else {
                    condition.m_130940_(ChatFormatting.RED);
                }
                desc.add((Component)prefix.m_7220_((Component)condition));
            }
        }
        if (!(conditions = maidTask.getConditionDescription(this.maid)).isEmpty()) {
            desc.add((Component)Component.m_237113_((String)" "));
            desc.add((Component)Component.m_237115_((String)"task.touhou_little_maid.desc.condition").m_130940_(ChatFormatting.GOLD));
        }
        for (Pair<String, Predicate<EntityMaid>> line : conditions) {
            MutableComponent prefix = Component.m_237113_((String)"- ");
            String key = String.format("task.%s.%s.condition.%s", maidTask.getUid().m_135827_(), maidTask.getUid().m_135815_(), line.getFirst());
            MutableComponent condition = Component.m_237115_((String)key);
            if (((Predicate)line.getSecond()).test(this.maid)) {
                condition.m_130940_(ChatFormatting.GREEN);
            } else {
                condition.m_130940_(ChatFormatting.RED);
            }
            desc.add((Component)prefix.m_7220_((Component)condition));
        }
        if (this.getMinecraft().f_91066_.f_92125_) {
            desc.add(CommonComponents.f_263701_);
            desc.add((Component)Component.m_237110_((String)"task.touhou_little_maid.advanced.id", (Object[])new Object[]{maidTask.getUid().m_135815_()}).m_130940_(ChatFormatting.DARK_GRAY));
        }
        return desc;
    }

    private void addScheduleButton() {
        this.scheduleButton = new ScheduleButton(this.f_97735_ + 9, this.f_97736_ + 187, this);
        this.m_142416_((GuiEventListener)this.scheduleButton);
    }

    private void addTabsButton() {
        MaidTabButton[] tabs;
        MaidTabs maidTabs = new MaidTabs(this.maid.m_19879_(), this.f_97735_, this.f_97736_);
        for (MaidTabButton button : tabs = maidTabs.getTabs(this)) {
            this.m_142416_((GuiEventListener)button);
        }
    }

    private void addTaskSwitchButton() {
        this.taskSwitch = new ImageButton(this.f_97735_ + 4, this.f_97736_ + 159, 71, 21, 0, 42, 22, BUTTON, b -> {
            TASK_LIST_OPEN = !TASK_LIST_OPEN;
            this.m_7856_();
        });
        this.m_142416_((GuiEventListener)this.taskSwitch);
    }

    private void addRideButton() {
        this.ride = new StateSwitchingButton(this.f_97735_ + 51, this.f_97736_ + 206, 20, 20, this.maid.isRideable()){

            public void m_5716_(double mouseX, double mouseY) {
                this.f_94609_ = !this.f_94609_;
                NetworkHandler.CHANNEL.sendToServer((Object)new MaidConfigMessage(AbstractMaidContainerGui.this.maid.m_19879_(), AbstractMaidContainerGui.this.maid.isHomeModeEnable(), AbstractMaidContainerGui.this.maid.isPickup(), this.f_94609_, AbstractMaidContainerGui.this.maid.getSchedule()));
            }
        };
        this.ride.m_94624_(84, 0, 21, 21, BUTTON);
        this.m_142416_((GuiEventListener)this.ride);
    }

    private void addPickButton() {
        this.pick = new StateSwitchingButton(this.f_97735_ + 30, this.f_97736_ + 206, 20, 20, this.maid.isPickup()){

            public void m_5716_(double mouseX, double mouseY) {
                this.f_94609_ = !this.f_94609_;
                NetworkHandler.CHANNEL.sendToServer((Object)new MaidConfigMessage(AbstractMaidContainerGui.this.maid.m_19879_(), AbstractMaidContainerGui.this.maid.isHomeModeEnable(), this.f_94609_, AbstractMaidContainerGui.this.maid.isRideable(), AbstractMaidContainerGui.this.maid.getSchedule()));
            }
        };
        this.pick.m_94624_(42, 0, 21, 21, BUTTON);
        this.m_142416_((GuiEventListener)this.pick);
    }

    private void addHomeButton() {
        this.home = new StateSwitchingButton(this.f_97735_ + 9, this.f_97736_ + 206, 20, 20, this.maid.isHomeModeEnable()){

            public void m_5716_(double mouseX, double mouseY) {
                this.f_94609_ = !this.f_94609_;
                NetworkHandler.CHANNEL.sendToServer((Object)new MaidConfigMessage(AbstractMaidContainerGui.this.maid.m_19879_(), this.f_94609_, AbstractMaidContainerGui.this.maid.isPickup(), AbstractMaidContainerGui.this.maid.isRideable(), AbstractMaidContainerGui.this.maid.getSchedule()));
            }
        };
        this.home.m_94624_(0, 0, 21, 21, BUTTON);
        this.m_142416_((GuiEventListener)this.home);
    }

    private void addDownloadButton() {
        this.modelDownload = new MaidDownloadButton(this.f_97735_ + 20, this.f_97736_ + 230, BUTTON, this.maid);
        this.m_142416_((GuiEventListener)this.modelDownload);
    }

    private void drawTaskPageCount(GuiGraphics graphics) {
        if (TASK_LIST_OPEN) {
            String text = String.format("%d/%d", TASK_PAGE + 1, (this.notHiddenTasks.size() - 1) / 12 + 1);
            graphics.m_280056_(this.f_96547_, text, -48, 12, 0x333333, false);
        }
    }

    private void drawCurrentTaskText(GuiGraphics graphics) {
        IMaidTask task = this.maid.getTask();
        graphics.m_280480_(task.getIcon(), this.f_97735_ + 6, this.f_97736_ + 161);
        List splitTexts = this.f_96547_.m_92923_((FormattedText)task.getName(), 42);
        if (!splitTexts.isEmpty()) {
            graphics.m_280649_(this.f_96547_, (FormattedCharSequence)splitTexts.get(0), this.f_97735_ + 28, this.f_97736_ + 165, 0x333333, false);
        }
    }

    private void renderMaidInfo(GuiGraphics graphics, int mouseX, int mouseY) {
        if (this.info.m_274382_()) {
            ArrayList list = Lists.newArrayList();
            String prefix = "\u00a7a\u2588 ";
            MutableComponent title = Component.m_237113_((String)"").m_7220_((Component)Component.m_237115_((String)"tooltips.touhou_little_maid.info.title").m_130944_(new ChatFormatting[]{ChatFormatting.GOLD, ChatFormatting.UNDERLINE})).m_7220_((Component)Component.m_237113_((String)"\u00a7r "));
            if (this.maid.isStruckByLightning()) {
                title.m_7220_((Component)Component.m_237113_((String)"\u2740").m_130940_(ChatFormatting.DARK_RED));
            }
            if (this.maid.m_20147_()) {
                title.m_7220_((Component)Component.m_237113_((String)"\u271f").m_130940_(ChatFormatting.BLUE));
            }
            list.add(title);
            if (this.maid.m_269323_() != null) {
                list.add(Component.m_237113_((String)prefix).m_130940_(ChatFormatting.WHITE).m_7220_((Component)Component.m_237115_((String)"tooltips.touhou_little_maid.info.owner").m_130946_(": ").m_130940_(ChatFormatting.AQUA)).m_7220_(this.maid.m_269323_().m_5446_()));
            }
            CustomPackLoader.MAID_MODELS.getInfo(this.maid.getModelId()).ifPresent(info -> list.add(Component.m_237113_((String)prefix).m_130940_(ChatFormatting.WHITE).m_7220_((Component)Component.m_237115_((String)"tooltips.touhou_little_maid.info.model_name").m_130946_(": ").m_130940_(ChatFormatting.AQUA)).m_7220_((Component)ParseI18n.parse(info.getName()))));
            list.add(Component.m_237113_((String)prefix).m_130940_(ChatFormatting.WHITE).m_7220_((Component)Component.m_237115_((String)"tooltips.touhou_little_maid.info.experience").m_130946_(": ").m_130940_(ChatFormatting.AQUA)).m_130946_(String.valueOf(this.maid.getExperience())));
            list.add(Component.m_237113_((String)prefix).m_130940_(ChatFormatting.WHITE).m_7220_((Component)Component.m_237115_((String)"tooltips.touhou_little_maid.info.favorability").m_130946_(": ").m_130940_(ChatFormatting.AQUA)).m_130946_(String.valueOf(this.maid.getFavorability())));
            list.add(Component.m_237113_((String)prefix).m_130940_(ChatFormatting.WHITE).m_7220_((Component)Component.m_237115_((String)"block.touhou_little_maid.gomoku").m_130946_(": ").m_130940_(ChatFormatting.AQUA)).m_7220_((Component)Component.m_237110_((String)"tooltips.touhou_little_maid.info.game_skill.gomoku", (Object[])new Object[]{this.maid.getGameRecordManager().getGomokuWinCount(), MaidGomokuAI.getRank(this.maid)})));
            graphics.m_280666_(this.f_96547_, (List)list, mouseX, mouseY);
        }
    }

    private void renderScheduleInfo(GuiGraphics graphics, int mouseX, int mouseY) {
        if (this.scheduleButton.m_274382_()) {
            graphics.m_280666_(this.f_96547_, this.scheduleButton.getTooltips(), mouseX, mouseY);
        }
    }

    private void renderTaskButtonInfo(GuiGraphics graphics, int x, int y) {
        this.f_169369_.stream().filter(b -> b instanceof ITooltipButton).forEach(b -> {
            ITooltipButton tooltipButton = (ITooltipButton)b;
            if (tooltipButton.isTooltipHovered()) {
                tooltipButton.renderTooltip(graphics, this.getMinecraft(), x, y);
            }
        });
    }

    private void drawMaidCharacter(GuiGraphics graphics, int x, int y) {
        double scale = this.getMinecraft().m_91268_().m_85449_();
        RenderSystem.enableScissor((int)((int)((double)(this.f_97735_ + 6) * scale)), (int)((int)((double)(this.f_97736_ + 107 + 42) * scale)), (int)((int)(67.0 * scale)), (int)((int)(95.0 * scale)));
        InventoryScreen.m_274545_((GuiGraphics)graphics, (int)(this.f_97735_ + 40), (int)(this.f_97736_ + 100), (int)40, (float)(this.f_97735_ + 40 - x), (float)(this.f_97736_ + 70 - 20 - y), (LivingEntity)this.maid);
        RenderSystem.disableScissor();
    }

    private void drawTaskListBg(GuiGraphics graphics) {
        if (TASK_LIST_OPEN) {
            Rect2i taskListArea = this.getTaskListArea();
            graphics.m_280218_(TASK, taskListArea.m_110085_(), taskListArea.m_110086_(), 0, 0, taskListArea.m_110090_(), taskListArea.m_110091_());
        }
    }

    private void drawBaseInfoGui(GuiGraphics graphics) {
        graphics.m_280168_().m_252880_(0.0f, 0.0f, 200.0f);
        graphics.m_280218_(SIDE, this.f_97735_ + 53, this.f_97736_ + 113, 0, 0, 9, 9);
        graphics.m_280218_(SIDE, this.f_97735_ + 5, this.f_97736_ + 113, 0, 9, 47, 9);
        double hp = this.maid.m_21223_() / this.maid.m_21233_();
        graphics.m_280218_(SIDE, this.f_97735_ + 7, this.f_97736_ + 115, 2, 18, (int)(43.0 * hp), 5);
        this.drawNumberScale(graphics, this.maid.m_21223_(), this.f_97735_ + 63, this.f_97736_ + 114);
        graphics.m_280218_(SIDE, this.f_97735_ + 53, this.f_97736_ + 124, 9, 0, 9, 9);
        graphics.m_280218_(SIDE, this.f_97735_ + 5, this.f_97736_ + 124, 0, 9, 47, 9);
        double armor = Math.min(this.maid.m_21133_(Attributes.f_22284_) / 20.0, 1.0);
        graphics.m_280218_(SIDE, this.f_97735_ + 7, this.f_97736_ + 126, 2, 23, (int)(43.0 * armor), 5);
        this.drawNumberScale(graphics, this.maid.m_21230_(), this.f_97735_ + 63, this.f_97736_ + 125);
        graphics.m_280218_(SIDE, this.f_97735_ + 53, this.f_97736_ + 135, 18, 0, 9, 9);
        graphics.m_280218_(SIDE, this.f_97735_ + 5, this.f_97736_ + 135, 0, 9, 47, 9);
        int exp = this.maid.getExperience();
        int count = exp / 120;
        double percent = (double)(exp % 120) / 120.0;
        graphics.m_280218_(SIDE, this.f_97735_ + 7, this.f_97736_ + 137, 2, 28, (int)(43.0 * percent), 5);
        this.drawNumberScale(graphics, count, this.f_97735_ + 63, this.f_97736_ + 136);
        graphics.m_280218_(SIDE, this.f_97735_ + 53, this.f_97736_ + 146, 27, 0, 9, 9);
        graphics.m_280218_(SIDE, this.f_97735_ + 5, this.f_97736_ + 146, 0, 9, 47, 9);
        FavorabilityManager manager = this.maid.getFavorabilityManager();
        double percent2 = manager.getLevelPercent();
        graphics.m_280218_(SIDE, this.f_97735_ + 7, this.f_97736_ + 148, 2, 33, (int)(43.0 * percent2), 5);
        this.drawNumberScale(graphics, manager.getLevel(), this.f_97735_ + 63, this.f_97736_ + 147);
        graphics.m_280218_(SIDE, this.f_97735_ + 94, this.f_97736_ + 7, 107, 0, 149, 21);
        graphics.m_280218_(SIDE, this.f_97735_ + 6, this.f_97736_ + 178, 0, 47, 67, 25);
    }

    private void drawNumberScale(GuiGraphics graphics, double value, int posX, int posY) {
        String text = AbstractMaidContainerGui.formatScale((long)value);
        graphics.m_280168_().m_85836_();
        graphics.m_280168_().m_85841_(0.5f, 0.5f, 1.0f);
        Objects.requireNonNull(this.f_96547_);
        graphics.m_280056_(this.f_96547_, text, posX * 2, posY * 2 + 9 / 2, ChatFormatting.DARK_GRAY.m_126665_().intValue(), false);
        graphics.m_280168_().m_85849_();
    }

    private static String formatScale(long v) {
        if (v >= 1000000000L) {
            long unit = v / 1000000000L;
            return unit < 10L ? unit + "." + v % 1000000000L / 100000000L + "G" : unit + "G";
        }
        if (v >= 1000000L) {
            long unit = v / 1000000L;
            return unit < 10L ? unit + "." + v % 1000000L / 100000L + "M" : unit + "M";
        }
        if (v >= 1000L) {
            long unit = v / 1000L;
            return unit < 10L ? unit + "." + v % 1000L / 100L + "K" : unit + "K";
        }
        return DECIMAL_FORMAT.format(v);
    }

    protected void m_181908_() {
        ++this.counterTime;
        if (this.counterTime % 20 == 0 && this.maid != null) {
            NetworkHandler.CHANNEL.sendToServer((Object)new RequestEffectMessage(this.maid.m_19879_()));
        }
    }

    public boolean isTaskListOpen() {
        return TASK_LIST_OPEN;
    }

    private Rect2i getTaskListArea() {
        return new Rect2i(this.f_97735_ - 93, this.f_97736_ + 5, 92, 251);
    }

    public List<Rect2i> getExclusionArea() {
        ArrayList<Rect2i> zones = new ArrayList<Rect2i>();
        zones.add(new Rect2i(this.f_97735_ + 251, this.f_97736_ + 28 + 9, 21, 99));
        if (this.isTaskListOpen()) {
            zones.add(this.getTaskListArea());
        }
        return zones;
    }

    public boolean m_6050_(double mouseX, double mouseY, double scrollY) {
        if (TASK_LIST_OPEN && this.getTaskListArea().m_110087_((int)mouseX, (int)mouseY)) {
            if (scrollY > 0.0) {
                this.taskPageUp();
            } else {
                this.taskPageDown();
            }
            return true;
        }
        return super.m_6050_(mouseX, mouseY, scrollY);
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    @ApiStatus.AvailableSince(value="1.5.1")
    public Map<String, AbstractWidget> getEventAddButtons() {
        return this.eventAddButtons;
    }

    private void renderTransTooltip(ImageButton button, GuiGraphics graphics, int x, int y, String key) {
        if (button.m_274382_()) {
            graphics.m_280666_(this.f_96547_, Collections.singletonList(Component.m_237115_((String)key)), x, y);
        }
    }

    private void renderTransTooltip(StateSwitchingButton button, GuiGraphics graphics, int x, int y, String key) {
        if (button.m_274382_()) {
            graphics.m_280666_(this.f_96547_, (List)Lists.newArrayList((Object[])new Component[]{Component.m_237115_((String)(key + "." + button.m_94620_())), Component.m_237115_((String)(key + ".desc"))}), x, y);
        }
    }

    private void addSideTabsButton() {
        MaidSideTabButton[] tabs;
        MaidSideTabs maidTabs = new MaidSideTabs(this.maid.m_19879_(), this.f_97735_ + 251, this.f_97736_ + 28 + 9);
        for (MaidSideTabButton button : tabs = maidTabs.getTabs(this)) {
            this.m_142416_((GuiEventListener)button);
        }
    }

    private void drawSideTabGui(GuiGraphics graphics, float partialTicks, int x, int y) {
        graphics.m_280218_(SIDE, this.f_97735_ + 251 + 5, this.f_97736_ + 28 + 9, 235, 107, 21, 50);
    }
}

