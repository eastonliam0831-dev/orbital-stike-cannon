# Orbital Fishing Cannon (client-side visual prototype)

A client-only Fabric mod project scaffold for Minecraft 26.3.

## Current behavior
- Hold a fishing rod and press **G** to trigger a cinematic orbital-beam particle effect at the block you are looking toward.
- Open the mod's settings through **Mod Menu** to change the visual effect size.
- The effect is client-side particles only. It does not create TNT, damage blocks, modify entities, or send attack packets to a server.

## Build
1. Install **Java 25**.
2. Check the current Fabric 26.3 versions for Minecraft, Yarn mappings, Fabric Loader, Fabric API, Fabric Loom, and Mod Menu.
3. Update the version values in `gradle.properties` if the published versions differ.
4. Run `gradle build` (or add the Gradle wrapper).
5. The jar will be in `build/libs/`.

GitHub Actions builds the project on pushes and pull requests and uploads the jar as an artifact.

## Controls
- **G** while holding a fishing rod: trigger the orbital display.
- Mod Menu → Orbital Fishing Cannon: adjust visual size.

## Compatibility note
Minecraft 26.3 APIs and dependency coordinates can change. This is a source project scaffold, not a verified precompiled jar. If Gradle reports an unavailable version, update the matching property using the official Fabric release metadata.
