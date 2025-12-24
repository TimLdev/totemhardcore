package dev.tim.totemHardcore.listener;

import dev.tim.totemHardcore.TotemHardcore;
import dev.tim.totemHardcore.manager.DataManager;
import dev.tim.totemHardcore.task.SpectatingTask;
import dev.tim.totemHardcore.util.ChatUtil;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    private final TotemHardcore plugin;

    public DeathListener(TotemHardcore plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event){
        Player player = event.getEntity();

        DataManager dataManager = plugin.getDataManager();

        if(dataManager.getGracePeriodLeft(player) <= 0){
            event.setDeathMessage("");
            player.sendMessage(ChatUtil.translate(plugin.getConfig().getString("player-death-message")));
            String globalMessage = plugin.getConfig().getString("global-death-message").replaceAll("%PLAYER%", player.getDisplayName());
            Bukkit.broadcastMessage(ChatUtil.translate(globalMessage));

            player.setGameMode(GameMode.SPECTATOR);
            new SpectatingTask(plugin, player).start();
        }
    }

}
