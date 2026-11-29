/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.emitter;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.Event;
import java.io.IOException;

public interface Emitable {
    public void emit(Event var1) throws IOException;
}

