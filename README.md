# Enable Cheats Neoforged

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-green)
![NeoForge](https://img.shields.io/badge/Mod%20Loader-NeoForge-orange)
![Version](https://img.shields.io/github/v/release/Sykhasamann/enablecheatsneoforged)
![License](https://img.shields.io/badge/License-MIT-yellow)

A lightweight Minecraft mod that allows you to enable or disable cheats in singleplayer directly from the pause menu, without opening your world to LAN.

A modern NeoForge port of the original **Enable Cheats** mod by Modmuss50.

## Features

- Enable and disable cheats directly from the pause menu.
- No need to open your world to LAN.
- Cheat settings persist after saving and reloading your world.
- Colored confirmation messages.
- English and French translations.
- Lightweight and client-side only.
- No additional dependencies or Mixins.

## Requirements

| Requirement | Version |
|---|---|
| Minecraft | 26.3 |
| Mod loader | NeoForge |
| NeoForge tested version | 26.3.0.119 |

## Installation

1. Install NeoForge for Minecraft 26.3.
2. Download the mod from the Releases section.
3. Place the `.jar` file in your Minecraft `mods` folder.
4. Launch Minecraft and enjoy!

## Usage

1. Open a singleplayer world.
2. Press `Esc` to open the pause menu.
3. Click **Enable Cheats** to enable commands.
4. Click **Disable Cheats** to disable them again.

This mod is designed for local singleplayer worlds and does not grant permissions on multiplayer servers.

## Building from source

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

Build the mod:

```bash
./gradlew build
```

### Windows

Build the mod:

```bat
gradlew.bat build
```

### Build output

The compiled `.jar` file will be available in the `build/libs/` directory.

## Contributing

Contributions, translations, bug reports and suggestions are welcome!

Feel free to open an issue or submit a pull request.

## Modpacks

You are free to include this mod in public or private modpacks, in accordance with the MIT License.

## Credits

- [Modmuss50](https://github.com/modmuss50/EnableCheats) — Original Enable Cheats mod (2018).
- Sykhasamann — NeoForge port and maintenance (2026).

## License

This project is licensed under the [MIT License](LICENSE).

Copyright (c) 2018 Modmuss50

Copyright (c) 2026 Sykhasamann
