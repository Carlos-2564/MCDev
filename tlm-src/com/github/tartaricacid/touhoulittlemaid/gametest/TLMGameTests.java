/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.gametest.framework.GameTest
 *  net.minecraft.gametest.framework.GameTestHelper
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.gametest.GameTestHolder
 *  net.minecraftforge.gametest.PrefixGameTestTemplate
 */
package com.github.tartaricacid.touhoulittlemaid.gametest;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(value="touhou_little_maid")
@PrefixGameTestTemplate(value=false)
public class TLMGameTests {
    @GameTest(m_177046_="game_test")
    public static void tlmMaidSpawn(GameTestHelper helper) {
        Player player = helper.m_246554_();
        ItemStack smartSlab = ((Item)InitItems.SMART_SLAB_INIT.get()).m_7968_();
        player.m_21008_(InteractionHand.MAIN_HAND, smartSlab);
        BlockPos groundPos = new BlockPos(7, 1, 7);
        TLMGameTests.useItemOn(helper, player, smartSlab, groundPos, Direction.UP);
        helper.m_177306_(2L, () -> {
            List entities = helper.m_238399_((EntityType)InitEntities.MAID.get(), groundPos.m_7494_(), 1.0);
            if (!entities.isEmpty()) {
                EntityMaid maid = (EntityMaid)entities.get(0);
                maid.getSchedulePos().setHomeModeEnable(maid, maid.m_20183_());
                maid.setHomeModeEnable(true);
            }
            helper.m_177412_();
        });
    }

    private static void useItemOn(GameTestHelper helper, Player player, ItemStack stack, BlockPos relativePos, Direction face) {
        BlockPos absolutePos = helper.m_177449_(relativePos);
        BlockHitResult hit = new BlockHitResult(Vec3.m_82512_((Vec3i)absolutePos), face, absolutePos, false);
        UseOnContext context = new UseOnContext((Level)helper.m_177100_(), player, InteractionHand.MAIN_HAND, stack, hit);
        stack.m_41661_(context);
    }
}

