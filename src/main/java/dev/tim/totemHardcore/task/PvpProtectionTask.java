package dev.tim.totemHardcore.task;

import dev.tim.totemHardcore.TotemHardcore;
import dev.tim.totemHardcore.manager.DataManager;
import dev.tim.totemHardcore.util.ChatUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class PvpProtectionTask extends BukkitRunnable {

    private final TotemHardcore plugin;

    private final Player player;

    private int counter;

    public PvpProtectionTask(TotemHardcore plugin, Player player){
        this.plugin = plugin;
        this.player = player;
        counter = 0;
    }

    public void start(){
        runTaskTimer(plugin, 0, 20);
    }

    @Override
    public void run() {
        if(Bukkit.getPlayer(player.getUniqueId()) == null){
            cancel();
            return;
        }
        counter++;
        if(counter == 60){
            DataManager dataManager = plugin.getDataManager();
            dataManager.setPvpProtectionLeft(player, dataManager.getPvpProtectionLeft(player) - 1);
            if(dataManager.getPvpProtectionLeft(player) <= 0){
                cancel();
                player.sendMessage(ChatUtil.translate(plugin.getConfig().getString("pvp-protection-ended-message")));
            }
            counter = 0;
        }
    }

}
