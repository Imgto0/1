# Lowercase Everywhere (Fabric 26.3)

Client-side mod that forces rendered Minecraft text to lowercase using a global text-decoding hook (`StringDecomposer`). This is not limited to vanilla item IDs or a list of known items: it applies to text as it is rendered, including:

- vanilla and modded item names
- custom/anvil-renamed item names
- inventory, hotbar, held-item name, and tooltip text
- GUI labels, buttons, menus, titles, and other Minecraft UI text
- formatted/styled text (formatting styles are retained)

Chat is explicitly bypassed and keeps its original capitalization.

The mod changes the displayed text, not the stored item name, component, NBT, or server data. `Locale.ROOT` is used so lowercasing is not dependent on the player's system language.

## Build

Requires JDK 25 and Gradle 9.7.1. Run `gradle clean build`. The remapped mod JAR is produced in `build/libs/`.

A GitHub Actions workflow is included (`Actions` → `Build Fabric Mod` → `Run workflow`) and uploads the JAR as an artifact.
