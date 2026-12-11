package com.redcat.allbedrockskins;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class AllBedrockSkinsPlugin extends JavaPlugin implements Listener {

    private BedrockSkinSyncManager syncManager;

    @Override
    public void onEnable() {
        this.syncManager = new BedrockSkinSyncManager(this);

        Bukkit.getPluginManager().registerEvents(this, this);
        syncManager.startPeriodicSync();

        getLogger().info("AllBedrockSkins (Spigot Edition) enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("AllBedrockSkins (Spigot Edition) disabled.");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        // Sync skin 3 seconds (60 ticks) and 10 seconds (200 ticks) after join
        Bukkit.getScheduler().runTaskLater(this, () -> syncManager.syncBedrockSkin(player), 60L);
        Bukkit.getScheduler().runTaskLater(this, () -> syncManager.syncBedrockSkin(player), 200L);
    }
}