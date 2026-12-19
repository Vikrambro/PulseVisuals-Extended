# PulseVisuals Extended — client project

**Target:** Minecraft Java 1.21.11 · Fabric Loader 0.18.1 · Java 21 · Fabric API 0.141.7+1.21.11.

## Important format note
A Fabric mod is a `.jar`, not an `.exe`. Windows can use the `.bat` build helper below; the resulting JAR is copied into `.minecraft/mods`. This project does not ship a fake EXE wrapper.

## Build on Windows
1. Install a 64-bit JDK 21 and make sure `java -version` reports 21.
2. Install Gradle 8.14+ (or open this folder in IntelliJ IDEA and let Gradle import the project).
3. Run `build.bat` or `gradle build`.
4. The mod JAR will be in `build/libs/`.
5. Install Fabric Loader for Minecraft 1.21.11, then put the JAR and Fabric API JAR into `%appdata%\.minecraft\mods`.
6. Launch the Fabric 1.21.11 profile. Press **F7** in-game.

## Included in this starter build
- Client-only Fabric entrypoint and F7 keybind.
- Searchable category-based Click GUI.
- JSON configuration at `.minecraft/config/pulsevisuals.json`.
- Module registry with Visuals/Hitboxes/Particles/HUD/World/Cosmetics/Info categories.
- Independent module toggles and persisted enabled states.
- Extensible config maps for colors, numeric values and keybinds.

## Module registry
Hitboxes: Entity Hitboxes, Players, Mobs, Dropped Items, Projectiles, Look Direction.
HUD: Target HUD, Coordinates, FPS Counter, Keystrokes, Watermark.
Particles: Hit Particles, Ambient Particles, Trails.
World: World Tint, Fullbright, Block Highlight, Chest Highlight, Item Highlight.
Cosmetics: Friend Marks.
Info: Target Info, Biome Info.

## Current implementation status — read before use
This is a **starter implementation**, not a finished recreation of every feature in the request. The GUI, keybind, module registry and JSON persistence are implemented. The rendering backends for the advanced hitbox modes, target ESP, damage events, trajectories, sky shaders, inventory preview, armor/potion HUD, auction helpers and cosmetic capes are not implemented yet. Their module entries are placeholders and do not claim to render anything. In particular, do not treat the current Hitboxes toggles as functional hitbox rendering.

The reason is technical: Minecraft 1.21.11 changed important world-render extraction/rendering APIs. Each renderer needs to be implemented and tested against the exact mappings and Fabric API build, rather than shipping unverified mixins that may crash the client. This project intentionally contains no combat, movement, attack, entity-interaction or packet manipulation code.

## Safety boundary
The project is client-only. It does not automate attacks, movement, interaction, targeting or inventory actions. Any future ESP/highlight implementation should remain a local visual overlay and should respect server rules.
