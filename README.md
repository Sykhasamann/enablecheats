# Enable Cheats

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-green)
![NeoForge](https://img.shields.io/badge/Mod%20Loader-NeoForge-orange)
![Fabric](https://img.shields.io/badge/Mod%20Loader-Fabric-dbd0b4)
![Version](https://img.shields.io/github/v/release/Sykhasamann/enablecheatsneoforged)
![License](https://img.shields.io/badge/License-MIT-yellow)

A lightweight Minecraft mod that allows you to enable or disable cheats in singleplayer directly from the pause menu, without opening your world to LAN.

A modern MultiLoader port of the original **Enable Cheats** mod by Modmuss50, supporting Fabric and NeoForge from a single codebase.

## Features

- Enable and disable cheats directly from the pause menu.
- No need to open your world to LAN.
- Cheat settings persist after saving and reloading your world.
- Colored confirmation messages.
- English and French translations.
- Lightweight and client-side only.
- No Mixins or additional abstraction libraries.
- No additional dependencies on NeoForge; Fabric API is required on Fabric.

## Requirements

| Requirement | Version |
|---|---|
| Minecraft | 26.3 |
| Java | 25 or newer |
| NeoForge | 26.3.0.118 or newer, for Minecraft 26.3 |
| Fabric Loader | 0.20.1 or newer |
| Fabric API | Required on Fabric (use a version compatible with Minecraft 26.3) |

## Installation

1. Install Fabric or NeoForge for Minecraft 26.3.
2. If using Fabric, install Fabric API.
3. Download the JAR matching your mod loader from the [Releases](../../releases) section.
4. Place the JAR in your Minecraft `mods` folder. Do not install both loader variants.
5. Launch Minecraft and enjoy!

## Usage

1. Open a singleplayer world.
2. Press `Esc` to open the pause menu.
3. Click **Enable Cheats** to enable commands.
4. Click **Disable Cheats** to disable them again.

This mod is designed for local singleplayer worlds and does not grant permissions on multiplayer servers.

## Building from source

Building requires JDK 25. The included Gradle wrapper manages the Gradle version.

Clone this repository:

```bash
git clone https://github.com/Sykhasamann/enablecheatsneoforged.git
cd enablecheatsneoforged
```

### Linux / macOS

Make the Gradle wrapper executable if necessary:

```bash
chmod +x gradlew
```

Build both loader variants:

```bash
./gradlew build
```

### Windows

Build both loader variants:

```bat
gradlew.bat build
```

### Build output

| Loader | Output directory | JAR |
|---|---|---|
| Fabric | `fabric/build/libs/` | `enablecheats-fabric-<version>.jar` |
| NeoForge | `neoforge/build/libs/` | `enablecheats-neoforge-<version>.jar` |

Use the regular JAR, not the `-sources.jar`, when installing the mod.

### Build or run a single loader

```bash
./gradlew :fabric:build
./gradlew :neoforge:build
./gradlew :fabric:runClient
./gradlew :neoforge:runClient
```

On Windows, replace `./gradlew` with `gradlew.bat` (or `.\gradlew.bat` in PowerShell).

## Project structure

```text
common/    # Shared Java code, translations and resources
fabric/    # Fabric entrypoint and metadata
neoforge/  # NeoForge entrypoint and metadata
```

Dependency and mod versions are centralized in `gradle.properties`.

## Contributing

Contributions, translations, bug reports and suggestions are welcome!

Feel free to open an issue or submit a pull request.

## Modpacks

You are free to include this mod in public or private modpacks, in accordance with the MIT License.

## Credits

- [Modmuss50](https://github.com/modmuss50/EnableCheats) — Original Enable Cheats mod (2018).
- Sykhasamann — Fabric and NeoForge ports, MultiLoader migration and maintenance (2026).

## License

This project is licensed under the [MIT License](LICENSE).

Copyright (c) 2018 Modmuss50

Copyright (c) 2026 Sykhasamann
