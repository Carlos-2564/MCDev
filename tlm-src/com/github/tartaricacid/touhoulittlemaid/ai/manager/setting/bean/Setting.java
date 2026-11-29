/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.bean;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.bean.MetaData;

public final class Setting {
    private MetaData meta = new MetaData();
    private String setting = "";

    public Setting() {
    }

    public Setting(MetaData meta, String setting) {
        this.meta = meta;
        this.setting = setting;
    }

    public MetaData getMeta() {
        return this.meta;
    }

    public void setMeta(MetaData meta) {
        this.meta = meta;
    }

    public String getSetting() {
        return this.setting;
    }

    public void setSetting(String setting) {
        this.setting = setting;
    }
}

