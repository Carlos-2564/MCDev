/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.NodeEvaluator
 *  net.minecraft.world.level.pathfinder.Target
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.path;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.path.MaidWrappedPathFinder;
import java.util.Set;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.Target;

public class MaidUnderWaterBoardingPathFinder
extends MaidWrappedPathFinder {
    public MaidUnderWaterBoardingPathFinder(NodeEvaluator pNodeEvaluator, int pMaxVisitedNodes) {
        super(pNodeEvaluator, pMaxVisitedNodes);
    }

    public float getBestH(Node node, Set<Target> targets) {
        float maxValue = Float.MAX_VALUE;
        for (Target target : targets) {
            float distance = node.distanceTo((Node)target);
            if (node.y < target.y) {
                distance += (float)((target.y - node.y) * 100);
            }
            target.updateBest(distance, node);
            maxValue = Math.min(maxValue, distance);
        }
        return maxValue;
    }
}

