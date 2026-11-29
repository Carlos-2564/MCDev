/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.Node;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.NodeId;

public class AnchorNode
extends Node {
    private final Node realNode;

    public AnchorNode(Node realNode) {
        super(realNode.getTag(), realNode.getStartMark(), realNode.getEndMark());
        this.realNode = realNode;
    }

    @Override
    public NodeId getNodeId() {
        return NodeId.anchor;
    }

    public Node getRealNode() {
        return this.realNode;
    }
}

