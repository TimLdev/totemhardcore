package dev.tim.totemHardcore.task;

import dev.tim.totemHardcore.TotemHardcore;
import dev.tim.totemHardcore.util.ChatUtil;
import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Date;

public class SpectatingTask extends BukkitRunnable {

    private final TotemHardcore plugin;

    private final Player player;

    private int timeSpectating;

    public SpectatingTask(TotemHardcore plugin, Player player){
        this.plugin = plugin;
        this.player = player;
        timeSpectating = 0;
    }

    public void start(){
        runTaskTimer(plugin, 0, 20);
    }

    public void banPlayer(Player player){
        FileConfiguration config = plugin.getConfig();
        Date expires = new Date(System.currentTimeMillis() + config.getInt("ban-time") * 60 * 1000);
        Bukkit.getBanList(BanList.Type.NAME).addBan(player.getName(), ChatUtil.translate(config.getString("ban-reason")), expires, null);

        plugin.getDataManager().setIsBanned(player, true);
    }

    @Override
    public void run() {
        if(Bukkit.getPlayer(player.getUniqueId()) == null){
            cancel();
            banPlayer(player);
            return;
        }
        timeSpectating++;
        if(timeSpectating == plugin.getConfig().getInt("spectating-time")){
            banPlayer(player);
            player.kickPlayer(ChatUtil.translate(plugin.getConfig().getString("ban-reason")));
            cancel();
        }
    }

}
