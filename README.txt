# Orbital Fishing Cannon — Minecraft 26.3 build configuration patch

This patch fixes the exact dependency-resolution error in the supplied Actions log:
`Could not find net.fabricmc:yarn:26.3+build.1`.

Minecraft 26.1 and newer are unobfuscated. Fabric's current guidance is to use the
non-remapping Loom plugin and not declare Yarn mappings. This patch therefore:
- switches `fabric-loom` to `net.fabricmc.fabric-loom`;
- removes the nonexistent Yarn mappings dependency;
- updates the 26.3 Fabric Loader, Fabric API, and Mod Menu versions;
- keeps Java 25.

## Apply to the existing GitHub repository

At the repository root, replace these files with the matching files in this patch:
1. `build.gradle`
2. `gradle.properties`
3. `settings.gradle`

Do not upload this ZIP into the repository as one file. Extract it first, then replace
the three files at the root of the repository. Commit and push, then rerun Actions.

## Important next step

This patch addresses the Yarn dependency-resolution failure only. The existing Java
source may still have old Yarn class/package names (for example `MinecraftClient`,
`net.minecraft.item.*`, or `net.minecraft.util.*`). Those names must be ported to the
official Minecraft 26.3 names before Java compilation can succeed. If the next build
fails at `compileJava`, share the complete error log and the affected source files.
