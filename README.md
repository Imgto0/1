# Lowercase Everywhere — Minecraft 26.3 (Fabric)

Client-side mod intended to lowercase rendered Minecraft text while preserving chat messages and the chat input UI.

## Target
- Minecraft Java Edition 26.3
- Fabric Loader 0.19.5+
- Java 25+
- No Fabric API dependency is required.

## Build
Run `gradle build` with JDK 25 and internet access. The output jar should appear in `build/libs/`.

## Install
Put the built jar into the `mods` folder of the Minecraft 26.3 Fabric instance.

## Important status
This source project has not been compiled or runtime-tested in this environment. The environment used to prepare it has Java 21 only and cannot reach Maven/Fabric repositories, so no verified jar is included. In particular, mixin targets must be validated against the exact 26.3 client build before using this in a main instance.

On Windows, after installing JDK 25 and ensuring `java -version` reports 25, run `build.bat`. It downloads Gradle 9.7.1 if needed and runs the build. Internet access is required for Gradle and Fabric dependencies.
