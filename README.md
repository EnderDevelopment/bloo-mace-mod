# Blood Mace Mod

Blood Mace is a Minecraft Fabric mod for Minecraft 1.21.11 that adds a single new weapon: the Blood Mace, a mace that shoots blood. Right-clicking with the Blood Mace fires a blood beam that travels up to 32 blocks, leaving a trail of damage-indicator (blood) particles, and damages any living entities near the impact point for 12 attack damage. The weapon has a short 1-second cooldown between uses, plays a wither hurt sound when fired, and appears in the Combat creative tab.

## Install

1. Install the Fabric Loader for Minecraft 1.21.11 (loader 0.20.1 or newer).
2. Download and install Fabric API and place its jar in your `mods` folder.
3. Install Java 21 or newer.
4. Place the Blood Mace mod jar (or build it yourself, see below) into your `mods` folder.
5. Launch the game with the Fabric profile.

To build from source:

1. Clone this repository.
2. Run `./gradlew build` (Linux/macOS) or `gradlew build` (Windows).
3. Find the built jar in `build/libs/` and copy it to your `mods` folder.

## Use

1. Start a world (creative or survival).
2. Get the Blood Mace:
   - In creative mode, find it in the Combat tab of the creative inventory.
   - With cheats/commands enabled, run: `/give @s bloodmace:blood_mace`
3. Aim at a target up to 32 blocks away.
4. Right-click to fire the blood beam:
   - A particle trail of blood shoots toward where you are looking.
   - Living entities within 1 block of the impact point take 12 damage.
5. Wait 1 second (20 ticks) for the cooldown before firing again.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/5a0810f4-7d99-4e56-a986-8ea9d20fa3a1?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=5a0810f4-7d99-4e56-a986-8ea9d20fa3a1
