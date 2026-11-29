/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.level.PathNavigationRegion
 *  net.minecraft.world.level.pathfinder.AmphibiousNodeEvaluator
 *  net.minecraft.world.level.pathfinder.BlockPathTypes
 *  net.minecraft.world.level.pathfinder.Node
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.navigation;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.navigation.ICachedEvaluator;
import com.github.tartaricacid.touhoulittlemaid.util.CenterOffsetBlockPosSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.AmphibiousNodeEvaluator;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Node;
import org.jetbrains.annotations.Nullable;

public class MaidUnderWaterNodeEvaluator
extends AmphibiousNodeEvaluator
implements ICachedEvaluator {
    protected CenterOffsetBlockPosSet vis;

    public MaidUnderWaterNodeEvaluator() {
        super(true);
    }

    public void m_6028_(PathNavigationRegion pLevel, Mob pMob) {
        super.m_6028_(pLevel, pMob);
    }

    public void m_6802_() {
        super.m_6802_();
        this.vis = null;
    }

    public Node m_7171_() {
        int x = Mth.m_14107_((double)this.f_77313_.m_20191_().f_82288_);
        int y = Mth.m_14107_((double)(this.f_77313_.m_20191_().f_82289_ + 0.5));
        int z = Mth.m_14107_((double)this.f_77313_.m_20191_().f_82290_);
        return this.m_230631_(new BlockPos(x, y, z));
    }

    @Override
    public void init(int x, int y, int z, int cx, int cy, int cz) {
        this.vis = new CenterOffsetBlockPosSet(x, y, z, cx, cy, cz);
    }

    @Override
    public void markVis(BlockPos pPos) {
        this.vis.markVis(pPos);
    }

    public int m_6065_(Node[] outputArray, Node node) {
        int nodeId = super.m_6065_(outputArray, node);
        BlockPos blockPos = node.m_77288_();
        if (this.f_77312_.m_6425_(blockPos).m_205070_(FluidTags.f_13131_) && this.f_77312_.m_6425_(blockPos.m_7494_()).m_76178_()) {
            Node aboveNode = this.m_5676_(node.f_77271_, node.f_77272_ + 1, node.f_77273_);
            if (!aboveNode.f_77279_) {
                aboveNode.f_77281_ += 1.0f;
                outputArray[nodeId++] = aboveNode;
            }
        }
        return nodeId;
    }

    protected boolean m_77626_(@Nullable Node neighbor, Node node) {
        if (neighbor != null && this.vis != null && this.vis.isVis(neighbor.m_77288_())) {
            return false;
        }
        BlockPos blockPos = node.m_77288_();
        if (neighbor != null && this.f_77312_.m_6425_(blockPos).m_205070_(FluidTags.f_13131_) && this.f_77312_.m_6425_(neighbor.m_77288_()).m_76178_() && node.f_77272_ != neighbor.f_77272_ && (node.f_77271_ != neighbor.f_77271_ || node.f_77273_ != neighbor.f_77273_)) {
            return false;
        }
        return super.m_77626_(neighbor, node);
    }

    @Nullable
    protected Node m_164725_(int pX, int pY, int pZ, int verticalDeltaLimit, double nodeFloorLevel, Direction direction, BlockPathTypes pathType) {
        if (this.vis != null && this.vis.isVis(pX, pY, pZ)) {
            return null;
        }
        return super.m_164725_(pX, pY, pZ, verticalDeltaLimit, nodeFloorLevel, direction, pathType);
    }
}

