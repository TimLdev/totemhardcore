package dev.tim.totemHardcore;

import dev.tim.totemHardcore.listener.DeathListener;
import dev.tim.totemHardcore.listener.PlayerHitListener;
import dev.tim.totemHardcore.listener.JoinListener;
import dev.tim.totemHardcore.manager.DataManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class TotemHardcore extends JavaPlugin {

    private DataManager dataManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        dataManager = new DataManager(this);
        dataManager.loadDataFile();

        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
        getServer().getPluginManager().registerEvents(new DeathListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerHitListener(this), this);
    }

    public DataManager getDataManager() {
        return dataManager;
    }
}
