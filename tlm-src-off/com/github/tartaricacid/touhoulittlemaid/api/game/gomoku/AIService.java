/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.api.game.gomoku;

import com.github.tartaricacid.touhoulittlemaid.api.game.gomoku.Point;
import com.github.tartaricacid.touhoulittlemaid.api.game.gomoku.Statue;

public interface AIService {
    public Point getPoint(int[][] var1, Point var2);

    public Statue getStatue(int[][] var1, Point var2);

    public static class AIConfig {
        private final int depth;
        private final int maxNodes;
        private final boolean debug;
        private final int vcx;
        private final int vcxDepth;

        public AIConfig(int depth, int maxNodes, boolean debug, int vcx, int vcxDepth) {
            this.depth = depth;
            this.maxNodes = maxNodes;
            this.debug = debug;
            this.vcx = vcx;
            this.vcxDepth = vcxDepth;
        }

        public int getDepth() {
            return this.depth;
        }

        public int getMaxNodes() {
            return this.maxNodes;
        }

        public boolean isDebug() {
            return this.debug;
        }

        public int getVcx() {
            return this.vcx;
        }

        public int getVcxDepth() {
            return this.vcxDepth;
        }
    }
}

