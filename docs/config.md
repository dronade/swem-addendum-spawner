## What is a config?
- A config file is where you can change how the mod works. For this mod, you can choose which breeds spawn, which biomes they spawn in, and how large their herds are. The file is plain text, so you can edit it with a text editor.

## Where to find the config?
- For most players this will be in your Minecraft instances' `config` folder on the computer you run the game from. The file is named `addendumspawner-common.toml`. Please keep a backup before changing anything.
If you haven’t changed it, the mod uses the default settings: all breeds are enabled, and foals don’t spawn with herds.

**After changing the config**, you **must** restart Minecraft or the server for changes to take effect.

## Key settings explained
- **spawnFoals:** `true`/`false` — if `true`, foals (baby horses) can spawn with herds. Default: `false`. Note: if you enable this, you must have foals coats added to your resource pack.
- **breeds:** A section that contains one entry per breed. Each breed exposes:
  - **enabled:** `true`/`false` — whether that breed can spawn naturally.
  - **weight:** integer — spawn weight used when this breed is added to biome spawn tables. Higher weights make a breed more likely to be picked to spawn. Guidance:
    - If you enable many breeds in the same biomes, consider lowering individual weights to keep overall spawn rates balanced.
    - If you only enable a few breeds, you can bump their weights so they appear more often.
    - If you do decide to increase weights, try to keep weights at or below `5` for parity with common horse spawn rates — extremely high weights can crowd out other creatures.
  - **minCount:** integer — minimum group size when the breed spawns (the smallest herd you can get).
  - **maxCount:** integer — maximum group size when the breed spawns (always treated as >= `minCount`). These values control herd sizes: for example `minCount = 1` and `maxCount = 4` means single animals up to groups of four may spawn.
  - **biome_whitelist:** array of biome ids — only these biome ids may spawn the breed (example id: `minecraft:plains`). Use namespaced IDs in the form `namespace:biome_name`.
    - Examples:
      - Vanilla biomes: `minecraft:plains`, `minecraft:desert`, `minecraft:dark_forest`.
      - Modded biomes: `modid:your_biome_name` (e.g. `biomesoplenty:coniferous_forest`, `regions_unexplored:barley_fields`).
    - If you're not sure of a biome id, check the mod's documentation or the game logs when entering the biome (some mods print biome ids), or use an in-game datapack/mod that shows biome ids.

## Examples

To stop Arabians from spawning, find their section and set `enabled` to `false`:

```
[breeds.arabian]
enabled = false
```

To change the Mustang's spawn chance and herd size, update its `weight`, `minCount`, and `maxCount` values. This example makes Mustang herds range from two to five horses:

```
[breeds.mustang]
weight = 5
minCount = 2
maxCount = 5
```

To let American Quarter Horses spawn in a modded biome, add that biome's ID to `biome_whitelist`. Put each ID in quotes and separate them with commas:

```
[breeds.american_quarter_horse]
biome_whitelist = ["minecraft:plains", "minecraft:savanna", "biomesoplenty:coniferous_forest"]
```

## Helpful notes
- Keep a backup of the file before editing. If the config stops loading, check the game log for errors or remove the config file to let the mod create it again.
- Biome IDs need a namespace, such as `minecraft:desert`. For modded biomes, use the ID provided by that biome's mod.
- If a breed does not spawn where expected, check that it is enabled and that the biome is in its `biome_whitelist`.
- SWEM Addendum horses need compatible coats in your resource pack. Without them, horses may appear black. Foals need foal coats too if you enable `spawnFoals`.
- If you're testing spawn changes, try them in a new or test world first.

## Playing on a server
On a dedicated server, the server's config controls spawning. Changing the file on your own computer will not change the server. Ask the server owner to update it if you do not have access. Restart Minecraft or the server after changing the config.

If you still need help, ask in my [Discord support channel](https://discord.gg/Mk9hVzEj7m).
