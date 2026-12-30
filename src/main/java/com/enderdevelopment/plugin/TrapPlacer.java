package com.enderdevelopment.plugin;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Places trap blocks and undoes them later. */
public final class TrapPlacer {
    private final Main plugin;
    private final Map<Location, List<Block>> traps = new HashMap<>();

    public TrapPlacer(Main plugin) {
        this.plugin = plugin;
    }

    public boolean place(Player player, Block base, TrapMode mode) {
        List<Block> changed = switch (mode) {
            case SPIKE -> spike(base);
            case CAGE -> cage(base);
            case PIT -> pit(base);
        };
        if (changed.isEmpty()) {
            return false;
        }
        traps.put(base.getLocation(), new ArrayList<>(changed));
        Bukkit.getScheduler().runTaskLater(plugin, () -> revert(base.getLocation()),
                20L * plugin.trapDurationSeconds());
        return true;
    }

    private List<Block> spike(Block base) {
        Block top = base.getRelative(0, 1, 0);
        top.setType(Material.POINTED_DRIPSTONE, false);
        return List.of(top);
    }

    private List<Block> cage(Block base) {
        List<Block> changed = new ArrayList<>();
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                if (Math.abs(x) == 1 || Math.abs(z) == 1) {
                    Block side = base.getRelative(x, 1, z);
                    side.setType(Material.IRON_BARS, false);
                    changed.add(side);
                }
            }
        }
        Block roof = base.getRelative(0, 2, 0);
        roof.setType(Material.IRON_BLOCK, false);
        changed.add(roof);
        return changed;
    }

    private List<Block> pit(Block base) {
        List<Block> changed = new ArrayList<>();
        for (int y = 0; y <= 3; y++) {
            Block b = base.getRelative(0, y, 0);
            changed.add(b);
            b.setType(Material.AIR, false);
        }
        return changed;
    }

    public void revert(Location base) {
        List<Block> changed = traps.remove(base);
        if (changed == null) {
            return;
        }
        for (int i = changed.size() - 1; i >= 0; i--) {
            changed.get(i).setType(Material.AIR, false);
        }
    }

    public void revertAll() {
        for (Location loc : new ArrayList<>(traps.keySet())) {
            revert(loc);
        }
    }
}
