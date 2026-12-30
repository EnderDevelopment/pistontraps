# PistonTraps - Minecraft Trap Tool Plugin

PistonTraps is a lightweight Minecraft server plugin (Paper/Spigot API 1.21) that gives players a special diamond tool for placing temporary traps. With the Trap Tool in hand, players can arm three kinds of traps - a Spike Trap (pointed dripstone), a Cage Trap (iron bars with an iron block roof), and a Pit Trap (removes blocks to open a hole) - each of which reverts automatically after a configurable duration, making it perfect for mini-games, adventure maps, and prank events on Minecraft servers.

## Install

1. Build the plugin with Maven (Java 21 required): run `mvn package` in the project root. The resulting jar is `target/plugin.jar`.
2. Copy `plugin.jar` into your server's `plugins` folder.
3. Restart or reload the server. The plugin requires a Paper or Spigot server running Minecraft 1.21 or newer with `api-version: 1.21`.
4. On startup, the console will show `Diamond piston trap tool enabled.` when the plugin is loaded.

## Use

1. In game, run the `/traptool` command. You must be a player; you will receive the Trap Tool (an unbreakable diamond pickaxe named "Trap Tool").
2. Right-click a block with the Trap Tool to arm the currently selected trap at that location.
3. Sneak + right-click with the Trap Tool to cycle the trap mode between Spike Trap, Cage Trap, and Pit Trap. A chat message confirms the selected mode.
4. Each trap lasts 10 seconds by default (see `trapDurationSeconds` in the source) and then automatically reverts: spike and cage blocks are removed, and the pit refills behavior reverts placed changes.
5. Traps are also reverted on server shutdown or plugin disable, so no leftover blocks remain.

Trap types:

- Spike Trap: places a pointed dripstone above the clicked block.
- Cage Trap: surrounds the clicked block with iron bars one block up and caps it with an iron block.
- Pit Trap: removes the clicked block and the three blocks below it, creating a temporary hole.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/c347e05b-b89f-4f17-9eed-e394155e4378?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=c347e05b-b89f-4f17-9eed-e394155e4378
