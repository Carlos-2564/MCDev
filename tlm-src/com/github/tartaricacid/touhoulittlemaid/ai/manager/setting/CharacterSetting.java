/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.setting;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.bean.MetaData;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.bean.Setting;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.papi.PapiReplacer;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.DumperOptions;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.LoaderOptions;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.Yaml;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.constructor.Constructor;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.Tag;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

public class CharacterSetting {
    private static final Yaml YAML = new Yaml(new Constructor(Setting.class, new LoaderOptions()));
    private static final String COMMENTS = "#";
    private final MetaData data;
    private final String rawSetting;

    public CharacterSetting(MetaData data, String rawSetting) {
        this.data = data;
        this.rawSetting = rawSetting;
    }

    public CharacterSetting(File settingFile) throws Exception {
        try (FileReader reader = new FileReader(settingFile, StandardCharsets.UTF_8);){
            Setting setting = (Setting)YAML.load(reader);
            if (setting == null) {
                throw new IOException(settingFile.getAbsolutePath() + " is not a valid setting");
            }
            this.data = setting.getMeta();
            this.rawSetting = this.processText(setting.getSetting());
        }
    }

    public CharacterSetting(InputStream stream) throws Exception {
        try (InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);){
            Setting setting = (Setting)YAML.load(reader);
            if (setting == null) {
                throw new IOException("InputStream is not a valid setting");
            }
            this.data = setting.getMeta();
            this.rawSetting = this.processText(setting.getSetting());
        }
    }

    public void save(File settingFile) throws IOException {
        try (FileWriter writer = new FileWriter(settingFile, StandardCharsets.UTF_8);){
            DumperOptions options = new DumperOptions();
            options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            options.setExplicitStart(false);
            options.setExplicitEnd(false);
            options.setIndent(2);
            Yaml yaml = new Yaml(options);
            Setting setting = new Setting(this.data, this.rawSetting);
            writer.write(yaml.dumpAs(setting, Tag.MAP, null));
        }
    }

    private String processText(String text) {
        StringBuilder builder = new StringBuilder();
        Arrays.stream(StringUtils.split((String)text, (String)"\n")).map(StringUtils::trim).filter(s -> !s.startsWith(COMMENTS)).filter(StringUtils::isNotEmpty).toList().forEach(value -> builder.append((String)value).append("\n"));
        return builder.toString();
    }

    public String getSetting(EntityMaid maid, String language) {
        return PapiReplacer.replaceSetting(this.rawSetting, maid, language);
    }

    public String getAuthor() {
        return this.data.getAuthor();
    }

    public List<String> getModelId() {
        return this.data.getModelId();
    }
}

