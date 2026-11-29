/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.client.model;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.BedrockModelPOJO;
import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.script.ModelRendererWrapper;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.BedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.resource.CustomPackLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.Mob;

public class PlayerMaidModel
extends BedrockModel<Mob> {
    private static final ResourceLocation STEVE = new ResourceLocation("touhou_little_maid", "models/bedrock/entity/player_maid.json");
    private static final ResourceLocation ALEX = new ResourceLocation("touhou_little_maid", "models/bedrock/entity/player_maid_slim.json");

    public PlayerMaidModel(boolean smallArms) {
        ResourceManager manager = Minecraft.getInstance().getResourceManager();
        if (smallArms) {
            try (InputStream stream = manager.open(ALEX);){
                this.loadNewModel((BedrockModelPOJO)CustomPackLoader.GSON.fromJson((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8), BedrockModelPOJO.class));
            }
            catch (IOException exception) {
                TouhouLittleMaid.LOGGER.error("Failed to load alex player maid model", (Throwable)exception);
            }
        } else {
            try (InputStream stream = manager.open(STEVE);){
                this.loadLegacyModel((BedrockModelPOJO)CustomPackLoader.GSON.fromJson((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8), BedrockModelPOJO.class));
            }
            catch (IOException exception) {
                TouhouLittleMaid.LOGGER.error("Failed to load steve player maid model", (Throwable)exception);
            }
        }
        this.modelMap.forEach((key, model) -> this.modelMapWrapper.put(key, new ModelRendererWrapper((BedrockPart)model)));
    }
}

