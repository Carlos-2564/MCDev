/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  javax.annotation.Nullable
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.world.entity.player.Player
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;

public class GameModeUtil {
    public static boolean canEditSite(@Nullable Player player) {
        if (player == null) {
            return false;
        }
        if (GameModeUtil.isSinglePlayer(player)) {
            return true;
        }
        if (GameModeUtil.isLanHost(player)) {
            return true;
        }
        return GameModeUtil.isDedicatedServer(player) && player.m_20310_(2);
    }

    public static boolean isSinglePlayer(Player player) {
        MinecraftServer server = player.m_20194_();
        if (server == null) {
            return false;
        }
        return server.m_129792_() && !server.m_6992_();
    }

    public static boolean isLanGame(Player player) {
        MinecraftServer server = player.m_20194_();
        if (server == null) {
            return false;
        }
        return server.m_129792_() && server.m_6992_();
    }

    public static boolean isLanHost(Player player) {
        MinecraftServer server = player.m_20194_();
        if (server == null) {
            return false;
        }
        if (!server.m_129792_() || !server.m_6992_()) {
            return false;
        }
        return GameModeUtil.isHostPlayer(server, player);
    }

    public static boolean isLanClient(Player player) {
        MinecraftServer server = player.m_20194_();
        if (server == null) {
            return false;
        }
        if (!server.m_129792_() || !server.m_6992_()) {
            return false;
        }
        return !GameModeUtil.isHostPlayer(server, player);
    }

    public static boolean isDedicatedServer(Player player) {
        MinecraftServer server = player.m_20194_();
        if (server == null) {
            return false;
        }
        return server.m_6982_();
    }

    private static boolean isHostPlayer(MinecraftServer server, Player player) {
        GameProfile hostProfile = server.m_236731_();
        if (hostProfile == null) {
            return false;
        }
        return hostProfile.getId() != null && hostProfile.getId().equals(player.m_20148_());
    }
}

