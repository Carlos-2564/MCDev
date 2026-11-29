/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.UseAnim
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.tags.ITagManager
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.condition;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.condition.InnerClassify;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;
import org.apache.commons.lang3.StringUtils;

public class ConditionalHold {
    private static final String EMPTY_MAINHAND = "hold_mainhand:empty";
    private static final String EMPTY_OFFHAND = "hold_offhand:empty";
    private static final String EMPTY = "";
    private final int preSize;
    private final String idPre;
    private final String tagPre;
    private final String extraPre;
    private final List<ResourceLocation> idTest = Lists.newArrayList();
    private final List<TagKey<Item>> tagTest = Lists.newArrayList();
    private final List<UseAnim> extraTest = Lists.newArrayList();
    private final List<String> innerTest = Lists.newArrayList();

    public ConditionalHold(InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND) {
            this.idPre = "hold_mainhand$";
            this.tagPre = "hold_mainhand#";
            this.extraPre = "hold_mainhand:";
            this.preSize = 14;
        } else {
            this.idPre = "hold_offhand$";
            this.tagPre = "hold_offhand#";
            this.extraPre = "hold_offhand:";
            this.preSize = 13;
        }
    }

    public void addTest(String name) {
        if (name.length() <= this.preSize) {
            return;
        }
        String substring = name.substring(this.preSize);
        if (name.startsWith(this.idPre) && ResourceLocation.isValidResourceLocation((String)substring)) {
            this.idTest.add(new ResourceLocation(substring));
        }
        if (name.startsWith(this.tagPre) && ResourceLocation.isValidResourceLocation((String)substring)) {
            ITagManager tags = ForgeRegistries.ITEMS.tags();
            if (tags == null) {
                return;
            }
            TagKey tagKey = tags.createTagKey(new ResourceLocation(substring));
            this.tagTest.add((TagKey<Item>)tagKey);
        }
        if (name.startsWith(this.extraPre)) {
            if (substring.equals(UseAnim.NONE.name().toLowerCase(Locale.US))) {
                return;
            }
            Arrays.stream(UseAnim.values()).filter(a -> a.name().toLowerCase(Locale.US).equals(substring)).findFirst().ifPresent(this.extraTest::add);
            this.innerTest.add(name);
        }
    }

    public String doTest(IMaid maid, InteractionHand hand) {
        if (maid.asEntity().getItemInHand(hand).isEmpty()) {
            return hand == InteractionHand.MAIN_HAND ? EMPTY_MAINHAND : EMPTY_OFFHAND;
        }
        String result = this.doIdTest(maid, hand);
        if (result.isEmpty()) {
            result = this.doTagTest(maid, hand);
            if (result.isEmpty()) {
                return this.doExtraTest(maid, hand);
            }
            return result;
        }
        return result;
    }

    private String doIdTest(IMaid maid, InteractionHand hand) {
        if (this.idTest.isEmpty()) {
            return EMPTY;
        }
        ItemStack itemInHand = maid.asEntity().getItemInHand(hand);
        ResourceLocation registryName = ForgeRegistries.ITEMS.getKey((Object)itemInHand.getItem());
        if (registryName == null) {
            return EMPTY;
        }
        if (this.idTest.contains(registryName)) {
            return this.idPre + registryName;
        }
        return EMPTY;
    }

    private String doTagTest(IMaid maid, InteractionHand hand) {
        if (this.tagTest.isEmpty()) {
            return EMPTY;
        }
        ItemStack itemInHand = maid.asEntity().getItemInHand(hand);
        ITagManager tags = ForgeRegistries.ITEMS.tags();
        if (tags == null) {
            return EMPTY;
        }
        return this.tagTest.stream().filter(arg_0 -> ((ItemStack)itemInHand).is(arg_0)).findFirst().map(itemTagKey -> this.tagPre + itemTagKey.location()).orElse(EMPTY);
    }

    private String doExtraTest(IMaid maid, InteractionHand hand) {
        if (this.extraTest.isEmpty() && this.innerTest.isEmpty()) {
            return EMPTY;
        }
        String innerName = InnerClassify.doClassifyTest(this.extraPre, maid, hand);
        if (StringUtils.isNotBlank((CharSequence)innerName) && this.innerTest.contains(innerName)) {
            return innerName;
        }
        UseAnim anim = maid.asEntity().getItemInHand(hand).getUseAnimation();
        if (this.extraTest.contains(anim)) {
            return this.extraPre + anim.name().toLowerCase(Locale.US);
        }
        return EMPTY;
    }
}

