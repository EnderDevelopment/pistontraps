package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {
    private TrapPlacer placer;
    private int trapDurationSeconds = 10;

    @Override
    public void onEnable() {
        TrapTool.init(this);
        placer = new TrapPlacer(this);
        Bukkit.getPluginManager().registerEvents(new TrapListener(this), this);
        getLogger().info("Diamond piston trap tool enabled.");
    }

    @Override
    public void onDisable() {
        if (placer != null) {
            placer.revertAll();
        }
    }

    public TrapPlacer placer() {
        return placer;
    }

    public int trapDurationSeconds() {
        return trapDurationSeconds;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Players only.").color(NamedTextColor.RED));
            return true;
        }
        player.getInventory().addItem(TrapTool.create());
        player.sendMessage(Component.text("You received the Trap Tool!").color(NamedTextColor.GOLD));
        return true;
    }
}
