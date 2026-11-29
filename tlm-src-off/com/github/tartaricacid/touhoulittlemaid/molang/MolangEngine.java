/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.molang;

import com.github.tartaricacid.touhoulittlemaid.molang.MolangEngineImpl;
import com.github.tartaricacid.touhoulittlemaid.molang.lexer.Cursor;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ParseException;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.Expression;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding.ObjectBinding;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.List;

public interface MolangEngine {
    public List<Expression> parse(Reader var1) throws IOException;

    default public List<Expression> parse(String string) throws ParseException {
        List<Expression> list;
        StringReader reader = new StringReader(string);
        try {
            list = this.parse(reader);
        }
        catch (Throwable throwable) {
            try {
                try {
                    ((Reader)reader).close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (ParseException e) {
                throw e;
            }
            catch (IOException e) {
                throw new ParseException("Failed to close string reader", e, new Cursor(0, 0));
            }
        }
        ((Reader)reader).close();
        return list;
    }

    public static MolangEngine fromCustomBinding(ObjectBinding binding) {
        return new MolangEngineImpl(binding);
    }

    public static MolangEngine createEmpty() {
        return new MolangEngineImpl(ObjectBinding.EMPTY);
    }
}

