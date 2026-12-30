# Online Detector (UNOFFICIAL)

Keep a machine running while its owner is online. Place an Online Detector to bind it to yourself, or right-click an Advanced Online Detector to select an online player. Sneak and right-click to invert the signal.

Install on both client and server with Minecraft 1.21.1, Java 21, Fabric Loader 0.16.14+, Fabric API and Cloth Config 15.0.140+. Mod Menu is optional.

This unofficial Fabric port updates recipes, block data, rendering and networking. The server checks the selected player and supplies the matching head. Dedicated server tests covered both recipes, placement, saved owner data and 72 simulated redstone checks. The selection screen, rendering and live multiplayer connections remain untested.

Based on [Online Detector by andrew0030](https://www.curseforge.com/minecraft/mc-mods/online-detector-fabric) under LGPL-3.0-only. [Original source](https://github.com/andrew0030/OnlineDetector/tree/906f52c8146a8e8231e32b7e4182397c765aa22f) and [Fabric 1.21.1 port source](https://github.com/JustHari01/Online-Detector-1.21.1-Fabric-Port).

## Build and tests

Use Java 21 and Gradle 8.14.3. Run `gradle clean build` to produce the mod. In a disposable checkout with an isolated test world and the Minecraft EULA accepted, run `gradle -b server.gradle runServer`. The test modifies the world and exits. Never use a production save.

AI tools assisted with porting, testing, icon preparation and documentation.
