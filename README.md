# NewAllBedrockSkins

A Minecraft server plugin for GeyserMC + Floodgate environments that mitigates and resolves issues where Bedrock Edition player skins fail to sync or display properly for Java Edition clients and other players (such as appearing as default skins).

---
> ⚠️ **[Important Notice]**
> This code was created and tested for my own personal environment. Regarding future updates, bug reports, and fix requests, I may or may not address them when I feel like it (essentially unmaintained). If you happen to have any bug reports or questions, feel free to open a GitHub Issue—though I can only promise to look into them when I feel like it. This is released "as-is" primarily as a personal "memo / backup" or for anyone looking for a similar lightweight solution, so please keep that in mind before using.
---
## 🤖 Note on Development
The code for this plugin was created with the support of AI (Gemini). While I have basic programming knowledge, writing code completely from scratch is difficult, so I am very grateful for the AI's assistance.

---
## Overview

When a Bedrock Edition player joins a server, Geyser / Floodgate's skin fetching and conversion process may not finish in time during login, causing the player to appear as a default skin (Steve / Alex) to other players.

This plugin prevents missing skins by performing delayed checks after login and periodic re-synchronization, forcing surrounding players to reload (refresh) the target player's appearance.

## Features

- **Automatic Bedrock Player Detection**: Uses `FloodgateApi` to target only Bedrock Edition players joining via Geyser / Floodgate (Java Edition players are unaffected).
- **Staged Post-Login Sync**: Checks the skin profile and refreshes visibility in two stages after a player joins: at **3 seconds (60 ticks)** and **10 seconds (200 ticks)**.
- **Periodic Patrol Sync**: Checks the skin status of online Bedrock players every **30 seconds (600 ticks)** while the server is running and re-syncs them as needed.
- **Spigot & Paper Support**: Includes two separate build configurations—Spigot Edition and Paper Edition—to match your server environment.

## Requirements

- **Minecraft Server**: Spigot or Paper (`1.21` or later)
- **Java**: Java 21 or higher
- **Required Dependencies**:
  - [GeyserMC](https://geysermc.org/)
  - [Floodgate](https://geysermc.org/) (specified under `depend` in `plugin.yml`)

## Project Structure

```text
NewAllBedrockSkins/
├── NewAllBedrockSkins-Spigot/          # Spigot project
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/example/allbedrockskins/
│       │   ├── AllBedrockSkinsPlugin.java
│       │   └── BedrockSkinSyncManager.java
│       └── resources/
│           └── plugin.yml
│
└── NewAllBedrockSkins-Paper/           # Paper project
    ├── pom.xml
    └── src/main/
        ├── java/com/example/allbedrockskins/
        │   ├── AllBedrockSkinsPlugin.java
        │   └── BedrockSkinSyncManager.java
        └── resources/
            └── plugin.yml
```

## Building

Use Maven to generate the `.jar` file. Run the following command inside the directory matching your server software.

### Building for Spigot
```bash
cd NewAllBedrockSkins-Spigot
mvn clean package
```
Once built, `NewAllBedrockSkins-Spigot/target/NewAllBedrockSkins-Spigot-X.X.X.jar` will be generated.

### Building for Paper
```bash
cd NewAllBedrockSkins-Paper
mvn clean package
```
Once built, `NewAllBedrockSkins-Paper/target/NewAllBedrockSkins-Paper-X.X.X.jar` will be generated.

## Installation

1. Stop your server.
2. Ensure that **Geyser** and **Floodgate** are installed in your server's `plugins/` folder.
3. Place the `.jar` file corresponding to your server environment (Spigot or Paper) into the `plugins/` folder.
4. Start the server. Installation is complete when one of the following messages appears in the console:
   - Spigot Edition: `AllBedrockSkins (Spigot Edition) enabled.`
   - Paper Edition: `AllBedrockSkins (Paper Edition) enabled.`

## Notes & Limitations

- **3D Parts & Custom Capes**: Due to Java Edition client limitations, 3D parts specific to the Bedrock Character Creator (such as ears, wings, custom hairstyles, or body shapes) and unsigned custom capes cannot be rendered. Only standard skin textures are synced.
- **Proxy Environments (Velocity / BungeeCord)**: Make sure that the `key.pem` file in the `Floodgate` folder matches between your proxy and backend servers, and that `send-floodgate-data: true` is enabled in your proxy's Floodgate `config.yml`.