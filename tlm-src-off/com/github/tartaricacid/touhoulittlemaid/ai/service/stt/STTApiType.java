/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt;

public enum STTApiType {
    PLAYER2("player2"),
    ALIYUN("aliyun"),
    SILICONFLOW("siliconflow"),
    TENCENT("tencent");

    private final String name;

    private STTApiType(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public static STTApiType getByName(String name) {
        for (STTApiType type : STTApiType.values()) {
            if (!type.getName().equalsIgnoreCase(name)) continue;
            return type;
        }
        return PLAYER2;
    }
}

