/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.profiling.ProfilerFiller
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.level.PathNavigationRegion
 *  net.minecraft.world.level.pathfinder.BinaryHeap
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.NodeEvaluator
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.level.pathfinder.PathFinder
 *  net.minecraft.world.level.pathfinder.Target
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.path;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.debug.target.DebugMaidManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.BinaryHeap;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.Target;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MaidWrappedPathFinder
extends PathFinder {
    protected Mob mob;

    public MaidWrappedPathFinder(NodeEvaluator nodeEvaluator, int maxVisitedNodes) {
        super(nodeEvaluator, maxVisitedNodes);
    }

    @Nullable
    public Path m_77427_(PathNavigationRegion region, Mob mob, Set<BlockPos> targetPositions, float maxRange, int accuracy, float searchDepthMultiplier) {
        this.mob = mob;
        return super.m_77427_(region, mob, targetPositions, maxRange, accuracy, searchDepthMultiplier);
    }

    @Nullable
    public Path m_164716_(ProfilerFiller profiler, Node node, Map<Target, BlockPos> targetPos, float maxRange, int accuracy, float searchDepthMultiplier) {
        EntityMaid maid;
        Mob mob;
        if (TouhouLittleMaid.DEBUG && (mob = this.mob) instanceof EntityMaid && DebugMaidManager.getDebuggingPlayer(maid = (EntityMaid)mob) != null) {
            final ArrayList tmpClosedSet = Lists.newArrayList();
            this.f_77423_ = new BinaryHeap(){

                @NotNull
                public Node m_77091_() {
                    Node pop = super.m_77091_();
                    tmpClosedSet.add(pop);
                    return pop;
                }
            };
            Path path = super.m_164716_(profiler, node, targetPos, maxRange, accuracy, searchDepthMultiplier);
            if (path == null) {
                return null;
            }
            Node[] closedSet = tmpClosedSet.toArray(new Node[0]);
            Node[] openSet = new Node[this.f_77423_.m_164683_()];
            int idx = 0;
            while (!this.f_77423_.m_77092_()) {
                openSet[idx++] = this.f_77423_.m_77091_();
            }
            path.m_164709_(openSet, closedSet, targetPos.keySet());
            return path;
        }
        return super.m_164716_(profiler, node, targetPos, maxRange, accuracy, searchDepthMultiplier);
    }
}

