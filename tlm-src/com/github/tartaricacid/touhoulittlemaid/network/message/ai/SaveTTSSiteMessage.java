/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.network.NetworkEvent$Context
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.network.message.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.AvailableSites;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializerRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ServiceType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.Site;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SyncAISitesMessage;
import com.github.tartaricacid.touhoulittlemaid.util.GameModeUtil;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public record SaveTTSSiteMessage(Action action, @Nullable String siteId, boolean enabled, @Nullable TTSSite site) {
    public static SaveTTSSiteMessage update(TTSSite site) {
        return new SaveTTSSiteMessage(Action.UPDATE, site.id(), site.enabled(), site);
    }

    public static SaveTTSSiteMessage toggle(String siteId, boolean enabled) {
        return new SaveTTSSiteMessage(Action.TOGGLE, siteId, enabled, null);
    }

    public static void encode(SaveTTSSiteMessage message, FriendlyByteBuf buf) {
        buf.m_130070_(message.action.name());
        buf.m_130070_(StringUtils.defaultString((String)message.siteId));
        buf.writeBoolean(message.enabled);
        boolean writeSite = message.site != null && message.action == Action.UPDATE;
        buf.writeBoolean(writeSite);
        if (writeSite) {
            buf.m_130070_(message.site.getApiType());
            SerializableSite<TTSSite> serializer = SaveTTSSiteMessage.getSerializer(message.site.getApiType());
            if (serializer != null) {
                serializer.writeToNetwork(message.site, buf);
            }
        }
    }

    public static SaveTTSSiteMessage decode(FriendlyByteBuf buf) {
        Action action = Action.valueOf(buf.m_130277_());
        String siteId = StringUtils.trimToNull((String)buf.m_130277_());
        boolean enabled = buf.readBoolean();
        TTSSite site = null;
        if (buf.readBoolean()) {
            String apiType = buf.m_130277_();
            SerializableSite<TTSSite> serializer = SaveTTSSiteMessage.getSerializer(apiType);
            site = serializer == null ? null : serializer.fromNetwork(buf);
        }
        return new SaveTTSSiteMessage(action, siteId, enabled, site);
    }

    public static void handle(SaveTTSSiteMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> SaveTTSSiteMessage.onHandle(message, context.getSender()));
        }
        context.setPacketHandled(true);
    }

    private static void onHandle(SaveTTSSiteMessage message, @Nullable ServerPlayer player) {
        boolean changed;
        if (!GameModeUtil.canEditSite((Player)player)) {
            return;
        }
        switch (message.action) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case UPDATE: {
                boolean bl = SaveTTSSiteMessage.updateSite(message.site);
                break;
            }
            case TOGGLE: {
                boolean bl = changed = SaveTTSSiteMessage.toggleSite(message.siteId, message.enabled);
            }
        }
        if (!changed) {
            return;
        }
        AvailableSites.saveSites();
        NetworkHandler.sendToClientPlayer(new SyncAISitesMessage(AvailableSites.LLM_SITES, AvailableSites.TTS_SITES, true), (Player)player);
    }

    private static boolean updateSite(@Nullable TTSSite site) {
        if (site == null || StringUtils.isBlank((CharSequence)site.id())) {
            return false;
        }
        AvailableSites.TTS_SITES.put(site.id(), site);
        return true;
    }

    private static boolean toggleSite(@Nullable String siteId, boolean enabled) {
        if (StringUtils.isBlank((CharSequence)siteId)) {
            return false;
        }
        TTSSite site = AvailableSites.TTS_SITES.get(siteId);
        if (site == null) {
            return false;
        }
        site.setEnabled(enabled);
        return true;
    }

    private static SerializableSite<TTSSite> getSerializer(String apiType) {
        SerializableSite<? extends Site> serializer = SerializerRegister.getSerializer(ServiceType.TTS, apiType);
        if (serializer == null) {
            return null;
        }
        return serializer;
    }

    public static enum Action {
        UPDATE,
        TOGGLE;

    }
}

