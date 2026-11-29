/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.google.common.xml.XmlEscapers
 *  net.minecraftforge.fml.loading.FMLPaths
 *  org.apache.commons.lang3.tuple.Pair
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.skill;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillBean;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillInstance;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillParser;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.xml.XmlEscapers;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraftforge.fml.loading.FMLPaths;
import org.apache.commons.lang3.tuple.Pair;

public class SkillLoader {
    private static final Path SKILLS_DIR = FMLPaths.CONFIGDIR.get().resolve("touhou_little_maid").resolve("skills");
    private static final int MAX_DEPTH = 3;
    private static final String SKILL_FILE_NAME = "skill.md";
    private static final String REFERENCES = "references";
    private static Map<String, SkillInstance> CONFIG_SKILLS = Maps.newLinkedHashMap();
    private static Map<String, SkillInstance> DATA_PACK_SKILLS = Maps.newLinkedHashMap();

    public static void init() {
        SkillLoader.createSkillsFolder();
        SkillLoader.reloadFromConfig();
    }

    private static void reloadFromConfig() {
        LinkedHashMap loaded = Maps.newLinkedHashMap();
        try (Stream<Path> stream = Files.walk(SKILLS_DIR, 3, new FileVisitOption[0]);){
            stream.filter(x$0 -> Files.isRegularFile(x$0, new LinkOption[0])).filter(path -> path.getFileName().toString().equalsIgnoreCase(SKILL_FILE_NAME)).forEach(path -> SkillLoader.loadSkillFromConfig(path, loaded));
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.warn("Failed to scan config skills directory {}", (Object)SKILLS_DIR, (Object)e);
        }
        CONFIG_SKILLS = ImmutableMap.copyOf((Map)loaded);
    }

    public static void loadSkillFromDatapack(Map<String, SkillInstance> skills) {
        DATA_PACK_SKILLS = ImmutableMap.copyOf(skills);
    }

    private static void loadSkillFromConfig(Path path, Map<String, SkillInstance> loaded) {
        try {
            SkillInstance skill = SkillLoader.parse(path);
            if (skill != null) {
                loaded.put(skill.name(), skill);
                TouhouLittleMaid.LOGGER.info("Loaded skill {} from file {}", (Object)skill.name(), (Object)path);
            }
        }
        catch (Exception e) {
            TouhouLittleMaid.LOGGER.error("Failed to load skill from file {}", (Object)path, (Object)e);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static SkillInstance parse(Path skillFilePath) {
        try (InputStream stream = Files.newInputStream(skillFilePath, new OpenOption[0]);){
            Pair<SkillBean, String> result = SkillParser.parse(stream, skillFilePath.toString());
            if (result == null) {
                SkillInstance skillInstance = null;
                return skillInstance;
            }
            SkillBean header = (SkillBean)result.getLeft();
            String body = (String)result.getRight();
            LinkedHashMap references = Maps.newLinkedHashMap();
            Path referencesPath = skillFilePath.getParent().resolve(REFERENCES);
            if (!Files.isDirectory(referencesPath, new LinkOption[0])) {
                SkillInstance skillInstance = new SkillInstance(header.getName().trim(), header.getDescription().trim(), header.getMetadata(), body, Map.of());
                return skillInstance;
            }
            try (Stream<Path> walk = Files.walk(referencesPath, 1, new FileVisitOption[0]);){
                walk.filter(x$0 -> Files.isRegularFile(x$0, new LinkOption[0])).forEach(refPath -> {
                    try {
                        String content = Files.readString(refPath);
                        references.put(refPath.getFileName().toString(), content);
                    }
                    catch (IOException e) {
                        TouhouLittleMaid.LOGGER.warn("Failed to read reference file {} for skill {}, skipping this reference. Error: {}", refPath, (Object)header.getName(), (Object)e.getMessage());
                    }
                });
            }
            catch (IOException e) {
                TouhouLittleMaid.LOGGER.warn("Failed to scan references directory {} for skill {}, skipping all references. Error: {}", (Object)referencesPath, (Object)header.getName(), (Object)e.getMessage());
            }
            SkillInstance skillInstance = new SkillInstance(header.getName().trim(), header.getDescription().trim(), header.getMetadata(), body, (Map<String, String>)ImmutableMap.copyOf((Map)references));
            return skillInstance;
        }
        catch (Exception e) {
            TouhouLittleMaid.LOGGER.error("Failed to read skill file {}", (Object)skillFilePath, (Object)e);
            return null;
        }
    }

    public static SkillInstance getSkill(String name) {
        if (DATA_PACK_SKILLS.containsKey(name)) {
            return DATA_PACK_SKILLS.get(name);
        }
        return CONFIG_SKILLS.get(name);
    }

    public static boolean isEmpty() {
        return CONFIG_SKILLS.isEmpty() && DATA_PACK_SKILLS.isEmpty();
    }

    public static Map<String, SkillInstance> getAllSkills() {
        LinkedHashMap all = Maps.newLinkedHashMap();
        all.putAll(DATA_PACK_SKILLS);
        all.putAll(CONFIG_SKILLS);
        return all;
    }

    public static String getSkillSummary() {
        if (SkillLoader.isEmpty()) {
            return "No skills are currently available.";
        }
        Map<String, SkillInstance> skills = SkillLoader.getAllSkills();
        StringBuilder sb = new StringBuilder("<available_skills>");
        for (Map.Entry<String, SkillInstance> entry : skills.entrySet()) {
            String safeName = XmlEscapers.xmlContentEscaper().escape(entry.getKey());
            String safeDesc = XmlEscapers.xmlContentEscaper().escape(entry.getValue().description());
            sb.append("<skill>");
            sb.append("<name>").append(safeName).append("</name>");
            sb.append("<description>").append(safeDesc).append("</description>");
            sb.append("</skill>");
        }
        sb.append("</available_skills>");
        return sb.toString();
    }

    private static void createSkillsFolder() {
        try {
            if (Files.isDirectory(SKILLS_DIR, new LinkOption[0])) {
                return;
            }
            Files.createDirectories(SKILLS_DIR, new FileAttribute[0]);
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.error("Failed to create skills directory {}", (Object)SKILLS_DIR, (Object)e);
        }
    }
}

