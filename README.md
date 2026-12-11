# Low-End RPG — Lightweight Fabric RPG Starter Mod

Low-End RPG is a lightweight RPG starter mod for Minecraft built on the Fabric mod loader, designed for computers with limited hardware such as integrated graphics, no dedicated GPU, and 8 GB of RAM. Instead of adding heavy content, it provides a small but solid RPG foundation: a custom Adventurer Token item, an in-game guide command, and a welcome system for new players, all implemented with no per-tick systems, custom mobs, particles, or world generation so that performance stays smooth on weak machines.

## Features

- Custom **Adventurer Token** item with its own texture, registered in the Ingredients creative tab.
- **`/rpgguide` command** that sends a short starting guide to the player.
- **Welcome message** shown to every player when they join a world.
- Extremely small footprint: no per-tick logic, no custom entities, no particles, no world generation, no large client assets.

## Requirements

- Minecraft 1.21.11
- Fabric Loader 0.20.1 or newer
- Fabric API (any recent version)
- Java 21 or newer

## Install

1. Install the Fabric Loader for Minecraft 1.21.11 using the official Fabric installer.
2. Download the matching Fabric API jar and place it in your Minecraft `mods` folder.
3. Place the built `lowendrpg-1.0.0.jar` into the same `mods` folder.
4. Launch the game using the Fabric profile.

## Use

1. Create or join a world.
2. On joining, you will see the welcome message telling you how to begin.
3. Type `/rpgguide` to receive the starting guide message.
4. Open the creative inventory (Ingredients tab) to find the Adventurer Token item and use it as your first quest keepsake.

## Performance tips

The mod does not change your graphics settings automatically. For best results on a low-end PC, lower your render distance and disable optional visual effects in the game's video settings.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/e4a2b9c3-61d5-41b5-abcf-d19c5bae0685?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=e4a2b9c3-61d5-41b5-abcf-d19c5bae0685
