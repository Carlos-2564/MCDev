/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.bean;

import java.util.List;

public class MetaData {
    private int version = 0;
    private String author = "";
    private List<String> modelId = List.of();
    private String language = "zh_cn";

    public MetaData() {
    }

    public MetaData(int version, String author, List<String> modelId, String language) {
        this.version = version;
        this.author = author;
        this.modelId = modelId;
        this.language = language;
    }

    public int getVersion() {
        return this.version;
    }

    public String getAuthor() {
        return this.author;
    }

    public List<String> getModelId() {
        return this.modelId;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setModel_id(List<String> modelId) {
        this.modelId = modelId;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}

