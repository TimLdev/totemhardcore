package dev.tim.totemHardcore.listener;

import dev.tim.totemHardcore.TotemHardcore;
import dev.tim.totemHardcore.manager.DataManager;
import dev.tim.totemHardcore.task.GracePeriodMessageTask;
import dev.tim.totemHardcore.task.GracePeriodTask;
import dev.tim.totemHardcore.task.PvpProtectionTask;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    private final TotemHardcore plugin;

    public JoinListener(TotemHardcore plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        DataManager dataManager = plugin.getDataManager();

        if(!dataManager.containsPlayer(player)) {
            plugin.getDataManager().setupPlayer(player);
        }

        if(dataManager.isBanned(player)){
            dataManager.setupPlayer(player);
            player.setGameMode(GameMode.SURVIVAL);
        }

        if(dataManager.getGracePeriodLeft(player) != 0){
            new GracePeriodTask(plugin, player).start();
            new GracePeriodMessageTask(plugin, player).start();
        }

        if(dataManager.getPvpProtectionLeft(player) != 0){
            new PvpProtectionTask(plugin, player).start();
        }
    }

}
