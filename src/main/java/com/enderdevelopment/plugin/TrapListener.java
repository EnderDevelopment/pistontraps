package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class TrapListener implements Listener {
    private final Main plugin;

    public TrapListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Player player = event.getPlayer();
        ItemStack tool = player.getInventory().getItemInMainHand();
        if (!TrapTool.isTrapTool(tool)) {
            return;
        }
        event.setCancelled(true);
        String modeName = tool.getItemMeta().getPersistentDataContainer()
                .get(TrapTool.modeKey, PersistentDataType.STRING);
        if (modeName == null) {
            return;
        }
        try {
            TrapMode.valueOf(modeName);
        } catch (IllegalArgumentException e) {
            return;
        }
        TrapMode mode = TrapMode.valueOf(modeName);
        Block base = event.getClickedBlock();
        if (base == null) {
            return;
        }
        if (player.isSneaking()) {
            TrapMode next = mode.next();
            tool.editMeta(meta -> meta.getPersistentDataContainer()
                    .set(TrapTool.modeKey, PersistentDataType.STRING, next.name()));
            player.sendMessage(Component.text("Trap mode: " + next.label()).color(NamedTextColor.AQUA));
            return;
        }
        boolean ok = plugin.placer().place(player, base, mode);
        if (ok) {
            player.sendMessage(Component.text(mode.label() + " armed!").color(NamedTextColor.GREEN));
        } else {
            player.sendMessage(Component.text("Cannot place a trap there.").color(NamedTextColor.RED));
        }
    }
}
