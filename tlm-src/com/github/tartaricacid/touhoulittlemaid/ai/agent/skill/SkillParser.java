/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.tuple.Pair
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.skill;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillBean;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.LoaderOptions;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.Yaml;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.constructor.Constructor;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.annotation.Nullable;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;

public class SkillParser {
    private static final Yaml YAML = new Yaml(new Constructor(SkillBean.class, new LoaderOptions()));
    private static final String YAML_FRONT_MATTER = "---";

    @Nullable
    public static Pair<SkillBean, String> parse(InputStream stream, String fileName) {
        try {
            SkillBean header;
            String headerText;
            List lines = IOUtils.readLines((InputStream)stream, (Charset)StandardCharsets.UTF_8);
            StringBuilder yamlContent = new StringBuilder();
            boolean isInsideYaml = false;
            int bodyStartIndex = 0;
            for (String line : lines) {
                ++bodyStartIndex;
                if (YAML_FRONT_MATTER.equals(line.trim())) {
                    if (isInsideYaml) break;
                    isInsideYaml = true;
                    continue;
                }
                if (!isInsideYaml) continue;
                yamlContent.append(line).append("\n");
            }
            if ((headerText = yamlContent.toString()).isEmpty()) {
                return null;
            }
            if (bodyStartIndex >= lines.size()) {
                return null;
            }
            String body = String.join((CharSequence)"\n", lines.subList(bodyStartIndex, lines.size())).trim();
            try {
                header = (SkillBean)YAML.load(headerText);
            }
            catch (Exception e) {
                TouhouLittleMaid.LOGGER.warn("Failed to parse skill YAML front matter in file {}, skipping this skill. Error: {}", (Object)fileName, (Object)e.getMessage());
                return null;
            }
            if (header == null) {
                TouhouLittleMaid.LOGGER.warn("Skip invalid skill yml {} because it cannot be parsed", (Object)fileName);
                return null;
            }
            if (StringUtils.isBlank((CharSequence)header.getName()) || StringUtils.isBlank((CharSequence)header.getDescription())) {
                TouhouLittleMaid.LOGGER.warn("Skip invalid skill yml {} because name or description is missing or blank", (Object)fileName);
                return null;
            }
            if (StringUtils.isBlank((CharSequence)body)) {
                TouhouLittleMaid.LOGGER.warn("Skip invalid skill yml {} because body is missing or blank", (Object)fileName);
                return null;
            }
            return Pair.of((Object)header, (Object)body);
        }
        catch (Exception e) {
            TouhouLittleMaid.LOGGER.warn("Failed to read skill file {}, skipping this skill. Error: {}", (Object)fileName, (Object)e.getMessage());
            return null;
        }
    }
}

