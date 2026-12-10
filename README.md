<img src="fabric/src/main/resources/assets/obs_overlay/icon.png" alt="Logo" height="128" />

# OBS Overlay
#### Hide things from OBS stream by making them an overlay.
**[Vulkan beta builds &nearr;](https://github.com/half-drop/obs-overlay/actions?query=branch%3Afeat%2Fvulkan-26.3)** • **[26.3 builds &nearr;](https://github.com/half-drop/obs-overlay/actions?query=branch%3A26.3)** • **[Releases &nearr;](https://github.com/half-drop/obs-overlay/releases)** • **[Upstream Modrinth &nearr;](https://modrinth.com/mod/obs-overlay)** • **[Upstream CurseForge &nearr;](https://www.curseforge.com/minecraft/mc-mods/obs-overlay)**
<br><br>
<br/>

![Preview](.github/preview.png)

## Installation

This mod is **client-only**. This branch targets **Minecraft 26.4 / Java 25** with the experimental Vulkan and existing OpenGL backends. Keep your 26.3 recording instance separate; do not replace its JAR or settings with a development build from this branch.

Use a successful [26.4 branch build](https://github.com/half-drop/obs-overlay/actions?query=branch%3Aport%2Fminecraft-26.4) with the matching dependencies below. The Vulkan native library is bundled in the JAR; a system-wide Vulkan layer registration is not needed.

Minecraft 26.4 defaults to Vulkan where supported. Start with **Prefer DXGI Present** off on Windows. In OBS, use **Game Capture** and verify the test icon in a **saved recording** before hiding any private content. Display Capture and Window Capture may include the player's private HUD, and a successful build does not prove capture isolation. See the [Windows recording protocol](docs/WINDOWS_OBS_ACCEPTANCE.md).

The published [26.3 Vulkan beta](https://github.com/half-drop/obs-overlay/releases/tag/26.3/2.3.0-beta.1) and [26.3 OpenGL builds](https://github.com/half-drop/obs-overlay/releases/tag/26.3/2.2.0) remain unchanged. The Windows recording result and strict presentation-resource retirement are still outstanding.

### Dependencies

| Loader | Required dependencies | Optional |
| --- | --- | --- |
| Fabric Loader 0.20.1+ | Fabric API 0.169.2+26.4; Cloth Config 26.4.162+ | Mod Menu 22.0.0-rc.1 |
| NeoForge 26.4.0.4-beta+ | Cloth Config 26.4.162+ for NeoForge | — |

Use dependency releases that explicitly support Minecraft 26.4.

## Features

> [!NOTE]
> Modern Minecraft uses deferred world and GUI rendering. The Minecraft 26.4 port targets the HUD elements and screens listed below. In-world element and name-tag hiding remain unavailable and are excluded from the settings.

This mod lets you hide any combination of the following components:

### In-world elements (available up to Minecraft 1.21.4)

- Name tags
- Text on signs
- Maps
- Chests
- Banner patterns
- Beacon

### HUD elements

- Debug menu (F3)
- Chat (excluding input bar)
- Chat input bar
- Player list (TAB)
- Subtitles (accessibility)
- Scoreboard
- Title and Subtitle from /title
- Actionbar from /title
- Effect display
- Main HUD (health, hunger, armor, experience, hotbar)

Additionally this mod lets you hide any combination of the following *screens*:

- Survival inventory
- Creative inventory
- Pause menu
- Command block screen
- Any HandledScreen by it's ID (e.g. `minecraft:anvil`, `minecraft:furnace`)
- All ingame screens

By default only Debug menu (F3) is hidden.

> [!WARNING]
> There is a possibility OBS might capture the HUD if started before game. If you hide any confidential information, make sure to double-check that it's not visible in the stream.<br><br>
> For additional safety you can enable test icon, which is displayed all the time and should not be visible on stream. It should let you check if the mod is working correctly.<br><br>
> **I am not responsible for any confidential information accidentally shown on stream.**

## Usage

Mod settings can be accessed by:
- Clicking `Settings` -> `Video Settings` -> `OBS Overlay settings`
- Opening mod settings through ModMenu (Fabric only)
- Opening mod settings through the Mods menu (NeoForge only)

![Settings](.github/settings.png)

## API

If you want to add support for your own HUD components you can use API provided by this mod.\
Check [API documentation](API.md) for more information.

## Building

Use Java 25 and the included Gradle wrapper. Build both native libraries first and place their resource trees in `build/native-resources`, as described in [the native build instructions](docs/VULKAN.md#building). The GitHub Actions workflow performs these steps automatically.

```sh
./gradlew :fabric:build :neoforge:build
```

The installable JARs are `fabric/build/libs/obs_overlay-fabric-2.3.0-beta.2.jar` and `neoforge/build/libs/obs_overlay-neoforge-2.3.0-beta.2.jar`. Files ending in `-sources.jar` contain source code for development.

## License

[MIT](LICENSE)
