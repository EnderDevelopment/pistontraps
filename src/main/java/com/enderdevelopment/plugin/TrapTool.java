package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

/** Holds the trap tool item and its data keys. */
public final class TrapTool {
    public static NamespacedKey modeKey;
    public static NamespacedKey selectedKey;

    public static void init(Main plugin) {
        modeKey = new NamespacedKey(plugin, "trap_mode");
        selectedKey = new NamespacedKey(plugin, "trap_selected");
    }

    public static ItemStack create() {
        ItemStack item = new ItemStack(Material.DIAMOND_PICKAXE);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        meta.displayName(Component.text("Trap Tool").color(NamedTextColor.AQUA));
        meta.lore(List.of(
                Component.text("Right-click a block to place a trap.").color(NamedTextColor.GRAY),
                Component.text("Sneak + right-click to cycle mode.").color(NamedTextColor.GRAY)
        ));
        meta.setUnbreakable(true);
        meta.getPersistentDataContainer().set(modeKey, PersistentDataType.STRING, TrapMode.SPIKE.name());
        meta.addEnchant(Enchantment.EFFICIENCY, 3, true);
        item.setItemMeta(meta);
        return item;
    }

    public static boolean isTrapTool(ItemStack item) {
        if (item == null || item.getType() != Material.DIAMOND_PICKAXE || !item.hasItemMeta()) {
            return false;
        }
        return item.getItemMeta().getPersistentDataContainer().has(modeKey, PersistentDataType.STRING);
    }
}
