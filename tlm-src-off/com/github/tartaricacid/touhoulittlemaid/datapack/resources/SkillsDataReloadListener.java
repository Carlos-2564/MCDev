/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 *  net.minecraft.server.packs.resources.Resource
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.server.packs.resources.ResourceManagerReloadListener
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.tuple.Pair
 */
package com.github.tartaricacid.touhoulittlemaid.datapack.resources;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillBean;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillInstance;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillLoader;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillParser;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.tuple.Pair;

public class SkillsDataReloadListener
implements ResourceManagerReloadListener {
    private static final String SKILLS_PATH = "skills";
    private static final Pattern SKILL_FILE_REG = Pattern.compile("skills/([a-z0-9\\-_]+)/skill\\.md");
    private static final Pattern REFERENCES_FILE_REG = Pattern.compile("skills/([a-z0-9\\-_]+)/references/([a-z0-9\\-_]+\\.md)");

    public void onResourceManagerReload(ResourceManager resourceManager) {
        LinkedHashMap skills = Maps.newLinkedHashMap();
        LinkedHashMap references = Maps.newLinkedHashMap();
        resourceManager.listResources(SKILLS_PATH, loc -> {
            if (loc.getNamespace().equals("touhou_little_maid")) {
                return loc.getPath().endsWith(".md");
            }
            return false;
        }).forEach((location, resource) -> {
            String path = location.getPath();
            Matcher skillMatcher = SKILL_FILE_REG.matcher(path);
            if (skillMatcher.find()) {
                skills.put(skillMatcher.group(1), resource);
                return;
            }
            Matcher referencesMatcher = REFERENCES_FILE_REG.matcher(path);
            if (referencesMatcher.find()) {
                String key = referencesMatcher.group(1);
                String name = referencesMatcher.group(2);
                references.computeIfAbsent(key, k -> Maps.newLinkedHashMap()).put(name, resource);
            }
        });
        LinkedHashMap loadedSkills = Maps.newLinkedHashMap();
        skills.forEach((skillName, skillRes) -> {
            Map<String, Resource> ref = references.getOrDefault(skillName, Map.of());
            SkillInstance skillInstance = SkillsDataReloadListener.loadSkills(skillName, skillRes, ref);
            if (skillInstance != null) {
                loadedSkills.put(skillInstance.name(), skillInstance);
            }
        });
        SkillLoader.loadSkillFromDatapack(loadedSkills);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    private static SkillInstance loadSkills(String fileName, Resource skillRes, Map<String, Resource> referencesRes) {
        try (InputStream stream = skillRes.open();){
            Pair<SkillBean, String> result = SkillParser.parse(stream, fileName);
            if (result == null) {
                SkillInstance skillInstance = null;
                return skillInstance;
            }
            SkillBean header = (SkillBean)result.getLeft();
            String body = (String)result.getRight();
            if (referencesRes.isEmpty()) {
                SkillInstance skillInstance = new SkillInstance(header.getName().trim(), header.getDescription().trim(), header.getMetadata(), body, Map.of());
                return skillInstance;
            }
            LinkedHashMap references = Maps.newLinkedHashMap();
            referencesRes.forEach((name, res) -> {
                try (InputStream refStream = res.open();){
                    String content = IOUtils.toString((InputStream)refStream, (Charset)StandardCharsets.UTF_8);
                    references.put(name, content);
                }
                catch (Exception e) {
                    TouhouLittleMaid.LOGGER.warn("Failed to read reference file {} for skill {}, skipping this reference. Error: {}", name, (Object)fileName, (Object)e.getMessage());
                }
            });
            SkillInstance skillInstance = new SkillInstance(header.getName().trim(), header.getDescription().trim(), header.getMetadata(), body, (Map<String, String>)ImmutableMap.copyOf((Map)references));
            return skillInstance;
        }
        catch (Exception e) {
            TouhouLittleMaid.LOGGER.warn("Failed to load skill datapack resource {}", (Object)fileName, (Object)e);
            return null;
        }
    }
}

