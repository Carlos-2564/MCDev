/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.ContextCategory;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.IMaidContext;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.prompts.MaidContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.prompts.WorldContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools.EffectsMaidContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools.EquipmentMaidContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools.NearbyEntityMaidContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools.PositionMaidContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools.UserContexts;
import com.github.tartaricacid.touhoulittlemaid.api.ILittleMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public final class GameContextRegister {
    private static Map<String, IMaidContext> CONTEXTS = Maps.newLinkedHashMap();
    private static Map<String, ContextCategory> CATEGORIES = Maps.newLinkedHashMap();

    public static void init() {
        CONTEXTS.clear();
        CATEGORIES.clear();
        GameContextRegister register = new GameContextRegister();
        WorldContexts.registerAll(register);
        EquipmentMaidContexts.registerAll(register);
        UserContexts.registerAll(register);
        MaidContexts.registerAll(register);
        EffectsMaidContexts.registerAll(register);
        PositionMaidContexts.registerAll(register);
        NearbyEntityMaidContexts.registerAll(register);
        for (ILittleMaid littleMaid : TouhouLittleMaid.EXTENSIONS) {
            littleMaid.registerAIMaidContext(register);
        }
        CONTEXTS = ImmutableMap.copyOf(CONTEXTS);
        CATEGORIES = ImmutableMap.copyOf(CATEGORIES);
    }

    public void registerCategory(String categoryId, String categorySummary, boolean promptContext) {
        CATEGORIES.put(categoryId, new ContextCategory(categoryId, categorySummary, promptContext));
    }

    public void registerContext(String categoryId, IMaidContext context) {
        if (CONTEXTS.containsKey(context.key())) {
            throw new IllegalArgumentException("Duplicate maid context key: " + context.key());
        }
        ContextCategory category = CATEGORIES.get(categoryId);
        if (category == null) {
            throw new IllegalArgumentException("Unknown maid context category id: " + categoryId);
        }
        category.addContextKey(context.key());
        CONTEXTS.put(context.key(), context);
    }

    public static boolean hasCategory(String categoryId) {
        return CATEGORIES.containsKey(categoryId);
    }

    public static List<ContextCategory> allToolCategories() {
        return CATEGORIES.values().stream().filter(c -> !c.isPromptContext()).filter(c -> !c.contextKeys().isEmpty()).toList();
    }

    public static List<ContextCategory> allPromptCategories() {
        return CATEGORIES.values().stream().filter(ContextCategory::isPromptContext).filter(c -> !c.contextKeys().isEmpty()).toList();
    }

    public static List<String> getContext(String categoryId, EntityMaid maid) {
        if (!CATEGORIES.containsKey(categoryId)) {
            return Collections.emptyList();
        }
        ContextCategory category = CATEGORIES.get(categoryId);
        return category.contextKeys().stream().map(key -> {
            IMaidContext context = CONTEXTS.get(key);
            if (context == null) {
                return null;
            }
            return "- %s: %s".formatted(context.label(), context.getValue(maid));
        }).filter(StringUtils::isNotBlank).toList();
    }

    public static List<String> getContextKeys(String categoryId) {
        if (!CATEGORIES.containsKey(categoryId)) {
            return Collections.emptyList();
        }
        ContextCategory category = CATEGORIES.get(categoryId);
        return category.contextKeys().stream().toList();
    }
}

