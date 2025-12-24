package dev.tim.totemHardcore.manager;

import dev.tim.totemHardcore.TotemHardcore;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;

public class DataManager {

    private final TotemHardcore plugin;

    private File dataFile;
    private YamlConfiguration dataConfig;

    public DataManager(TotemHardcore plugin){
        this.plugin = plugin;
    }

    public void loadDataFile(){
        plugin.getDataFolder().mkdir();
        dataFile = new File(plugin.getDataFolder(), "data.yml");
        if(!dataFile.exists()){
            try {
                dataFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        dataConfig = YamlConfiguration.loadConfiguration(dataFile);
    }

    public boolean containsPlayer(Player player){
        return dataConfig.contains(player.getUniqueId().toString());
    }

    public void setupPlayer(Player player){
        dataConfig.set(player.getUniqueId() + ".grace-period-left", plugin.getConfig().getInt("grace-period"));
        dataConfig.set(player.getUniqueId() + ".pvp-protection-left", plugin.getConfig().getInt("pvp-protection"));
        dataConfig.set(player.getUniqueId() + ".isBanned", false);
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setGracePeriodLeft(Player player, int gracePeriodLeft){
        dataConfig.set(player.getUniqueId() + ".grace-period-left", gracePeriodLeft);
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setPvpProtectionLeft(Player player, int pvpProtectionLeft){
        dataConfig.set(player.getUniqueId() + ".pvp-protection-left", pvpProtectionLeft);
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setIsBanned(Player player, boolean isBanned){
        dataConfig.set(player.getUniqueId() + ".isBanned", isBanned);
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getGracePeriodLeft(Player player){
        return dataConfig.getInt(player.getUniqueId() + ".grace-period-left");
    }

    public int getPvpProtectionLeft(Player player){
        return dataConfig.getInt(player.getUniqueId() + ".pvp-protection-left");
    }

    public boolean isBanned(Player player){
        return dataConfig.getBoolean(player.getUniqueId() + ".isBanned");
    }

}
