/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonSyntaxException
 *  com.google.gson.annotations.Expose
 *  com.google.gson.annotations.SerializedName
 *  javax.annotation.Nullable
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.sound.pojo;

import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.CustomModelPack;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public class SoundPackInfo {
    @SerializedName(value="date")
    private String date;
    @SerializedName(value="pack_name")
    private String packName;
    @SerializedName(value="author")
    private List<String> author;
    @SerializedName(value="description")
    private String description;
    @SerializedName(value="version")
    private String version;
    @SerializedName(value="icon")
    private ResourceLocation icon;
    @SerializedName(value="icon_delay")
    private int iconDelay = 2;
    @Expose(deserialize=false)
    private CustomModelPack.AnimationState iconAnimation = CustomModelPack.AnimationState.UNCHECK;
    @Expose(deserialize=false)
    private int iconAspectRatio = 1;
    @SerializedName(value="url")
    private String url;

    @Nullable
    public String getDate() {
        return this.date;
    }

    public String getPackName() {
        return this.packName;
    }

    public List<String> getAuthor() {
        return this.author;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getVersion() {
        return this.version;
    }

    @Nullable
    public ResourceLocation getIcon() {
        return this.icon;
    }

    public CustomModelPack.AnimationState getIconAnimation() {
        return this.iconAnimation;
    }

    public void setIconAnimation(CustomModelPack.AnimationState iconAnimation) {
        this.iconAnimation = iconAnimation;
    }

    public int getIconAspectRatio() {
        return this.iconAspectRatio;
    }

    public void setIconAspectRatio(int iconAspectRatio) {
        this.iconAspectRatio = iconAspectRatio;
    }

    public int getIconDelay() {
        return this.iconDelay;
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }

    public SoundPackInfo decorate() {
        if (this.packName == null) {
            throw new JsonSyntaxException("Expected \"pack_name\" in pack");
        }
        if (this.author == null) {
            this.author = Collections.EMPTY_LIST;
        }
        if (this.iconDelay <= 0) {
            this.iconDelay = 1;
        }
        return this;
    }
}

