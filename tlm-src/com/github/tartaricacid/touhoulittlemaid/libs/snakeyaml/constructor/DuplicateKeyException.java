/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.constructor;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.constructor.ConstructorException;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.error.Mark;

public class DuplicateKeyException
extends ConstructorException {
    protected DuplicateKeyException(Mark contextMark, Object key, Mark problemMark) {
        super("while constructing a mapping", contextMark, "found duplicate key " + key, problemMark);
    }
}

