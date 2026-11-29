/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.function;

import com.github.tartaricacid.touhoulittlemaid.ai.service.function.IFunctionCall;
import java.util.Collections;
import java.util.Map;
import javax.annotation.Nullable;

@Deprecated(since="1.5.1")
public class FunctionCallRegister {
    private static Map<String, IFunctionCall<?>> FUNCTION_CALLS = Collections.emptyMap();

    public static void init() {
    }

    public void register(IFunctionCall<?> functionCall) {
        FUNCTION_CALLS.put(functionCall.getId(), functionCall);
    }

    @Nullable
    public static IFunctionCall<?> getFunctionCall(String name) {
        return FUNCTION_CALLS.get(name);
    }

    public static Map<String, IFunctionCall<?>> getFunctionCalls() {
        return FUNCTION_CALLS;
    }
}

