/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.tokens;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.error.Mark;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.tokens.Token;

public final class FlowSequenceEndToken
extends Token {
    public FlowSequenceEndToken(Mark startMark, Mark endMark) {
        super(startMark, endMark);
    }

    @Override
    public Token.ID getTokenId() {
        return Token.ID.FlowSequenceEnd;
    }
}

