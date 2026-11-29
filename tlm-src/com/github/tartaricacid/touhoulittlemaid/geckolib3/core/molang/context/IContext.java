/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.AnimatableEntity;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.controller.AnimationControllerContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.event.predicate.AnimationEvent;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.storage.IForeignVariableStorage;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.storage.IScopedVariableStorage;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.storage.ITempVariableStorage;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.model.provider.data.EntityModelData;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

public interface IContext<TEntity> {
    public TEntity entity();

    public AnimatableEntity<?> geoInstance();

    public Minecraft mc();

    public ClientLevel level();

    public AnimationEvent<?> animationEvent();

    public EntityModelData data();

    public AnimationControllerContext animationControllerContext();

    public Random random();

    public <TChild> IContext<TChild> createChild(TChild var1);

    public ITempVariableStorage tempStorage();

    public IScopedVariableStorage scopedStorage();

    public IForeignVariableStorage foreignStorage();
}

