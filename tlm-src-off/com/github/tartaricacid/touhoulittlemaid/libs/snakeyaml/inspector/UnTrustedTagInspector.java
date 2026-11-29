/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.inspector;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.inspector.TagInspector;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.Tag;

public final class UnTrustedTagInspector
implements TagInspector {
    @Override
    public boolean isGlobalTagAllowed(Tag tag) {
        return false;
    }
}

