package sudark2.Sudark.mainProtector;

import org.bukkit.plugin.java.JavaPlugin;
import sudark2.Sudark.mainProtector.Command.CommandHandler;
import sudark2.Sudark.mainProtector.Command.CommandTabCompleter;
import sudark2.Sudark.mainProtector.File.FileManager;
import sudark2.Sudark.mainProtector.Listener.BlockListener;

public final class MainProtector extends JavaPlugin {

    @Override
    public void onEnable() {
        FileManager.init(this);
        getCommand("protect").setExecutor(new CommandHandler());
        getCommand("protect").setTabCompleter(new CommandTabCompleter());
        getServer().getPluginManager().registerEvents(new BlockListener(), this);
    }

    @Override
    public void onDisable() {
    }
}
