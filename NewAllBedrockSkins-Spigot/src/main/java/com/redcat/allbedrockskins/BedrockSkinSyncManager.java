package com.redcat.allbedrockskins;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.profile.PlayerProfile;
import org.geysermc.floodgate.api.FloodgateApi;
import org.geysermc.floodgate.api.player.FloodgatePlayer;

import java.util.UUID;

public class BedrockSkinSyncManager {

    private final Plugin plugin;

    public BedrockSkinSyncManager(Plugin plugin) {
        this.plugin = plugin;
    }

    public void syncBedrockSkin(Player player) {
        if (player == null || !player.isOnline()) return;

        UUID uuid = player.getUniqueId();
        FloodgateApi api = FloodgateApi.getInstance();

        if (!api.isFloodgatePlayer(uuid)) {
            return;
        }

        FloodgatePlayer fgPlayer = api.getPlayer(uuid);
        if (fgPlayer == null) return;

        PlayerProfile profile = player.getPlayerProfile();
        if (profile.getTextures().getSkin() == null) {
            profile.update().thenAccept(updatedProfile ->
                    Bukkit.getScheduler().runTask(plugin, () -> {
                        if (player.isOnline()) {
                            refreshPlayerForOthers(player);
                        }
                    })
            );
        } else {
            refreshPlayerForOthers(player);
        }
    }

    private void refreshPlayerForOthers(Player target) {
        for (Player viewer : Bukkit.getOnlinePlayers()) {
            if (!viewer.equals(target) && viewer.canSee(target)) {
                viewer.hidePlayer(plugin, target);
                viewer.showPlayer(plugin, target);
            }
        }
    }

    public void startPeriodicSync() {
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                syncBedrockSkin(player);
            }
        }, 600L, 600L);
    }
}