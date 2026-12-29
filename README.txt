LOZEN CLIENT - Minecraft Java 1.21.11

This is the source project for a client-side Fabric mod.
Included in this first build:
- Lozen blue/dark HUD
- Live FPS counter
- WASD keystrokes display

Requirements:
- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18.1 or newer compatible release
- Fabric API for 1.21.11
- Java JDK 21
- Gradle support in IntelliJ IDEA

Build:
1. Extract this ZIP.
2. Open the LozenClient folder in IntelliJ IDEA as a Gradle project.
3. Make sure Gradle JVM is set to JDK 21.
4. Wait for Gradle to download Minecraft/Fabric dependencies.
5. Open the Gradle panel and run Tasks > build > build.
6. The compiled mod will be in build/libs/LozenClient-1.0.0.jar.

Install:
1. Install Fabric Loader for Minecraft 1.21.11.
2. Put the built LozenClient-1.0.0.jar into .minecraft/mods.
3. Also put the matching Fabric API jar into .minecraft/mods.
4. Launch the Fabric 1.21.11 profile.

Note:
This ZIP is source code, not the compiled .jar. The build must be run on your computer
because this environment does not have Gradle/dependency downloads available.
The HUD is informational; it does not provide combat automation or guarantee higher FPS.
