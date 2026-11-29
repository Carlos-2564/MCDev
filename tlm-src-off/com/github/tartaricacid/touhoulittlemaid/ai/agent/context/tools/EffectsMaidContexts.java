/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.AbstractMaidContext;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;

public final class EffectsMaidContexts {
    public static final String CATEGORY = "effects";
    private static final String SUMMARY = "Self active effects.";

    private EffectsMaidContexts() {
    }

    public static void registerAll(GameContextRegister register) {
        register.registerCategory(CATEGORY, SUMMARY, false);
        register.registerContext(CATEGORY, new MaidEffectsContext());
    }

    private static final class MaidEffectsContext
    extends AbstractMaidContext {
        private MaidEffectsContext() {
            super(EffectsMaidContexts.CATEGORY, "Self effects");
        }

        @Override
        public String getValue(EntityMaid maid) {
            ArrayList names = Lists.newArrayList();
            maid.getActiveEffects().forEach(effect -> names.add(effect.toString()));
            if (names.isEmpty()) {
                return "None";
            }
            return StringUtils.join((Iterable)names, (String)", ");
        }
    }
}

