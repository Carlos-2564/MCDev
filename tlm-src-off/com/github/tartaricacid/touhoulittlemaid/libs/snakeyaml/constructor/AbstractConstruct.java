/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.constructor;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.constructor.Construct;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.error.YAMLException;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.Node;

public abstract class AbstractConstruct
implements Construct {
    @Override
    public void construct2ndStep(Node node, Object data) {
        if (node.isTwoStepsConstruction()) {
            throw new IllegalStateException("Not Implemented in " + this.getClass().getName());
        }
        throw new YAMLException("Unexpected recursive structure for Node: " + node);
    }
}

