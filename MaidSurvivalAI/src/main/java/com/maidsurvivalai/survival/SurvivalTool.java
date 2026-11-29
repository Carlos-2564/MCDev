package com.maidsurvivalai.survival;

import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The tool families the survival brain is able to provide for itself.
 *
 * <p>Every entry knows the vanilla crafting recipe shape (how many material
 * items and how many sticks it needs) so {@link ToolCrafting} can simulate the
 * 3x3 crafting grid without opening any menu.</p>
 */
public enum SurvivalTool {

    AXE("axe", 3, 2, ItemTags.AXES,
            Items.WOODEN_AXE, Items.STONE_AXE, Items.IRON_AXE, Items.DIAMOND_AXE),
    PICKAXE("pickaxe", 3, 2, ItemTags.PICKAXES,
            Items.WOODEN_PICKAXE, Items.STONE_PICKAXE, Items.IRON_PICKAXE, Items.DIAMOND_PICKAXE),
    HOE("hoe", 2, 2, ItemTags.HOES,
            Items.WOODEN_HOE, Items.STONE_HOE, Items.IRON_HOE, Items.DIAMOND_HOE),
    SHOVEL("shovel", 1, 2, ItemTags.SHOVELS,
            Items.WOODEN_SHOVEL, Items.STONE_SHOVEL, Items.IRON_SHOVEL, Items.DIAMOND_SHOVEL),
    SWORD("sword", 2, 1, ItemTags.SWORDS,
            Items.WOODEN_SWORD, Items.STONE_SWORD, Items.IRON_SWORD, Items.DIAMOND_SWORD);

    /** Material tiers, ordered from the cheapest to the most durable one. */
    public static final int TIER_WOOD = 0;
    public static final int TIER_STONE = 1;
    public static final int TIER_IRON = 2;
    public static final int TIER_DIAMOND = 3;

    private final String id;
    private final int materialCount;
    private final int stickCount;
    private final TagKey<Item> tag;
    private final Item[] byTier;

    SurvivalTool(String id, int materialCount, int stickCount, TagKey<Item> tag, Item... byTier) {
        this.id = id;
        this.materialCount = materialCount;
        this.stickCount = stickCount;
        this.tag = tag;
        this.byTier = byTier;
    }

    public String getId() {
        return this.id;
    }

    /** Amount of material items (planks, cobblestone, iron, diamond) the recipe needs. */
    public int materialCount() {
        return this.materialCount;
    }

    /** Amount of sticks the recipe needs. */
    public int stickCount() {
        return this.stickCount;
    }

    public boolean matches(ItemStack stack) {
        return !stack.isEmpty() && stack.is(this.tag);
    }

    public Item item(int tier) {
        int index = Math.max(TIER_WOOD, Math.min(this.byTier.length - 1, tier));
        return this.byTier[index];
    }

    /**
     * Parses a tool id, returning {@code null} for unknown input.
     */
    public static SurvivalTool byName(String name) {
        if (name == null) {
            return null;
        }
        for (SurvivalTool tool : values()) {
            if (tool.id.equalsIgnoreCase(name)) {
                return tool;
            }
        }
        return null;
    }

    /**
     * Tool the given goal needs, or {@code null} when the goal works without one.
     */
    public static SurvivalTool forGoal(SurvivalGoal goal) {
        if (goal == null) {
            return null;
        }
        return switch (goal) {
            case WOOD -> AXE;
            case ORE -> PICKAXE;
            case FARM -> HOE;
            default -> null;
        };
    }
}