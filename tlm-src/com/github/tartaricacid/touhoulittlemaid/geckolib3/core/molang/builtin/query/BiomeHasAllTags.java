/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.query;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.function.entity.EntityFunction;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.MolangUtils;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.registries.ForgeRegistries;

public class BiomeHasAllTags
extends EntityFunction {
    @Override
    protected Object eval(ExecutionContext<IContext<Entity>> context, Function.ArgumentCollection arguments) {
        Entity entity = context.entity().entity();
        Holder biome = entity.m_9236_().m_204166_(entity.m_20183_());
        for (int i = 0; i < arguments.size(); ++i) {
            ResourceLocation id = MolangUtils.parseResourceLocation(context.entity(), arguments.getAsString(context, i));
            if (id == null) {
                return null;
            }
            TagKey tag = ForgeRegistries.BIOMES.tags().createTagKey(id);
            if (biome.m_203656_(tag)) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean validateArgumentSize(int size) {
        return size >= 1;
    }
}

