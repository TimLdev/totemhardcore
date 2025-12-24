package dev.tim.totemHardcore.task;

import dev.tim.totemHardcore.TotemHardcore;
import dev.tim.totemHardcore.manager.DataManager;
import dev.tim.totemHardcore.util.ChatUtil;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class GracePeriodMessageTask extends BukkitRunnable {

    private final TotemHardcore plugin;

    private final Player player;

    public GracePeriodMessageTask(TotemHardcore plugin, Player player){
        this.plugin = plugin;
        this.player = player;
    }

    public void start(){
        runTaskTimer(plugin, 0, 20*2);
    }

    @Override
    public void run() {
        if(Bukkit.getPlayer(player.getUniqueId()) == null){
            cancel();
            return;
        }
        DataManager dataManager = plugin.getDataManager();

        String message = plugin.getConfig().getString("grace-period-hotbar-message").replaceAll("%MINUTES%", dataManager.getGracePeriodLeft(player) + "");
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(ChatUtil.translate(message)));

        if(dataManager.getGracePeriodLeft(player) <= 0){
            cancel();
        }
    }
}
