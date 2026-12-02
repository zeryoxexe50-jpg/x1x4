# x1x4 (Forge 1.8.9, client-side, visual only)

Build: install JDK 8, then in this folder run `gradlew setupDecompWorkspace` and `gradlew build`
(copy a Gradle wrapper for ForgeGradle 2.1 into this folder, or use an installed Gradle 2.x).
The jar is created in build/libs. Put it in the mods folder of a Forge 1.8.9 profile.

In game: RIGHT SHIFT opens the menu (HUD, FPS, ping, coordinates, hit effect).

pack/ is a texture pack skeleton: add PNGs under pack/assets/minecraft/textures/ and zip the
contents of pack/ so that pack.mcmeta is at the zip root.
pack_format: 1 = 1.8.x, 2 = 1.9-1.10, 3 = 1.11-1.12, 4 = 1.13-1.14.
