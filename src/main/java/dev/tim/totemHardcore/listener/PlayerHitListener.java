package dev.tim.totemHardcore.listener;

import dev.tim.totemHardcore.TotemHardcore;
import dev.tim.totemHardcore.manager.DataManager;
import dev.tim.totemHardcore.util.ChatUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;

public class PlayerHitListener implements Listener {

    private final TotemHardcore plugin;

    public PlayerHitListener(TotemHardcore plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerHit(EntityDamageByEntityEvent event){
        if(!(event.getDamager() instanceof Player)) return;
        if(!(event.getEntity() instanceof Player)) return;

        DataManager dataManager = plugin.getDataManager();

        Player entity = (Player) event.getEntity();
        Player damager = (Player) event.getDamager();

        if(dataManager.getPvpProtectionLeft(damager) > 0){
            event.setCancelled(true);
        }

        if(dataManager.getPvpProtectionLeft(entity) > 0){
            damager.sendMessage(ChatUtil.translate(plugin.getConfig().getString("pvp-protection-hit-message")));
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event){
        if(!(event.getHitEntity() instanceof Player entity)) return;

        DataManager dataManager = plugin.getDataManager();

        if(dataManager.getPvpProtectionLeft(entity) > 0){
            event.setCancelled(true);
        }
    }

}