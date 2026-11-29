package com.maidsurvivalai.survival;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;

/**
 * A high level survival goal. The brain rotates through the goals while the maiden
 * works, unless the player (or the AI chat) pins one of them.
 *
 * <p>{@link #SOW}, {@link #HARVEST}, {@link #BUILD} and {@link #GATHER} are never picked by the
 * automatic rotation; they only run when the player asks for them. SOW plants on existing
 * farmland without opening new ground, HARVEST collects ripe crops only, BUILD raises a small
 * hut out of the building blocks she carries, and GATHER is the internal detour the crafting
 * behaviour uses when the tool of the current goal has to be assembled from scratch (the
 * interrupted goal stays in {@link SurvivalState#getPendingGoal()}).</p>
 */
public enum SurvivalGoal implements StringRepresentable {
    IDLE("idle"),
    WOOD("wood"),
    ORE("ore"),
    FARM("farm"),
    SOW("sow"),
    EXPLORE("explore"),
    HARVEST("harvest"),
    BUILD("build"),
    GATHER("gather");

    public static final Codec<SurvivalGoal> CODEC = StringRepresentable.fromEnum(SurvivalGoal::values);

    private final String name;

    SurvivalGoal(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    public static SurvivalGoal byName(String name) {
        if (name != null) {
            for (SurvivalGoal goal : values()) {
                if (goal.name.equalsIgnoreCase(name)) {
                    return goal;
                }
            }
        }
        return IDLE;
    }
}