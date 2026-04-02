# RPG Data Pack Scan Results

## 1. NBT Pathing for RPGStats (Cardinal Components)
The data pack uses **RPGStats** as the primary stats engine. RPGStats integrates with **Cardinal Components** for data persistence.
- **Components used:** `rpgstats:stats` and `rpgstats:internal`.
- **NBT Pathing:** Cardinal Components usually stores data under a `cardinal_components` tag on the entity (player). For RPGStats, the path would typically be:
  `{cardinal_components: {"rpgstats:stats": {...}, "rpgstats:internal": {...}}}`
- **Note on Hwijin:** No direct references to "Hwijin" were found in the mod jars or data pack files. It is likely a project name or local reference for the specific RPG system built on top of RPGStats.

## 2. Command Syntax for Puffish Skills
Commands are triggered as rewards via the `puffish_skills:command` type in `definitions.json`.
- **Target Selectors:** Uses `@s` (self) and `@p` (nearest player).
- **Format Compatibility:** Commands often provide two versions for compatibility:
  - **Old NBT (pre-1.20.5):** `give @p potion{Potion:"..."} 1`
  - **New Component Syntax (1.20.5+):** `give @p potion[potion_contents={potion:"..."}] 1`
- **Context:** Commands are executed by the server when a skill is unlocked or triggered by an experience source.
- **Syntax Correction:** I discovered and fixed a syntax error in the potion reward commands where a space was present between `potion` and `[` (e.g., `potion [potion_contents...`). This space is invalid in Minecraft 1.21.

## 3. Redundant Execution Safety (State Guards)
Safety mechanisms to prevent redundant or abusive execution are implemented at the skill/experience system level:
- **Anti-Farming:** Puffish Skills includes `anti_farming` guards in `experience.json`:
  - `limit_per_chunk`: Restricts XP gain to a set amount of entities per chunk.
  - `reset_after_seconds`: Cooldown before XP can be gained from the same chunk again.
- **Conditional Experience:** Source definitions use a `condition` system (e.g., `!silk_touch & stone_like`) to ensure XP is only awarded under specific states.
- **Exclusive Connections:** The class tree uses `exclusive` connections in `connections.json` to prevent players from picking multiple base classes (e.g., once "The Warrior" is picked, other "root" classes become unavailable).
- **Implicit Guards:** Reward commands do not have explicit state checks (like `execute if score...`) because they are gated by the skill unlock itself, which is a one-time event per skill.
