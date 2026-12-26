
# CHANGELOG

# 11.5

## Liminal Deep

- Added sublands level, between office and bliss

# 11.4

- Add 26.4 compatibility

## Fixes

 - Fix errors from concurrent entity spawning in SpawnPopulator
 - Fix ValhallaMMO Magic skill integration
 - Fix pasting blocks from structures and schematics with tile entity data on 26.1 and up
   - This is probably still broken from 1.21.4 to 26.1

## Additions

 - Add `source_use_control_direction` parameter to `ChangeContext` action
 - Add `spawn_offset` floating point vector parameter to `Spawn` populator

## Liminal Deep

 - Added furniture to the office level
 - Add custom houses to the neighborhood level
 - Added custom structure rooms to the pool rooms

# 11.3

## Liminal Deep

See: https://youtu.be/idS2AOUqVEI

## World Generation

- New `liminal` built in example to demonstrate new world gen features
 - Create chunk generators via `generator` configuration, including Builtin generators:
   - Bedrock: A single flat layer of bedrock
   - Crops: Generate simple crop farms
   - Flat: A flat layer
   - Frequency: Only fill every N chunks
   - Switch: Run specific generators depending on chunk x/z coordinates
   - Perlin: Perlin noise for elevation and/or block patterns
   - Probability: A distance-weighted chance for a populator to run
   - Random: Randomly choose one generator from a distance-weighted probability map
   - Room: Create walls and a ceiling with doorways in various configurations
   - Sequence: Run multiple other generators in order
   - Vanilla: Use vanilla world generation
 - Create block populators via `populators` configuration in a generator
   - These can use pre-existing populator classes, such as Replace, MagicChest, MagicBlock and Chest
   - Use the `target_world` parameter to send a player to a specific world when they enter any kind of portal
   - Added new populators: 
     - EndGateway: Build some configurations of end gateway blocks
     - EndPortal: Build some configurations of an end portal
     - Fill: Fill a cubiod, can be based on ground level or at a fixed position
     - Flooding: Flood the floor with partial water blocks
     - Frequency: Only fill every N chunks
     - Grid: Place a grid of populators, useful for jigsaw-like layouts (see: https://github.com/elBukkit/MagicPlugin/tree/main/Magic/src/examples/dungeons)
     - Light: Add a light to the floor or ceiling
     - Pools: Add pools of various depth and shapes
     - Probability: A distance-weighted chance for a populator to run
     - Random: Randomly choose one populators from a distance-weighted probability map
     - Repeat: Repeat another populator some random amount of times
     - Schematic: Place a schematic in the world (see https://github.com/elBukkit/MagicPlugin/tree/main/Magic/src/examples/chaos)
     - Sequence: Run multiple other populators in order
     - Shaft: A shaft going up or down through the ceiling or floor
     - Spawn: Spawn some mobs from a distance-weighted probability map
     - Tower: Build a randomized tower
     - Tree: Grow a random tree
     - Tunnel: Make tunnels/doorways through the center of a region
     - Vines: Grow some vines
 - Use generators in world configs for completely custom world gen
 - Editor support exists, use `/meditor populator` or `/meditor generator`
 - See: https://reference.elmakers.com/#generators and https://reference.elmakers.com/#populators
 - Allow modifying game rules of a world via `game_rules` config
 - Add `time` parameter to set a world to a specific time of day
 - Add `time_distance` world parameter, can be used with `time` where both are ranges, and time will vary by distance from spawn
 - Add `title_delay` parameter to show players a title when they enter a world
 - Add `respawn_world` parameter to force players to respawn in a different world
 - Add `world_modification.transfer` map, to transfer players from one world to another automatically
 - Add ambient sound parameters:
   - `min_ambient_sound_time`, `max_ambient_sound_time` : Randomized time between ambient sounds
   - `ambient_sounds` : A list of ambient sounds to play to all players in the world

## Fixes

 - Fix warnings from vengeance spell on config load
 - Added pale oak signs to `signs` material list
 - Fix issues with ops using arena signs
 - The ThrowItem action will now use extra data brovided via brushes
 - Fix snowy grass not undoing after using the Frost spell
 - Fixed `hover_message_key` parameter in `CheckChatClick` action
 - Fix `commit` spell, it should commit all pending spells which it was not doing
 - Fix saved schematics being upside down or backwards depending on the click order
 - Fix EntityProjectile not removing passengers from the projectile entity
 - Fix fake block creation forcing legacy material loads in 1.20.4 and earlier
 - Fix player disguise skins breaking when they include commas (thank you, mvanhorn!)
 - Fix Equip action using offhand slot while wand inventory is action

## Changes

 - Changed `arenas.enabled` config option to `enable_arenas`
 - The `chunk_generate` property has been replaced by `populators`, though the former is still supported
   - This can now be a string list, referring to populators defined in populator configs
 - Removed support for the Elementals plugin (not updated since MC 1.7, I assume no one will miss it)
 - Block checks will now check extra block data, if block data was set in the material set
 - The Place spell no longer uses the auto_block_state parameter (this feature is broken on Paper)
 - The `save` spell now outputs structure files (.nbt) instead of schematics
 - Add `custom_name` and `custom_name_visible` parameters to EntityProjectile action
 - Add `mount_name_visible` parameter to MountArmorStand action
 - Some survival spells now use transparency in their colored particle effects
 - Path icons now support using pre-defined icons, and added `upgrade_wand_icon` to allow turning off wand icon changes

## New Features

 - Add PL (Polish) language (thank you, vajuvung!)
 - Add support for vanilla-style item definitions
   - For example: `shears[minecraft:can_break={blocks:["minecraft:kelp_plant","minecraft:kelp"]}]`
   - Won't work for wand icons, but should work anywhere else
 - Add support for vanilla-style entity data, using the `data` property. (BDEngine compatible)
 - Add `/mwarp world` command to easily go to the spawn point of a specific world
 - Added `FreezeEntity` action, to apply the frostbite effect to an entity. Now used in the `frost` spell.
 - Added `additive` and `reduce` parameters to the `Ignite` action (also present in `FreezeEntity`)
 - Add support for FAWE schematic format
 - Add `reload` parameter to entity configs, for randomized entities (see `car` in liminal example)
 - Add `reload` parameter to item configs, replaces/inverts the existing `cache` parameter
 - Add `keep` parameter for magic items, works the same as on a wand (keep on death)
 - Add support for loading structure files (.nbt), same as schematics
 - Magic mob entity attributes can now be used as equation variables (e.g. `scale: target_scale + 1`)
 - Colors now support ARGB for alpha transparency, as well as config via sections with (alpha,red,green,blue)
   - This is mainly for the mob_effect particles
 - Add `upgrade_path` Selector option for path selection GUIs (see: https://github.com/elBukkit/MagicPlugin/tree/main/Magic/src/examples/coven)
 - Add `pitch` and `yaw` proeprties to entity data, to allow for mobs spawning with specific rotations
 - Add `/mnpc world` command for listing NPCs in worlds and removing all NPCs in specfic worlds
 - Add `/mnpc template` command for listing and removing NPCs with specific templates

# 11.2.5

- Add support for 26.3
- Fix fake block creation forcing legacy material loads in 1.20.4 and earlier
- Allow GiveCurrency and ModifyCurrency actions to work on mobs
- Fix warnings from vengeance spell

# 11.2.4

- Fix invalid bed icon references in Recall and Locator spells
- Fix some errors from vehicle crash damage

# 11.2.3

- Fix spawning projectiles in 26.2

# 11.2.2

 - Add support for 26.2
 - Fix (re) creating paintings in 26.1

# 11.2.1

 - Fix infinite recursion taming mobs in 1.17 to 1.20

# 11.2

## Fixes

 - Fix Valhalla save data not persisting
 - Fix server version check in wand GUI controls (CheckRequirements server_version)
 - Allow using color codes in spell names and descriptions
 - Add damage value to spell lore.
   - Uses the `damage` value, if present, set in spell parameters.
   - Will also use `player_damage` or `entity_damage` if present, in that order
   - You can override the display with `damage` on base spell properties, set to 0 to remove the lore
   - Base lore template can be overridden with `wand.damage_description`

## New Features

 - (WIP) Added support for block and display entities (1.20.5 and up), configuration options:
   - See `giant_block` and `giant_wand` examples in survival configs   
   - Both `item_display` and `block_display`:
     - `transformation`:
       - See: https://minecraft.wiki/w/Display#Data_values 
       - `translation` : A vector, either {x: , y: , z: } config section or "x,y,z" as string
       - `scale` : A vector, either {x: , y: , z: } config section, "x,y,z" as string or "scale" as string
       - `rotation_left`, `rotation_right` : An axis angle, either {angle:, x: , y: , z: } config section or "angle,x,y,z" as string
       - All angles are specified in degrees (converted to radians when applied)
     - view_display: How far away the entity can  be seen
     - shadow_radius: The size of the shadow
   - `item_display` type:
     - `item`: An item key to display
   - `block_display` type: 
     - `block`: A block to display   
   - `text_display` type:
     - `text`: The text to display
 - Add `display` option to ModifyBlock action, which will create display entities rather than blocks
   - Add `display_scale` option to scale the display entity
   - Add `giant_house` and `tiny_house` spells to survival configs
 - Add `ItemProjectile` action which can generally replace uses of `ArmorStandProjectile` 
   - Used in `war` `rocketlauncher` spell, which has also been fixed to use custom model data for the shell 

# 11.1

 - Fix loading saved player skulls in 1.20.5 and later
 - Allow (or fix?) getting a player skull via `/mgive skull:<playername>`
 - Fix Cow.Variant issues on Paper
 - Fix spam and errors from Lands integration (thank you, XXY233!)

# 11.0

## Backwards Compatibility

 - Requires Java 17 to run
 - Compatible from Spigot/Paper 1.17 up
 - Vanilla item spell icons will be used in 1.19 and lower, skull icons in 1.20 and up

## FIXES

 - Fix setting string properties via configure commands, broken in 10.11
 - Prevent re-rewarding Valhalla perk rewards
 - Fix lots of broken items in the vanilla/valhalla RP (thanks to Stiktabulous for checking!)
 - Fix custom spawn eggs and spawners
 - Attribute values will not be fetched from the wand and class
   - This should fixes various issues with attributes which get set to the class, such as with the
     `/mage attribute` command.
 - Fix using variables in the ModifyAttributes and ModifyProperties actions
 - Fix EffectLib's ExplodeEffect and BigBangEffect
 - Fix being able to put `unstashable` wands in chests if they were in your main hand
 - Fix an error that could occor if a spell kills its own caster inside of an Asyncronous action
 - Update BattleArena integration
 - Fix spell, wand and item icons in war, bending and stars configs

## Changes

 - Change `/mitem save` to store most item components as config and try to avoid serializing items
 - Add `/mitem serialize` to use only Bukkit serialization to save an item
 - Change Valhalla perk rewards to be "p:" permanent by default
 - Change Valhalla XP rewards to use the `SKILL_ACTION` reason by default (was `PLUGIN`)
   - This will make them react to XP multipliers
   - This can be reconfigured per currency using `gain_reason`
 - Add left click events to `spell_blocks` definitions, right click events no longer trigger on left click
 - Separate `damager` and `last_damager` target types, the former now updates with any damage taken, including self damage
 - The `debug_effects` config option is now on by default
   - Use `/mconfig configure config debug_effects false` to turn it back off if it's spammy for some reason

## Improvements

 - Allow giving multiple spells in a single Valhalla `learn_spell` perk reward
 - Add support for pasting entities via Volume-based actions
 - Add "enabled" icon variants to the vanilla and valhalla RP, used for showing when a spell has been unlocked
   - You will need to delete the ValhallaMMO/skills/magic_progression.yml file for the above changes to take affect
 - Add `effect_bubbles_particle` config option to wands, defaults to entity_effect
 - Add `wither_archer` mob to go along with pre-existing spawner
 - Add `earns_multiplier` option to spells, for easily scaling SP earn
 - Add `arenas.enabled false` config optiont to disable Magic Arenas features
 - Automatically generate maybe-unique keys for item attributes, add optional `key` config to override
 - Add `mana_max_boost` and `mana_regeneration_boost` custom lore options for wands

## API

 - Added `Mage.getModifiers` method

# 10.11.1

 - Fix backwards compatibility, back to 1.20.5 again
 - Fix world gen errors by reducing max world height by one
 - More Valhalla integration:
   - Add `valhalla` example to enable the options found on the wiki: https://github.com/elBukkit/MagicPlugin/wiki/Valhalla
   - This will enable an out-of-the-box integration that presents a select set of spells as a new
     skill set in Valhalla. New spells and path rankups are now learned via the skill tree.
   - Add `learn_spell`, `discover_recipe` and `path_upgrade` perk reward types
   - Combine profile and skill XP so there is just one read/write representation of both
   - The level attributes are now keyed by skill instead of profile
   - Force update wand lore on level up, in case mana is driven by Valhalla
   - Add a `magic` profile and associated skill, can be disabled via config
   - Add an OpenValhallaSkillTreeAction, used in the spellshop by the `valhalla` example
   - Add a resource pack combining Valhalla and Magic resources

# 10.11

 - **REQUIRES JAVA 25**
 - Add 26.1 compatibility
    - Compatibility layers have now been changed to be forward-compatible
    - A warning will be printed if using a compatibility layer from a previous drop (minor version)
    - Layers will be used within the same hofix without a warning
 - Fix cow, chicken and pig variant errors from 10.10.7 (only Paper had an issue with this)
 - Update default resource packs for 26.1 (thanks for the demon sword fix, fabianmakila!)
 - Add `cast` trigger, can be used to trigger a passive spell on any spell cast.
   - Accepts an optional list of `spells` to respect
 - Add support for loading entities from schematics
 - Add `custom_model_data` mage attribute, reads CMD from the item in the main hand
 - Support variables in the `/mage configure` command, e.g. `/mage configure @s mana mana_max - 10`
   - Note that you could already do `/mage configure @s mana_max x + 50`, I just forgot that existed.
 - Add ValhallaMMO integration
   - Levels exposed as attributes, one attribute per profile type.
     - Format is `valhalla_level_(profile)`, e.g. `valhalla_level_archery`
   - Skill and Profile XP exposed as currency, one currency per skill and one per profile
     - Format is `valhalla_xp_(skill)`, e.g. `valhalla_xp_alchemy` (write-only)
     - Or is `valhalla_xp_(profile)`, e.g. `valhalla_xp_archery` (read-only)
     - Skill XP is write-only, profile XP is read-only
 - Add `replacement` option for currency, so you can replace one currency (e.g. sp) with another 

# 10.10.7

 - Add `horn_left` and `horn_right` support for goats
 - Add `variant` support for zombie nautilus, cows, chickens and pigs (1.21.11 only)
 - Add `sheared` parameter for bogged mobs
 - Fix brushes on builtin survival spells: 
   - `blob`, `bubble`, `gills`, `platform`, `reflect`, `shell`, `walls`
 - Fix the Ocarina

# 10.10.6

 - Add support for 1.21.11 (Thanks for the help, Jazzkuh!)
 - Fix Spigot support (only tested in 1.21.11)
 - Add item model support (Thanks, Jazzkuh!)

# 10.10.5

 - Update AureliumSkills integration to AuraSkills (Thank you, yuri-bastos and faedine!)
 - Update EffectLib for new Spell particle data type (size parameter can now be used with spell particles)
 - EffectLib update also fixes console errors about bad particle data types
 - Upload prelogin mechanics for new Paper login API (gets rid of HorriblePlayerLoginEventHack nag)
 - Add `variant` property for Frog and Wolf mobs, support for cycling variants (Alter spell)
 - Fix hitting a breeze with a spell causing its wind charges to break blocks

# 10.10.4

 - Add support for 1.21.9
 - Add support for 1.21.10
 - Fix player head items when using the RP in 1.21.6 and up
   This *may* cause issues in version from 1.20 and 1.21.5
 - Add Multiverse 5 integration (Thank you, ArcticFox!)
 - Add support for colored leaf particles (Thank you again, ArcticFox!)

# 10.10.3

 - Add support for 1.21.8 (Thank you, shakil-muntasir!)
 - Add support for equippable components in wand icons (1.21.4 and up)
 - Add allow_max_height parameter to Velocity action, defaults to true. 
   The Velocity action will now work above y=256 by default.
 - Add `dialog_random` NPC option, for NPCs to say random lines of dialog instead of a list in order
 - Allow lists or probability maps for mob equipment and disguise skins
 - Added `giant` mob to test random equipment, and showcase the scale attribute (added to `spawnmobs` example as well)
 - Added `goblin` mob (thanks to @jamesol1) to test randomized mob skins and equipment (added to `spawnmobs` example as well)
 - Remove the scaredy cat spawn rule from the `spawnmobs` example
 - Fix `/mage skin` command, now uses new LibsDisguise format
 - Restore legacy serialized items for 1.20.x versions (e.g. emerald_sword)
   These items may not work in early 1.21.x since the format changed somewhat randomly in a minor release
   In 1.20.x you will still get spammy log errors on load, but the items should work again
   Only survival items were restored, items from other example configs still won't work
   You may need to use an older version of Magic for all of this to really work properly - sorry!
 - Fix uses of stained glass in star wars and automata configs, various other places
 - Fix loading boolean values from wand data, fixes log spam from effect_bubbles upgrades
 
# 10.10.2

 - Add support for 1.21.6
 - Add support for 1.21.7
 - Use BlockState API for saving and restoring tile/block entities. (Fixing issues on 1.21.6 and up)
 - Alter spell changed to work with material sets
 - The `/mmob spawn` command will no longer spawn mobs in unloaded chunks
 - Add `health_percentage` and `air_percentage` attributes
 - Drop support for legacy (.schematic) schematic files, only .schem are supported now
 - Drop support for legacy material names, you may need to update customized configs to use modern material names!
   See the Spigot API for a list of modern names: https://hub.spigotmc.org/javadocs/bukkit/org/bukkit/Material.html
 - Support predefined icons (from icons config) in wand icons
 - Fix/update lightsaber hilt item from stars config
 - Update war config items to use custom model data
 - Update all serialized items.
   This fixes the vanilla "legacy items and/or plugins" message.
   If you are still seeing this message, it is either from another plugin or from custom serialized items.
   Use `/mgive <item>` and then `/mitem save <item>` to update saved items.
 - Fix the `ignore_spawn_reasons` config being ignored
 - Update the default `ignore_spawn_reasons` add "BREEDING" to the list of reasons to ignore.

# 10.10.1
 
 - Fix image maps (Camera item, `/mmap` command, etc)
 - Remove all invalid items from economy configs, fixes spammy invalid item warnings on startup
 - Fix PlayRecordAction (music spell)
 - Re-enable Geyser integration by default
 - Fix loading issues in 1.21.1 caused by Spigot API breakage in the Sound enum
 - Allow using Color and Potion properties in item json-formatted items, for tipped arrows and potions
   This fixes vanilla Magic Bow spell icons, which have been changed to use tipped_arrow instead of spectral_arrow or skulls

# 10.10

 - ** Drop support for all MC versions prior to 1.20.5 **

   These have not actually been working since Magic 10.9, I just didn't realize it.
   This is a fundamental problem with the required upgrade to Java 21 enforced by MC 1.20.5,
   and I don't think there is anything I can do about it.

   The 10.9.7 Lineage will stay supported for older MC versions, and can be found in the MagicPlugin-Legacy  
   project on the build server: https://jenkins.elmakers.com/job/MagicPlugin-Legacy/

 - Add support for 1.21.5
 - The mount_restricted spell property can now be a list of entity types as well as true (true meaning all types)
 - Fix the behavior of the "locked" wand property when using the old_wand_locked_behavior config option
 - Fix error loading custom banner items in modern MC versions
 - Update Chinese (CN) localization file (thank you, JTYX8X!)
 - Update EffectLib, fixes default particles in modern MC
 - Fix particles not showing beyond 32 blocks in 1.21.4 and up
   This can be disabled via `/mconfig configure config particle_force_show false`
 - Change "invalid item in config" messages from warnings to debug messages
 - Add geyser.enabled config option, can be used to disable Geyser integration if it is causing problems
 - Update Geyser integration to new API

# 10.9.6

 - Update resource pack for 1.21.4
 - Fix spell book not opening if you only know one spell

# 10.9.5

 NOTE: Maybe is not compatible with ItemsAdder, use both at your own risk.

 - Add compatibility for 1.21.4 (thanks for the help, alekso56!)
 - Add compatibility for 1.21.3
   1.21.2 was skipped, please use 1.21.3 or 1.21.4
 - Add real Lands compatibility, remove from generic_protections list (Thank you, XXY233!)
 - Add `cancel_on_enter_portal` parameter, use in broom spell to work around spigot crash when flying a broom into a portal
 - Add `disable_armor_stand_portal` global config option, *defaults to true*. This is also to prevent spigot crashing.
 - Add custom tempt goal to allow using it on mobs without the tempt range attribute

# 10.9.4

 - Fix the Capture spell not saving custom entity data in 1.20.5+
 - Fix recent versions of 1.21.1 being broken with a ton of skull-related spam (thanks, alekso56!)
 - Fix using map ids over 64k (thanks, YanisBft!)
 - Fix custom maps in 1.20.5+

# 10.9.3

 - Fix item crafting in 1.20.5+
   The root cause of this issue were items created by the plugin having an
   extra "damage" component added to them, which causes the items to be different than a standard
   vanilla item.
   The fix is to not set item durability unless it's being set to something other than zero.
   Hoping for no side-effects.

# 10.9.2

 - Fix setting item flags (for hiding vanilla lore) in 1.20.5+
 - Fix item lore (setting lore components via JSON was broken) in 1.20.5+

# 10.9.1

 - Support for Minecraft 1.20.5 and 1.20.6, 1.21 and 1.21.1
 - DROP support for arbitrary NBT tags on items. This was the item_name{tag: ...} format.
   Now only CustomModelData and custom_model_data are supported, as well as the {12345} shortcut syntax.

# 10.9

## CHANGES

 - Spell icons now use players heads instead of vanilla items, when not using the resource pack.
   The previous RP is still available, use `/mexample add vanilla` if you need it back.
 - The spell hotbar in 1.20 uses the "space" provider instead of glyph hacks
 - Resource pack functionality will be disabled when ItemsAdder is present
   Use `/mconfig configure config override_resource_pack_plugins true` to override ItemsAdder
 
## ADDITIONS

 - Add `mount_restricted` spell parameter, to disallow certain spells while on a mount

## FIXES

 - Change entity spawning to work around issues with 1.20.x internal changes
 - Update Heroes integration
 - Fix automata not properly chasing their vicitms

# 10.8.13

 - Hotfix for more spigot/paper compatibility issues involving calls to `createEntity`
 - Some optimizations for magic mob saving and loading
 - Add `teleport_target` parameter to `Teleport` action

# 10.8.12

 - Add support for 1.20.4
 - Add support for 1.20.3
 - Fixes for compatibility with recent 1.20.2 versions (or maybe break it? I don't know what's going on)
 - Fix ModifyWalkSpeed speed parameter not working with variables
 - Add effect visibility API
 - Add `velocity` attribute
 - Add `crash_entity_speed` and `crash_entity_dismount_speed` parameters to RideEntity action
 - Add `crash_cooldown` and `crash_entity_cooldown` parameters to RideEntity action
 - Add `adaptive_knockback_resistance` parmeter to `Damage` action (thanks to ArcticFox XVI)

# 10.8.11

 - Add support for 1.20.2
 - Fix source_at_target parameter of ChangeContext when there is no target, it will clear the source location
   This fixed an issue with the Carpet Bomb spell where targeting nothing would cause it to target yourself.
   Please watch out for unintended side-effects of this change, but I think the new behavior is more consistent.

# 10.8.10

 - Fix broken hotbar, caused by Spigot chat API "fix"
 - Update material lists to include 1.20 (and some missing 1.19) entries
 - Add `light` and `target_light` attributes
 - The `damage_dealt` attribute now takes into account damage modifiers (via using getFinalDamage)
 - The above also affects the `mana_per_damage` mechanic
 - Turned off ModelEngine integration by default. May remove it completely.
 - Fix wand enchantment lore duplicating if not hiding vanilla lore
 - Update RP for 1.20 to pack format 15

# 10.8.9

 - Support for Minecraft 1.20.1 and 1.20
 - Fix backwards compatibility (via EffectLib backwards compatibility fix in 10.2)
 - Fix the ModifyEntity action changing the owner of the target mob
   Use `own: true` in the action parameters if you want this functionality back

# 10.8.8

 - Add `catch_fish` trigger
 - Add `last_spell` placeholder

 - Fix a year-old bug caused by an EffectLib change that caused a lot of effects to revert to using the
   flame particle by default
 - Fix direction bug in Velocity action when targeting an entity on the same block as the caster
 - Fix console spam in a specific strange mblock case

# 10.8.7

 - 1.19.4 Support
 - Add `difficulty` attribute (0 = peaceful, 1 = easy, 2 = normal, 3 = hard)
 - Particle configs can now use NMS or Bukkit names (thanks, Chronokeeper!)

# 10.8.6

 - Fix dependency issues that trigger some new Paper checks
 - Remove dependency on CMI, which was triggering another Paper check
   NOTE: This was originally put in to fix some compatibility issues with CMI's inventory saving features, please
         watch out for regression of this issue!
 - Allow using wands with `craftable: true` in furnace recipes
   NOTE: Smelthing recipes with wand ingredients still doesn't seem to work but I will
         have to look into this further at a later date.
 - Add `worlds` requirement type
 - Add `fulltime` attribute, for checking total server (world) time
 - Add `allow_replacement` parameter to EntityProjectile action

# 10.8.5

 - Add support for 1.19.3
 - Add format option to individual currencies for custom number formatting per currency type
 - Add ArenaStopEvent and ArenaStartEvent to the API 
 - Add model_engine.enabled option to turn off ModelEngine integration (which may be broken currently?)

# 10.8.4

 - Revert change from 10.8.2: A spell is no longer allowed to damage or combust an entity it is not allowed to target
   This was causing players to not be able to damage mobs after casting friendly spells on themselves (Cure, Heal)
 - Restore old parameter replacement functionality, allows for templated spells and was unintentionally broken
 - Fix world modification not working at y < 0
 - Add netherside and otherside replacement rules for deepslate and tuff, not trying to handle ancient cities (yet?)

# 10.8.3

## 1.19.2 Support

# 10.8.2

## 1.19.1 Support

 - Minecraft is not dead... long live Minecraft!
 - ... But please do fix the chat censor :(

## Fixes

 - Fix Skript integration

## Additions

 - Add support for `disguise_target` to the `Disguise` action.
 - Add `take_wand: true` option to `TakeItem` action
 - Add `mode: hidden` spell property to hide spells from the wand inventory
 - Add custom `lore` spell option (does not currently support any templatization)
 - Add `spells_use_wand_name: false` wand parameter

# 10.8.1

## Fixes

 - Fix spawn replacement not working after a little while

## Additions

 - Add support for the DamageIndicators plugin, make sure to ignore hologram armor stands
 - Add support for ProSkillAPI (maybe, untested)

## Changes

 - A spell is no longer allowed to damage or combust an entity it is not allowed to target
   This probably only affects spells using vanilla explosions and fire.

# 10.8

## 1.19 Support
 
 - As always, there may be bugs. Proceed with caution, for now.

## Additions

 - Add `toggle_icon` wand action, for making wands with toggleable icons that have no spell inventory
 - Add `pickup_delay` option for dropped item entities, can be set to "infinite"
 - Add `relative_location_offset` parameter to Entity/ArmorStand Projectile action
 - Add `timeout` parameter to all `Check` actions, to wait a certain amount of time, repeating the check
 - Add `CheckChatClick` action, which can send a message to a player and then react to a click
 - Add `CheckBedrockForm` action, which can show Bedrock (via Geyser) players a two-button form and react to responses
 - Add `same_block: true` option to `Teleport` action, to allow teleporting less than one block.
   This is normally disallowed to prevent glitching through panes and iron bars
 - Add `use_target` parameter to CheckRequirements action, to make it easier to check target requirements
 - Add `icon` wand mode, meant to be used with the `toggle_icon` action, prevents icon toggling on activate
 - Add `uuid` option to attribute configurations
 - Add `crash_destroyed` effects block to RideEntity action
 - Add `hookshot` wand, model courtesy of Atrelyu
 - Add `target_no_damage_ticks: false` option to spells, to ignore targets that are invincible due to vanilla recently-damaged protection
 - Add `pickup_delay` parameter to `ThrowItem` action
 - Add `source_yaw` parameter to `ChangeContext` action
 - Add new `ArmorStandProjectile` options: `reactivate_wand`, `active_wand`
 - Add `use_active_icon: false` option to wands, to make active icons completely manual, similar to `mode: icon`
 - Add `dismount_height` option to `RideEntity` and `MountArmorStand` actions

## Changes

 - Bring back Regenerate and SuperRegenerate, Conduit path.
   These now use a world copy (like Backup/Repair) since chunk regeneration is no longer supported
 - The Gather spell has been changed, the friend system is gone and it now uses chat links and Bedrock forms
 - A wand without a path assigned will now always have a spell inventory (if using inventory mode)
 - Custom Recall markers will now use the look direction that was set when creating the marker
   `marker_maintain_direction: true` can be used for old behavior
 - Recall changed to use shift-click to save markers, rather than aiming down
 - Broomsticks will not let you dismount them until you are near the ground

## Fixes

 - Fix issues teleporting to locations on half-blocks (slabs)
 - Fix integration with pre-v5 MythicMobs

# 10.7.1

- Fix yet another piston-related block dupe exploit

# 10.7

## Additions

 - Add `mushroom_cow_variant` entity data tag
 - Add `decor_item` llama data tag
 - Add engineering toggle to replace/ignore only earth blocks
 - Add `brush_entities` parameter to engineering spells, to turn off replicate and clone copying entities
 - Add `clear_containers` parameter to engineering spells, to clear (the copied versions of) containers when copying them
 - Add `min_radius` parameter to AreaOfEffect action, to select entities within a ring
 - Add `/mage discover` command for learning crafting recipes
 - Add `/mitem amount` command to change the amount of an item stack
 - Add `sort` option to `AllEntities` action

## Changes

 - Change coal+white dye -> black dye recipe changed to return 2 black dye
 - Permission for mhelp command changed to `magic.commands.mhelp` for consistency
 - The Wolf staff now uses a class to synchronize brushes and spells (great for PWI)

## Fixes

 - Update to latest MythicMobs API
   Note that because the Mythic API changed completely, you will need to update MythicMobs when you update Magic.  
   Untested.
 - Update to latest Towny API
   Same note applies, you will need to update Towny if you update Magic.
 - Fix boss bar display for spells like Cloak when switching to a different class while the spell is active
 - Fix issue updating mobs that have despawned on config reload
 - Fix Pillager mob head
 - Fix error saving an NPC that didn't successfully spawn an entity
 - Ignore animation events while in an inventory, this prevents unintentional spell casts
   from dropping items while holding a wand

# 10.6.1

## Fixes

 - Fix broomsticks in 1.18.2 (NMS Binding issue)

## Changes

 - Entities spawns will no longer match magic mobs based on display name.
   This is too exploitable, unfortunately. Please see the builtin spawn eggs and spawners
   to see how to put the correct data tags on.
   If you need this feature, perhaps due to existing spawners or eggs that can't be updated, use
   `/mconfig config match_magic_mobs_by_name true`
 - Shulker boxes destroyed by magic will not drop their contents
 - The `/mmob` command can be used by entities (because I guess that's a thing??)
   
## Additions

 - Added `target_block` parameter to `CheckInventory` action, to allow searching container inventories
 - Added `player_weather: true` option to `Weather` action, for player-specific weather
 - Added `airtide`, a Trident with riptide that makes local rain when you hold it

# 10.6

## 1.18.2 Support

## Additions

 - The `Mount` action now works with ModelEngine mobs
 - Add `ADD_PASSENGER` and `REMOVE_PASSENGER` actions to `ModelEngine` action
 - Added gps survival item, crafting recipe (disabled by default)
 - Add `FindTileEntities` action
 - Add `block` and `tblock` placeholders for describing the source or target block type
 - Add `drop: destroy` wand option, for disposable wands. Used in admintool.
 - Fix teleport behavior on dirt paths, controlled with `round_up` parameter to `Teleport` action
 - Add craftable `overworld_compass` (Magnetic Compass) item
 - Add `discover_by` optional recipe list, works the same as `discover_recipes` on an item
 - Add `heal: false` option to arenas, to avoid healing players before and after a match
 - Add new disguise parameters to control what a player sees while they are disguised:
   `self: false`, `hear`, `self_hide_armor` and `self_hide_item`

## Changes

 - Improve/Standardize placeholder support for Book action
 - Chop will chop Shroomlights
 - Enchantment level attributes will show the maximum of all armor and items
   Note that it's still not super smart, holding an armor piece will count
 - Consider crimson and warped roots as plants (may fix Recall issues in nether)
 - Lodestone and respawn anchor added to indestructible list
 - Steps added to passthrough list
 - Fix the `player` and `entity` parameters still allowing a projectile to hit other players/mobs if
   they get in the way.
   
## Fixes

 - Fix using custom items as warp icons
 - Fix wand state not saving when grabbing the wand out of your own hand in the inventory
 - Fix respawned entities being unaware (no ai, sort of)
 - Fix/Remap biome configs in several places (fixes camo armor and dragon)
 - Fix errors from enchantment attributes
 - Potion effect attributes changed to be 1-based
 - Fix issues with large connected magic portals
 - Fix Lightsabers retracting when swung

# 10.5.2

## Fixes

 - Fix vanilla lore (attributes, enchants) not showing on shop items
 - Fix cancel_on_damage always triggering, with any damage amount
 - Fix Chop not working on azalea leaves
 - Fix insufficient resource messages when not using a GUI (Fixes `war` example reload messages)
 - Turn off Magic's mob spawner features when Slimefun is present
 - Fix wither skull (the item) appearance
 - Fix alt-cast spells not levelling up

## Changes

 - Turn image map loading messages into debug messages (hiding them by default)
 - Make wand permissions consistent so armor wands should work the same as handheld wands
 - Phase of moon requirement default format changed to parse as = instead of >=
 - Change `rocketboots` recipe to use gunpowder since firework rockets don't want to work
 - Change kill to do 1000 damage to players
 - Beds are indestructible to magic by default
 - The `swappable` and `undroppable` wand properties default based on whether there are actions assigned to those keys
 - The `Orient` action changed to fall back to target location if no entity was targeted.
   Use the `target_block: false` parameter to disable this.
 - You can now use `log_verbosity: -1` to turn off all log messages. Highly not recommended.
 - Nether and end portal blocks added to the `indestructible` list
 - Forked the `extramobs` example to use a new URL, remove mob spawners
   
## Additions 

 - Add `world_modification.remove_invalid_entities: true` option for config.yml
   This may be needed if your server is crashing due to out of bounds projectiles or other entities
 - Add `validate_spells: false` option for config.yml, to turn off spell validation
 - Add `portal_warp` magic block parameter to turn nether/end portals into warps, use `/mblock add portal`
 - Add `GiveCurrency` action
 - Allow specifying `particle_offset` in effect parameters as a vector
 - Add `shapeless` recipe type support, takes just a list of `ingredients`  
 - Added `coal_dye` survival recipe, disabled by default, to replace `coal_ink`
 - Add `allow_overlap: false` option for spells, to prevent overlapping casts

# 10.5.1

 - More config issue fixes

# 10.5

 - Fix incompatibility with Bukkit change to config section internals in 1.18.1

# 10.4

 - 1.18.1 Support
 - Silence invalid biome warnings

## Additions
 
 - Add `requirements` config for paths, for custom-gated progression.
 - Add `temporary: true` mob option, mostly for dropped items
 - Add `arena` messages section, allow customizing all arena messages
 - Add `material_only` option to `CheckInventory` to do simple item comparisons

## Changes

 - Allow replacing infinite potion effects.
   This fixes spells not being able to increase the amplifier of an already-added effect, e.g. from wizard boots

## Fixes

 - Fix the Freeze action not piling up snow in recent MC versions, add `pile_snow: false` option to turn this off
 - Add 1.18 biomes to camo armor mapping

# 10.3.1

 - Fix wand dupe/overwrite issue with renamed wands
 - Fix modifiers from wands not getting applied
 - Prevent wearing spells from the spell inventory with shift-click
 - Fix stars configs mana progression (converted to use path overrides like survival)

# 10.3

## 1.18 Support

 - Preliminary support, should load and run, might get a lot of warnings (mostly about biomes)

## Additions

 - Add `show_enchantment_lore` wand property to force hide/show enchantments in lore
   The default is the old behavior, enchantments will only be shown for enchantable wands that don't show vanilla enchants
 - Add support for complex potions in one line, e.g. `/mgive potion:#00AA00,luck,60000,2` or `/mgive potion:#random` 

## Changes

 - Attributes set on players, classes or wands will no longer override builtin attributes

## Fixes

 - Fix item_attributes property on wands re-randomizing
 - Fix parsing stacks of wand items from configs
 - Fix pricing of stacks of wands

# 10.2.1

 - Fix path overrides (fixes mana progression in survival configs)

# 10.2

## Mob AI

 - New `brain` section in magic mob configs (1.17 only)
   - `remove_default_goals` to remove all vanilla goals (turn off default AI)
   - `remove_goals` to remove specific default goals
   - `goals` to add vanilla and custom pathfinding goals
   - `remove_default_targets`, `remove_targets`, `targets` also available for targeting goals
   - The debugger spell will show mobs' current goals  
   - `magic_requirement` goal can be used to wrap a vanilla goal in magic requirements
 - Pets   
   - Added `ownable` property, allows any mob to be owned via the Tame action
   - Added `stay` property, allowing any mob to "sit"
   - (WIP, will be tameable with items)
   - TODO: add pets example with pet shop, ownable pets
 - Add `collidable` flag to mobs
 - Add `stay`, `owner` and `owned` flags to `CheckEntity`, for specific behaviors for owned mobs
 - Add `owned` and `stay` requirements  
 - New `moon` requirement for phase-of-moon logic, simplify `time` requirement   
 - Example `scaredy` mob added, a cat that gets scared in the dark
 - Example `philbert` mob added, a friendly tameable creeper
 - ModelEngine example mob `kindetron` added, custom boss mob  
 - Warlocks and Dark Wizards now try to keep their distance, swing their arms when casting
 - Mutants will now follow mutant captains, and easily panic when there is no captain around
 - NPCs now always look at players (have ai, don't move, aren't collidable)
 - Add `leash_blocks` mob spawner option to prevent mobs going over specific block types
 - Add `swing` trigger for mobs, triggers when they swing their arm (1.17 only)

## Additions

 - Added `halloween` example from TheDarthFather (thank you!) (use `/mexample fetch halloween`)

## Improvements

 - More precise targeting through blocks like stairs and carpet
 - Improved natural mob spawning, rebalance otherside and netherside spawns
 - Add Lands to `generic_protection` by default
 - There is now a builtin `magic.team.*` list you can use to set up mob permission teams without ops being on a team by default
   (Permission queries changed again, please let me know if anything weird happens, such as no permission to craft or use wands)
 - Allow using numbers for "slot" parameters in various places (such as the CheckInventory action)
 - Mobs spawned by the `monster` and `mob` spell will attack for you (`familiar` and `farm` will follow you)
 - The Damage action will now force-set the damager and damaged NMS references, so "magic" damage registers with
   vanilla mob AI, possibly other plugins

## Fixes

 - Fix SkillAPI integration (needs testing)
 - Fix CheckTrigger action not being able to check the same trigger twice in two different actions of the same spell
   This change also means that multiple triggers in a spell will need to happen in the order they appear in the spell.
   I apologize if this interferes with any existing spell behavior, please let me know!
 - Survival dragons changed to phantoms, improve AI and fix being one-shottable with arrows  
 - Fix issues with spell inventories and EliteMobs loot showers
 - Force-deactivate all players on server shutdown (prior to logout), for MDB compatibility issues
 - The Freeze action now uses a separate `snowable` material list to prevent changing ice to snow
 - Fixes and improvements to mysql data storage, particularly in a multi-server setup
 - Fix items put directly in a spell inventory (vanilla give, other plugins) getting lost if the player's survival inventory is full
 - Fix integration with future releases of Towny, the Warzone API is gone
 - Fix color lore showing on leather icons in Recall and other places
 - Fix Capture not working on 1.16+ mobs
 - Fix errors when using dev builds of GriefPrevention
 - Fix piglins going nuts when their zombification is cancelled
 - Fix CheckInventory action not being able to check for air (empty slot) see windfist example
 - Fix parsing decimal costs, and fix mconfig making costs decimals

## Additions
 
 - Add `critical:` effects section for Damage action, when a critical hit occurs
 - Add more custom wand lore placeholders: $attributes, $slots, $slot, $sets, $potion_effects, $enchantments, $cast_spell
 - Add zAuctionHouse support, bound wands can't be auctioned
 - Add `placeholders` option to wands, for making custom placeholders that can be used in custom lore
 - Add `potion_effects` messages section for customizing potion effect names in wand lore
 - Add `allow_offhand` wand flag, to prevent specific wands from working in the offhand
 - Add `renamable` wand flag, to prevent specific wands from being renamed on an anvil
 - Add `fail` action handler to `Probability` action
 - Add `prob(p, x, y)` function to equation parser, returns x if a random 0-1 draw < p, else returns y
 - Add `cache: false` option to items to allow randomization to work
 - Add `entity_parameters` section to SpawnEntity action, will be applied to any mobs spawned
 - Add `skills.quick_cast: auto` option to wands, to allow spellbooks with only some quick-cast skills
 - Add `rarify` spell as an optional Apprentice spell, improves ore drops but requires teamwork
 - Magic attribute modifiers now support specific slots and operations like vanilla modifiers
 - Allow placeholders in Recall icon descriptions
 - Add `item_properties` wand config, for (possibly randomized) properties to be put on the wand item when it is created
 - Add `hidden: true` option on attribute configs, will keep them out of wand lore
 - Add `allow_path_overrides: false` wand option, to make it easier to customize wand mana

## Changes

 - Mob spawners are indestructible to spells
 - The Tame action will cause tamed mobs to persist
 - Don't allow renaming spells, skills, currency or other non-wand special items on an anvil
 - The Magic Sword can now have effect trails just like a wand
 - Potion effects with a negative amplifier will be considered more important than positive ones

## Balance Changes

 - Nerf Blast damage
 - Buff Kill damage vs players
 - Nerf dragon attack damage
 - The Mine and Chop spells are in the "engineering" category, useful when region-tagging

# 10.1.1

 - Fix spellbook spells disappearing when clicked
 - Fix Recall allowing you to teleport into an area where you can't use Recall
   Use `require_target_permission: false` to the spell if you do not want this.
 - Yet another piston dupe exploit fix 
 - Fix some errors that may appear on config load when Vault is not present
 - Fix magic mobs with aggro behavior targeting players with the "ignored by mobs tag"
 - Fix potter spells with the same name as survival spells (arrow, stash)
 - Fix online players losing survival progress if the survival example is removed
 - Fix air scooter and force causing players to get kicked for flying

# 10.1

## New Features

 - Wand/armor set bonuses
   - Configure `wand_sets` globally in config.yml
   - Configure `sets` on each wand piece in the set
   - Overall or per-item bonuses can be applied once enough set pieces are worn at once
   - See survival `wizard_armor` set for example
   - Wizard armor (including magic hat) now have an SP earn bonus when the full set is worn  
 - Reference Guide
   - Spell action and effectlib effect reference information is now available via `/mhelp`
   - I will attempt to improve the descriptions and information over time!

## Fixes

 - Remove default tick_increase from Projectile action, magic arrows will now take the normal time to despawn
   This was done to improve compatibility with server forks that mess with NMS mappings (Purpur)
 - Fix materia-absorbing to match by block type only  
 - Fixes for invalid NPCs in 1.17 (if you are on 1.17 please make sure to update to latest Paper/Spigot)
 - Fix missing lore and broken air icons in selectors
 - Fix engineering wands not showing materia in level display
 - Prevent spells that glitch out of a spell inventory being absorbable as spells
 - Change the broom booster recipe since firework rockets were problematic
 - Fix passive spells double-triggering under some circumstances
 - Fix not being able to re-join a pvp arena after losing but before the match is over
 - Fix rollback giving back blocks with NBT data on them
 - Fix upgrade lore overwriting wand lore when using custom lore
 - Fix potter, bending and stars examples also including (unobtainable) survival spells

## Additions

 - Added craftable "Robe Patch" item to robes configs, for repairing robes
 - Add yaw/pitch (and target_yaw,target_pitch) attributes
 - Add `drop_at_source` option to `DropSkull` action, for 3D camera (camera3D) item
 - Added UltimateClans support for teams, break and build permissions
 - Allow block/reflect parameters on classes and modifiers
 - Add reflect_chance/reflect_fov parameters for classes, wands and modifiers to reflect without blocking
 - Added Reflect level 5, which makes the caster directly reflective
 - Added `spawn` sub-actions to EntityProjectile action
 - Added `loot` option to mobs, a simpler way to specify drops with probability that also can use variables
   (`drops` can not use variables, both can be used side-by-side on the same mob)
 - Expose enchantment levels as attributes, currently only works on the mainhand item
 - Expose active potion effects as atttributes  
 - Add axolotl and goat skins for shrink, airstrike and camera
 - Player currency balance now available as placeholder variables, e.g. $currency or @materia
 - Brush selector now shows materia balance in inventory title
 - Add `remove_on_finish: true` option to `PotionEffect` and `Modifier` actions
 - Add `probability` option to effects
 - Add `ignore_name` spell property to have spells ignore entities with a specific name
 - Add `face_player` NPC option to allow them to face players without any dialog
 - Add TradeSystem compatibility, don't allow trading bound wands
   https://www.spigotmc.org/resources/trade-system-custom-layouts.58434/
 
## Changes
 
 - Using `/meditor spell` will include all levels of a spell (unless you have previously edited that spell)
 - Many builtin magic mobs now respect looting (and in some cases luck) for loot drops
 - Arrows shot by the "Regular arrow" magic bow spell can't be picked up. 
   This is to prevent it being used to gain arrows with the infinity enchantment, though unfortunately
   this means it will burn through arrows without the enchant. Will hopefully improve this in the future.
 - The Conduit rank will switch the wand display back to SP since materia is no longer needed
 - Nerf the Wither spell
 - Don't allow Heal in arenas

# 10.0.3

 - Fix missing spellshop lore (shop lore in general, probably)
 - Fix absorbing blocks into materia not giving credit for stacks of blocks
 - Fix spell boss bar displays not properly showing duration remaining
 - Fix CheckBlock permission checks, when an `allowed` list is not used

# 10.0.2

 - Fix photos of a bat being a green apple or something
 - Fix wands from 10.0 dev build having a broken GUI until using the controls menu
 - Fix error using `/mage promote` when a player has levelled-up spells
 - Fix error in EntitySelectAction when there are more than 54 entities in the menu (no pages for now...)
 - Fix rocket boots crafting recipe
 - Fix /marena import command
 - Fix the saddle on the Horse spell horse being removeable

# 10.0.1

 - Fix empty wand (broomstick) slot lore not using name from messages
 - Fix camo armor coloring other armor worn at the same time
 - Fix spells all having broken icons if using bending, potter or stars configs without survival loaded
 - Fix PlaceholderAPI placeholders

# 10.0

 - Please see change notes video for important update information: https://youtu.be/Xi6TpnBDgYU

## New Features

 - Wand Mechanics re-work, the default survival wand mechanics have changed (1.16+)
   - Right-click now cycles the active spell, drop button (Q) toggles spell inventory
   - There is a new 2nd hotbar display when the spell inventory is closed and the player has the resource pack
   - This uses the action bar, but can be reconfigured to a boss bar if there are compatibility issues
   - Wand instructions improved and streamlined, `instructions: false` added to wand config to easily turn them off
   - Wand controls changed to use slot system, so controls can be changed after the fact
   - Controls menu has detailed button mapping and GUI options
   - Downstream changes:  
      - Add `requirement_properties` wand feature, allows wands to vary their properties based on the player passing some requirements
      - Add `resource_pack: true` requirement option
      - Added `cycle_spell` and `cycle_hotbar` wand effect options
      - Add `swappable: false` wand option, which allows you to use the swap key while the wand inventory is closed.
      - Allow cycling hotbars with the wand inventory closed
      - Add wand instructions to wand item lore. Use `lore_instructions: false` in wand config to turn this off.
      - Wand slotted upgrades can be made hidden, swappable and replaceable (now used for controls selection)
      - Added new true/false requirements: resource_pack, spell_inventory_open
   
 - Survival Crafting Recipes Changed (again)
   - The Magic Heart is no more, the client-side Knowledge Book just does not handle it well enough
   - New recipes with the same balance for all magic items
   - Players can right-click any magic hearts they currently have to get a refund  
   - You can bring the hearts back with `/mexample add magicheart`

 - Magic Bow re-work
   - Light arrow rebalance
   - Can be enchanted, only the infinity enchantment, which will make it cost-free
   - Added Grapple arrow to Archer path

 - MythicMobs support: 
   - Mythic mobs can be referred to by name in any configs or `/mmob` command.
   - Any Magic mob with the same name (key) as a Mythic mob will overlay abilities
   - Use `mythic_mob: (mob type)` in a magic mob config to make it build on a mythic mob
   - use `mythic_mob_level: (level)` in a config or spawn parameters to set the MM level

 - Improved in-game help system `/mhelp` command
   - Ops or mods with `magic.notify` permission will be prompted to try it
   - Can search through help topics, or navigate with clickable chat links
   - Please try it out before asking for support!

 - Add support for JSON chat component messages, escaped with backticks such as
     ```
     &6Swing &7(&b`{"keybind":"key.attack"}`&7) &fyour &a$wand
     ```
   - Can be used in wand lore, Message action, action bar, boss bar titles and any in-game messages.yml text

## Fixes

 - Fix behavior of wand magic attribute stacking
 - Fix upgrading mana (and probably other properties) in wand slotted upgrades
 - Fix some class configurations not updating for online players when configs are changed
 - Fix mob boss bars duplicating on config reload
 - Fix not being able to upgrade enchantment level of magic sword and armor with books
 - Fix casting cost of Workbench being too high for a Beginner to cast
 - Fix stacked wand upgrades absorbing the full stack when dropping on a wand
 - Fix unintentionally overriding Mythic mob or naturally spawned mob properties when applying Magic mob behaviors to them
 - Fix Drop block break/place rule not being able to drop wands
 - Fix mage attributes not being taken into account on a wand's vanilla item attributes
 - Fix right-click mode controls menu option turning off a wand's ability to cycle hotbars
 - Fix switching spell inventory pages on Bedrock (tapping on the spellbook should now work)
 - Fix spawning colored sheep
 - Fix slime and magma cube magic mobs
 - Fix "invalid NPC" spam on startup from NPCs in spawn chunks
 - Fix `CheckInventory` not detecting a stack of items
 - Fix magic mobs continuing to track you no matter how far away you run
   Use `relentless: true` on a mob config to restore this behavior
 - Fix consecutive empty lines not working in messages and lore 

## Additions
 
 - Add `pickup` trigger, fired when a player picks up an items
 - Added `cooldown`, `biomes` and `not_biomes` options to block populators
 - The ColorItem action can be used to color a potion, firework charge or a firework (will change all effects in a firework)
 - Add mgive shortcut for `firework_charge:#FF00AA` to give colored firework charges
 - Add `infinity_cost_free` wand property, will make the wand cost-free if it has the Infinity enchantment
 - Add mgive support for enchanted_book enchantments
 - Selector name, description and lore now support placeholders
 - Add `not_brush` parameter to `CheckBlock`, use-case is only playing effects at a location where a block was modified (not the same as the brush)
 - The `ColorItem` action is now *mostly* undoable, though probably only suited for mob use (since players can move items around)
 - Expand wand slots feature, slots can be config sections now with properties like swappable (for slotted upgrades that can be swapped out) or hidden
 - Add `magic_blocks` list to arenas, arena will turn the magic block on/off when the arena starts/stops
 - Add Selector support for simple shortcuts `newrow` and `none`
 - Boss bar configurations can omit the `bar__` prefix in parameters (this kept confusing me)
 - The `ModifyBlock` action can now spawn falling blocks of any type, rather than only spawning them from destroyed blocks
 - Add `self_destruct` wand property, for a wand that will be destroyed when held
 - Spell parameters can now be used inside of equations within that spell
 - The `ModifyAttribute` action now supports an `x` variable holding the current attribute value, just like `ModifyProperties`
 - The `/mage deactivate` command can now be used as an alias for `/mage lock`
 - Add macro system to messaging, useful for making shortcuts for chat components
 - Add `item` requirement, for checking if a player has an item (similar to CheckInventory action)
 - Allow a `messages` section on a spell config. to embed messages right in a spell (useful for Selector, Shop or other text-heavy spells)
 - Add `unlock_earns` parameter to Selector, rewardshop example of single-time requirement-base rewards
 - The `spawnmobs` example magic mobs will rarely drop special loot that can be sold in the `lootshop`
 - Add `use_brush: helmet` option to `ArmorStandProjectile` so it can put a sampled block on the armor stand
 - Item configurations can now have a `discover_recipes` list, learned by players when they hold the item
 - Expanded PlaceholderAPI support, exposing all attributes and allowing for custom-defined placeholders
 - Add `/mexample` command as an alias for `/mconfig example`

## Changes

 - Smite and Meteor changed to use BreakBlock action, will work in protected areas
 - Removed robes from hires RP, added hires-robes and hires-all RP which are selected automatically
 - Broomstick upgrades can be swapped out
 - Changed how arenas and their templates interact to work more like other magic configs/instances
 - Added `default_stage` properties to arena, to set default stage properties
 - Improved lore wrap behavior, taking colors, hex colors and chat components into account, increase default limit to 48 characters
 - Players will now be instructed how to turn on the RP if their client declines it. 
   They can disable this message with `/getrp off` and are prompted to do so
   If you still don't want the nagging, you can use `/mconfig configure message resource_pack.declined ""`
 - Rebalance Magic Missile to make earlier progression easier
 - Turn AureliumSkills mana back off by default, it's way too much of a mess. If you'd like to back on, use
   `/mconfig configure config aurelium_skills.use_mana true`
 - Changes and improvements to offhand casting, left-swing action always used
 - Modifiers can now be used on magic armor, however this required changing the save data format for modifiers, so
   any modifiers you have manually applied via `/mage modifier add` will need to be re-applied.
 - Nerf wizard armor protection a little so it's not as strong as vanilla chainmail  

# 9.4.4

 - Hotfix for StackOverflowError with some invalid wand items
 - This will also fix any broken magic hearts that AureliumSkills users may have crafted

# 9.4.3

## Fixes

 - Fix the resource pack not sending on join
 - Mine will mine deepslate ores (1.16+)
 - The `slimefun` example RP updated, will continue to update going forward
 - Attempt to resolve issues that occurred due to using `/mconfig editor` and having the default configs copied into 
   your custom configs. This seems to be the main issue a lot of people were having with the enchantment table.
 - Fix skin used by `skull_popcorn`
 - Fix magic bow spell icons
 - Fix some issues using equations in SpawnEntity mob parameters
 - Mobs with `docile: true` will not attack even if harmed

## Changes

 - The Cloak spell no longer removes your armor
 - Mine level 4 no longer mines full blocks
 - Night's HTTYD RP now merged with Magic's "all" RP
 - Tweak survival volume again, to 75%
 - Nerf Light Arrow

## Additions

 - Add `end_commands` arena option
 - `Aggro` and mob arena aggro options improved in 1.17+ via pathfinding goals
 - Add `level_spells_to_path` wand option, used in example wands to level up spells to an appropriate level
 - Add support for custom ender signals (1.17+) - see diamondsignal elworld example spell
 - Add `ModifyCompass` action (1.17+), will turn a compass into a lodestone compass with a custom target location
 - Add `aware` mob flag (1.17+), works like `ai` but they can still move
 - Add `cancel_on_world_change` spell option, apply to broom to avoid losing broomsticks when changing worlds

# 9.4.2

## AureliumSkills

 - Mana use turned back on by default, with a 75% mana cost reduction applied to all spells (configurable)
 - Earning SP from a Magic spell cast now also earns SORCERY xp (at a rate of 50%), configurable
 - AureliumSkills, SkillAPI and Heroes now only provide mana to the "caster" class, this is configurable
 - AureliumSkills XP registered as currencies, can be given by `/mgive`, including physical items, and used in "earns" for spells

## Additions

 - Add `portal-spell` and `portal-warp` WorldGuard flags, for making custom portals
 - Add `maintain_direction` option to Teleport,Recall and Warp actions
 - Add `archer` example magic bow
 - Add `disasters` external example from Phantom (creator of `extramobs`)
 - Add `target_highest` option to `Cover` actions
 - Add new attributes: `temperature`, `humidity`, `target_temperature`, `target_humidity`

## Improvements

 - Improve the `aggro` arena stage feature
 - Allow using simple strings (just the `mode`, like `mana` or `cooldown`) for wand `xp_display`, `level_display`, `boss_bar` and `action_bar` configs
 - Allow using r,g,b or h,s,v format (including with equations) in more color parameters (ModelEngine tint, for instance)

## Fixes

 - Fix error when `enable_resource_pack: false` has been set 
 - Fix `CheckInventory` action `blocked_enchantments` (fixes mars air supply behavior)
 - Fix `always_on: true` magic blocks not starting back up on server restart
 - Fix wands dealing melee damage even if not on the melee list (this includes the lightsaber hilt)
 - Fix players not having permission to use arena signs by default
 - Remove inventory title limit in 1.12 and up (was already removed in 1.17)
 - Fix Stream not dealing repeated damage over time
 - Fix AureliumSkills (and Heroes?) mana integration breaking wand crafting (by adding mana lore to all wand items)
 - Fix the Mine spell not working on copper ore
 - Fix right-clicking a mob with a wand causing a spell cast

## Changes

 - Sound FX volume cut to 50% by default in survival configs (adjust `sound_volume` if desired)

# 9.4.1

## Fixes

 - Fix wizards not being able to advance to engineer if the engineering example is loaded
 - Fix automaton sound effects, errors from automata dealing damage in 1.17
 - Fix `lifetime` on a mob not working unless `interval` was also set
 - Fix migrating legacy enchantments on wands
 - Fix potter wand icons pre-1.14 (maybe?)
 - Fix a specific issue with overlapping undo, not sure what the effects are (helps messy automata at least)
 - Fix Equation action `orient: true`, add `use_target_location: false` option
 - Fix losing items or duping spells using the swap key

## Changes

 - The variables section of a spell can now specify default scope for a variable for the rest of the spell
 - Turn off using AureliumSkills' mana by default
 - Allow setting `break_durability` of `BreakBlock` action to less than one, e.g. to crack glass
 - Add `break_material` to `BreakBlock` action, to fill with something other than air
 - Default Message action behavior changed to follow normal message rules, can use "t:" for titles, "a:" for action bar
 - The swap key can be used in a spell inventory to quick-cast a spell, replacing the old drop key behavior
 - The `undo_on_world_save` option is now off by default
 
## Additions

 - Added `block_actions` and `biome_actions` maps to `CheckBlock` action, for easier biome and block type reactions
 - Added `camohelmet`, `camochestplate`, `camoleggings` and `camoboots` items, a set of biome-adaptive camoflage armor.
   Like the rainbow armor, these are currently not craftable
 - Light brush added to Conduit path (1.17+)
 - Add `FindMagicBlocks` action, for targeting magic block locations
 - Add `sound_volume` global config option, for adjusting all sound effect volume
 - Add `dialog_face_player: false` mob option
 - Add `interact` section to magic blocks, for creating individual blocks in a world with right-click spells
 - Add `disposal` magic block template, for making garbage cans
 - Add `icon_unbreakable` and `icon_hide_flags` Selector/Shop options to show full vanilla item lore of items in shops

# 9.4

## Fixes

 - Trident projectiles respect pickup status (can't be picked up by default) (1.17+)
 - Broomsticks can't be broken, the armor stands are indestructible by default and if broken won't drop items
 - Fix Mine not working on 1.17 ores
 - Fix using `mana_display: none` in the main config to turn off the XP bar mana display
 - Fix changes to `aurelium_skills` configuration not taking effect until server restart
 - Fix `CheckBlock` biome-checking
 - Fix `CheckInventory` checking for items in specific slots
 - Fix ModelEngine models duplicating when put on NPCs
 - Allow breaking item frames, paintings and armor stands even if prevent_melee_damage is enabled (see: allow_melee_damage)
 - Fix config load warnings (vibration particles) in 1.16 and earlier
 - Fix saddles on horses not working in 1.16 and earlier
 - Fix NPC names sometimes getting messed up on chunk load

## Additions

 - Add `/mmap slice` command for creating large multi-map displays
 - Add `placeable` wand property, will avoid cancelling block place events when held.
   This is mainly intended to be used on hoes, shovels or other tools with right-click actions
   that modify blocks, which Spigot interprets as a block place.
 - Add `block_broken` trigger and `target` type  
 - Add `allow_all: false` Recall option, to make available options a whitelist instead of blacklist
 - Add `worlds` list to kit configs, for starter kits that only apply when joining a specific world
 - The EMP spell now triggers dispensers (1.13+)
 - Starter kits can have a `priority`, higher priority kits are given first
 - Sparkle spell added as optional Student spell, applies a random status effect
 - Add `ModelEngine` action for detailed model control
 - Add `commandwand` and `commandspell` to set up command-bound items
 - The `transformable` mob property now applies to falling_block entities, and will prevent them from turning into blocks
 - Add `Respawn` action, for respawning mobs that have died
 - Add `testdummy` mob, a loveable punching bag you can use for spell testing
 - Add support for getting colored tipped arrows, `/mgive tipped_arrow{18001}:#00FF00`
 - Add `leash_range` mob property, currently only works for NPCs
 - Add pose parameters to armor stands
 - Add TokenManager integration, adds `tokens` currency
 - Add Vivecraft support, using hand and head locations (WIP, sadly I can't even test it myself!)
 - Add `no_bowpull` action on wands, for bows to take an action when you don't pull the bow back far enough

## Changes

 - Rebranded "automata" to "magic blocks", to avoid confusion with the "block monster" automata
   - The `/mauto` command is now `/mblock`, though `/mauto` should still work as an alias.
   - The `CreateAutomaton` action was renamed to `CreateMagicBlock`. The `CreateAutomaton` action should still work.
   - `AutomatonRule` changed to `MagicBlockRule`, `AutomatonRule` should still work.
   - `AutomatonPopulator` changed to `MagicBlockPopulator`, `AutomatonPopulator` should still work. 
 - Mob interact spells will use the player's spell level
 - Rebalance example wands to better match paths, turn off SP earn for them
   You should not be using these wands for anything other than demoing, but if you need to undo this change you can
   `/mconfig configure wand beginner earn_multiplier 1`
 - The `close_wand_on_world_change` option is now true by default if PerWorldInventory or Multiverse-Inventories is detected, and
   also applies to game mode changes.
 - Wands now show instructions in lore while the wand inventory is open. This causes wands to "bounce" when
   opening them. If you don't like that effect, set `wand.inventory_open` to "" in messages
 - Clicks on wands in the spell inventory behavior changed slightly to better support creative mode  
 - Shop and Selector default messages are now different, base selector messages may need localization
 - Default wand item flags changed to hide dye color. Add an `item_flags` list to your wand config if you don't want that.
 - Wand charges functionality changed to work more like per-spell mana
 - Improvements to alternate and per-world resource pack functionality

# 9.3

## Arenas

 - The MagicArenas plugin has been integrated into Magic
 - If you are using MagicArenas, you can remove that plugin and then use `/marena import`  
 - Use the `/marena` command or the editor to create mob and pvp arenas

## Fixes

 - Fix compatibility with PowerRanks (please look out for permission issues, even on other perm systems)
 - Fix consumable wands giving vanilla food depending on the icon used
 - Fix armor-slotted items in kits, such as the armor in the starter kit
 - Improve `close_wand_on_world_change` feature for better PerWorldInventory compatibility  
 - The `visibility` parameter on effects now works on particles as well as EffectLib effects
 - Fix books dropping out of magically-destroyed lecterns
   
## Additions

 - Add wand properties for complete UI configuration:
    - New config sections available, each contains `mode`:
       - `xp_display` : What to show in the XP bar, can be anything now, not just mana
       - `level_display` : What to show as the level number, doesn't have to be SP. 
         Replaces `currency_display` option,
       - `boss_bar` : Configured like other boss bar sections, shows at top of screen
    - `mode` can be one of `mana`, `cooldown`, `attribute`, `currency` or `none`
    -  Use `attribute` and `currency` properties to specify what attribute/currency to show for those modes
    - Added `action_bar` section, containing `message` and `interval`, can show mana or whatever else in action bar
 - Add AureliumSkills integration for mana and attributes: 
   - https://www.spigotmc.org/resources/aurelium-skills-advanced-skills-stats-abilities-and-more.81069/
   - Use all-uppercase for skills and stats, this prevents overlap with builtin `health` and other attributes
 - Add `ModifyCurrency` actions
 - Add `target_fall_distance` attribute
 - Add `charges` spell property, a spell can be used several times before going on cooldown
 - Add $wand, $spell and $class placeholders for messages, commands and boss bar titles
 - Add work-in-progress (very) `brawl` Brawl Stars external example
 - Add simple `creative` example, pairs with a world gen plugin for personal creative-mode islands  
 - Add `/meditor` command as an alias for `/mconfig editor`
 - Add `ignore_particles` mage option, allow turning off particles in the tweak menu
 - Reduce particles on flare, fountain and teleporter effects
 - Add `ignore_modified_entities` AreaOfEffect option, to ignore entities that have already been modified by this spell
 - Add `game_mode` and `leave_game_mode` world option, for per-world game modes
 - Add `cancel_on_kill_target` option to Damage action
 - Numeric variables can be used in boolean parameters (non-zero means true)

## Changes

 - Master Sword is no longer bound (you will keep it on death though)
 - Wands will now look up one level (only, for performance) for messages
 - Sneak-clicking the enchant table to bring up the spellshop was removed from survival
   Use `/mconfig configure config enchant_sneak_click spellshop` to put it back
 - Sword controls changes to use the same drop/swap behavior as wands
 - Tracking Sense now only tracks players if sneak-casting
 - Change default ConeOfEffect (non-hitbox) targeting to use a wider FOV up close.
   This also fixes issues selecting NPCs right in front of you
 - Paste and Repair will consume materia, Paste moved to architect rank

# 9.2

## 1.17.1 Support

## Additions

 - New external example added, `/mconfig fetch httyd` - a "How to Train Your Dragon" config pack from Night!
 - Add `type:` option for recipes, 1.14+ only, can be any of: `furnace`,`campfire`,`blasting`,`smoking`, `stonecutting`
   and `smithing` (requires 1.16 or post-July 1.17 spigot)
 - Add `EntityAnimation` action, can make players or mobs swing their arms
 - New EffectLib parameters to support 1.17 particles:
   - `to_color`: Used for the dust_color_transition particles
   - `arrival_time`: Used for the vibration particle
 - New effect player parameters to support 1.17 particles:
   - `to_color`: An alias for `color2` to align with EffectLib parameters
   - `particle_arrival_time`: For playing individual vibration particles
 - Add `equip_on_respawn: false` option for mobs, to their equipment won't get reset on respawn/reload
 - Attributes on armor, wands and modifiers will now stack by default (`stack: false` to turn this off)
 - Add new handlers for combinations: `alternate_jumping_up`, `alternate_jumping_down`, `alternate_sneak_down`, `alternate_sneak_up`
 - Allow handlers to refer to other handlers, e.g `alternate_jumping_up: alternate_jumping`
 - Add `potion_effects` item config option for simple custom potion creation
 - Add `enable_custom_sounds` config options for easily disabling custom (resource pack) sounds
 - Add `Drop` class for block break/place rules, see lucky example
 - Add `bound_name: name` option for wands, to use IGN instead of display name in bound lore
 - Add `item_flags` list config to wands, for nicer-than-`hide_flags` item flag support
 - Add sliced bread, sandwich and toasted_sandwich items (recipes disabled by default)
 - Add `movement_speed` attribute
 - Add support for vectors as sections in ChangeContext target_location and source_location, allows building locations from equations

## Changes

 - Change builtin `zombie_leather` recipe to a furnace recipe
 - Right-clicking a wand will always close the inventory if it is open, regardless of what is in your
   offhand or what block you are looking at
 - Alter now works on candles and candle cakes
 - Magic Torch and Light spells use light blocks in 1.17, don't require LightAPI
 - Light spell moved to engineering configs, available at Architect
 - Magic Torch is craftable by default, use `/mconfig disable recipe magictorch` if you don't want it

## Fixes

 - Fix spell casts at y < 0
 - Fix chest mode casting a spell when selecting an icon in the chest menu
 - Fix cloak (and other spells) not respecting `cancel_on_cast_other` nor `cancel_on_damage`
 - Fix Secure in 1.17
 - The Cloak spell will deactivate when you take damage or cast a different spell
 - Fix mobs' kill triggers not working when killing via a spell or projectile
 - Fix errors in jutsu configs, though they still aren't really ready for use
 - Fix `ModifyProperties` and `ModifyAttributes` not applying to the wand used to cast the spell (for armor and offhand casts) 
 
# 9.1.1

# 9.1

## Fixes

 - Fix `potter` spells not levelling up
 - Fix PotterPlus add-on (broken spell inheritance against builtin potter example)
 - Fix `otherside` and `netherside` examples force-loading backup worlds
 - Fix automaton block monsters leaving blocks behind
 - Fix falling block spells like Blast and Collapse leaving blocks behind
 - Fix a block dupe exploit I won't mention here
 - Update Heroes Magic Skill Pack

## Additions and Changes   

 - The Door action now sets the target location to the bottom block of the door
 - Hex colors now supported in 1.16 (as well as 1.17)
 - Maybe support custom enchantment plugins (1.17 only for now)
  
 - Alter updated:
   - No longer alters ocelots
   - Now alters: cats, shulkers, rabbits, zombie villagers, llamas, parrots, foxes, goats and axolotls

 - More deprecated spell removals:
   - DoorSpell
   - "power" option to ConstructSpell, use PowerBlock action instead 
   - SuperEMP (spell config, removed from architect path .. may come back one day)

# 9.0

## 1.17 Support

 - Deprecated spell classes removed:
   - LevitateSpell 
   - ProjectileSpell
   - ShapeSpell
   - AlterSpell
 - Non-functional hologram functionality removed
 - Known Issues:
   - NPCs might duplicate, this should fix itself eventually

## 1.17-Only Changes and Additions

 - NOTE: Changes requiring modern Minecraft API use may now sometimes only work on
         Minecraft 1.17 and up. This is a trade-off for now, to avoid dropping
         backwards compatibility alltogether.
 - Hex color support in all messages in-game using an `&#AA22FF` format
 - Add `save` spell to engineering configs (unobtainable, only on Wolf staff), for saving schematics) [WIP]
 - Add `geode` schematic to engineering configs
 - Add `screaming` mob property for goats

## Fixes

 - Fix integration with some economy plugins by delaying registration a bit
 - Fix a wand dupe issue when adding spell items to a wand inside of a container

## General Changes and Additions
 
 - The `spawn` mob trigger now only fires on initial spawn. Persistent mobs can look for `respawn`.
 - Add `prevent_teleport` mob option, and a `contained_enderman` mob for arena battles
 - Add `use_parent_target_location` and `use_parent_source_location` ChangeContext options
 - Add `teleport_target` Recall option  
 - Add `burning` flag to disguises
 - The `/mgive` command will drop item on the ground if the player's inventory is full
 - Add `wands_break_hanging` config option, so you can disable paintings and item frames breaking while holding a wand
 - Add `target_permission` parameter, requiring a player/entity to have a specific permission in order to target them
 - Enchanting wands with books follows vanilla rules, allows multiple enchantments
 - Nerf mutant mobs a bit
 - Add `/mnpc clean` command for cleaning up unkillable mobs orphaned from their NPC
 - Add `interact_requires_owner` mob property, so mobs right-click action only works for their owner

# 8.7.1

 - Fix an error when not using a class system

# 8.7

 - Added `pride` example for Pride Month- thanks to cornelia! 
   Use `/mconfig example fetch pride` if you'd like to give your players unique ways to express themselves.
 - Add `exact_ingredient` option to items, to prevent them being used in recipes unintentionally (WIP)
 - Add `has_decimals` builtin_currency option to override currency formatting
 - Add `custom_formatting` option to builtin_currency.currency to turn off using Vault formatting (which is now again the default)
 - Fix an issue where hitting a magically-spawned falling block with another spell before it lands could make it stay permanently
 - Fix a similar issue where auto explosion rollback fails if the exploding mob was affected by a spell
 - Add `model` config option to mobs, for ModelEngine support
 - Add `combustible` mob tag, several `fireproof_` mobs to survival configs
 - Increase durability but reduce damage of emerald sword
 - Fix a wand dupe issue involving spell items and containers
 - Added new `banners` example with a custom banner shop (1.14+)
 - Fix processing attributes at config load time, in particular this fixes the daily kit cooldown
 - Fix placeholder support in Message and Command actions

# 8.6.1

 - Fix Skript, GriefPrevention, PreciousStones, RedProtect, Heroes, SkillAPI and possibly other plugin integrations

# 8.6

## Changes

 - The "drop" key is now bound to toggling the inventory by default (rather than cycling hotbars, use the swap key for that)
 - The blaster recipes in the stars configs were changed to use sticks instead of oak wood planks
 - RecallAction won't apply protection until after teleporting, this fixes cancel_on_damage not working for recall
 - Removed protection_duration from gather to avoid griefing
 - Copying/building container contents now restricted to Conduit path
 - Skript cast effect can now work with entities, not just players
 - Custom lore on wands will udpate when given, instead of having to be held first
 - Optimize equation parsing, particularly for servers with a lot of custom attributes
 - Optimize message and command replacement. This may have changed behavior slightly, in particular
   if you have replacements up against text such as "$target_manaMP" you may need to change it to "$target_mana$MP"
   (enclose the placeholder
 - The `/mage clear` command will now also remove wands from a player's ender chest

## Additions

 - Added `disable_anvil` and `disable_enchanting`, turn off anvil and enchantment table completely
 - Add attributes: `armor`, `target_armor`, `luck`, `target_luck`, `attack_damage`, `knockback_resistance`, `target_knockback_resistance`
 - Enchantable wands (like the wizard armor) can be combined with an enchanted book
 - Add `virtual_book` parameter to Book action
 - Add support for `/mgive egg:<mob>`, same result as `/mmob egg <mob>`
 - Add option to fix invisible players on login if you have gotten some permanently invisible players:
   `mconfig configure config allow_player_persistent_invisibility false`
 - Add `ModifyAttribute` action
 - Add `full_stack` parameter to `TakeItem` action, set to false to only take 1 item from a stack
 - Add `indoors` requirement
 - Add `dice` item
 - Support `target_<attribute>` in equations for all custom attributes
 - Allow disabling any of the special brushes (clone, replicate, erase, etc)
 - Add `target_self_requires_pvp` spell parameter, to restore old behavior of PvP/self-targeting interactions
 - Updated `bannershop` with several custom banners by TheBugWhisperer
 - Add `spell_blocks` config, a superset of the enchant table functionality. See RPG configs for examples.
 - Add `max_spells` property to classes and wands, can be used to limit the number of spells a player may learn
 - Add spawner properties: `check_radius`, `vertical_check_radius` and `check_floor`, for controlling
   how spawners check for free space. May be needed if spawning ghasts, spiders or other large mobs.
 - Add `block` and `stop_block` triggers, for blocking with a shield
 - Add `book_item` parameter to `Book` action, for showing a specific saved book
 - Add `clear_target` parameter to `MoveBlock` action, so it can be used to copy blocks

## Fixes

 - War config spawner blocks fixed
 - Fix armor stand projectiles not moving (maybe, sometimes), as in Chop and Mine
 - Fix the `/mnpc command` command to allow spaces in the command
 - Fix errors loading saved items on older versions of Spigot
 - Fix Mob, Monster (and other) spawns attacking the caster (again)
 - The Damage action `no_damage_ticks` parameter now defaults to off, war configs turn it back on
 - Fix obtaining damaged legacy items, fixes air glider appearance while gliding
 - Fix bound wand data (for /wand restore) getting lost on logout
 - Fix magical blocks dropping when exploded via vanilla TNT
 - Fix being able to stash unstashable wands in smokers and blast furnaces (now configurable)

# 8.5.2

 - Fix shulker boxes being destructible (still)
 - Fix another piston dupe exploit
 - Fix magic mob spawn eggs
 - Fix Growth not working on beetroots
 - Fix progression to engineer rank
 - Fix losing your helmet on death if you had used the Hat spell
 - Another possible death drop erasure fix

# 8.5.1

 - Fix spell damage causing players to take other damage much more rapidly than normal
 - Fix invisible item frames being visible after being destroyed and recreated by a spell
 - Fix yet even more ways to get wands into the grindstone
 - Fix another case of chest mode and spellbook hiding spells

# 8.5

## New Resource Pack

 - All-new appearances thanks to our amazing Conduit art team, realflamegirl, Phantom and Night!
 - Lower-res, blockier, more Minecrafty
 - Use `/getrp hires` for the old models, or `/mconfig example add hires` to set it server-wide
 - Painterly, lores and slimefun examples can now be used without survival (see migration notes if this caused you issues)

## Engineering Re-Work

 - See: https://www.youtube.com/watch?v=lqvFBlXcAXQ
 - Conduits now have Cost Reduction X, don't have to worry about mana
 - Materia system, players can use their Materia balance to create blocks if they don't have the blocks
 - Materia can be purchased in the enchantment table menu
 - Materia can be obtained by converting blocks in your inventory, using the brush selector
 - Materia is refunded on undo

## Path Re-work

 - Hotbar count and mana regeneration/max now follow path configs and can not be upgraded separately
 - Paths can now have an `override_properties` section, with properties that will always override wand or class properties
 - This allows you to tweak mana progression after players have already progressed without them getting stuck on the old values
 - See migration log if you need to change this back (basically `/mconfig configure path default allow_property_overrides false`)

## Currency Improvements

 - All currencies, builtin and custom, can be configured the same way
 - Physical items work for all currencies, not just Spell Points
 - "atm" spell and NPC mob added. A shop where players can withdraw money as physical items they can trade or give away
 - Note that all currency and spell point messaging was reorganized, see the migration log if you have custom messaging or localization.
 - Player shops can now set prices shop-wide using the shop tool

## Changes

 - Magic now loads at server startup, so world gen modifications to default worlds catch spawn chunks
 - Hotbar upgrades will now start out empty and not mess up the inventory pages
 - Turn off Magic.notify permission by default. Sorry if it was annoying ;(
 - Cloak now turns off when you cast another spell
 - Reworked the Stun spell
 - Console and command block casts now act "Superpowered", can bypass indestructible materials. Is configurable.
 - The Equip action can now be used on mobs
 - Cloak won't replace your helmet
 - Re-enabled Gather. If you have issues with it, I'm just going to tell you to disable it though!
 - Re-enabled and re-made Force, hopefully less OP now but still fun and interesting, now available to Wizard rank
 - The Retarget action was re-written to allow it to change any targeting parameters, such as `target: block`
 - Most spell messages now go to the action bar, cooldown messages now shown for "quiet" wands (the default)
 - The Damage action now bypasses vanilla damage cooldowns. Use `no_damage_ticks: -1` to turn this off.
 - Teleporting by any means will now teleport your vehicle with you. Use `teleport_vehicle: false` in the spell parameters to turn this off.
 - Mage.giveItem method no longer aborbs an item if holding a wand. Use `apply_to_wand: true` or `apply_to_caster: true` in your Shop/Selector config if you want that behavior.

## Additions

 - Added builtin Japanese translation (JP) (Thank you, LazyGon!)
 - Added trailshop example, for players to unlock trail effects
 - Added "pi" and "degrees" attribute constants
 - The SpawnEntity action can use $pn, $pd and other placeholders in the `name` parameter
 - Added `mage reward` command, for giving players rewards, replaced with some SP or money if they already have it
 - Add `kit` support to Selector action, see `kitshop` in elworld examples
 - Wands can now have a `level_spells: true` property to auto-level spells to max
 - Add `targeting` parameter section to mob configs, can be used to set up mob factions, see stars example rebel/imperial
   - required_permissions: A player or mob must have one of these permissions for this mob to attack it
   - denied_permissions: A player or mob with any of these permissions will not be attacked
   - radius: If specified (as well as an interval on the main  mob config), this will periodically check
     for a new target.
   - TODO: line of sight checks
 - Add `permissions` mob parameter, currently only works for permission-based targeting checks via the above parameters
 - Add some mob-specific disguise parameters, such as powered and ignited for creepers
 - Added `clear_items` (true/false) and `remove_items` (list of materials) option to chest populator

## Fixes

 - Fix some bugs that may have been causing players to lose items on death
 - Fix another grindstone exploit
 - Re-arrange plugin load order to (possibly) fix issues in recent builds with custom
   integrations (such as external attribute registration)
 - Fix LibsDisguise integration on old legacy versions of LD
 - Fix using ThrownTrident, ThrownExpBottle and ShulkerBullet in Projectile action
 - Fix some cases of using but disabling the default configs
 - Fix the "book:all" spell category book (also added "book:categories" since the 100-page limit breaks the all book)
 - Fix the Growth spell not working on carrots and potatoes
 - Fix the spellbook hiding spells once it starts to get full
 - Fix Hat spell disappearing your helmet if trying to wear some kind of invalid block
 - Changes to mob and NPC configs will have an immediate affect on in-game mobs
 - Fix Levitate not consuming mana if left on when relogging
 - Fix Rollback+Chop/Mine exploits

## EffectLib 9.0

 - We've teamed up with ChronoKeeper's EffectLib branch!
 - Fix potential memory leaks with effect tasks
 - Fix support for block_crack, block_dust and falling_dust particles in 1.13
 - Fix rotation of several effects: Circle, Donut, Heart
 - Allow orienting additional effects: Atom
 - Added Square effect
 - Added "colors" list to all effects, supporting randomized colors from a set of choices
 - Added Line effect parameters: zigZagRelativeOffset, subEffectAtEnd
 - Added subEffectClass and subEffect parameters to all Effects, this lets you play an entire
   effect in place of single particles for a given effect
 - Optimizations
 - Fix issues with concurrent uses of the same EquationEffect (technically effectlib 9.1 not yet released)

# 8.4.2

 - Update/Fix Towny integration
 - Fix brushes being able to be dropped out of a wand inventory (dupe issue)
 - Fix another case of XP exploits using the grindstone
 - Fix headshots on drowned, pillagers, piglins and other new mobs
 - Turn off Magic.notify permission by default. Sorry if it was annoying ;(

# 8.4.1

 - Fix reloading configs setting SP earn cooldown to zero for all online players

# 8.4

## Kits

 - Item kits can now be configured in the `kits` configuration
 - Kits can be set as:
   starter: Given on time on join
   keep: Given every join if players don't have the items
   remove: Taken away on join if players are no longer allowed to use the kit
   partial: If a starter kit has changed, players will be given the difference on join
 - Kits can have requirements, such as permissions or attributes
 - Kits can have cooldowns
 - The `/mkit` command can be used to give kits
 - Kits can be given in spells via the GiveKit action

## Fixes

 - Fix flying mob spawns and nether mob spawns in `spawnmobs` example
 - Fix some forms of configuring an AreaOfEffectCloud
   The potion effect duration now defaults to the same duration as the cloud itself
 - Fix chest populator (`chests` example), which I think was never working
 - Fix mobs overrunning the other side and nether side (hopefully)
 - Fix losing armor on death while cloaked

## Changes

 - Resource packs now all come from a different URL. The S3 links may stop working at some point in the future,
   so it is a good idea to update if you're using your own configured URLs!
 - Cast spawn rules no longer force self-targeting, you may need to adjust spells to account for this
 - The default resource pack setting is now "auto" instead of "off".
   Use `/mconfig configure config resource_pack_default_auto false` to switch it back off.
 - "Not enough mana" messages will now show by default (unless your wand is set to silent)
 - Shop management tool now uses a GUI
 - The appraiser shop now sells at 50% like other shops
 - Wands will now only show the active spell in their name when the wand is active
 - Automata can not have overlapping casts, use `allow_overlap: true` inside the `cast` block to change this
 - Automata no longer undo all their spell casts when deactivating, use `undo_all: true` inside the `cast` block to change this
 - The `/magic load` command will now update all fetched external examples before reloading. Use `/mconfig load` if you want to skip this.
 - Brushes can no longer be modified in the middle of a cast.
   RIP cool rainbow-striped domes, but I think this will prevent all kinds of accidental mess-ups when copying large builds
 - Updated builtin Spanish translation (`/mconfig language ES`), thanks ChrisTVH!
 - Added `magic-tags` WorldGuard flags, should be used in place of `spawn-tags` though the latter still works
 - Brooms are no longer bound. Use `/mconfig configure wand broomstick bound true` to turn this back on.
 - Items can now have a `name` and `lore` specified in messages.yml, so they can be localized
 - Mobs can have a `name` specified in messages.yml
 - Spell book spell icons glow
 - Removed the destructible2 and destructible3 lists, most spells break all solid blocks by default
 - Wands will not trigger right-click actions if a shield or torch is in the offhand (/mconfig editor material offhand)

## Additions

 - Added LOTS more dragons! Thanks to Flamegirl and Cornelia for donating them, and thanks again to Night for the original idea
   Night's original dragons are still present but will spawn much less frequently (in spawnmobs configs) and renamed to "big__dragon"
 - Add `jutsu` example (Naruto jutsus, thanks to Tof!)
 - Added 3 more survival spells (thanks to Phantom) - sunstrike, soulburn and vengeance
 - Add warp option to selectors
 - Add `damage_source: direct` option to Damage action, will bypass vanilla damage cooldowns (bypasses everything)
 - Allow using @attributes in custom wand lore
 - Add `command_source` parameter to Selector action, can be player, console (default) or opped_player
 - Add allowed_enchantments, blocked_enchantments and slot parameters to CheckInventory, for checking on a specific inventory slot
 - Add wand instructions progress menu item
 - Add alternate_spell options on wand up to 7, so you can put 8 spells in total on a wand, one for each trigger (including sneak variants)
 - Add steer_controllable parameter for vehicles, use in cars (WASD now steers, look direction not used)
 - Add While action, loops until some set of requirements is met (use with a variable for for/while loop type behavior)
 - Add destructible_materials and indestructible_materials options to ChangeContext action
 - Add `until` parameter to Skip action, to skip sub-actions until some amount of time has passed
 - Add attributes: target_location_x, target_location_y, target_location_z, target_mana, target_mana_max, play_time
 - Add /mauto enable/disable commands to quickly turn on/off automata
 - Add `give_to_caster` parameter to `Drop` action
 - Add `/mconfig example unfetch` command to completely remove previously-fetched examples
 - Added `region_tags` option to requirements
 - Added WIP `mars` external example
 - Add tail and crown FX to wand effect shop (Thank you, Phantom!)
 - You can now use "minutes", "seconds", "hours", "days", "weeks" in duration parameters for simpler configuration
   e.g. "1 seconds" (yes, plural no matter what)
 - Add `prevent_dismount` option to mobs
 - Add `ModifyNoDamageTicks` action, for rapidly damaging mobs and players by bypassing vanilla damage cooldowns
 - Add `food_level` parameter to Feed action, for directly setting food level
 - Add ColorItem action, and very-rare rainbow dragon
 - Add `auto_absorb_sp` option to turn off automatically absorbing SP items on pickup
 - Add `use_wand_name` option to SpawnEntity action
 - Add `cancel_explosion` and `powered` flags for creeper mobs
 - Add `CheckLore` action
 - Add `consume` trigger, fires when eating an item
 - Add `foxhelmet` item (from Night, thank you!) Not currently craftable, WIP
 - Items with custom model data can be given with a shorthand, e.g. `feather{18001}`

# 8.3.3

 - Fix PVP preventing players from targeting themselves
 - Fix some wand dupe issues
 - Fix toggle spells instantly cancelling themselves the very first time you cast it
 - Fix potter example progression

# 8.3.2

 - Fix issues with spell upgrades on wands

# 8.3.1

 - Fix infinite recursion error when using `/cast day` from the console
 - Fix Red Dragon not spawning in spawnmobs example (it should spawn randomly in the nether)
 - Fix potterplus external example URL
 - Fix consumable (`uses`) wands crashing creative, by not having them get consumed
 - Lower volume of base wand FX

# 8.3

## Player Shops

 - Magic now includes a basic system for player-run shops
 - Use `/mgive shoptoken` to recipe a shop token
 - Use the shop token to create a shopkeeper NPC and recipe a shop tool to manage your shop
 - Use the shop tool on a chest to set the chest for the shopkeeper to use
 - Profit!
 - Note: the economy was rebalanced, prices were added to most, but not all, items. If an item
   does not have a price assigned it will not appear in a player shop.

## Boss Bar Support

 - Added BossBar action, see the countdown spell for an example
   https://github.com/elBukkit/MagicPlugin/tree/master/Magic/src/examples/elworld/spells/countdown.yml
 - Add boss_bar spell configuration, allows spells to show in the boss bar while they are active
 - Added boss bars to Cloak and Boon
 - Mobs can have boss bars, see dark wizard for example
 - Automata have boss bars and no longer announce themselves in chat

## Fixes

 - Fix some strange problems that can come up when customizing the builtin examples (affected PotterPlus)
 - Fix Petrify upgrades (it should go up to level 3 now)
 - Fix Fireball upgrades (fireball projectiles weren't correctly registering entity hits in modern MC versions)
 - Fix issues with Teleport action when target context has been changed
 - Fix "preuse" wands not casting on their final use
 - Fix wand open/close/etc sound FX broadcasting to nearby players
 - Fix issues saving bound wands, particularly after using /clear
 - Fix hex color codes being parsed as integers
 - Fix Critical passive to work around Minecraft damage immunity timeout
 - Turned off action bar message when spells like Boon and Cloak ran out of mana
 - Fix some issues processing true/false or numeric wand overrides
 - Fix Rocket spell
 - Fix issues with broomstick handle getting stuck in your inventory, they are droppable now
 - Fix NPCs duplicating, don't persist them, clean up leftover NPC enties (1.16 only)
 - Fix brooms and armor stand projectiles not working in the other side or netherside
 - Fix Grenade and Boom bypassing the indestructible block list
 - Fix wand cast overrides not working for boolean or numeric values
 - Fix some specific issues with overlapping casts

## Changes

 - Rename Wear action to Equip (Wear still works).
   Supports any inventory slot, main_hand or "free" to find a free slot.
 - Use Vanish for Cloak and Decoy spells
 - Re-work appraiser NPC shop, re-balance emerald/diamond/gold/iron prices
 - Some potter wand upgrades changed keys to include `_upgrade`
   and not  conflict with survival wands (e.g staff_upgrade)
 - The inactive_icon feature will now work on non-inventory-mode wands
 - Recipe discovery will now check for crafting permission
 - Jedi and Sith can use any color lightsaber
 - The Force spell has been disabled until it can be re-worked
 - Economy rebalance, builtin item prices have changed
 - Vault currency prices will now show 2 decimal places (formatting is configurable in messages, number.integer/decimal)
 - Wands now must have an explicit "craftable: true" parameter to be allowed as a crafting ingredient
 - Villager NPCs can't be traded with (by default, set cancel_interact to false to change)
 - Turn off "undo on world save" feature in world_other to avoid automata self-destructing on save
 - The Wolf House item was removed from the magic item shop. (It's from engineering configs, is OP and semi-broken)

## Additions

 - Added "bosses" builtin example (`/mconfig example fetch bosses`) thanks to Phantom,
   lots of unique naturally-spawning custom mobs that don't require a RP
 - Added dragon mobs, thanks to Night! Really cool custom boss mobs
   - Requires the resource pack
   - Will spawn naturally with spawnmobs example)
 - Add "snowy" automaton for making a 32x32 snowy area
 - Added block_place and block_break world handlers
   - Currently support "Cast" and "Replace" rule classes
 - Added "lucky" example (WIP)
 - Added staff-only `admintool` wand, a set of useful tools for admins
 - Add "break" effect, for when a wand's uses are used up
 - Added Holy Light spell to Wizard path
 - Add "equation" parameter to Command action, works just like Message action
 - Add "enable_vanilla_sounds" configuration option for those of you who *really* hate the new sound configs
 - Add `critical_probability` and `critical_damage_multiplier` parameters to Damage action
 - Added new builtin attributes: target_health, target_health_max, epoch, air, air_max, target_air, target_air_max, hunger, target_hunger
   If using these inside of a projectile, AOE or other compound action you will also need to use UpdateParameters since
   the target won't be set until after the actions have processed their parameters.
 - Add support for using saved disguises in LibsDisguises
 - Add ability to remove Gather friends
 - Add super-expensive butterfly effects to effects shop
 - Added unswappable wand option
 - Added triggers: respawn, drop, swap
 - Added always_active option for automaton that run even when their chunk is not loaded
 - Added fire_type parameter to Burn action, so you can use soul_fire
 - Add `protected` and `hidden` flags to mob configs
 - Add `biomes` and `not_biomes` parameters to CheckBlock action

# 8.2.2

 - Fix a bug when using a broomstick in an offhand and landing while your wand inventory is open
 - Fix temporary blocks becoming permanent after using Peek on them

# 8.2.1

 - Revert default behavior of CheckBlock action targeting, 8.2 may have broken some spells that use it. Sorry about that!
 - Fix potter, stars and bending examples also containing all survival spells
 - Add off-by-default target_pet parameter to spells, will ignore pets from SimplePets
 - Fix crafting the magic sword in legacy MC versions
 - Fix temporary items being able to be picked up on older MC versions (persistent metadata API was broken)

# 8.2

 - Happy Holidays!
   Build a skating rink out of ice and then use `/mnpc add skater` for some festive fun!

 - Many, many optimizations - memory leaks plugged, synchronous chunk loads eliminated (on Paper),
   hard entity references removed

##  MagicWorlds merged

 - Magic can now customize world generation and mob spawning without needing MagicWorlds
 - Configs go into the "worlds" folder, and follow the same format as MagicWorlds
 - There is editor support
 - Fix issues with NPCs and Automata getting lost if in unloaded worlds
 - Added new example configs: `spawnmobs`, `chests`, `netherside` and `otherside`
 - Spawn rules can now use weighted probability maps
 - Spawn rules can have a priority, don't need to rely on key order
 - Replace rules can specify special directives: `stop` to stop further processing,
   `remove` to just remove a mob without replacing
 - Fix several issues with mob spawning in MagicWorlds

## Crafting improvements

  - Allow using "vanilla: true" to easily override a vanilla recipe (just set the output to a vanilla item type)
    - Does not remove the default recipe from players' knowledge book (not sure if that's possible)
    - Does not work with vanilla recipes that have multiple possible ingredients (e.g. different wood variants)
  - Add "locked" option for recipes, to prevent crafting by default
  - Add "craftable" list to classes, specifying locked recipes that class may craft
  - The "disable_default" option for recipes now works again, letting you replace vanilla crafting recipes

## Fixes

 - Fix support for wildcard brushes (use with SuperReplace to replace stairs, fences, etc in-place)
 - Fix spell inventory issues when using the ajParkour plugin
 - Fix strange behavior when using a broom while already on a broom
 - Fix `/getrp url` to return the correct URL when a custom RP has been selected
 - Fix ChangeContext not being able to set the source entity to nothing (affects Mob, Monster, etc spells)
 - Fix auto_close on shops not working
 - Fix NPCs sometimes not respawning
 - The Decoy spell doesn't use vanish

## Additions and Improvements

 - Add alt-cast (sneak) to levelled up fling to get the original speed
 - Add Alter level 2, with alt-cast (sneak) to absorb a wildcard brush
 - Add replacement options to ChangeBiome, Brush actions and ConstructSpell
 - Add `mconfig language` command to easily ues a builtin localization file
 - Add FR (French) translation files (thank you, Brushette!)
 - Add in-game notifications to ops about magic errors and warnings (can be controlled via configs or permissions)
 - Cloak now hides you from mobs
 - Allow specifying item_attributes as sections, so you can set a slot per-attribute
 - Use `/mgive book:fling` to give a descriptive book about one spell
 - Add `/mgive learnbook:spell` to give a book that describes a spell and can be used to learn it
 - Add active_spells_exclusive and active_spells_restricted spell properties, to make spells only castable if some
   other spell(s) is or is not already active
 - Added WildStacker integration to avoid stacking Magic Mobs (or any custom-spawned mob).
 - Broomsticks will now put a temporary "broomstick handle" item in the player's inventory so the slot
   doesn't get taken up by new items and the broomstick has nowhere to go when finished
 - Improved Recall-to-bed behavior
 - Improved support for persistent mobs (in 1.14 and up)
 - Add "land" trigger and "fall_distance" attribute
 - Allow ChangeContext sourceLocation and targetLocation parameters to specify feet, head, etc entity locations
 - Phantoms can be shrunk and grown (wither skeletons can also be shrunk again, optionally)
 - Wand commands when used from the console can now bypass locked wands (same as a player with `Magic.wand.override_locked` permission)
   Use `console_bypass_locked_wands: false` to disable this
 - Triggers can now be a simple list or a one-liner
 - Jedi and Sith will auto-learn recipes, nether stars removed (still needed for hilt)
 - Add simpler `slot` parameter to Wear action, boots,helmet,chesplate or leggings
 - Add `direction_count` and `source_location` parameters to CheckBlock action, more control over where it looks
 - Add "rain" option to Weather action

# 8.1.1

 - Fix compatibility with older versions of LibsDisguises
 - Fix some issues absorbing spell items, now requires you to be holding your wand
 - Fix cure not working on the caster
 - Fix releasing player data locks on shutdown, causing warnings on next login
 - Fix lightsaber appearances in legacy MC versions
 - Allow crafting a magic sword with a damaged netherite sword
 - Fix /mnpc player command
 - Fix OP damage of Magic Bow regular arrows

# 8.1

## Migration Notes

 - There was an off-by-one error in the Skip action. I'm hoping this won't have a big impact, but if this has
   messed up the timing of your spells I apologize! You will need to increase the `skip` parameter by one, the
   action was skipping once more than it should have been.
 - PlayEffects and PlaySound no longer give cast credit. Use `effects_count_as_cast: true` to change this back
 - Added "active_wand" target to ModifyProperties, won't switch wands by default
 - The following wand properties were removed, and had been broken for a while- use `potion_effects` instead:
   health_regeneration, hunger_regeneration, haste

## Major Changes

 - Reworked broomstick:
   - Crafting now requires a phantom membrane instead of an elytra
   - Brooms start out slightly faster
   - The broom skill now only increases duration and handling
   - Add crafting recipes for two different upgrades, players must choose which one:
     - Broom Booster, increases speed to previously levelled amounts
     - Broom Glider, allows for infinite flight
 - Reworked magic armor:
   - Retired apprentice gear
   - Apprentice gear crafting recipes no longer enabled by robes example
   - Items and recipes will stay in case you want them or players have them already
   - Wizard gear recipes changed to apprentice gear recipes
   - Wizard gear no longer indestructible
   - Wizard gear can be enchanted, does not come with enchantments
   - Wizard boots cost 2x magic hearts, grant speed boost
 - Reworking wand buffs
    - Wand buffshop removed for now.
    - Will be replaced by something else in the future.
    - Players that have purchased wand protection will get to keep it for now, but my plan is to remove it in the
      future and reimburse them in some way.
    - If you want, you can set up an NPE using the `wanddebuffs` spell if you'd like players to be able to refund
      the protection they bought. I am concerned about the possibility of abuse if players have been able to
      duplicate wands, though.
 - Builtin Magic Mobs Nerfed (mostly just reduced health)

## Other Changes of Note

 - Re-worked Gather, added to beginner path as an optional spell
 - Fling is no longer allowed while gliding (OP)
 - Add "enchantable" wand property, allowing it to be vanilla enchanted
 - Add instructions to builtin examples, will show how to use them when added
 - Add alternate resource packs, available with the `/getrp` command
 - Add buysellshop template for a combo buy/sell shop
 - Allow potion_effects lists on classes and modifiers
 - Added `/mnpc command` command to easily setup command NPCs
 - Added Flare Level 3
 - Modifiers can now be put on wand (see vader_lightsaber from stars example)
 - Triggers can be put directly on classes and modifiers, work like mob configs
 - Rankups will now be broadcast to the server by default.
   Use `/mconfig configure path default upgrade_broadcast ""` to disable this.

## Miscellaneous Changes

 - Add "jump" trigger (for players only)
 - Add ignored_by_mobs wand/class/modifier property
 - Add use_target_mage parameter to ChangeContext action
   Useful for actions such as Selector and CheckRequirement that only use the mage context and not the target
 - Improved spellbook inventory behavior
 - Add "Magic.allowed_spell_categories" permission list, of spell categories a player may cast
 - The Blind spell now makes mobs confused and lose track of their targets. Added upgrade levels to Blind.
 - Poison now damages a little bit even if you're immune to poison
 - PlayEffects and PlaySound no longer give cast credit. Use `effects_count_as_cast: true` to change this back
 - Add allowed_entity_classes and denied_entity_classes parameters to CheckEntity action
 - Add delay and warmup parameters and "wait", "teleporting" and "menu" effects to Recall
 - Added "active_wand" target to ModifyProperties, won't switch wands by default
 - Add rainbow/technicolor armor set (not craftable)
 - Add "not_permission" requirement
 - Add earns_cooldown_scale parameter, use in missile to make reducing or changing the overall sp cooldown easier
 - Add /mage forget command, to make a player forget crafting recipes
 - When selecting an effect color on the spellbook, it will apply to skill items when cast (it goes to the mage class)
 - The `/mwarp import` command will now import name, description and icon from your Recall configuration
   After using this command, you can remove the `warps` section from `recall` because they will be added automatically.
 - Added the `/mwarp map` command, to add all of your Recall warps to Dynmap
 - Fix using SkillAPI and Heroes attributes
 - Add DeadSouls integration in Recall, also avoids items getting lost when picking up a soul with the wand inventory open
   https://www.spigotmc.org/resources/dead-souls.69409/
 - Editor improvements, including in-game warnings and errors

# 8.0.3

 - Fix NPE in legacy minecraft versions using ModifyBlock
 - Another tweak to death handling to work better with keep-inv plugins (Dead Souls this time)
 - Fix torches next to ore getting eaten by Mine spell
 - Fix crafting issues on Bedrock

# 8.0.2

 - Fix wands in offhand slot being lost on death
 - Fix icons for magic bow arrow spells and longbow appearance
 - Fix magic sword "valk" appearance
 - Fix XP exploit putting magic armor in a grindstone
 - Fix armor wands not activating when right-clicked to wear
 - Fix `/getrp off` command
 - Fix `/wand list` command

# 8.0.1

 - Fix Secure spell
   - Previously secured containers should be unlockable if you summon a new key
   - Aim up and cast Secure
 - Fix "language" config option
 - Fix loading inherited examples directly (e.g. `/mconfig example set 7`)
 - Fix Cloak instantly turning off at beginner rank
 - Fix arrows from Arrow spell being able to be picked up

# 8.0

 - See MIGRATION.md for important information!

 Note that some of the changes below may only apply to modern (1.16+) versions of Spigot.

 ## Important Notes

 - Minecraft 1.16 will now use a new resource pack:
   - If you want or need to turn this off, you can still update. Just put `example: 7` in your config.yml
   - All icons and models now use CustomModelData instead of damage predicates
   - Spells and magical items are represented by recognizable vanilla items
   - Wands should now be much easier to use without a resource pack
   - Combining Magic's RP with other RPs may now be somewhat more complicated,
     so we have created a tool to do the work for you at https://merge.elmakers.com/
   - Spells and wands now use a mix of vanilla and custom sounds
 - Most magic crafting recipes have changed
   - Now requires an intermediate item, the "Heart of Magic" - crafted with 4 emeralds and a diamond
 - General Rebalancing
   - Wizard gear buffed a bit
   - Mana Talisman given some protection buffs
   - Mana progression changed, slowed down and lowered cap
   - Cooldowns tweaked on some spells

 - Removed `add_uses` path parameter. You can use `uses` to add uses to an object via a path
   (I really doubt anyone was using this, please let me know if I am wrong)
 - Resource pack sending is now off by default. Players will be prompted on join about how to configure the resource pack.
 - All players' resource pack preferences will be reset and stick to the defaults until they use the /getrp command
 - Light spell added to architect path
 - Magic torch crafting recipe enabled by default
 - Magic torch can be thrown to provide a light source

 ## Improvements

 - Web editor (beta)
   - Use `/mconfig editor spell blink` to open an editor session for a specific spell
   - Currently only spells are well supported
 - Added `/mconfig example` command to easily add/remove example configs
   - Can use `/mconfig fetch` to load remote configs such as BetterPotter
 - Added `/mconfig reset` command to reset customized configs to the defaults (deletes your custom file, keeps a backup)
 - The `/mconfig clean` command has been disabled (hopefully temporarily)

 - Brush improvements (engineering configs)
   - The Absorb spell now copies block data
   - Brush inventory reorganized, wills how block data variants
   - Better tab-completion for /wand(or mage) remove brush <some long brush key>

 - Add NPC template system via mob configs
   - Potter configs now have `ollivander` and `year1` through `year7` templates
   - Can be spawned simply with `/mnpc add ollivander` and it's ready to go
   - Added spellshop and healer NPC templates to survival configs

 - Crafting recipes can be set to `auto_discover: true`
   - They can also contain a list of other recipes that the player will discover once they craft a certain recipe
   - Survival recipes are now automatically discovered as appropriate

 - Classes and modifiers can now use `overrides` to modify spell behavior

 ## Fixes

 - Fix using the replicate and clone brushes with the Place spell
 - Fix pasting schematics with torches or other wall attachables
 - Fix hotloading recipe changes, and optimize recipe loading
 - Fix warps getting corrupted if the target world is not loaded at server start
 - Fix secure/lockpick spells when non-opped
 - Fix having multiple crafting recipes with similar ingredients
 - Fix using `thickness` parameter with Volume action
 - Disabled spell inventory quick-casting (using the drop button) by default
   You can turn this back on with `allow_inventory_casting: true` but it is not recommended on modern MC versions,
   since you'll also get a cast of the main spell.
 - Fix blinking on top of the top half of slabs
 - Fix wands not auto-opening on login if they were open on logout

 ## Other Changes

 - SP items are stackable, as are custom skulls
 - SuperConvert will now ignore block data (replace all leaves, water, etc without hassle) shift+cast to match data.
 - Broomsticks are bound again, mainly so they can show instructions on first hold
 - Add "reactivate" spell property, for spells that should reactivate on login.
   Used for Levitate and broomsticks so you don't fall and die and relog
 - Wand instructions updated to be more flexible, this may require some localization updates if you're customized
 - Add "spawn" actions on SpawnEntity action, to run some actions after spawning the entity ("actions" runs on entity death)
 - Decoy improved, added to apprentice path
 - Add ignore_damage option for crafting recipes
 - Add auto_block_state for ModifyBlock, used by Place spell, attempts to place a block as if a player placed it
 - Add `/mwarp configure` command, used for Dynmap and Recall integration
   - `/mwarp configure marker_icon portal` To add a warp to dynmap with the specified (built in to dynmap icon)
   - `/mwarp configure icon diamond` to add a warp to the recall spell
 - Add `/mwarp describe` command
 - The `/mwarp go` and `/send` commands will try to load the target world if it is not loaded
 - Add a third alt-cast spell to wands, for a total of 4 possible fixed spells
 - Add SuperWalls spells to default configs
 - Allow numbers (0 - 1) in reset_mana_on_activate wand property, to reset to a fixed number
 - Improvements to LightAPI integration (magictorch)
 - Add "cast_interval_cost_free" parameter to wands, interval ("aura") casts are no longer cost-free by default
 - Add vault.enabled config property to turn off Vault integration
 - Add appearance swapping for magic sword
 - Add `show_name` parameter for mobs
 - Improved combining various location transforms within a single ChangeContext action
 - Add cast_console_feedback config option, /cast and /castp from console now will not print feedback
   by default. This is to reduce log spam when using automated console casting from other plugins.
 - Add support for phantom size
 - Add support for using JSON to spawn mobs, e.g. `/mmob spawn slime{size:5}`
 - Add `/mage promote` command for easily moving a player up a path
 - Add mega_phantom mob to survival
 - Add "random" option for villager_profession
 - Add "slimefun" example, which will add RP items from this RP:
   https://www.planetminecraft.com/texture-pack/slimefun-texture-by-raulh22/
 - Add "safe" example, which modifies the survival configs to avoid all world changes
 - Add "search" effects to BlockSearch action, played for each step of the search
 - The Absorb spell can now absorb most block types (changed from whitelist to blacklist)
 - Added `page_free_space` wand property, if you want your wands to keep more space free when adding new pages
 - Added CheckModifiers action
 - Added "toggleair" modifier to architect path, toggles air replacement on/off for several architect spells
 - Cars fall down go boom

# 7.11.1

 - Fix /castp command when used on mobs (MythicMobs psuedo-integration)

# 7.11

 - Fix resource_pack_default_auto config option (won't change anything except for new players though)
 - Fix potter wands not activating right away after opening the box
 - Give the divinghelmet item night vision
 - Fix broomstick dismount behavior when the duration expires
 - Fix sharpness buff being allowed on a wand
 - Fix ModifyEntity changing mob types to zombies unintentionally
 - Fix getting recipe books with a single recipe, add tab-completion
 - A "deactivate" action handler can be added to perform actions when a spell is toggled off
 - Add Levitate level 6, conduit-only, works like Superfly
 - Add glow option to appearance menu
 - Prevent NPCs from burning

# 7.10.7

 - Wands are once again stashable by default. I'll quit waffling on this now!
 - Fix the ModifyEntity, ShrinkEntity and GrowEntity actions destroying magic mob data (giant Warlocks!)
 - Fix an issue with duplicate entity attributes on classes and modifiers
 - Fix Thestral bone in potter configs
 - Fix NPC interaction when using villagers that have an assigned profession
 - Fix shop behavior when clicking an empty slot, auto_close shops will close, otherwise it will not
 - Fix right-clicking stacked SP items not giving all of the SP
 - Some improvements to NPCs invulnerability
 - Drop action will spawn a falling block in the center of a block
 - Selector and Shops now set put_in_hand to true by default to avoid weird stacking behavior
 - Add apply_name_to_icon parameter to Selector, set to false to use vanilla item names
 - Add Magic.cast_via_command permission. This is a list, just like Magic.cast, but only applies to using the /cast
   command. Players will still need Magic.cast permission for the spell as well as Magic.commands.cast permission for
   the command.
 - Add cast_spell requirement, can be used for making spell combos (see combo example spell)
 - Update painterly example to use modern RP. To use the old one:
   resource_pack: "http://rp.elmakers.com/Magic-painterly-RP-8-1.zip"

# 7.10.6

 - Fix loading on old versions of Spigot
 - Fix errors using `/mgive someitem someamount` without a player target
 - Some improvements to Wolf House
 - Fix issues with SQLLite on older Spigot versions
 - Fix "Entity is already tracked!" errors
 - Improved undo of broken paintings

# 7.10.5

 - Wands are once again unstashable by default. Set `unstashable: false` on base_bound to turn this back off
 - Fix EntityProjectile mob parameters getting ignored
 - Fix issues with attributes on armor and wands not applying when worn/held
 - Fix error in Commit spell
 - Add support for .schem schematics
 - Fix cage, wolfhouse spells (updated all builtin schematics)
 - Fix pasting schematics on older Spigot versions
 - Fix Wolf House spell/item
 - Fix off-by-one error selecting NPCs by index
 - Add ModifyEntity action (see snowify example in elworld configs)
 - Change "passive" wand/armor property to "worn" ("passive" will still work though)
 - The wands in the "ranks" example are now static wands, they are not on a path nor are they bound.
 - Allow using a mob type/key in a "mount" config in another mob
 - Extend the getrp command to let players turn automatic resource packs on and off
 - Fix error in /spells
 - Add netherrite armor and tools to wearable and melee material lists
 - Armor can now be made to be worn in a slot other than the vanilla slot it's supposed to go in (see: hardhat)
 - Undroppable wands can not be used as crafting ingredients
 - Command variables changed such that @tx, etc prints integer and $tx prints with decimals
 - Add "orient" parameter to Atom effect
 - Support color codes in NPC names and dialog
 - Support selectors in wandp, mgive and castp commands
 - Add hide_messages, optional list on a spell to hide specific messages
 - Add builtin Russian (RU) localization, thanks to Phantom

# 7.10.4

 - Fix exploit/dupe bugs with keep-inventory plugins and wands
 - Fix how using `example: engineering` or `example: automata` removes survival configs
 - Fix copper_chunk item log-spam on older Spigot versions
 - Fix paste spell and building with schematics stalling the server
 - Allow mana_max_boost and mana_regeneration boost on classes and modifiers
 - The deprecated xp_max_boost and xp_regeneration_boost properties no longer work
 - Add "angry" option for wolf mobs
 - Default mob interval to 1 second if not specified and using interval triggers
 - Add Equation action .. not sure what you'd use this for, but there is a spiral example in elworld/spells
 - Added Sound and Particle effectlib effects, and "probability" parameter
 - The Tame action/spell can now be used to make foxes trust you
 - Add "fox_type" mob parameter
 - Add EquationVolume action, see surface example
 - The Commit spell will now clear all of a player's undo queues, preventing cross-server undo from staying forever

# 7.10.3

 - Support for 1.16.3
 - Fix tag spell
 - Add FakeBlock action, use for peek spell
 - Add simpler format for triggered spells on mobs
 - Paginate `/spells` and `/wand list` output
 - Anvils will no longer bind wands by default, set `enable_anvil_binding: true` to turn this back on
 - Add prevent_melee and prevent_projectiles options to mobs
 - Add new WG custom flags: always-allowed(-spells,-spell-categories,-wands) - to override blocked flags

# 7.10.2

 - Fix RedProtect failed integration log-spam
 - Fix Recall failing and log-spam
 - Fix randomtp spell and other spells using random vectors
 - Fix setting NPCs to configured magic mob types
 - Fix a certain spell dupe exploit that shall go unnamed
 - Fix SpawnEntity action not using parameters
 - Fix NPCs not respawning when an error happens, and make them silent by default
 - Fix items getting lost when wearing wearable wands
 - Improved support for JSON tags in configs, including skulls from sites like minecraft-heads.com
 - Some improvements to automata spawners, including range-based leashing
 - General improvements to admin commands for NPC and Automata management
 - Player disguises will be applied twice as a hacky work-around to them not working sometimes
 - Add several Bukkit events to mage debug information

# 7.10.1

 - Fix saving lots of player data backup files
 - Add RedProtect integration, for build/break/pvp/mob targeting permissions, and Recall warps
 - Add support for Residence regions in Recall
 - Add auto_wands config option, for automatically converting items of a specific type into wands
 - Improved parsing and error messages for vectors in effect configs
 - Add "deactivate_self" parameter to Deactivate action, off by default.
   This reverses a change made in 7.9.1 where Deactivate would cancel its own spell.
 - Add "transformable" mob parameter, can be used to prevent vanilla transformations (e.g. zombie->drowned)
 - Add "robes" example, add this in to get the crafting recipes and textures back for apprentice/wizard armor
 - Upgrade items, spells and brushes are now added to a wand by dropping them onto a wand
 - Add "wearable" property for wands, so they can be worn like a normal armor piece

# 7.10

 - Fix compatibility with older versions of Spigot (whoops, sorry!)
 - Add "/mage bypass" command, a simple replacement for using "/op" to get magic bypass permissions
 - Fix Cleric chestplate preventing Recall
 - Fixes and improvements to "mmob clear" and "mmob list" commands
 - Allow protected and powered properties on classes
 - Add max_item_count and stack_size parameters to GiveItem action,
   for filling a player's item up to a certain amount, and allowing illegal stack sizes
 - Expose some Wand methods to manipulate wand spell/brush inventories

# 7.9.13

 - Magic NPCs
   - Manage via new /mnpc command
   - Lightweight replacement for simple use-cases of Citizens
   - Can import from Citizens
   - Can run spells and commands, talk to nearby players
   - Can do anything Magic Mobs can do
   - Add dialog scripts in-game using written books
   - Will stay put!
 - General improvements to Recall:
   - Allow using an "options" list much like Selector
   - Maintain order of "warps" and "commands" map
   - Allow for multiple markers
   - Add Recall level 4 and 5 to survival configs, 2 and 3 markers respectively.
   - Waypoints waiting to be unlocked will now show in the menu (configurable)
 - Fix mob triggers not repeating
 - Add proper Residence integration
 - Fix Skript pre-cast ('on casting of') event
 - Fix trinketshop skull icons in 1.16
 - Crafting recipes for wizard and apprentice armor are now disabled by default
 - Bypass permissions are no longer applied to ops by default.
   I changed this to reduce confusion about when protection is and is not working.
   If you prefer to bypass, give yourself the "Magic.bypass" permission.
 - Allow using titles and other escape prefixes in resoure_pack.sending message
 - Set persist:false on broomsticks and entity projectiles, hoping they won't stick around
 - Add "split" flag for slime mobs, to prevent them from splitting. Add "cube" mob to survival.
 - Add "/mwarp list" command
 - Improvements to making sure data files don't get wiped
 - Use chunk ticket API for performance improvements in large construction and undo tasks in unloaded areas
 - Automaton will no longer force-load chunks
 - Some fixes to undoing spells on world save, to prevent leftover spell changes
 - Fix firework action (e.g. stun spell) bypassing pvp restriction
 - Fix projectile target_self_timeout always turning on self-targeting
 - Fix arenas example "battle" sword, it was supposed to have abilities
 - Add target_potion_effects and ignore_potion_effects parameters,
   for spells that only target entities with specific potion effects applied
 - Allow wand overrides to work with sections, such as "requirement.permission somepermission"
 - Add "requirement" option to CheckRequirements, for using a single requirement instead of a list
 - Add permission_teams option for permission-based friendly fire grouping
 - Fix an exploit that could be used to place water in the nether
 - Fix exploit duplicating treasure loot, though containers will stay on the indestructible list for now
 - Add "casted" event for Skript, StartCastEvent for API

# 7.9.12

 - 1.16.2 Compatibility fixes
 - Automata hearts ("automata" example) may no longer be used to respawn automata
 - Add EarnEvent to API and Skript, for tracking SP earn
 - Improve MySQL connection robustness
 - Add support for material lists as costs
 - Try to prevent players glitching through blocks via brooms
 - Add show_no_permission parameter to SpellShop action, for allowing purchasing of spells even if a
   player does not have permission to cast that spell.
 - Removed wizard clothes texture from RP
 - Fix Cloaked players losing their armor if they die while cloaked.

# 7.9.11

 - Some changes and improvements to unbinding wands
 - Add "color" parameter for thrown potions in Projectile action
 - Add custom_name to disguise parameters
 - Villagers and wandering traders can't be Disarm'd
 - Fix damage-type-specific protection/weakness/strength
 - Consumable items won't be consumed if their spell cast fails
 - Fix attributes not updating max health, etc until reload
 - Fix bending water whip spell
 - Fix Blink ascend (level 3)
 - Update PAPI integration to new API
 - Add weather requirement (storm/thunder/clear)
 - Add drop_skull parameter to ShrinkEntity action, so it can be used to shrink but not drop skulls
 - Add SpellInventoryEvent (BetonQuest compatibility)
 - Add DropSkull action, works like ShrinkEntity + ShrinkBlock, but without killing the entity or breaking the block.
 - Fix spell dupe exploit if players get ahold of a spell item

# 7.9.10

 - Hotfix for players not getting items from shops

# 7.9.9

 - Add dismount flag for Mount action
 - Support infinite, infinity and forever as Repeat parameters
 - Put in some fixes for wall-clipping Rocket spell exploits
 - Fix error when using a graduation NPC in potter configs without holding a wand
 - Add StopSound action
 - Add "phase" parameter for ender dragon mobs
 - All "spells: *" in ApplyCooldown action to clear all cooldowns
 - Add "current" parameter to Cancel action, to try to avoid canceling the current cast
 - Fix error loading emerald sword on startup in 1.15 and earlier
 - Add "allow_dropped_items" Selector parameter, will cancel a purchase if your inventory is full
 - Fix for mob triggers not properly re-triggering
 - Fix incorrect data type for HideFlags, which could cause issues with protocol plugins (e.g. Protocolize)
 - Add "mount" property to mobs, which can be another mob to use as a mount
 - Add SetSpawn action
 - Allow wands to be used as crafting ingredients
 - Fix issues when dynmap is not fully working

# 7.9.8

 - 1.16.1 support
 - The emerald sword is no longer unbreakable (in 1.16 and up only)
 - All builtin mobs using zombie pigmen changed to husks (RIP)
 - Add support for class-locked armor
 - Add "interact" mob trigger for more advanced right-click functionality
 - Prevent putting wands into a grindstone
 - Fix wands disappearing under certain circumstances when dropped.
   However, they will drop now under those same circumstances. It's the best I could do!
 - Add "undoable" material list, for tweaking the undo system (e.g. excluding fire from undo)
 - Put "collapse" spell back in survival configs (whoops, sorry!)
 - Add support for dyed leather horse armor

# 7.9.7

 - Moved engineering magic into a separate example
 - Add left_click_sneak, right_click_sneak, drop_sneak and swap_sneak wand actions
 - The "examples" list in config.yml can now be put on a single line
 - Fix log spam when swinging a wand that has no active spell
 - Fix mana not saving properly on droppable wands
 - Fix Colloportus in 1.14+
 - Add require_mana_percentage parameter to CheckMana action
 - Add item_count parameter to GiveItem action so it can be used with variables
 - Fix dupe bug/exploit with the swap key
 - Fix simple potion_effect maps

# 7.9.6

 - EffectLib effects can now take "forever" as a duration and "random" as a color
 - The Cast action supports "console: true" to cast as the console (take care with this)
 - Add "persist" and "invulnerable" flags to mob configs, for proto-npcs
 - Add "tags" parameter to ApplyCooldown action, for applying cooldowns to all spells with a one or more specific tags
 - Fix glitches with broomsticks leveling up
 - Include offhand and armor slots when checking/removing items from a player's inventory
 - Moved automata into a separate example.

# 7.9.5

 - Fix gamemode targeting that was broken in 7.9.4
 - Action parameters no longer inherit from parent actions to child actions. See MIGRATION.md for more info.

# 7.9.4

 - Fix some items showing as "not trained" by mistake
 - Added ClearInventory action
 - Add "mwarp send" command, for using the builtin warp system from the console, NPCs or command blocks
 - Spells will only target survival and adventure mode players. This can be controlled with the target_game_modes parameter.

# 7.9.3
 - PLEASE see important notes in MIGRATION.md *before* upgrading! Mostly if you have custom wands with "attributes" set.
 - Modifier system added- for custom status effects
   - Effects act very similar to temporary mage classes
   - Can apply vanilla/magic attributes, mana modifiers, cost/cooldown adjustments and more
   - Can have a duration or be manually removed
   - Use the Modifier action to add/remove, similar syntax to PotionEffect
   - Modifiers must be pre-defined in modifiers.yml
   - There is a new "mage modifier" command for adding and removing modifiers
   - Can have spells with added/removed triggers
 - Added triggers: sneak, stop_sneak, sprint, stop_sprint, glide, stop_glide, left_click, right_click  
 - Add lock/unlock triggers for classes.
 - Add "magic arrows", a way to attach spells to arrows that can be fired from a normal bow
 - Add "bowpower" attribute, for arrow spells to react to enchanted bows
 - Add FX to Aqualung and Critical passives
 - Add upgrade levels to Critical, fix FX showing every time
 - Spell shop and advancement can now work without a wand. Changed messaging a little.
 - Spell upgrades now work without a wand
 - Better potion effect undo
 - Add Interval action, like a combo of Repeat + Delay
 - Fix overlapping casts overwriting each others' variables
 - Fix blocked-spells and allowed-spells flags (broken in 7.9.2)
 - The SpawnEntity action now forces spawned mobs to ignore their owner by default. Set "owned: false" to prevent this.
 - Variables can now be pre-defined in a spell, in case you want to use them in base spell parameters
 - Add Warp action, for simple warping (Recall can be complicated for this purpose)

# 7.9.2

 - Passive spell system!
   - Add "triggers" option to a spell, it can be auto-cast under various circumstances
   - Add "passive" flag for spells that can not be directly cast but still show up in the spell inventory
   - Add CheckTrigger action to make a spell see if a trigger has been activated since the spell started
   - See here for examples: https://github.com/elBukkit/MagicPlugin/tree/master/Magic/src/examples/elworld/spells/passives
   - Survival passives added: Aqualung, Critical
 - Add RemoveSpell action
 - Add CastPermissionManager hook to API
 - Fix crafting permissions in the 2x2 inventory crafting slots
 - Add Essentials integration for vanish detection
 - Andesite, diorite and granite are now in the same destructible lists as stone
 - Added "damage" and "damage_dealt" attributes
 - Add "scope" to ModifyVariable, can be cast (the default), spell or mage
 - Attributes can now be used in Message and Command actions
 - Add "direction", "use_target" and "set_target" parameters to CheckBlock action, for easily checking the block under your feet
 - Fix some consistency issues with the "target_self" parameter
 - Add "target_mount" parameter (false by default) so spells won't kill your horse
 - Fix Dragonball not earning SP on hit
 - Add more detailed support for potion effect lists in PotionEffect action
 - Add "invert" flag to all CheckXXX actions
 - Add magma wand appearance (thanks, Toffy!)
 - Allow using "examples" instead of "add_examples" in config.yml
 - Add "air: max" option to AirSupply action
 - Additional customization options for time and range displays in spell lore
 - Added ResetMage action, "reset" spell for player reset GUI

# 7.9.1

 - RecallSpell was removed, use RecallAction instead.
   - Take note of all the deprecated spells you're using (basically any "class: something" in your main spell properties)
   - These are all old, before the action system, and have been deprecated for years
   - They will show in logs in startup
   - They WILL be removed in future versions!
   - The exception being engineering magic. Look for "is using a deprecated spell class" in your startup logs.
 - Add support for %placeholders% in spell, wand and class parameters
 - Add ModifyVariable action, adding concept of user-defined variables that can be used in spell parameters
   - Use $variable in a spell parameter, command, or message
   - You can also use @variable in commands for an integer version (rounding down)
 - Add "variables" requirement
 - Fix potter wand boxes not properly turning into a wand (icon wasn't working)
 - Potter wand boxes now open on right-click
 - Fix missing IMPORTANT headers in defaults files
 - Add TakeCosts action
 - Add "use_mode" wand property, which can be one of: success, precast, always. This replaces "preuse".
 - Fix spells being unable to cancel themselves (e.g. cancel_on_death)
 - Fix swapping a wand or gun into the offhand restoring its ammo or mana
 - Add upgrade levels to Smite
 - Add "height" requirement
 - Add several builtin attributes: health, health_max, time, moon, location_x, location_y, location_z, level, xp, mana, mana_max
 - Add source_use_movement_direction and target_use_movement_direction options to ChangeContext action
 - Add use_wand and wand_slot parameters to ArmorStandProjectile action
 - Improvements to TakeItem action, can now look for a specific item and also return it on undo
 - Improvements to Damage action scaling by distance

# 7.9

 - Add in-game customization commands (/mconfig enable|disable|configure)
   - See: https://github.com/elBukkit/MagicPlugin/wiki/In-Game-Customization
 - Add support for storing player data in MySQL, Postgres or SQLite
   - See: https://github.com/elBukkit/MagicPlugin/wiki/Player-Data-Storage
 - Fix broken undo for some blocks with extended data
 - Fix broom offset problem in MC version 1.12 and below
 - Fix sword-based wands having broken icons in 1.12 and below
 - Add BattleArena integration, friendly fire flags will respect teams
 - Add magic_sp, magic_spell_count, magic_mana and magic_mana_max Placeholders
 - More graceful handling of invalid wand icons
 - Add "/mage skin" command, which dumps a block of text you can put in a "skin" property of a player disguise
 - Add "ironman" mob to survival configs (as an example of using a stored skin)

# 7.8.4

 - Use SkillAPI allies for friendly fire checks
 - Fix "requires" items in Citizens traits getting removed on restart
 - Add "language" config option, to easily change the language of in-game text.
   Thanks to the generous help of translators, the following built-in languages are available:
   CN, ES, ES2, ES3, KO, ZH
 - Fix an issue where the vanilla /give command could duplicate items when a wand inventory is open
 - Add /mmob egg command, for getting a spawn egg of a mob or magic mob

# 7.8.3

 - Fix some issues using CustomModelData icons in wands and spells
 - All containers are now indestructible to magic (an effort to prevent dupe exploits and bad interactions with other plugins)
 - Fix Mine spell by adding a "tool" parameter to the Drop action, which defaults to diamond pickaxe
 - Add Mine level 5 and 6, will drop bonus ores, upgrades now available without engineer rank

# 7.8.2

 - Fix Recall, will now place you on top of your bed instead of failing.
 - Fix Recall not teleporting to half-blocks
 - Fix using the drop button on a wand also casting a spell in 1.15
 - Fix skill items being useable if the player switches classes to one that does not have that spell

# 7.8.1

 - Fix Lockpick spell
 - Update Towny integration to latest Towny. You may need to update Towny if you use it.
 - Add invert_distance parameter to Damage action, to allow spells to do less damage up close.
 - Add refund_on_no_target spell property, to refund costs on miss
 - Fix broomsticks in 1.15
 - Fix broomsticks insta-crashing if you're not looking up when mounting
 - Disallow using broomsticks in creative mode (PLEASE STOP REPORTING THIS, THE PLUGIN DOES NOT SUPPORT CREATIVE MODE!)
 - Fix custom model data not carrying over from an item to a wand icon

# 7.8

 - Update for 1.15 support
 - Add worth_type and earns_type spell options, to make it easier to switch the economy
 - Fix parsing wand overrides with spaces in them
 - Allow commands in Command actions to be overridden by wand or /cast parameters
 - Add support for using custom model data for RP icons, rather than damage
   - Icons can be specified like wooden_hoe{CustomModelData:1}
   - A future version of Magic (v8, probably) will switch to this method rather than using damage
 - Potential fix for a mage data loading issue with a complex class hierarchy

# 7.7.6

 - Fix undoing block data changes, fixes Admission not closing the door.
 - Add CheckPotionEffects action, for seeing if a target has some specific effects
 - Add light and time requirements, can be used in CheckRequirements or Selector for time of day or light level checks
 - Make it easier to change the items used for spell and wand icons (see items/wands.yml)
 - Fix cycle_reverse wand action causing errors
 - Cycle mode wands show spell lore by default (use show_cycle_lore: false in wand properties to turn this off)
 - Wand overrides now apply to consume_spell casts
 - Fix PowerBlock action (EMP/Aparecium) in 1.13+
 - EMP now works on buttons, but not on redstone blocks
 - Fix FlowerAction/Pollinate not properly creating double-high plants
 - Fix Capture not working on newer mobs
 - Fix spells not damaging the ender dragon in 1.13+

# 7.7.5

 - Fix wands limited to path spells not being able to learn extra spells from their path
 - Fix Portal spell in 1.13+
 - Put a max size on the spellshop to prevent it from failing in 1.14.4+
 - Add set_source option to SpawnEntity, see piggyback example spell
 - Fix unstashable wands being stashable in barrels
 - Fix some issues with custom crafting
 - Fix the Music spell (PlayRecord action fix)
 - Add one new wand and two new bow appearances (Thank you, Mutim_Endymion!)
 - The Cloak spell now toggles on and off, and hides armor while active (Thanks, NeoFalcon!)
 - Reduce particle use on a number of spells since Mojang apparently has no desire to fix their horrible performance issues :(
 - The Cylinder effect can now be rotated, used in Superlaser

# 7.7.4

 - Hotfix for error in 7.7.3 loading examples that don't inherit (think this only effects sandbox?)

# 7.7.3

 - Fix the Wear action in 1.14 (Hat spell, etc)
 - Fix the Air Scooter spell in 1.14
 - Fix poison arrows not dealing any poison damage
 - Fix schematic loading in 1.14 (signs still don't work, not sure that's going to be fixable)
 - Fix cat spell in 1.14 (changed to use SpawnEntity action, may work slightly differently)
 - Fix progression when using legacy configs (example: 6)
 - Fix colored wool, carpet etc in 1.14 using legacy keys (e.g. "carpet:2")

# 7.7.2

 - Fix the Fireball spell
 - Fix the Admission spell
 - Fix setting arrows to allow pickup in 1.14.1
 - Fix the Horse spell going on cooldown even if there wasn't enough room for the horse to spawn
 - Add "reset_mana_on_activate" wand property, can be used to make items you must hold to charge up

# 7.7.1

 - Fix errors in 1.14 when trying to copy villagers (trade API is gone)
 - Fix /wand destroy not clearing keep, undroppable and other flags
 - Fix projectile spells in 1.13 and below
 - Fix using block-material-based particle effects in 1.14

# 7.7

 - Fix NMS bindings for 1.14
 - Add CheckVelocity action
 - Removed Vault-based "fancy" item name feature, since the feature it relied on has been removed from Vault
 - The broom item was changed in the resource pack to not have an offset

# 7.6.20

 - Update Essentials ItemDb to latest EssentialsX
   - You MUST update Essentials if you want Magic item integration to continue to work
   - There was no easy way to keep compatibility with both versions. Sorry!
 - Fix icons on selector options using cast_spell with skull-based icons
 - Boon changed to only work on caster, avoid strange behavior when turned off
 - Fix boon not levelling up
 - The Horse spell requires empty space, to avoid exploits
 - Add Horse spell to Apprentice path
 - Fix the anvil spell
 - Errors in warnings in logs will be colored to stand out. This can be turned off with `colored_logs: false" in config.yml
 - Fix support for map items in 1.13.2

# 7.6.19

 - Fix for some internal CraftBukkit changes somewhere in 1.13.2
 - Block and mob photo improvements (Thanks to Yanis48!)
 - Reduce log spam by default (use log_verbosity in config.yml to get all those logs back, if you want)

# 7.6.18

 - Add NCP exemptions for creative flight as well as survival flight
 - Fix a block dupe exploit when using spells that destroy blocks
 - Fix appearanceshop not being usable with other wands having the transformable tag
 - Add tweakable wand tag for use in controlsmenu
 - Add option to delay logout, for compatibility with plugins that kill players on logout
 - Fix Blink ability to pass through ceilings unintentionally in certain cases
 - Add "/mage deactivate" command, to force-close a player's wand inventory and cancel any active spells

# 7.6.17

 - Some fixes to work with latest WorldGuard/WorldEdit
 - Fix bug from 7.1.16 that makes construction spells take longer to build
 - Tone down particles on shell and blob because apparently Mojang doesn't like fixing things they broke. But hey, pandas, amirite?
 - Fix some issues with strength (damage multipliers)

# 7.6.16

 - Fix some hangs that could happen when using an infinite Repeat action
 - Fix using `repeat: infinite`
 - Add `offhand` parameter for mobs holding offhand items
 - Allow RP links to include redirects. This may fix some issues using Dropbox to host RPs.
 - Glide will register a flight exemption with NCP

# 7.6.15

 - Currency items are now unbreakable so custom item icons can be used
 - Add support for 1.13.2
 - Reduce laggy Blast undo effects

# 7.6.14

 - Add some new config options to help synchronize Bungee servers that are using a linked filesystem to share Magic player data
 - Add "numeric" option to ModifyLore action
 - Fix some spells, like Torch, not working in natural caves in 1.13
 - Fix the appearance shop and other wand customizations

# 7.6.13

 - Add "permission" parameter to Recall options, to allow locking warps/commands with permissions
 - Add "rotation" and "orient" parameters to image effects
 - Fix Chop spell in 1.13
 - Fix engineering spells (maybe only broken in 1.13 ... ?)
 - Add Grapple Arrow (WIP, not available yet- thanks to NeoFalcon)
 - Allow negative values for strength/weakness/protection (if stack is set to true)

# 7.6.12

 - Add ignore_region_overrides spell parameter, for making spells ignore worldguard flags that would allow them
   to break/build when they otherwise wouldn't be able to (yes, a super specific request)
 - Engineering magic will now ignore allowed-spells: *, so no permanent changes can be made in regions that allow
   spells to change blocks. (This is changeable via "override" in spells.yml if you want)
 - Fix the Drop action not being undoable
 - Partial block damage (cracks) now undo in a more consistent way
 - Some fixes to mob counts shown in /mmob list
 - Improved magic bow behavior, now supports arrow spells with delays
 - Bring back hack that switches to chest mode when in creative mode, optional and off by default: wand_creative_chest_switch
 - Fix certain issues switching a wand from chest to inventory mode
 - Add ModifyLore action, for making changes to vanilla item lore

# 7.6.11

 - Fix WorldGuard, factions, various other integrations breaking after /magic load

# 7.6.10

 - Add "as_percentages" parameter to CheckHealth action, to use percentages instead of raw health values.
 - Add "/mgive recipe:wand" (or "recipe:*") item style, for giving recipe knowledge books (1.13 only)

# 7.6.9

 - Some more fixes to spellshop progression
 - Action parameters embedded in the "actions" tree no longer inherit down to child actions
   This is possibly a breaking change, though only if you've set up your actions in kind of a strange way.
 - Fix projectiles not passing through tall grass in 1.13
 - Fix brushmod when using the Brush action (fixes the Projector spell)
 - Fixes to ignore plugins that fail to start up (should fix issues with LibsDisguises in 1.13)

# 7.6.8

 - Fix effect bugs introduced in 7.6.7
 - Add "track" parameter for automata spawners, to avoid despawning spawned mobs

# 7.6.7

 - Fix spell descriptions not showing in the spellshop
 - EMP will only affect levers and redstone blocks
 - Fix spellshop not always auto-levelling after buying the last spell
 - Add wand tagging system for use with requirements, make progressmenu easier to customize
 - Some specific internal FX fixes (please let me know if any effects look weird now)
 - Fix mana/regen boosts applied to classes
 - /mtrait invisible works on armor stand NPCs
 - Add CheckInventory action
 - Add /mage+/wand add brush *, for adding all brushes to a wand (won't add variants pre 1.13)
 - Make pistons indestructible to magic, to avoid issues restoring them (for now?)
 - Fix player's health not restoring on relog if max health is buffed by a class
 - Add "reduce" option to ApplyCooldown action to reduce cooldowns instead of clearing or increasing them
 - Magic mobs configs now support adding drops or other behaviors to vanilla mobs or even players.
 - Add mob option to avoid dropping loot if not killed by a player

# 7.6.6

 - Add spawn tag API, to support MagicWorlds 1.6
 - Alter now works on flower pots (1.13 only)
 - Add some safety checks for class entity attributes getting stuck on server crash
 - Add jump_cast option for brooms and vehicles, to cast a spell with spacebar while riding
 - Add additional automata options, including nearby player, time of day and phase of moon requirements
 - Add werewolf mob and spawner (example of only spawning at night during a full moon)
 - Add CheckRequirements action, can be used for branching spell logic based on attributes or other things

# 7.6.5

 - Fix sniper scope in 1.13
 - Add fall protection to Levitate and Superfly
 - Fix arrow spell throwing exceptions in 1.13
 - Fix Magic/Master swords not doing melee damage
 - Some fixes to schematic loading in 1.13, still not perfect though.
 - Some attempts to fix Wolf House, still not 100% there yet (+ spigot seems to have command block bugs)
 - Mega-engineering throttled down for performance
 - Added Force Choke to stars configs
 - Add LogBlock integration
 - Fix costs of more than 1 item
 - Fix EMP + Admission undo on 1.12 and below
 - Some fixes to SpawnEntity action getting stuck

# 7.6.4

 - Fix torch spell not always working in 1.12
 - Fix undo system not always restoring complex block states in 1.13 (sign/torch/door direction, for instance)
 - Fix headshots
 - Fix a few specific cases of the undo system failing
 - Allow resource packs to work on hosts that don't provide a Last-Modified header (dropboxusercontent)
 - Add missing 1.13 materials to the destructible lists
 - Add configurable support for arbitrary protection plugins, preloaded for Residence
 - Fix lore on shop items, and Philbert egg being free
 - Fix Ocarina in 1.12 and below
 - Fix spawnershop mob spawners in 1.13
 - Fix mobshop mob eggs in 1.13
 - Add support for WorldGuard 7
 - Fix PreciousStones fields not showing up in Recall menu
 - Add /mwarp command, a very simple warp system
   This is basically just here to make Recall work stand-alone. EssentialsX hasn't updated to 1.13 yet and I'm impatient.

# 7.6.3

 - Support/Fixes for 1.13 (Mostly functional but maybe still risky!****)
 - Known issues:
   - Block undo doesn't properly restore certain block states (sign/torch/door direction, for instance)
   - Bed in Tent schematic is broken

# 7.6.2

 - The magic bow held by the archer mob is now inert (not useable)
 - Add Factions support for friendly fire flags in spells
 - Add support for villager professions in a disguised mob
 - Fix cast messages not going to action bar
 - Infer types in "/mitem configure", this allows vanilla items to be tagged as undroppable, or keep on death
 - Fix dupe glitch involving [redacted for safety] chests

# 7.6.1

 - Fix Growth crops not being harvestable
 - Fix internal errors when placing a Wolf House
 - Fix Lockette integration
 - Fix Mirror Shield
 - Fix double-casting when targeting an entity within arm's reach
 - Fix shops with inline item name/lore definitions
 - Some fixes to the ModifyProperties action
 - Add CheckHealth action
 - Allow actions on SpawnEntity which will run when the entity dies (See: kamikaze spell)
 - Allow multiple commands in a command NPC via the ; delimiter
 - Add SpawnEntity disguise_target parameter (See: decoy spell)
 - Add support for colored potion icons (potion:AA00FF)
 - Add mana potions to the RPG configs

# 7.6

 - Fix Heroes integration
 - Use 1.13 resource packs by default, unless running on 1.12 and using default configs.
 - Fix some specific issues Multiply actions interfering with one another
 - Add extraspellshop, for selling spells not included in the normal paths.
 - Add Forest and Mob to Conduit and Wizard paths, respectively
 - Fix scale parameter on sell shops
 - Support attribute equations in wand properties and configs
 - Fix incompatibilities with certain GUI plugins such as Jobs Reloaded
 - Support custom items as spell/wand icons (doesn't really do much except let you define them in items.yml)
 - Fix Capture when used on pigmen
 - Nerfed Poison Arrow a bit
 - Add "visibility" effect parameter, can be all (the default),origin or target.
 - Fix random lag issues when spells are running on world save

# 7.5.4

 - Add entity_attributes support to mage classes (e.g. classes can grant additional health, attack speed, etc)
 - Add health_scale property to mage classes for scaled health display
 - Support attribute equations in mage class properties
 - Add drop_original_block option, on by default, blocks now drop when breaking magically modified blocks
 - Fix wand cost/cooldown reduction not respecting the max settings in config.yml
 - Add support for LockettePro
 - Don't allow spamming Blink up into the air
 - Fix strange behavior of Flash Bang when hitting multiple targets
 - Fix exploits with certain spells (Stash, Workbench) quick-cast
 - Add randomize_yaw and randomize_pitch spawner parameters
 - Fix some issues restoring wands


# 7.5.3

 - Add /mtrait mob <mob> command to attach a magic mob profile to an NPC (Sentinel spellcasting)
 - Really allow spells to target Sentinel NPCs
 - Cure level 5 can cure zombie villagers
 - Tightened up alternate_up/down thresholds so it's harder to accidentally alt-cast
 - Fix server lag when creating player skull items or blocks (update MagicArenas if you're using it!)
 - Fix error on server shutdown if there are players riding brooms

# 7.5.2

 - Fix Magic bow
 - Fix renaming wands on an anvil
 - Fix cost free not applying to magic bows
 - Fix random missed spots inside of large Flood Fill casts
 - Fix wands that are given spell levels via config losing those levels when adding a new spell

# 7.5.1

 - Improve Flatten spell using a new reverse_spiral build type
 - Multi-line message support to all of messages.yml using \n
 - Colorized all path names, mainly for Placeholder API support
 - Fix some odd effects when deactiving Boon
 - Fix magic mobs using Arrow and other projectile spells
 - Improved support for using attributes in base spell parameters (cooldown, range, etc will show correctly in lore)
 - Fixed graduate spell list in potter configs
 - Cars in war configs can now go up 1 block slopes, and don't go invisible when shot
 - Add Growth spell (applies bonemeal in a radius)

# 7.5

 - Please check MIGRATION.md for this release if updating! There were a few potentially breaking changes.

 - Maybe 1.13 support (not tested yet)
 - The survival configs are now contained in an example
   - Defaults are mostly empty but load the survival example by default.
   - The files put on your server in the defaults folder are the merged configs, and so will include survival as before
   - This shouldn't affect most of you, but if you notice something weird about your custom configs please let me know!
 - The map brush can now work with concrete, glazed terracotta and several other block types
 - Add support for parrot variants in mob configs
 - Fix mobs spawned with a disguise looking glitchy for 1 tick
 - Add "cast.spells" property to automata
 - Add "launch" trigger to magic mobs, support using magic bow spells (See: archer mob)
 - Add "display_name" property to wands, for making a custom name (no spell info, etc)
 - Allow for custom mob triggers, add Trigger action to trigger via spells
 - Add support for custom currencies
   - Currencies defined in config.yml, named in messages.yml
   - Can be used in casting costs, Selector/Shop costs/earns, spell earning (in place of SP) and worth
   - Can be given with /mgive, in virtual or item form (right-click item to deposit)
   - Available via the API for plugins to add custom currencies
   - Ledger action is now a dynamic book that supports all known currencies
 - Add use_wand_color option to Firework action
 - Colors can now use simple color names (red, blue, etc) or hex codes
 - Add Raise and Flatten engineering spells
 - Fix setting boolean values via /mage setdata, See: https://github.com/elBukkit/MagicPlugin/wiki/Vanity-Items
 - Add class_items option for classes, for items given when unlocking a class and taken away when locking.
 - Fix specifying a custom item-based currency in config.yml
 - Added Book and Cast actions (Thanks, MineStein!)

# 7.4.4

 - Fix the switch_class option in a Selector menu keeping the menu open
 - Fix Chop and Mine spells, broken in 7.4.3

# 7.4.3

 - Add item pickup sound for items picked up with a wand inventory open
 - Fix some issues with vanilla item attributes not stacking
 - Added /mitem spawn command, for spawning magic items in the world (mythic mob drops, command blocks, etc)
 - Fix a few ways players could wear skull-based spells
 - Fix some strange behavior with riding a broom and chair plugins
 - Limited-use wands will consume uses when their spell misses
 - Fix Vanish action not working if a player relogs
 - Mob configs support inheritance
 - Fix some issues with certain actions getting cancelled and not cleaning up properly

# 7.4.2

 - Fix breaking some plugins' auto-updaters
 - Fix filled wands re-organizing their spell inventory
 - Fix lore display of health and hunger costs
 - Fix boon and levitate filling mana when the spell ends

# 7.4.1

 - Fix Heroes attribute integration
 - Add support for generic_knockback_resistance attribute on items
 - Fix spawned mobs having no AI by default
 - Fix annoying warning from PaperSpigot about crafting recipes
 - Better handling for wearing pumpkins
 - Add a couple of new parameters to Orient and ChangeContext actions

# 7.4

 - Add /mauto command for creating "automatic blocks", or automata
   - yes, I know, I already have a thing called automata...
   - Create mobs spawners:
     `/mauto add spawner`
     `/mauto add spawner creeper`
   - Create persistent effects:
     `/mauto add fountain`
   - More info: https://github.com/elBukkit/MagicPlugin/wiki/AutomaticBlocks
 - Add support for randomized drop tables to magic mobs
 - Add "spawn" trigger to magic mobs
 - Fix auto-targeting on Gatling Gun and Laser
 - Fix sand blocks breaking in doubles

# 7.3.9

 - Wands will now cancel their passive particle effects when deactivated, allowing for long-running effects while held
 - Fix wand effect bubbles having lost their color
 - Improve support for complex combined material lists
 - Levitate now has a height limit, increases with level up
 - LevitateSpell is deprecated, please use the new Fly action instead
 - Fix issues toggling off spells that have levelled up
 - Fix magic mob spawners

# 7.3.8

 - Fix an unintentional behavioral change in undo animations that was introduced in 7.2
 - Add support for falling block projectiles
 - Fix issues using /reload command (still don't use it, though...)
 - Add /mage clear command for clearing player inventories of magic items
 - Add default_mage_class config option
 - Improve and optimize Citizens integration, target Sentinel NPCs by default
 - Add ModifyMaxHealth action
 - Add ModifyMage action
 - Add Chat and ClearChat actions (thanks, MineStein!)
 - Add bypass_cooldown parameter
 - Fix some issues with toggleable spells restoring health when toggled off
 - Fix unstashable wands being stashable until held

# 7.3.7

 - Update MobArena integration to work with latest version, magic items now available as rewards
   - Will need further support from MobArena for giving Things to classes for items to work in classes.
   - For now, my fork will still work for that.
 - Added reference guide! http://magic.elmakers.com/reference/
 - Fix Factions integration for the *other* version of Factions. Yeesh.
 - Night spell changed to "A Dark And Stormy Night", makes it rain
 - Added Citadel integration, spells will not break reinforced blocks
 - Fixed /mitem configure command when removing tags
 - Add EntitySelector action
 - Mine and Chop can't be cast in no-break regions
 - Add "cost_heading" message option for shops
 - Add "fx" spell for quickly testing particle types
 - Add more options for disguised entities
 - Fix spellshop messaging with non-class wands

# 7.3.6

 - Added warnings for use of deprecated spell classes.
   Please check your startup logs!
   Better to fix these spells now, the classes will be removed in 8.0
 - Fix Shock Arrows spewing an error to logs
 - Fix Factions integration, add support for Factions safezone (treated as a no-pvp region)
 - EffectLib effect parameters can now follow the Magic underscore_format
 - Fix wand_undroppable config option not working (though you may want to switch to wand_unstashable)

# 7.3.5

 - Add Light, Fire, Ice and Shock arrows to Magic Bow progression
 - Fix automata spawning via MagicWorlds
 - Fix magic armor not always updating due to inventory drag event
 - Fix stars configs, bending configs and Magic Sword not starting off with a bunch of spells
 - Better handling for color codes in wand names
 - Players can no longer take bound wands out of chests if the wand doesn't belong to them
 - Add some config.yml options to disable casting and selection of spells directly from an inventory
 - Fix a few undo issues revolving around blocks breaking during the undo process

# 7.3.4

 - Fix broken selector icons.
 - Fix donatorshop.
 - Expanded support for message formatting in wand property lore (stacking, non-stacking, positive/negative)

## 7.3.3

 - Fix progressmenu (and other things, possibly) being broken without Vault
 - Allow using \n when configuring a wand description via configure command
 - Changes to classes will take effect properly when using /magic load
 - Camera now requires 1 paper to use
 - Skill properties moved to a "skills" section on classes and spellbook, added "keep" option to keep skills on death
 - Wands can have a "classes" list instead of a single class if they can work with more than one class

## 7.3.2

 - Fixed Magic Bow progression, *bow progress may get reset* - Sorry!
 - The Magic Sword no longer starts with additional spells. This may or may not be temporary, some technical issues came up.
 - Fix non-battle spells and brushes showing in the Magic Sword inventory (they weren't supposed to)
 - Fix active costs for Air Scooter, also Levitate/Air Scooter and Boon will prevent mana regen while active.
 - Fix wand organizing and alphabetizing
 - Fix wand inventory going weird on rankup (when earning additional hotbars)
 - Fix Blink Arrows not working if you hit a wall
 - Fix Recall last death location tracking
 - Fix/improve teleportation ledge detection
 - Fix wand current hotbar not saving
 - Add builtin attribute system
   - Attributes can be defined in attributes.yml, none exist in the default configuration.
     See: https://github.com/elBukkit/MagicPlugin/blob/master/Magic/src/main/resources/examples/rpg/attributes.yml
   - Add /mage attribute command for listing and setting attributes
   - Attributes can be added to wands, and stack player attributes (or increase them to a limit)
   - The wand property "attributes" has been renamed to "item_attributes"
   - The mob property "attributes" has been renamed to "entity_attributes"
 - Add "Magic.commands.mage.others" to allow someone to use /mage commands on other players
 - Add /mage switch command to switch classes for a player (combo of lock, unlock and activate)
 - The Magic.wand.override_drop permission changed to Magic.wand.override_stash
 - Added "unstashable" and "unmoveable" wand properties
 - Capture added to Conduit path (was supposed to be on there, forgot to give it an SP cost)
 - Hostile mobs can't be targeted by Heal, Cure or other boon spells (see: friendly_entity_types in config.yml)
 - Some improvements to Blink Arrows that were way more complicated then they were worth, but the arrows work great now.
 - Add "ai: false" option to magic mobs

## 7.3.1

 - Beginner, Apprentice, Student, and Master wands are now for demo purposes only and not tied to player progression.
 - Fix sniper rifle damage not undoing
 - The /mskills menu will now work with a player's class skills
 - Add quick_cast and skill_limit properties for classes to control /mskills behavior
 - Add auto undo to the Lightning spell
 - Fix flashbang, singularity and earthquake detonating when hitting the caster
 - Fix the Disposal spell
 - Add /mage lock command, for locking a class without removing its progress
 - Add /wand levelspells command, for levelling up player or wand spells
 - Default sword controls changed to right-click instead of Q
 - Fix normal arrows disappearing from magic bow temporarily

## 7.3

 - Update visual FX for nearly all default spells
 - All new high-res spell icons! Thanks to my generous donators!
 - Added 3 new wand appearances, courtesy of lix3nn
 - Add MP5 to war configs (Thanks again to Sidewalk and NavalClash.net)
 - Master Sword changed to Magic Sword, new appearance added courtesy of lix3nn.
 - New Master Sword item that works more like the Zelda equivalent.
 - Fix issues using /wand save to override an existing wand with a modified version of that wand.
 - Fix for FX that should go on a targets' eyes but use the old "use_hit_location: false" method. (See: Blind)
 - Headshot FX now default to normal hit effects if not specified
 - EffectLib updates:
   - Added "transparency" option to ColoredImageEffect and ImageEffect
   - Image effects can now load files from a URL
   - Add ModifiedEffect, which allows you to parameterized any existing effect.
 - Add "resource_pack_prompt" option to config.yml, and /getrp command for players to use to get the RP when they want it.
 - Fixed sandblast
 - Renaming a wand on an anvil no longer organizes its inventory (changed default option to false)
 - Add active spell expression to Skript
 - Add basic support for magic bows
 - Fix wand_undroppable behavior with shulker boxes
 - Fix sexist camera (wasn't working with alex skins)

## 7.2.5

 - Magic mobs can now have a list of triggers, can cast spells or run commands on death/interval/damage.
 - Magic mobs will now focus on the player that has damaged them the most
 - Non-trivial magic mobs will despawn on chunk unload and shutdown
 - Add support for clearing magic mobs from a specific location
 - Add option to the wand buff shop to sharpen the the Master Sword
 - Add physical protection option to buff shop
 - Add Aggro action, to force a mob to target the caster (or the target, via some ChangeContext trickery.. see mob and monster)
 - Add target_tamed property to allow spells to ignore tamed mobs
 - The Cleric Chestplate now heals more the closer players are to the wearer
 - Add hide_flags wand attribute for specific flag visibility per wand
 - Enable headshots on husks, vindicators, evokers and illusioners
   Examples:
    /mmob clear warlock 20                Clear all warlocks within 20 blocks of your location
    /mmob clear all 20 0 64 0 world   Clear all magic mobs within 20 blocks of a specific location

## 7.2.4

 - Added "damage_type" parameter to Damage action, for using custom damage types.
 - Changed bending configs to define earth/air/fire/water damage types, each bending class has protection against
   its own elements.
 - Implemented "weakness" and "strength" properties, which can be applied to classes or mobs for type-specific or overall
   damage weaknesses or bonuses.
 - Added optional count parameter to /mmob spawn command
 - Added Skript integration: https://github.com/elBukkit/MagicPlugin/wiki/Skript
 - Some changes/fixes to how cost/cooldown reductions work
   - They are mostly back to only applying to spells cast with the wand that has the reduction
   - Passive wands (armor, generally) can have reductions that stack and apply to the mage, but I don't have anything
     like that in configs.
   - This was done to prevent possible exploits with certain cost-free wands by holding them in the offhand.
 - Add "boostable" wand property for making wands that aren't affected by mana boosts

## 7.2.3

 - Fix painterly resource pack
 - Fix cooldowns on NPCs, console and command block casting
 - Fix blast protection migration

## 7.2.2

 - Another hotfix for weird behavior with offhand wands
 - Broomstick progress gets stored on a new class instead of the broom item

## 7.2.1

 - Hotfix for infinite recursion error when migrating legacy protection
 - Make sure spellbooks don't put the spell name in their title
 - Some improvements to /describe commands

## 7.2

 - Add Magic Torch (magictorch) item, not craftable, requires LightAPI
 - Added support for spells requiring SkillAPI classes or skills.
   Thanks @robotnikthingy and my other helpful contributors!
 - Add commands and generic requirements support to Selector action
 - Sniper scope is now toggleable
 - Added 4 new guns to war configs, and rebalanced existing guns a bit.
   Thanks to Sidewalk and NavalClash.net!
 - Add "infinite" option for repeat and delay parameters
 - The Boon spell has been changed, it now toggles on and off and gains additional effects as it levels
 - Add wand buff shop to progressmenu, the new way to get protection on your wand
 - Add "damage_type" parameter to Damage action which can be used to fake any vanilla damage type.
   Note that the damage source is lost, so other plugins (like quest plugins, etc) won't see the caster as the
   source of damage and give credit for kills. This is a vanilla limitation.
 - Wand protection format changed to a map (e.g. protection.fall) for greater flexibility. See MIGRATION.md
 - Add "size" parameter for slimes to magic mobs
 - Add requirement, cost scaling, and many other features to Selector action

## 7.1.5

 - Unbreak wands broken in 7.1.4 (your data should be fine)
 - Add CheckEntity action and Holy Light example spell (currently unobtainable)
 - Add ModifyProperties action, WIP- can be used to modify wand or class properties

## 7.1.4

 - Really fix Camera, use online player game profiles and fallback to Mojang API. No more mcskinsearch hackiness.
 - Fix Automata not respecting region permissions

## 7.1.3

 - Default RP changed to Magic-7
 - Added Snoop spell for peeking inside chests, staff-only
 - Make it easier to create one-off simple configs
   - Add load_default_configs option
   - Allow adding wands, spells, etc directly in config.yml sections
 - Re-work appearanceshop, colorshop and effectshop to allow for unlocking wand appearances and changing wands at will
 - Added progressmenu, which is now the default enchantment table spell
   - Provides access to the spellshop and spell upgrades progress menu
   - Allows access to appearanceshop, colorshop and effectshop
 - Add support for completely custom wand lore (WIP, supports a limited set of wand data)
 - Add option for non-quick-cast skill items
 - Add PlaceholderAPI integration. Supported placeholders: magic.path, class, wand, spell
 - Added Magic.commands.mgive.others permission
 - Add wildcard permissions to plugin.yml to support perm plugins that don't handle wildcards (looking at you, zperms :P)
 - Add Light spell, not obtainable, requires LightAPI
 - Sort-of fix the Camera, courtesy (sort of) of mcskinsearch.com
 - Added "equation" spell for easily testing the equation system and attributes
 - The configure commands now support equations, e.g. "/wand configure cooldown_reduction x*2+1"
 - Add MobArena integration to optionally respect arena protection, globally based on protected status or per-arena

## 7.1.2

 - Fix stars and bending class progression
 - Fix /wand save so that the saved template inherits from the one you're editing

## 7.1.1

 - Hotfix for a startup crash that would occur if using SkillAPI with attributes disabled

## 7.1

 - Protection progression removed from wands.
   Old wands will still have protection on them if they earned it.

 - Mana progression changed to only happen on rank up
 - Fix ranking up (was only happening after getting all spells then using an enchant table again)

 - SkillAPI attribute parameters no longer use an underscore prefix.
   See: https://github.com/elBukkit/MagicPlugin/wiki/SkillAPI

 - Heroes attributes can now also be used in spell parameters

 - Crafting recipes can now be added on the fly with /magic load
   - They can not be modified or removed, however, due to Spigot/Mojang limitations.
 - Implement class chooser, used in bending configs. Bending classes are now locked by default!
 - Stars classes are now locked by default. Starshop unlocks classes and gives ingredients for crafting a saber
 - Fix lightsaber crafting

## 7.0.1

 - Potter wands converted to be class-based
 - Lightsabers converted to be class-based
 - Blaster skill upgrades with use
 - Bending powers converted to be class-based and work like the spell book
 - Added support for SkillAPI attributes in spell configs
 - Added support for spells using SkillAPI mana (this is off by default, see config.yml defaults)
 - Fix setting properties on base classes (e.g. /mage configure mana_max 30)
 - Fix mana buffs on armor (wizard armor)
 - Fix quick cast wands

## 7.0

### IMPORTANT NOTE

7.0 Represents a major change for Magic "under the hood", and is hopefully the beginning of a more flexible framework for the future.

However, this means that the initial release of 7.0 could potentially have issues and should be considered semi-experimental.
I've tried my best to test it as much as I could, but with a plugin as configurable as Magic there is always the possibility
that I've missed some use-case or that it won't work quite right with your configs.

So please, if at all possible, when upgrading to 7.0 do some testing with your configs in a controlled environment, or at least
make sure to backup MC player data and Magic player data first. Note that without backups it will be *very difficult* to
downgrade from 7.0, as wand data will migrate to player data, and older versions won't know what to do with it.

If you are using completely customized configs there shouldn't be much change, I'm hoping everything will work the same as before.

If you are using the default configs or inheriting from them, everything should *appear* the same as before. However, things
are going to work a little differently behind the scenes.

Magic is evolving past a custom items and spells plugin, and hopefully will become more like the RPG framework that, I think,
many users have always wanted it to be.

For now what this mainly means is that you can configure how data is stored, instead of it always being stored on the wand items.

The default wands are now set up to store mana, spells and a few other attributes to the owning player. This means that
player progression is now tied to the player, not the wand.

If a player were to craft a new wand, they will see it has their mana and spells on it.

Mana and spells are shared between the Wand, Master Sword and Spell Book, so players are free to mix and match and choose
their own play style without having to re-earn the same spells over and over.

The war configs also make use of this new setup, allowing players to increase their "skill" with certain weapons.

Potter and stars configs have not yet been converted, but they will be, probably in the next release.
Mana and spells will be stored in separate classes, so that configs can still be mixed together and make sense.

In the future I hope to expand on all of this with a class system in the new "rpg" configs. This isn't ready yet, however,
but I have been working on these changes for so long, now that they seem functional and stable I wanted to get them out there.

I hope you enjoy! Please let me know if you run into any issues.

### General Changes

 - War configs: some weapon skills now upgrade with use
 - Add protection option for magic mobs, warlocks no longer take fall damage
 - The ModifyMana action now acts on the target rather than caster
 - Check for lore as well when comparing crafting ingredients
 - Color and word wrap support for recall icon descriptions
 - Fix right-click behaviors with skull wands

### Player Data and Classes

 - Add /mage configure, upgrade and describe commands for dealing with Mage data
 - Add /mage add and remove commands for dealing with Mage spells and brushes
 - Add /mage reset (class) option, for resetting a class progress on a player
 - Add /mage activate and unlock commands, for manipulating mage classes
 - Add classes config file, defaults have a basic setup in each example config. Generally:
   - Spells and mana are held by a base class that may be shared (like by the Master Sword, Wand and Spellbook)
   - Progression path is stored on sub-classes
   - All other properties are still tied to the wand items

## 6.9.21

 - Add support for magic items as crafting recipe ingredients. Only display names are checked!
 - Add support for "\n" to make multiple lines in wand and spell "description" fields.
 - Catch the BlockFadeEvent for undo purposes, fixes path blocks not restoring properly when covered by magic blocks
 - Fix gravity's affect on a projectile's speed. In particular fixes odd behavior with projectiles shot straight up.
 - Fix an issue where blocks undoing after a piston has extended into their space would break the piston
 - Fix a potential for a stashed wand (e.g. air glider) to disappear when using with a wand inventory open
 - Some fixes to the Tag spell
 - Cooldown and "not enough mana" sounds are only heard by the caster.
 - Fix strange undo behavior when players' undo queues are full.
 - Entities are now modified prior to being spawned. This fixes some issues, such as not being able to take weapons
   away from pig zombies or vexes.
 - Fix an exploit that may allow players to put spells in chests and duplicate them

## 6.9.20

 - Fix some undo issues involving overlapping casts that remove sand blocks
 - Optimize large numbers of Magic NPCs
 - Fix an error in the /magic list entities command
 - Fix a potential error when a player logs out while a spell is being cast on them

## 6.9.19

 - Fix some potential spell exploit issues revolving around Disarm
 - Add "bind_on_give" config property, if you want wands to bind when given with /mgive or /wand
 - Fix ability to sneak a wand into a check with "wand_undroppable: true" via hotbar buttons
 - Fix issues with item frames and block-creating spells
 - Fix an issue with the wand sometimes not saving to item when unequipping

## 6.9.18

 - Fix wands breaking blocks like tools even if cancel_interact_on_cast was true
 - Fix double-cast bugs: return click_cooldown to previous default value
 - Allow &4-style color codes in wand descriptions
 - Warlocks no longer cast spells after being disarmed
 - Fix minor block exploit when breaking a block that has been modified by spells more than once before undo

## 6.9.17

 - Wands now use right-click instead of drop by default!
 - Some technical changes for performance and anti-glitching:
   - Remove several calls to Player.updateInventory
   - Remove unnecessary wand data saving, reducing item bobbing
   - Change casting to use animate event rather than interact event
 - Wand inventory, hotbar and brush instructions will now change to reflect wand controls

## 6.9.16

 - Fix tile entity support ("log spam") in 1.12.1

## 6.9.15

 - Add new Snake automata
 - Defenders are a 50% reflective
 - Add max_velocity config option, defaults to 10 but if you're running Paper you may need to change it to 4.
 - Fix more glitches with undoing changes to doors (grrrr doors)
 - Fix spells in inventory (as items) disappearing when opening/closing wand

## 6.9.14
 - Automata:
   - No longer have hearts, will lose blocks as they are destroyed and eventually die
   - Can't be spawned from command blocks, will erase any old command blocks from previous automata
   - Added some more name suffixes and prefixes
   - Increase spell attack range
 - Add support for setting permission nodes on shop items
 - Blast and Sticky Bomb use block cracking effects
 - Fix hollow Cylinder and Disc casts at larger radii
 - Add Ring action (hollow Disc)
 - Fix Blink looking broken when casting into the air or out of range

## 6.9.13
 - More Automata changes:
   - Automata no longer use command blocks
   - Automata are reflective, except for the redstone
   - Re-balance automata drops and resurrection costs to avoid abuse
   - Removed automata.yml, automata now just despawn on chunk onload and server restart
   - Defenders use a different heart (lapis block)
 - Blast and Collapse are now projectiles
 - SP Earn Bonus (Mana Talisman) will work on SP item pickups
 - Mana Talisman set to keep on death
 - Fix Recall warmup FX
 - Add "/mconfig clean" command, for cleaning up configs that have had the defaults copy+pasted into them
 - Add Vault integration support for MagicArenas
 - Implement faster block changes, currently in limited use (MagicWorlds, maybe Automata)
 - Add SP potion (potion_sp100 wand)

## 6.9.12

 - Add enable_map_animations config option for turning off GIF maps for whatever reason
 - Add different colored blasters to star configs
 - Fix Projector spell, giphy doesn't like my direct-linking anymore.
 - Don't allow placing wands in furnaces
 - Removed TNT and creeper auto-rollback from war configs
 - Fix SuperAlter
 - Fix issue with Blast + Push leaving behind permanent blocks
 - Fix Magic Missile glitching out and duping doors
 - Add ModifyGameMode action
 - Automata changes:
   - Drop SP and gold as well as hearts, drop less XP
   - Fix targeting, worms no longer run away
   - Will clean up after themselves (WIP)
   - Improved aim, rebalanced to use more powerful spells, but may be easier to kill
   - Naturally spawned automata can use restricted materials

## 6.9.11

 - Fix shop text bugs introduced in 6.9.10
 - Fix Disarm acting strangely when holding an open wand

## 6.9.10

 - Fix some issues with 1.10 compatibility having to do with the Guava version
 - Add "shops" section in messages.yml, for localizing default text in shops
 - Add "target_name" spell parameter, for only targeting an entity with a specific name.
 - Added TakeItem action, can be used for stealing or picking up specific items at a distance (for Quidditch, maybe)

## 6.9.9

 - Wands can now be put in chests or dropped by dragging them out of the inventory. Set "wand_undroppable: true" in config.yml to change back.
 - Example configs (stars, potter, etc) no longer use enchantment table
 - Fix dupe bug with Magic Missile/Laser used on chests
 - Fix cooldown on sniper rifle
 - Fix item dupe exploit from exploding flower pots that auto-undo, they no longer drop their contents
 - Fix dropping stackable wands (like C4, thermal detonators)
 - Fix armor stand projectiles getting stuck in the world when hit with an explosion
 - Add exclude_spells option to ApplyCooldown. May not be super performant.
 - Add more support for special disguises with LibsDisugises (baby=true, material=stone, etc)
 - Add carshop to war configs, and single-use wand items for spawning cars
 - Players are invisible and untargetable while riding in a car
 - /mmob clear will also clear non-mage mobs (like cars), though only in loaded chunks
 - Add MobArena integration (PR to MobArena pending), use "magic:wand" in MobArena configs for Magic items, magic mobs can also be used
 - Fix being able to put wands in chests with wand_undroppable on by using the hotbar buttons
 - Add staff/glider to bending configs WIP (Thanks, dejakob!)
 - The Glide spell no longer puts an Elytra on you, it just makes you glide
 - Add "sp_items_enabled" config option, just in case you've, idk, given a bunch of creative players SP items that they
   of course duped and now you need to turn off SP items.
 - Fix cycle mode with upgraded spells
 - The GiveItem action now needs to have "target: self" added if you want the item given to the player, see giveitem spell

## 6.9.8

 - 1.12 Compatibility
 - Update Alter spell to be much more flexible, group blocks like logs and leaves, work on new 1.12 blocks
 - Add model3_red, model3_silver, model3_black, model3_white to war configs, now have a real model

## 6.9.7

 - Fix airscooter crash, add general protection for invalid velocities
 - Headshot parameters for missile,railgun and blind changed to use multipliers. If you have overridden these
   in your configs you may need to update. (set damage_multiplier or duration_multiplier to 1 in headshot_parameters)

## 6.9.6

 - Fix image map file not saving in some environments (Windows, I think?)
 - Fix broom disappearing glitch if you open a wand inventory while riding
 - Move vehicle improvements
 - Make it possible to combine war configs with other configs (using add_examples)
 - Guns are now less accurate if used while moving
 - Add "ignore_types" optional list to spells, for ignoring specific entity types when targeting
 - Fix broomsticks randomly re-mounting players while riding
 - Fix Polymorph spell not undoing after 20 seconds as advertised
 - The Silence spell will now work on Heroes skills as well (applies a cooldown to them)

## 6.9.5

 - Fix broken build from 6.9.4 (Sorry about that!)
 - Fix vehicle control in 1.10 and 1.9
 - Cars can drive in reverse
 - Broomsticks now fully controllable, including strafing and using spacebar to ascend
 - Fix brooms randomly kicking players off (again- working around a Spigot/MC bug)
 - Add Ferrari to war configs (Thanks, BlueYoshi68!)

## 6.9.4

 - Magic Missile and Laser now use block-breaking effects
 - Fix compatibility with PerWorldInventory plugin via a "close_wand_on_world_change: true" config.yml option
 - Put the Heroes wand back, I removed it prematurely.
 - Fix mob spawners that use cave spiders (entity id changed?)
 - Fix the Stash Chest schematic
 - Add sp_default config option, for starting out players with some spell points
 - Add "warmup" option to spells, to show a warmup in spell lore.
 - Add some spell lore options to show cooldowns less than a second, and show spell categories (not used in default configs)
 - Fix an issue with loading resource packs from outside the U.S.
 - Add driveable car to war configs, WIP
 - Fix imagemaps not saving if the save file does not already exist
 - Add /mitem configure command, mostly for me to test things, maybe dangerous to use

## 6.9.3

 - Add "war" example configs, WIP
 - Fix quiet, loud and silent wand upgrades
 - Brooms will stop working when they hit a world border
 - Add Extinguisher and game mode switcher items, just for fun
 - EffectLib optimizations
 - Fix an error that happens if a projectile is cancelled before it launches (e.g. Disarm someone during Kill warmup)
 - Sell shops will differentiate between custom-named items
 - Add /magic rpsend command to re-send current RP to all online players
 - Resource packs are now sent to players on join instead of relying on vanilla mechanics. They are delayed by 1 second by default.
 - Wand lore colors moved to messages config, you may need to update any customizations if you want to keep the colors
 - Add optional parameter to /mage unbind to unbind a specific wand type
 - Add AreaOfEffectCloud action as a shortcut to using SpawnEntity for clouds

## 6.9.2

 - Fix broom duplication/wand destruction glitch when using a broom in the offhand
 - Change spell names for all force powers in stars configs
 - Fix wildcard (*) and negated material sets
 - The blocks Blast can break are now based on vanilla durability rather than a material list
 - Add appearanceshop, for selling wand appearance upgrades
 - Add Uberwand, the go-to "what's the most powerful wand" for showing off or plugin testing
 - Added crafting recipe for the spellbook

## 6.9.1

 - Reflect now snaps to even 45 degree angles
 - Fix Laser level 2, level 3 - upgrade SuperLaser
 - Cleaned up trinketshop, added a few new skulls.
 - Add Projector spell (architect), just a bit of showing off
 - Add "bypass" parameter to spells, to simply bypass all permission, build, pvp and other checks. Useful for NPC casting.
 - Improvements to /mtrait command:
   - Add "target_player" option to turn off auto-targeting the clicker
   - Add "message_player" option to relay cast messages to the clicker
   - /mtrait parameters now lets you edit individual parameters instead of having to replace them all
 - Improvements to /mmap command:
   - A backup file will be saved in case the imagemaps.yml file gets lost or corrupted
   - Added /mmap name command to name existing maps, makes them easier to find with /mmap list <name>
 - Fix wand template migrate_to, old wands should once again migrate to new
 - Fix /wand create command
 - Add a ton of example shops to the default configs, see defaults/spells/shops.yml
 - Add mage.earned_sp message, goes to action bar by default whenever a player gains Spell Points
 - Staff wands no longer earn SP

## 6.9

 - Using "example: 6" in config.yml will restore previous default wand behavior
 - Moved lightsabers back to the stars config only. Use "example: stars", or see MIGRATION.md
 - Fix Stash (maybe others) not working in chest mode
 - Remove creative mode switching wands to chest mode. Click on wand to cycle inventory pages, it's a little glitchy though.
 - Fix SuperRing spell
 - Add cast_location property to Wands, a vector that will determine the source location of spells
 - Add configurable cast location offset when a player is sneaking
 - Potter wands start with Vermillious, not Flagrate
 - Potter wand box is now "wandbox", and wand is "potterwand". The "wand" template was left in for backwards compatibility.
 - Add "replace_on_activate" wand property, for a wand that will change into a different wand when held
 - Wands will attempt to keep some inventory space free, to make organizing easier and to allow item pickup
 - Add SuperLaser spell (to Architect path)
 - Fix engineering spell bug with erase brush when switching from a non-engineering wand, would fill with dirt
 - Fix passive wand potion effects (like night vision goggles) not always restoring after death
 - Add sp_multiplier property to wands. Can be used for bonuses, or to turn off SP earn.
 - Mana Talisman got a new icon and some buffs
 - Fix some issues with NPC casting on custom environments (don't load NPCs as player data)
 - Fix enchantwand spell giving 30 levels instead of 1

## 6.8

 - Cast messages now go to the action bar, this can be changed via the cast_message_prefix in config.yml
 - Chest mode wands no longer have weird virtual hotbars, and has a configurable inventory_rows property.
 - Add spellbook item which is like a cross between a chest and inventory mode wand and the skill selector.
   Won't be really useful in default configs until 7.0, but may be useful with Heroes skills.
   The heroes example configs override the spellbook to use Heroes skills.
 - The enchantment table will still show the spell shop if SP is disabled.
   Set enchant_block: "" in config.yml if you don't want this.
 - EffectLib memory optimizations
 - Fix Pollinate double-high flowers
 - Blink and other teleport actions will respect WorldGuard exit deny regions (can be turned off via require_exit parameter)
 - Some additional protection against magic fire spread (esp. Grenade Level 2) not undoing properly.
   You may still lose some leaves due to untracked leaf decay when surrounding blocks burn.
 - Wands with chest mode and quick cast will cast spells on clicking in the spell inventory
 - Fix Torch/SuperTorch insta-breaking at close range
 - Throttle offhand casts so it's not so weird and spammy
 - Fix some edge-case uses of location offset parameters (otx, oty) that were breaking the Wolf House since .. a long time
 - Fix wand dupe issue with the swap item button when the wand has no handler for swap
 - Add title and action bar support to Message action, add fun title to Kill spell
 - Add hotbar_changed message (by request), will show on hotbar change, but empty by default
 - Add support for sending any message as a title or action bar message with "t:" or "a:' prefixes in messages.yml
 - Fix Sith lightsaber paths not increasing mana

## 6.7.2

 - Enchantments on wands are now hidden
 - Renamed Skill Points to Spell Points. Use "example: 6" in config.yml to undo this change.
 - Add /magic help command, simple command that relies on /help for more info
 - Add heroes_skill_prefix config property, to prefix skill names from the Magic Heroes skill pack
 - Add /mitem damage command
 - Heroes skills sorted by level (then name) in skill selector
 - Add Heroes party support, attack spells will not target players in your party
 - Add "only_friendly" spell parameter (added to Heal, Cure, etc). If using scoreboard teams or Heroes parties, these
   spells may only be cast at friendly targets.
 - Magic Heroes skills will advertise inability to cast in hotbar icons just like the base spell would
 - RIP mcstats. Switched to bStats.
 - Added /magic clean command, removes all Magic data from item but leaves lore and other metadata intact
 - Added support for spawning area of effect clouds, Neutron Bomb spell re-worked to use it
 - Fix /mitem duplicate command
 - Fix mobs not being able to target players with spells in no-pvp areas
 - Fix wand "glow" property, now uses a hidden luck enchantment
 - Fix Velocity actions glitching out dropped items and TNT

## 6.7.1

 - Magic Heroes skills will broadcast their use-text like other skills
 - Change Talisman recipe to use gold nuggets for 1.10 and below support

## 6.7

 - The active spell inventory page will be saved to wands
 - Fix bug where active hotbar number didn't get saved to wand
 - Fix item dupe bug with droppable wands that have a spell inventory (ocarina)
 - Broomsticks will upgrade on use in the potter configs, too
 - Some fixes to the potter config progression
 - Add dementor and deatheater mobs to the potter configs
 - Fix Ocarina 7F# note (note07)
 - Fix some wand effect colors not working (hex with no letters)
 - Add a disabled icon for skull-based configs to use
 - Add resource_pack_check_interval, defaults to 5 minutes, to auto-update RP SHA while running
 - Heroes integration improvements:
   - Allow using disabled icons and skull-based disabled icons.
   - Disabled icons will show in skill selector and hotbar for unavailable skills
   - Can't take an unavailable skill item out of the skill selector
   - Hotbar skill timers will reflect mana costs
   - Skills can provide display names for the skill icon
   - Fix the Heroes Wand
   - Add "example: heroes" configs with craftable Heroes wand
   - Add Magic Skill Pack, all default Magic spells packaged as skills:
     http://rp.elmakers.com/MagicHeroesSkills.zip
   - Support pass-through parameters from skill configs to Magic spell skills
   - Add Skill Book item, craftable in heroes example configs
   - Allow "tier" in a skill config to use a levelled-up version of a spell as a skill.

## 6.6

 - Wand creation permissions have changed, negation simplified:
   - Magic.create.<wand> : Permission to create a specific wand
   - Magic.create.* : Permission to create any wand, ops have this by default
   - Magic.commands.wand : Permission to use the /wand command to create wands
 - The Magic.create permission can also be used to limit /mgive access
 - Cast permissions changed to avoid complicated negation inheritance issues
   - Add "-Magic.cast.*" to prevent players casting any spells
   - Add "Magic.cast.<spell>" to add back individual spells
 - The /mage delete command changed to /mage reset
 - Enchanting configs renamed to "paths".
   - Old enchanting.yml file will be renamed (one-time migration)
   - enchanting folder no longer used, please move files by hand if you have any in there.
 - Wands no longer have unique ids by default, unless they are tracked and dropped on the ground.
 - New properties (you may want to set on your wands if you have completely custom configs):
   - unique: if true, wand will always have a unique id (in case you need it for API integration, or want to avoid stacking)
   - track: if true, wand will be tracked when dropped on the ground
   - immortal: if true, dropped wands will not be allowed to despawn
   - invulnerable: if true, dropped wands cannot be destroyed
 - Fix Heroes skill selector breaking when there are unavailable skills shown
 - Simplified path configs so they are easier to understand and override.
 - Fix the bending example configs
 - /mage configure and /mage describe commands changed to /mage setdata and /mage getdata
 - /wand describe can now be given a parameter to list a specific wand property
 - Changed /wand enchant command to work with no parameters, add /wand create, rename /wand unenchant to destroy
 - The Magic.commands.wand.create permission is now used for the /wand create command, not required for /wand
 - Add /mitem destroy command, just destroys your held item
 - Fix some metadata items like skulls and banners
 - Add optional entity_damage_reduction config
 - Add craftable Mana Talisman item
 - Broomsticks no longer bind and are droppable

## 6.5

 - Wands now default to no actions if none are specified in the configs. You may need to add the following to your custom wands:
   - left_click: cast
   - drop: toggle (or right_click: toggle, as you prefer)
   - mode: inventory
 - Wands now reference templates, rather than copy all of the configuration to item data. Wands should auto-migrate
 - Wand upgrade item format changed, existing upgrades should migrate
 - Broomsticks improve with use
 - Fix sound effects when interacting with an enchant table
 - Some tweaks to the laser spell
 - Really fix bypass_pvp permission
 - Add support for dyed leather armor wands, change apprentice gear to blue armor
 - Offhand wands are now truly "active", including lightsabers. Blocking with an offhand saber now works.
 - Some fixes for limited and single-use items.
 - Add flying sound effects back to broomsticks
 - Add cancel_on_no_permission parameter, brooms will deactivate when entering an area where they are not allowed
 - Fixed not being able to purchase optional spells anymore after reaching the end of the Wizard path
 - Replace wand "bubble FX" with something custom and less volatile
 - Tweak Force FX, reduce mana cost and range

## 6.4.1

 - Fix SuperBroom, riding the Wolf Staff
 - Fix One-Way Ticket to Boomstown spell
 - Add DropItem action, for dropping items on the ground via a spell
 - Fix Map Brush
 - Some more fixes, hopefully, for dual-weilding and right-click behavior
 - Fix bypass_pvp permission, when trying to target a player in a no-pvp zone
 - Fix lightsaber progression

## 6.4

 - Some fixes to disabled spell icons getting stuck on
 - Fix crafting recipes with material variants, like the coal -> ink recipe
 - Complete overhaul of Broomstick mechanics (Still kind of WIP)
 - Update Air Scooter as well, add to default configs
 - Add craftable Emerald Sword, just for fun
 - Fixes to Mirror Shield
 - Miscellaneous fixes to wands put in chests, interacting with doors
 - Fix saved wands not working correctly until after reload

## 6.3.5

 - Spells now show when they are disabled with a "no" icon
 - Add Mirror Shield, a craftable shield (nether star + shield) that can reflect spells (WIP)
 - Fix weird offhand item behavior while holding a wand
 - Recall, Cure, Heal, Phase all now cancel if you cast another spell during their warmup period.
 - Combined the survival, bending, stars and potter RPs into a single RP
 - Update/fix light saber appearances, add sound effects, add all colors to survival configs
 - The (optional) zombie flesh -> leather recipe now requires 4 zombie flesh instead of 9
 - Added some very limited "friend list" mechanics to Recall, mostly for my own use.

## 6.3.4

 - Add ModifyMana action
 - Fix/Improve PVPManager integration (don't target players with PVP disabled)
 - Added "example: skulls" option to easily re-enable skull-based icons
 - Add live_hotbar_skills option to allow skills to have a cooldown timer
 - Reduce Tornado velocity to avoid server-side velocity checks
 - Add icon_disabled_icon option to spells, to show a different icon when they are not castable
 - Restore compatibility with WGCustomFlags plugin as a fallback

## 6.3.3

 - Add work-around for broken zombie villagers in 1.11.
   Not sure I can really fix this while keeping backwards compatibility :(
 - Update resource pack, fix Ocarina sounds

## 6.3.2

 - Fix compatibility with recent version of 1.11, which have changed the CraftWorld.spawn method signature.

## 6.3.1

 - Fix spells that create colored blocks (Blob, Reflect, etc)

## 6.3

 - Add support for 1.11
 - Fix the ModifyBreakable action making air blocks targetable (mainly affects Frost)
 - Add support for casting while in GM2 (Adventure mode)
 - Fix broken /wand enchant command

## 6.2.4

 - Add target_self parameter to ChangeContext and CustomProjectile actions
 - Minor nerf to wand power affects on construction radii
 - Fix for out-of-control Tornado (and possibly other spells) with increased wand power
 - EffectLib fix for icon_crack particles crashing clients.

## 6.2.3

 - Fixes for PVPManager and Heroes integration

## 6.2.2

 - Fix broomsticks in 1.9.4
 - Fix for command-block casting and automata
 - Don't apply velocity to bound wands when an authorized player tries to pick one up
   Prevents wands getting lost, and possible issues with velocity going too high.

## 6.2.1

 - Fix for Broomsticks, though a larger re-work is probably coming
 - Fix Capture spell
 - Some fixes to wand migration, won't affect most configs

## 6.2

 - Fix CraftBukkit compatibility
 - Fix Heroes integration throwing NPEs
 - Add compatibility for Spigot/MC 1.10
 - The RP checker will now compute an actual SHA1 for your RP, since 1.10 now verifies it

## 6.1.2

 - Add "Soul Wand" system (currently work-in-progress)
 - Fix cyclemode upgrade
 - Add Magic.commands.cast.parameters permission, in case you really really want to give your players /cast permission.
 - Add Magic.spawners permission, to allow non-op'd players to place custom mob spawners
 - Converted tweak/upgrade icons to RP-based icons
 - Several spells are now optional, players don't need to acquire them to rank up
 - Add "/mtrait hat" command, for putting spells, wands and hats on an NPC's head (See: http://imgur.com/a/FQLnp)
 - Add support for an "override" entry in spells.yml, for settings that should effect ALL spells
 - Fix compatibility issues with keep-on-death wands and CombatTagPlus kill-on-quit
 - Offhand casts now show a visibile swing animation
 - Add "filter_bound" parameter to ItemShop, to not show bound items a player already has

## 6.1.1

 - Fix broken wand progression when spells have been disabled. (Sorry!)
 - Fix architect/engineer upgrade shops (Also Sorry, bleh)
 - Mine/Chop will no longer make drops out of temporary blocks
 - Second page of book can be used to set name/lore in /mitem skull command
 - Spell casts now originate from correct hand for Lefties
 - Add "save_default_configs" option to config.yml, is kinda wonky but works

## 6.1

 - All spell icons are now in the Resource Pack, player skulls are no longer used.
 - The default files are no longer saved to your server. I found this too confusing for people. Check github for the defaults.
 - Updated "trinketshop" with lots more skulls
 - All decorative player head names prefixed with "skull_"
 - Fix warlock wand appearance
 - Add /mitem add/remove unplaceable command, for making a block unplaceable
 - Add Dark Wizard, Mega Spider and Dark Spider mobs
 - Add Webbing spell (for spider mobs)
 - Add /mmob clear command, for getting rid of magic mobs
 - Add "Magic.use.<wand>" permission list, for controlling individual wand permissions.
 - Add spsellshop, for exchanging SP for money
 - Add disguise support (via LibsDisguises) to magic mobs
 - Add madscientist mob (example of using player disguises)
 - Add DisguiseAction, Polymorph spell (not on any enchanting paths since it relies on LibsDisguises)
 - Nerfed Blessing
 - Item worth specified in items.yml will be used by shops, using a simple list of items

## 6.0.11

 - Don't allow water spreading when water naturally flows as a result of magic
   This fixes a server-crashing issue with player skulls and flowing water (Triggers internal Spigot bug)
 - Add support for custom mob spawners that spawn magic mobs
 - Add spawnershop and custom mob spawners (including Warlocks)
 - Warlocks now have fall protection and thorns armor

## 6.0.10

 - Fix wand enchanting (when sp is disabled), was broken in 6.0.9
 - Update brooms, the boost power (space bar)c will now directly affect speed.
 - Add /mmob list command, to list all custom mob types. Tab-complete now includes vanilla mobs.
 - Add "allow_pvp_restricted" config option, to allow pvp-restricted spells to be cast anywhere.
 - Add health and hunger options for spell casting costs

## 6.0.9

 - No longer blocking crafing of the wood hoe and diamond sword
 - Default emerald worth changed to 100 to make Vault-less economy less expensive
 - Currency system tweaked, deposits/withdrawals only work with emeralds and gold nuggets
 - Add survival_fly NCP exemptions to brooms/levitate
 - NCP integration is on by default (if NCP is present)
 - Fix for magic wearables not getting worn on right-click
 - Add /mitem export command, dump items, names and costs to a CSV file
 - The FallProtection action will now work an unlimited number of times by default (within the given duration)
   Use the protection_count parameter to reduce this.
 - Fix wands still having right-click turned on by default (Toggle button is Q now)
 - Fix for "circular riding" issues with Mount
 - Add "sp_earn_enabled" option

## 6.0.8

 - Possible breaking API changes: Refactored casting costs, changed range values to double
 - Add Dragon Ball spell (shoots an Ender Dragon fireball)
 - All mana-related configuration and properties changed from "xp" to "mana". Should be backwards-compatible.
 - Improved ender dragon targeting, fixed ender dragon direct damage
 - Add support for spells consuming SP to cast
 - Tweaked Petrify spell, add 2 more levels
 - Add "/mitem type" sub-command for changing an item's type
 - Fix wands interfering with infinite potion effects added by other plugins
 - Changed "mode_cast" property of wands to "quick_cast". Backwards compatible.
 - Add more customization options for wands, each of left/right click, drop and swap can now
   be assigned a specific function from cast, toggle inv, cycle hotbar, cycle spells.
 - Add Lightsaber configs (W.I.P.)
 - Added EquationEffect to EffectLib, for creating custom effects

## 6.0.7

 - Falling blocks won't cause physics updates if the spell that launched them doesn't
 - Some fixes to tracking attached blocks, particularly fire, for undo

## 6.0.6

 - Fix the default wand having no mana- SORRY about that!
 - Fix issues with cooldowns resetting when they shouldn't
 - Fix welcome_wand feature
 - Add "Capture" spell- Conduit (staff) only for now. Captures any mob into a spawn egg.
 - Add support for a few attributes to the /mitem command (attack damage, attack speed, movement speed)
 - Add "Philbert Egg" item, a charged creeper egg. DANGER!
 - Add "mobshop" for selling mob eggs, several more custom spawn eggs
 - Add relative location support to the "mmob spawn" command

## 6.0.5

 - REQUIRES Spigot build 697 or higher!
 - The offhand swap button (F) is now used to cycle hotbars
 - Fix brooms

## 6.0.4

 - Add craftable Ocarina item (Thank you, SexyToad!)
 - Cloak of Invisibility is now invisible while worn
 - Fix wand effect_bubbles
 - Add items.yml, configuration for setting up non-wand items and item values
 - Add new permissions: Magic.wand.overwrite, Magic.wand.overwrite_own for controlling "/wand save"
 - Default wand is now called "wand" rather than "default"
 - Added "/wand delete" command for deleting saved wands
 - Add /mitem command:
   - save : Save your held item, can be used in crafting, /mgive, etc
   - delete : Delete a saved item
   - describe : Show item details
   - name : Set a custom display name for an item
   - duplicate : Clone an item
   - worth : Show how much an item is worth, can be defined with /mitem save
   - add/remove : Add and remove lore, flags, unbreakable, enchants (coming soon: attributes)
 - Add "hylian_shield" item (non-magical, just a cool Link shield)
 - Add "trinketshop" including several decorative player skulls (try /mgive aquarium)

## 6.0.3

 - Add "Glide" spell- an instant Elytra!
 - Add "bypass_upgrade_commands" permission, useful for staff if your command contain rank-ups
 - Lift now applies the Levitation effect when used on a mob/player
 - Add Elytra crafting recipe, disabled by default
 - Add attributes support for magic mobs (used only on Mutant Captain for now)
 - Fix issues right-clicking signs

## 6.0.2

 - Fix issues with pasting signs in schematics (Fixes Wolf House crashing clients!)
 - The mana bar is now completely virtual, should fix compatibility issues with other plugins
 - Levitate deactivates on dismount rather than crashing (for now?)

## 6.0.1

 - Fix Magic Hat appearance
 - Fix wands not being craftable
 - Fixed wands being placeable in droppers
 - Only bound+undroppable wands are completely undroppable now, but can be put in ender chests
 - /wand restore won't restore wands that you have in your ender chest

## 6.0

 - Dropped support for 1.8!
 - Wands in the offhand slot can cast spells with right-click. Dual-wielding wands!
 - All wand templates changed to "Q to drop" by default! This is to support the off hand.
 - Fix sounds not playing
 - Fix PermaFrost and Forest spells, biome lists needed updating
 - Add custom villager recipes to magic mob spawning. Yay economy rebalance!
 - Tracking Sense now applies the glowing effect to the target entity
 - Fix for Arrow-based spells
 - All wand icons moved to the wooden hoe, other icons are now normal craftable items.
 - Add enable_resource_pack_check option to work around new RP behavior where it won't update on changes.

## 5.5.1

 - 1.9 Fixes: offhand/armor getting wiped, broomsticks (mostly) unbroken, offhand spell-equiping exploits

## 5.5

 - Added support for Spigot 1.9
 - Added /mmob spawn command, for spawning vanilla or custom mobs
 - Added mobs.yml, mobs.defaults.yml - for creating custom Magic Mobs
   - Magic Mobs can have custom equipment, health and display names
   - They can also randomly cast spells!
   - Use the MagicWorlds plugin if you want to spawn them randomly in your worlds
 - Added /wand commands: bind, unbind
 - Added /mage command: unbindall
 - Re-balanced Engineer and Architect mana, Architect spell prices. All icons made unique.
 - Fixed exploit with Monster+Shrink/Grow, added Shrink and Grow back into spell paths.
 - Fix Rollback giving back blocks for Architect spells cast with a Manifestation wand

## 5.4.8.1

 - Fixed a progression-stopping bug in the spell shop from 5.4.8
 - All economy values scaled to be the same by default. This means that 1 SP = 1 XP = $1 = 1 Emerald. You can use the
   following config.yml options to re-scale if needed: worth_sp, worth_xp, currency (see config.defaults.yml!)
 - Add scale parameter to SpellShop and ItemShop for easy price scaling up/down
 - Fix some issues with Flood Fill, Recurse, Mine and Chop
 - Architect spells now consume blocks like Engineer spells.
 - Re-enabled Toss in Engineer rank.

## 5.4.8

 - Added Fury spell (uses new Asynchronous action, and "plan" CustomProjectile flight plan config)
 - Added Chain Lightning spell
 - Wands (including the Master Sword and magic armor) can no longer be enchanted via an anvil.
   Set enable_combining: true in config.yml if you want this back.
 - Update FX on all Engineering Spells
 - Tag signs and SuperTorch torches are returned when broken or rolled back
 - Fix Tag signs sometimes facing the wrong way
 - Tree spell will work with any sapling type
 - Engineering brushes can mix block variants (data values)
 - Cooldowns fixed, they were slightly (up to 1 second) shorter than they should've been.
 - Added Workbench spell to Beginner rank, now just opens a workbench inventory directly
 - Pickpocket can now shift+cast to view target player's Ender chest
 - Add ability to sell spell upgrades in SpellShop

## 5.4.7

 - Engineer and Architect spells being re-balanced to consume blocks required for building
 - Add "Conduit" rank (after Architect), bypasses block consume ("Manifestation")
 - Undroppable wands can no longer be dragged out of the inventory or placed in containers.
   Set "wand_undroppable: false" in config.yml for old behavior. Players with "Magic.wand.override_drop"
   permission can still drop and put wands in chests.
 - Wands are only enchantable if there are spells left to get, brushes no longer count
 - Add EntityProjectile and PlaySound actions
 - Add Patronus spell to potter configs (damages Withers)
 - Add the Brush Selector as a spell that Engineers get
 - Prevent locked wands from learning new spells
 - Placing a Recall marker requires build permission
 - Skulls and banners now work better with the Hat spell, Hat spell can level up
 - Update Stream spell
 - Rebalance emeralds in deposits/withdrawals, added iron ingots and blocks
 - Fix incompatibilities with Wizards pickups (and possibly other special plugin drops)
 - Add "drop_changes_pages" config option, to work-around compatibility issues with UltraCosmetics plugin.
 - Some fixes to renaming wands on anvils

## 5.4.6

 - Add warmup back to Kill
 - Separate hit/miss actions and effects for projectiles, nothing happens on miss now by default.
   ("miss" generally meaning it flies past its range without hitting a block or entity)
 - Add Levitate to master, add levels to levitate- starts out very slow
 - Broomsticks will work in regions with entity spawning denied
 - Renamed the "master" path to "Wizard" (just the label, not the key)
 - Wool is now destructible for levelled up spells
 - Disable several OP crafting recipes by default.
 - Add 5-second warmup to Phase spell

## 5.4.5

 - Allow players to re-Secure chests even if they don't have their old key
 - Add confirmation GUI for moving Recall marker
 - Mobs will ignore superprotected Mages
 - Add alt-template to Secure, to make transitioning from old keys easier.

## 5.4.4

 - ! Secure key format changed to use masked UUIDs. Old keys will work on old chests, old chests
   can be converted to new format by casting at them with the old key in your inventory.

 - Nerfed Broomsticks, now have a 60-second duration and a 10-second cooldown.
 - Secure keys are now kept on death
 - Add sneak-cast alt to Secure to unlock
 - Add "Tame" spell
 - Add "world_border_restricted" spell option, to prevent spell casts or broom flying outside the world border. Off by default.
 - Fix spells not upgrading on Master Sword
 - Add PermaFrost spell, ChangeBiome action
 - Add Tracking Sense Level 4, sneak-cast to look only for players
 - Wands now gain physical protection, up to 75%
 - Added melee_damage_reduction, off by default, can be used to globally nerf melee damage
 - Fix for temporary entities not getting removed if the chunk unloads before the timer expires.
 - Add Flood Fill spell, Action-ize Drop and Recurse actions
 - Added Recall support for owned/rented PreciousStones fields (requires a dev build of PS plugin!)

## 5.4.3

 - Optimize /magic load, almost entirely async, load Mage spell data only when needed.
 - Added several more Blink/Fling levels
 - Added "warpunlock" and "warpmenu" spells, for region or NPC use (works with Recall)
 - Prevent Blink passthrough on obsidian, iron blocks and iron bars
 - Fix Railgun not having auto-undo (!!)
 - Re-work color shops:
   - Bubble and particles effects are now separate from color upgrades and in a separate effectshop
   - Added 15 colors to color shop, plus a color randomizer
 - Fix Wolf House spell/item
 - Add questscompass, ledger for Quests/Vault integration
 - Add several new shops: ledgershop, withdrawals, deposits, lootshop, effectshop

## 5.4.2

 - Added Blink Level 4, can now blink up into the air
 - Renamed "Disc" to "Platform"
 - Added "headshot" functionality, some spells will have different effects when you hit the target's head:
   Railgun, Magic Missile
 - Added a completely separate progression path for the Master Sword (Warrior->Squire->Soldier->Knight)
 - Added Minigames plugin integration to prevent issues with storing inventories when going to a minigame

## 5.4.1

 - Building against 1.8.8 now- plugin may not function properly in older versions of Spigot.
 - Add auto-rollback for creeper or other natural explosions. Disabled by default, see auto_rollback_duration parameter.
 - Add options for relative effect locations (Thanks, SexyToad!)
 - Add "track_range" CustomProjectile parameter, for projectiles that track the player's cursor at a fixed range (Thanks again, SexyToad!)
 - Modify "Whip" spell to use the above
 - Add Railgun spell, ability for CustomProjectile to hit multiple targets  
 - Add mathematically-controlled custom projectile velocity (Thanks yet again, SexyToad!)
 - Sticky Bomb will attach to entities
 - Fix apprentice gear (and other non-indestructible items) getting their durability auto-replenished (it wasn't supposed to!)
 - Add TransformEffect to builtin effects. Build your own effectlib-style effects via configs!
 - Glass is no longer transparent by default (spells won't shoot through glass, too exploitable!)
 - Fix Tree/Forest spells
 - The Drop spell will now collapse trees and only drop part of the tree

## 5.4

 - Move Tag back to Beginner, but it requires a sign.
 - Brooms now used tamed horses, which should play nicer with WorldGuard regions that block mob spawning.
 - Add SuperBackup, Backup is now a simpler one-click cast
 - Add Architect Staff, a wand for admins with architect spells
 - Rebalanced SP costs for longer progression
 - Moved Portal, Anvil to Engineer (for now?)
 - Fixed issue with spell shops and spell permissions
 - Fix "block crack" particle FX
 - Make Sandblast a projectile spell

## 5.3.3

 - Enchanting paths can have a simple list of spells instead of a probability map
 - Change "max_damage_reduction" (and related) to "max_protection" (this has apparently been broken for a while!)
 - Updated Meteor Shower to use CustomProjectile (EPIC! Thanks, Droobledore!)
 - Added destructible2 and destructible3 lists, no non-engineering spells use check_destructible: false anymore.
 - Add more levels to Breach, Peek and Sandblast
 - Updated admin wands, added developer wand.
 - Added SuperGather (old-school Gather), PhaseBackup - admin/dev spells, SuperPhase
 - Add Town support to Recall (Towny)
 - Add CreatePlot action, for automatic Towny plot generation
 - Fix XP-based shops
 - Update to work against latest PreciousStones
 - Added "undo_speed" parameter, many spells that break blocks no undo slowly instead of all at once.
 - Spells respect PreciousStones protect_mob/villager/animal flags
 - Update Shuriken to be a bouncy custom projectile
 - Add "sp:amount" format for giving SP as items, e.g. "/mgive sp:100"

## 5.3.2

 - Add sound FX on SP earn.
 - Fix GUI actions deactivating the wand (e.g. Recall, brush selector)
 - Add support for selling multiples in shops. Kind of hacky right now, like "carrot_item@64: 100"
 - Add spell-overrides region flag, for region-specific spell tweaks (e.g. broom max height)
 - Add mob protection to Towny integration
 - Added "console" parameter and @p, @pn etc replacement to Recall commands
 - Fixed issues with wands feeding mana into enchanting tables when enchanting other items

## 5.3.1

 - Fix long-standing occasional undo issue
   - With thanks to the grief-o-tron 9000: https://www.youtube.com/watch?v=XBCF5rFUszA
 - Improved physics handler (to keep Bubble from popping, mainly)
 - Add skill point system.
   - By default, SP's are displayed above the mana bar while holding a wand (see: config.yml, sp_display)
   - Some spells reward SP's for successful spell casts
   - SP's can be spent to purchase new spells (The spellshop now works with SP by default)
   - Players can access the spell shop and upgrades GUIs via an enchantment table
   - When purchasing a spell from a spell shop, player's wands are upgraded a little
 - Add alternate_up_parameters, alternate_down_parameters and alternate_sneak_parameters.
 - Store player EXP and level in backup data, in case of server crash with active wand
 - Changed /magic commands to /mage:
   - debug, check, configure, describe
   - add "delete" command, for completely resetting a player data (does not affect wand items!)
 - Add default messaging for shops and shop-related actions
 - Add "apply_to_wand" and "require_template" parameters for shops, so you can require wands/paths without upgrades
 - Disabled combining wands on an anvil by default (use enable_combining: true in config.yml to change back)
 - Add option to only apply "magic" damage to other players, never to entities (use magic_entity_damage: false)
 - Add "Test Dummy" spell, summons some poor villagers for spell testing purposes.
 - Add Magic.wand.use.protected and Magic.wand.use.powered permission nodes, true by default
 - Fixed some very specific item-drop exploit issues with attached blocks
 - Fix wand dupe issues with inventory mode and armor stands with arms
 - Add "destructible" and "reflective" custom flags, for region-specific reflect/destruct behavior
 - Add enable_libsdisguises config option, to turn off LibsDisguise integration

## 5.3

 - Add "fxdemo" spell, to demo all of the EffectLib FX (well, most of them)
 - Converted spells to projectiles:
   - Magic Missile
   - Curse
   - Silence
   - Torture
   - Kill
   - Boom
   - Frost
   - Disarm
   - Fire
   - Bubble
   - Blob
   - Disintegrate
   - Blind
   - Petrify
   - Poison
 - Added Homing Missile spell
 - Added Sticky Bomb spell
 - Added Whip spell
 - Add hidden "Projectile" spell for testing CustomProjectile actions
 - Implemented break mechanics for projectiles (Reflect, Shell, Blob, etc)
 - Spells and projectiles now hit (and reflect off of) the actual block intersection location
 - Allow @p and @t as simple CommandAction parameters (same as @pn and @tn)
 - Fixed some performance and timing issues with the scheduler
 - Added tab-completion to /wand override command
 - Added Cancel action, for cancelling a target's in-progress spell.

## 5.2.2

 - Add CustomProjectile action, re-work Kill spell and Blaster item
 - Add /wand save command, for saving an in-game wand back to a template configuration
 - Add "particle_range" config option, increase visible particle range by default
 - Add "wand_self_destruct_key", for self-destructing old wands after a reset
 - Update bending configs
   - Add Air Scooter, Breath of Wind, Air Bomb, Enhanced Speed
   - Add Water Whip, Ice Shield
   - Add Earth Line, Compression
   - Update powers to canon names and descriptions
 - Add support for EffectLib variables (see: frost)
 - Add "targetable" parameter for a targetable block type list
 - Undo action "target_self" parameter changed to "target_caster"
 - Fix /mgive blink|2 (giving spell-level items)


## 5.2.1

 - The Magic.commands.mskills permission (for /mskills) now defaults to op-only
 - Added several new tweakshop actions to configure quick-cast and drop/right-click modes
 - Add Cursed Meat item (use it if you dare dare dare dare!)
 - Add Debugger spell, for debugging spell issues
 - Fix/Restore previous /cast command behavior with cooldowns
 - Add mana_display: none option, to turn off the XP mana display
 - Add skills_use_permissions option, to use the /mskills menu with Magic spells
 - Add /magic list entities command, for showing entity bounding boxes and HP by type
 - Tweak entity hitboxes a bit, should be a little easier to hit now
 - Add new spell (currently unobtainable), "One-Way Ticket to Boomstown"
 - Fix duplicate spell icon issue with chest mode

## 5.2

 - Several fixes/changes to wand tracking. Hoping this fixes a slew of wand dupe/glitch bugs.
 - Create pluggable player data system. Currently just an API, eventually may allow for DB storage.
 - Add global cooldown (Exhaustion) option, apply to Kill spell
 - Add ApplyCooldown action, resurrect Silence spell
 - Confusion no longer prevents spell casting (by default, use bypass_confusion: false if you want to switch it back)
 - Add some new sound effects
 - Add Cure Level 3, to cure Silence
 - Separate console/command-block reductions, console casts no longer have cooldowns by default
 - Add Wave and Shuriken spells
 - Add "Quick Cast" option to spells, apply to Sunny Day and Night spells
 - Add support for upgrades that change wand templates and icon behavior

## 5.1.9

 - Changed icon for architect wand, you may need to tweak existing ones with
   /wand configure icon gold_pickaxe
 - Changed icon for invisibility cloak back to ender eye
 - Fixed PVP checks with GriefPrevention integration
 - Add Blaster item, very WIP

## 5.1.8

 - Add Nuke Level 2 (Breaks all block types, larger radius)
 - Add Smite spell (Lightning effect + Blast + Ignite/Damage)
 - Fix Recall using ad-hoc warps via "/cast recall warp <warpname>"
 - GriefPrevention integration now checks for PVP not being allowed in player claims
 - Disarm will undo if you change items (but not if you move them around)
 - Add "rage" sword, gathers mana via damage
 - Add "requires" parameter for NPC trait, for item cost requirements
 - Add per-recipe crafting permissions (e.g. Magic.craft.broomstick)
 - Add Vault-based economy costs to spells ("currency" in costs)

## 5.1.7

 - NOTE: Reflect will need "axis: z" added to its parameters if you've got your own configs
 - Add Tendril and Ghast spells (master level)
 - Fix Sandblast
 - Tweak Nuke and Tornado
 - Add auto-undo to Disarm spell
 - Add LibsDisguise integration, most spells cannot be cast while disguised.
   This can be controlled via the "allow_disguised" parameter on spells.
 - Fix/Tweak shapes of Shell and Walls
 - Add max_enchant_count option for wands, see "starter" wand
 - Add skeleton_type parameter to SpawnEntity action
 - Add "ghast" spell, mainly for playing with the SpawnEntity action
 - Add arbitrary rotation for constructions, used in new "Tendril" spell
 - Spells won't target armor stands (use target_armor_stand: true to change this in a spell's config)
 - Wands can have colored names with & codes

## 5.1.6

 - Fix falling block velocity
 - Add much more detail to /help for Magic commands
 - Levitate will auto-deactivate upon landing
 - Add cooldown/re-cast timers to hotbar
 - Add item requirement option for the enchantwand NPC trait
 - Some changes to enchanting to allow for upgrades that don't always give a new spell

## 5.1.5

 - Fix "upgrades" spell, NPE on creating spell items outside of wands
 - Fix mob spawner dupe issue with SilkSpawners
 - Fix a spell dupe bug/exploit with creative mode

## 5.1.4

 - Update to latest Citizens. This may not be backwards compatible, but should
   work with recent Citizens versions.
 - Fix very short range of custom sound effects
 - Fix NPC "caster" parameter
 - Fix rate of active spell costs
 - Add BlockPhysics plugin integration (WIP)

## 5.1.3

 - Fix horrible recursion error on physical damage with a wand
 - Check for schematics in the Magic/schematics folder.
 - Add "/magic list schematics" command
 - Fall back to chest mode when in creative
 - Fix yet another item-frame-related dupe exploit
 - Some more chest mode fixes

## 5.1.2

 - Fix Rocket Boots getting you kicked for flying
 - Several performance and memory optimizations
 - Proper rollback and replication of armor stands
 - Fix projectile hit FX
 - Some fixes for wand melee damage and short-range spell casting
 - Fix the Wolf House and other single-use items that build things
 - Brooms now crash properly in water instead of leaving you in a weird state
 - Fixed/Improved Lockette integration

## 5.1.1

 - Disable NCP integration by default, fix concurrency issue
 - Disable wand melee damage (except swords)
 - Fix NPE when blocking with a non-magic sword

## 5.1

 - Remove the "elder" wand from survival configs. Just use the Wolf! (or copy it back in if this is a problem for you)
 - Add flight exemptions for NCP and vanilla flight checks for Fling and Lift
 - Add /mserver command, useful for moving other players between Bungee servers
 - Fix Hat eating your helmet if you cast it on water or lava
 - Fix some Master Sword glitches
 - Add some protection against losing player inventories on server crash
 - Balance/Fix Disintegrate, Torture, Monster/Familiar/Mob/Farm (add auto-undo)
 - Add smarter handling of "sound" property in FX, deprecate custom_sound
 - Disable crafting of a gold sword by default
 - Fall protection (and other protection) will protect your mount as well (Fling+Mount!)
 - Chests locked with Secure are now unbreakable unless you have the key
 - Brooms/Levitate no longer re-activate on login. Fall protection will, though.
 - Tracking Sense will prefer Players versus other mobs
 - Add Star Wars configs - Work-in-Progress!

## 5.0

 - Magic is now targeted for 1.8. See http://dev.bukkit.org/plugins/magic for 1.7-compatible builds.
 - Fix Blink/Phase taking you to the top of the nether
 - Make Secure keys unplaceable, aim up and cast for a replacement key
 - Brooms use the 3D model while riding
 - Fix command-block casting and automata with Factions and Lockette
 - Magic Sword, Invisibility Cloak and Night Vision Goggles all have a custom item model
 - Renamed Magic Sword to Master Sword, spells now upgradeable
 - Master wand now gets the engineer item, architect has a staff
 - Add some new mechanics for the Master Sword
 - Fix custom configurations with randomized enchanting
 - Add "Clear Effects" item to color shop
 - Multiple wands will be tracked for "/wand restore"
 - Broomsticks are now bound to the player, as is the Master Sword

## 4.9.8

 - Cure casts no longer count towards level up unless it has something to cure
 - Wound now does physical damage (added magic_damage parameter to turn this on/off per spell)
 - Non-engineering spells now cancel and deactivate if you let go of your wand or are Cursed
 - Schematics load asynchronously
 - Fix build/break permission checks on incendiary/exploding projectiles
 - Turned off pvp restrictions on most spells, preventing targeting players in PVP regions
 - Add support for Towny warzones, friendly fire, and arenas
 - Fix an item frame related dupe exploit

## 4.9.7

 - Separate break/build permissions- check MIGRATION log.
 - Expanded Towny integration, added "towny_wilderness_bypass" flag.
 - Add ability to apply damage directly via a FallingBlock hit to ThrowBlock and ModifyBlock
 - Some quick-cast fixes (Stash spell)
 - Fixes to enchanting progress with disabled spells (disabling Rollback will disable upgrading to Engineer now)
 - Add Secure Level 2
 - Added Tree to the Engineering path
 - Nerf stream, earth- add Stream Level 2 and 3
 - Fix an item dupe issue with /give'ing items directly into the wand inventory
 - Fix wands eating XP given directly to a player

## 4.9.6

 - Add quick-cast from inventory, hit Q on a spell.
 - Add brush selector paging
 - Fix wand duplication glitch on certain death cases
 - Fix compatibility with Scavenger plugin
 - Add "use_magic_damage" config option to turn off "magic" (splash potion) damage source
 - Fix XP scale to 1.8 standards (effects XP-based shops)
 - Add "regenerate_while_inactive" config option to turn off wands regen'ing mana while not held
 - Tweaks: Push, Mine, Flash Bang, Flare (lvl 2)

## 4.9.5.1

 - Hotfix for 1.7 compatibilitiy
 - /mmap list supports regex searching
 - Add /mmap player command for creating player portraits without the Camera spell
 - Add Lockpick spell (admin-only)

## 4.9.5

 - Add "mmap" command for dealing with image maps (load, give, list)
 - Add ability to import Pixelator images into Magic
 - Optimize '/magic load'
 - Tweak spell FX so they originate at the wand and end at the actual hit location
 - Fix issue with inventory-mode wands when the default mode is chest
 - Fix glitchy Admission behavior
 - Add Secure spell
 - Add Levels 2 and 3 to Wound, Kill and Torture spells
 - Support animated GIFs in image maps (though you may not want to use it, bandwidth hog!)

## 4.9.4

 - Fix very short visibility range of firework effects
 - Add "command" trait for simple command NPCs
 - Group /mskills skills by class
 - Fix losing your broom if you die while riding
 - Add "/mtrait invisible" for invisible NPCs
 - Add configurable entity hitbox dimensions
 - Some fixes the player death / inventory handling for compatibility
 - Update Elder wand to be more like the Wolf
 - Update Student,Apprentice,Master,Engineer and Architect wands to match enchanting paths
 - Add Wand Shop

## 4.9.3

 - Restore custom icons!
 - Add Magnetic Leggings
 - Try to work-around other plugins (/hat) putting the temporary hat in the player's inv.
 - More fixes to chest mode
 - Fix blocks not dropping when placed inside a magically constructed house
 - Some fixes to death behavior that may have interfered with other plugins
 - Fix loading banners from schematics
 - Add page# to /mskills command
 - Fix errors sending firework effects to other worlds

## 4.9.2

 - Temporarily turned off custom item icons due to complications with 1.8.4 client changes.

 - Added Heroes integration (can use Heroes skills with the "heroes" wand or /mskills items)
 - Added Hulk Boots
 - Add Cleric's Robes
 - Allow crafting recipes for spells, brushes and normal items
 - Firework effects are produced entirely client-side.
   Hoping this addresses some "entity tracker" lag a few servers have been seeing. It might not.
 - EffectLib now runs effects asynchronously. Should help with lag from spamming complex effects like Helix.
 - Fix "indestructible: false" on wands not working
 - Hunters will mostly usually clean up after themselves on death
 - Some fixes to EMP and SuperEMP
 - Add allowed-wands and blocked-wands custom region flags

## 4.9.1

 - Fix chest mode (some spells not showing up)
 - Fix a potential conflict with other crafting plugins
 - Magically created blocks won't drop items when broken
   * This is not a 100% exploit fix with engineering magic
   * But it should cover auto-undo spells.

## 4.9

 - Fix running on CraftBukkit 1.8
 - Added tons of new items (available in the "magicitemshop")
   - Add Wizards' Robes set (chainmail armor, grants +10% mana each)
   - Add Apprentice Robes set (chainmail armor, grants +5% mana each)
   - Add Rabbit Boots, Rocket Boots, Flash Boots
   - Add Invisible Cloak
   - Add Night Vision Goggles
   - Add Diving Helmet
 - Magic Hat grants +10% mana regen and +20% max mana
 - Fix item shop "price" lore not being removed when purchasing
 - Removed wand health/hunger regen and haste properties. Replaced by potion effects, wands should auto-migrate.
 - Removed Gills from the enchanting path (in favor of Diving Helmet item)
 - Fix another Rollback exploit (Thanks, LordBoos!)
 - Fix wands wiped if logout on death
 - Some general safety precautions for saving player data, not sure if it fixes anything

## 4.8.5

 - Add GriefPrevention support
 - Add Walls and SuperCylinder spells
 - Some fixes to prevent exploits and bugs with double chest rollback
 - TNT, fireballs and thrown blocks won't affect a protected region
 - Fix Chop and Mine recursion, add more levels
 - Add support for custom-named physical currency
 - Add Magic.wand.enchant and Magic.wand.craft permissions (true by default)
 - Add native schematic loading- supports paintings, item frames, flower pots, and more.
 - Removed WorldEdit soft-dependency
 - Fix some chest mode issues, remove "fake hotbar"
 - Add Magic.undo_others permission node for Rollback spell
 - Some additional protection for dragging items in a GUI (still needs work)
 - Remove unused "signs" parameter from ConstructSpell, using raw NBT for sign updates now
 - Some fixes/improvements to Blink
 - Magic Hat now grants a 20% max mana boost
 - Added Tornado Level 2

## 4.8

 - Fix Magic Hats disappearing, make them craftable (nether star + leather helmet)
 - Magic hats now perform one of a random set of actions
 - Add configurable list of entities to auto-undo. Now includes armor stands and dropped items.
 - Re-balance enchanting and economy a bit
 - Fix restoring chest contents creating glitched "0" amount items
 - Fix items sometimes dropping from exploded chests set to auto-undo
 - Remove "bounce" spell
 - Add support for commands in Recall (for /f home, /spawn with warmup, etc)
 - Fix Recall putting you in the ground/walls sometimes
 - Add basic physical economy to shops (defaults to emeralds if Vault is not found!)
 - Add Broom shop and Automata Heart buyback shop

## 4.7.1

 - Fix mana regen rate (it's 4x what it should be)
 - Allow mana to regen while not holding a wand
 - Add Magic Hat item

## 4.7

 - Remove special characters from messages.defaults.yml files
   (Seems to be causing issues on Windows servers)
 - Various fixes for copying and restoring paintings and item frames
 - Add Gatling Gun spell
 - Add Tornado spell
 - Add Rocket spell - ride a firework
 - Add Forest spell - biome-specific forests
 - Add Firework action for launched fireworks with effects
 - Time spells are now undoable
 - Re-balance Laser, Stun and Curse
 - Action-ize several more spells
 - Add Magic.bypass_restricted permission
 - Allow overlapping spell FX
 - Fix SuperAlter
 - Allow wearing Banners with Hat spell

## 4.6.1

 - Fix for Laser not undoing when double-cast

## 4.6

Check MIGRATION notes for important information on this release.
This applies if you have customized spells, or use MagicWorlds or dtlTraders.

 - Big under-the-hood changes to support batched actions
 - Lift spell works on entities
 - Fling works while mounted
 - Earthquake throws entities
 - Laser lasts for a few seconds, has continuous effect
 - Reflect works at arbitrary angles
 - Improved handling of config file errors
 - Spell shop improvements:
   - Added customized spell shops via "spells" parameter
   - See engineershop and architectshop
   - Add balance to inventory title
   - Has confirmation screen

## 4.5.5
 - Fix Map and schematic brushes (broken in 4.5)
 - Add match_data option to Construct spell to turn on replacing variants
 - Add Vault integration for economy and item/block names
 - Add "cost" option to Magic citizens trait
 - Add "spellshop", "addspell" and "enchantwand" spells for simple one-spell NPC shops
 - Add support for Factions 1.8.2 build
 - Updated/Fixed dtlTraders integration
 - Some fixes to casting from console

## 4.5
 - Implement brush selection. Shift+right click to change brushes.
 - Allow different map scales (/mgive brush:map:128)
 - Add custom icons for special brushes
 - Add custom icons for all spells
 - Fix progression to Engineer/Architect (undo spell changed to rollback)
 - Removed the Kamikazee, Pyramid, Stalactite, Storm and Shields spells
 - Some fixes to tracking of spell casts for upgrades
 - Add config option to enable/disable PS field "cast anything" for owner

## 4.4

 - Update Arrow to work with 1.8.3
 - Add Tracking Sense spell
 - Add Flash Bang spell
 - Update/Improve Pollinate spell
 - Add FX for spell level up and undo
 - Fix PVP flag check in PreciousStones fields
 - Add "/magic check" command for debugging permissions
 - Add "/magic debug" command for debugging spell casts
 - Fix Kill perma-breaking blocks
 - Improved "keep" behavior for wands

## 4.3

 - Fix Reflect
 - Updates to Potter and Bending configs
 - Fix reloading configs with customizations and spell levels
 - Fix some spell balancing issues (Magic Missile Level 2)
 - Add Citizens "magic" trait for casting spells
 - Fix the manaboost item (though it's still kinda wonky and useless)
 - Some fixes to player data saving
 - Fix Architect levelling and some general OP-wand enchanting issues
 - PS fields now allow the owners to cast any spell, regardless of pvp flag
 - Fix destroying Shell, Blob with spells leaving permanent damage

## 4.2

 - Custom sound effects (requires resource pack)
 - Add glow to wand brush icons (configurable)
 - Fix some overlapping undo glitches
 - Spells now level up with use, not when enchanting
 - Add allowed-spell-categories and blocked-spell-categories WGCustomFlags
 - Some fixes to explosion undo, PreciousStones integration
 - Add configurable (per-wand) item glow
 - Earth, Stream and Laser all do entity damage

## 4.1

 - Added custom spell icons (!!!111oneone11!)
 - Fixed Counterspell
 - Allow for transparency in images on maps
 - Improved WorldGuard integration to properly handle flags set with -g member, -g nonmember, etc
 - Add instructional messages to the wand to guide new players.
 - Undo system improvements, will now handle flowing lava/water, falling blocks (again),
   and broken attachments (signs, torches, etc)
 - The Gather spell is now a wrapper for /tpa, to be less griefy
 - Fix Magic damage (magic missile, etc) against witches
 - Some fixes/improvements to Automata death behavior
 - Auto-undo explosions won't drop blocks
 - Fix the camera spell (new Mojang skins location)
 - Fixes/work-arounds for non-working player skulls (Shrink spell)
 - Fix compatibility with WGKeepInventoryFlags plugin
 - Fix locked wands (magic items) absorbing upgrades
 - Add "can't use" icons to spells in hotbar

## 4.0

 - All default spells, wands, and enchanting configs changed
   - All world-modifying spells now auto-undo
   - Rebalanced, with a focus on dueling and not being "Too OP"
   - Brooms and cameras are now craftable
   - Only one wand type is craftable, and it now levels up from Beginner to Master
   - Added level progression to a variety of spells
   - Engineering spells are unavailable naturally.
     - A Master wand can be upgraded to an Engineering wand
     - This requires some spells, ideally provided via a server tutorial
     - Engineering wands can upgrade to Architect in the same way
 - Many spells converted to new action system (WIP)
 - Add Lockette integration
 - Fixed/Updated Factions integration
 - Add "loud" configuration option for spells
 - Undo system now tracks fire spreading

## 3.9.4

 - Update EffectLib to latest ParticleEffect code (see migration notes!)
 - Add support for PreciousStones and Towny
 - Add hotbar_count to wands, multiple hotbars!
 - Update to WorldGuard 6.0

## 3.9.1

 - Hotfix for wand inventory saving issues, particularly in 1.8
 - Add hitbox-based targeting. Only used in Magic Missile, for now.

## 3.9

 - 1.8 Compatibility
 - Some improvements to wand spell tracking to avoid lost spells
 - Fix ability to glitch through walls on a broom

## 3.8

 - Fix combining two wands of different paths on an anvil
 - Toggle hotbar spell glow to show cooldowns/casting ability
 - Add cooldowns to spell lore
 - Fix "crafting_enabled" option- sorry about that! :(
 - Allow overriding wand inventory sounds
 - Avoid targeting pets (tested with EchoPet)

## 3.7

 - Add spell levelling system (spell progression via level variants)
 - Changed wand inventory navigation mechanics (left/right click outside inv to change pages)
 - Add per-spell protection pnodes (must be enabled per-spell)
 - Fixed several bugs with tracking hanging items
 - Fix dtlTraders support.
 - Fix a bad bug with the "chest" inventory mode
 - More wand data saving / duplication fixes
 - Add some new mana display modes (durability, glow) - experimental
 - Some undo fixes and improvements, always completely undo on logout (blocking undo)
 - Add dynmap option to only show spells from players (not mobs or automata)
 - Some fixes to Familiar spell (long-standing bug re: multiple players)
 - Bailed on the Bukkit Metadata API PR, simplifying/optimizing data storage instead.
 - Added "Earthquake" spell (and directional vector parameter for ConstructSpell)
 - Some fixes related to mana-based casting costs (separate "mana" vs "xp" costs now)
 - Add "stealthy" casting while crouching (or via wand property)

## 3.6

 - Drop support for Bukkit 1.6
 - Update to EffectLib 2.0 - all effect class names have changed!
 - Add "color" and "particle parameters to spells, for one-off FX color overrides.
 - Completely remove Magic.powered and Magic.protected pnodes, for good this time. (Pex!)
 - Add /wand restore command for re-creating a bound wand
 - Fix bypass_confusion parameter
 - Improve "magic damage", now with entity source
 - Familiars don't drop loot when killed
 - Projectiles and explosions will add hanging entities to the undo queue when broken
 - Fix shrunken heads (UUIDs.. checking for lag)
 - Fix target direction ovveride parameters, useful for FX
 - Fix painting copy/undo (Thanks, Chilinot!)
 - Fix /magic load working with spells that have changed class
 - Fix enchantment path/level scaling (all levels were maxed)

## 3.5

 - Fix stack overflow error in the welcome wand feature.
 - Disable inventory backup feature by default. I may end up removing it, it causes issues.
 - Fix tab-completion of particle and SFX, as in /wand configure effect_particle <tab>
 - Lots of various bug fixes, particularly wand duplication/overwriting bugs
 - Add Wand particle FX overrides
 - Add DoorSpell, to open/close doors
 - SuperConvert/Convert will now work with material variants
 - Improved clone/replicate messaging
 - Add Paste spell
 - Add Grow spell (the opposite of Shrink, but doesn't deal damage)  (HP: Engorgio)
 - Fix /mgive, /wand configure particle_effect tab completion
 - More undoable spells (Blink, Fling)

## 3.4

 - Put safety backups in place for server crashes with a wand inventory open
 - Add Reflect spell, tweak Shields Spell
 - Spells can now construct blocks that non-engineering spells break (Shields spell)
 - Magic blocks can reflect spells on target (Reflect spell)
 - Wand levelling system (not currently used in the default config- see HP enchanting.yml)
 - Re-worked undo system, auto-undo spells are also counterable/Rollback'able
 - Fixes and improvements to wand enchanting

## 3.3.1

 - Fix 1.6.4 support
 - Add Magic Missile, Silence and Blind spells
 - Fix EMP and Fill permissions and destructibility checks
 - Add WGCustomFlags integration (allowed-spells and blocked-spells set flags)

## 3.3

 - Wands can now have multiple distinct enchanting paths, which are configurable
 - Crafting recipes are now configurable, and several new default recipes have been added
 - Add CommandSpell, can run any command as a spell. See:
   http://jenkins.elmakers.com/job/MagicPlugin/doxygen/classcom_1_1elmakers_1_1mine_1_1bukkit_1_1spell_1_1builtin_1_1_command_spell.html
 - Add Respawn spell and Respawn Token items.
 - Add /wand unlock command
 - Integrate EffectLib directly (no dependency needed)
 - Tons of spell tweaks for new custom Harry Potter configuration
 - Add "overrides" wand property, great for custom items
 - Add "example" and "add_examples" configuration options, for easy example config testing

## 3.2

 - Fix for permissions issues in 3.1 (also in 3.1.1 hotfix)
 - Fix automata passing through diagonal walls (like a dome)
 - Store owner UUID in wand data as well as owner name
 - Add some economy helper functions and price automation
 - Show custom entity names in targeting messages
 - Add support for Entity-based Mages (MythicMobs integration)
 - Add Cure spell
 - Add Counterspell spell
 - Add Shields spell. Placeholder until 1.8's Barrier block arrives :)
 - Add EffectLib integration (awesomesauce)

## 3.1

### The Rollback Release!

 - The Curse spell will now temporarily cripple a Mage
 - Improved Shrink - works on giants, pigmen, slimes.
 - Add Pyramid spell, Blob is now a sphere again
 - Spells will automatically reactivate on login (Fly, Levitate, etc)
 - Fix Hat being exploitable for blocks
 - Add Mount spell
 - Curse, Boon, Wither etc effects stack properly
 - Large code refactor, move base spell classes to MagicLib.
   * Devs can now add custom spells to your Plugin without building against MagicPlugin.
   * MagicLib has no dependencies other than MagicAPI and Bukkit.
 - Many spells are now undoable (with Rollback or Rewind):
   * Collapse, SuperCollapse, Blast
   * Grenade, Cluster Bomb, Incendiary Grenade, Cluster Grenade
   * Fireball, ICBM, Wither, Meteor Shower, Carpet Bomb
   * Boom, KaBoom, Nuke
   * Sandblast, other falling blocks
   * Curse, Boon, Perk, Blessing
   * Recall, Gather
 - Entity changes are now undable - even spells like Arrow Rain, Meteor Shower .. bring back the dead with Recall!
 - Rewind and Rollback will show the name of the spell they undid
 - Automata won't target cross-world
 - Recall won't warp cross-world, too confusing
 - Make the wand enchantable item swapping optional, and off by default.
 - Automata can now randomly choose from a set of spells to cast, and have multiple difficultly levels
 - A slightly better/hackier work-around for annoying Bukkit drag event
 - Wand color will morph depending on spells cast with it
 - Wand haste, hunger and health regen use potion effects (looks better, avoids conflicts)
 - Add Elementals integration

## 3.0

 - Fix shading of mcstats to avoid conflicting with other plugins that use it.
 - Add "hybrid" mana display, which is the new default.
 - Add an official resource pack, with a special wand item (wood hoe) and command block texture.
 - Config-drive wand randomization limits, see new section in config.defaults.yml.
 - Make Regenerate safe and undoable, add SuperRegenerate.
 - Add SuperRepair spell
 - Automata will have randomly generated names (thanks, @lathame!)
 - Allow removing brushes and spells from your wand
 - Finalize dtlTraders integration

 - ... WHOOHOO!

## 3.0-RC2

 - Fix enchanting in CB 1.7.2 R3 and above (Woohoo! I guess this is not a CB bug, but a "feature"- though I did submit a pull request)
 - MCStats integration - this can be turned off in config.yml.
 - Fix short-lived arrows in CB 1.7.5 and above
 - Added "Worm", a new Automaton. Improved and differentiated the others.
 - Improvements / Mechanics changes to Recall (and Recall Token item)
 - Improvements / Mechanics changes to Gather
 - The "Backup" and "Repair" spells will auto-create worlds (can be disabled in config.yml)
 - Added "Backup" and "Repair" to the natural enchant list, and the Wolf and Admin wands.
 - Improve /magic give, add tab-completion.

## 3.0-RC1

 - First official release candidate!

 - Add Backup and Repair spells.
 - Default "protected" and "powered" permissions to false
 - Add commit_on_quit config.yml option to save memory (at the expense of undo ability after logout)
 - Improved tab completion for /cast and /wand parameters, useful for experimentation
 - Add/Remove physics handler dynamically (thanks, @Silversbane!)
 - HUGE code cleanup, API preparation.

## 2.9.9

 - Change enchanting range to 10 - 35
 - /magic cancel will now cancel any pending construction batches
 - Add "Gasp" spell for underwater bubble (Thanks, kylieveronica!)
 - Some tweaks and improvements to Blink and Phase, won't passthrough bedrock
 - A lot of wand nerfing and balancing
 - Randomized effect colors for randomized wands
 - Add "/magic list autonoma" command
 - Claiming a wand (on an anvil) will set wands to "keep" and "bound" by default.
 - Add "Recall Token", the first magic item. Lets you cast Recall 10 times, and you keep it on death.
 - Automata will respect build permissions for WG regions and Factions claims
 - Mob spawners are now restricted, but copyable by supermages.
 - Add "powered" pnode for always-on superpower (for mods, mainly to bypass restriction list)
 - Updated Life spell, added Life 3D spell for some real mad science. (And for me to breed new Virus rulesets)
 - Add very basic beginnings of an API. Changed a lot of spell parameters for consistency.
 - Recall can now support CommandBook warps.
 - Renaming a wand on an anvil will clear its description.
 - Shrink will change a mob to a baby before it turns it to a skull
 - Add "wand duplicate" command

## 2.9.8.AUTOMATA

 - Add "Hat" spell.
 - Add "lantern" schematic. Add several of the newer spells (Fly, Cluster Bomb, etc) to the enchant list.
 - Add "Simulate 3D" spell.
 - Add "Virus" spell. Mad science, be careful!
 - Add "Life" spell. Also mad science, but less dangerous (it does require a 128x128 block area though!)
 - Add "Animate" spell- more mad science! ... also "Hunter" .. playing around here, lots of currently-OP-dangerous spells.
 - Add "SuperEMP" and "SuperCube" spells.
 - Allow clicking (or hotbar button) on an empty space to clear active spell. Useful for enchanted swords and other tools.
 - Hopefully really fix my pesky undo bug (Block data hash code fail!)
 - Add customization station in Wolf House hub room.
 - Two-phase undo for cleaner cleanup (attachable blocks)
 - Enable periodic auto-save by default, once an hour.
 - Add configurable pending batch limit for constructions. Mostly a safety thing for out-of-control Automata.
 - Command blocks, portal and ender portal blocks are restricted, except for superpowered wands.

## 2.9.8.1

 - Add "Pickpocket" spell, like invsee at close range. (er, maybe not working yet, not sure!)
 - Add "Music" spell, plays a record for the target player.
 - Add "keep" and "bound" wand options, for wands that you keep on death and/or are bound to a specific player.
 - Fix dtlTraders integration. Wands, spells and material brushes can be sold by traders. (Requires v 3.1.0, currently a dev build! Thanks again @dandielo !)
 - Add /magic give command, mainly for use with dtlTraders, gives a spell, material brush, or wand upgrade item.
 - Add "allow_cross_world" parameter to Recall spell, the default is to disallow Recall'ing to another world now.
 - Allow selling spells and material brushes on Essentials signs.
 - Citizens integration (spells will ignore NPC's)
 - Some multi-world fixes to the Camera spell. Allow targeting NPC's.
 - Fix permission use with wildcards... umm.. I thought the GM handled this??
 - Added "Magic.wand.destruct", false by default- use if you want to wipe player inventories of wands if they get somewhere they don't have permission to use wands.
 - Added "Magic.wand.override_bind", a perm node for ops so they can handle bound wands.
 - Make Phase configurale (e.g. if you have two worlds, you can link them with a specific scale)
 - Add "Magic.protected" pnode which makes you protected without a wand.
 - Add tx2, ty3, tz3 and dtx2, dty2, dtz2 parameters to Fill, Construct and Regenerate.
 - Fix players getting kicked if they drop their wand while the "chest" inventory is open.

## 2.9.8

 - Add "Carpet Bomb" spell, rains down TNT from above.
 - Add "Meteor Shower" spell, rains down fireballs from above.
 - Add "EMP" spell, fries/activates nearby electricals
 - Add "Perk" spell, a low-powered version of Boon
 - Add "Fly" spell, a cost-free and sped-up Levitate.
 - Make arrow rain more like a rain of arrows.
 - Improve undo system and overlapping regions (out of order undo, etc)
 - Projectiles can be used without a player (e.g. command blocks)
 - All spell messages are now standardized and localized in messages.yml. All the in-game text can be changed.
 - Spells can have a random backfire/fizzle chance. Use with Disarm.
 - Improve Recall - now cycles between various waypoints when targeting up/down.
 - Familiar skeletons will have bows.
 - Add "Simulate" spell (a pet project of mine.. may not interest you unless you have a thing for Conway's Life)
 - Add "Glider" spell (WIP, potentially destructive or server intensive!)
 - Add "enable_glow" option to spells.yml (for @broluigi)
 - Add global "bypass_build" and "bypass_pvp" parameters to config.yml (for @LHammonds)
 - Fix cooldown messages for lengths longer than a minute (up to hours)
 - Fix material names in cast messages.
 - Fix /spells <category> NPE (Thanks, @Felikahn)
 - Player data is now stored by UUID instead of name. Legacy data should auto-migrate.
 - Fix Construct batches modifying more blocks than necessary (and hopefully fix issues with undo on large batches)
 - Fix hotbar spells getting lost on wand organize
 - Add "quiet" option to wands, useful for custom message display or for recording (quiet = 1 or 2 for less chat spam)
 - Added "magic list maps <keyword>" command (magic list -> magic list wands)
 - Add configurable sound effects for wands

## 2.9.7

 - Fix 1.6 Support (sorry!)
 - Add dtlTraders integration (WIP), for selling wands with Citizens NPCs.
 - Update Stash spell, make it awesomer.
 - Change default wand mode to "chest", I think it's more accessible.
 - Fix Blessing not targeting yourself if you're superprotected.
 - Fix targeting direction command overrides with /cast (dx, dy, dz)
 - Add "beacon" and "flare_beacon" material schematics.
 - Add support for "undo" parameter in fill spell.
 - Fix wand inventory reorganizing, duplicating spells.
 - Scale maps by 1/8 to make portraits look better, and allow for vertical orientations.
 - Fix some weird targeting issues at low elevations.
 - Add "wand enchant" and "wand unenchant" commands for managing custom wand items.
 - Support material variants (e.g. double_plant:2) in casting costs.
 - Some fixes for the overlapping undo problem, may not be 100% done but seems to work ok.

## 2.9.6

 - Allow use of /cast without a player, as in a command block.
 - Add "count" parameter to grenade spell. (Add "Cluster Bomb" spell)
 - Add default "name" and "description" nodes back to wands and spells for easy customization.
 - Add "Wolf House" and "Tent" and "Cage" spells. WIP.
 - Removed/Disabled the "Light" spell (for now.. ?)
 - Support different item types for wand templates.
 - Copy command blocks from schematics.
 - Add "px, py, pz" and "dx, dy, dz" parameters to all spells, to force player location and direction. (Scripting!)
 - Add "tx, ty, tz" parameters for target location.
 - Add "bypass_undo" parameter for scripted spells that won't store Rollback information.
 - Allow special materials in "material" parameter (e.g. clone, erase, schematics)
 - Add "Extend" spell, wip.
 - Add "bypass_pvp", "bypass_build", "cost_reduction" and "cooldown_reduction" parameters.
 - Add "dmx,dmy,dmz" and "dtx, dty, dtz" parameters for controlling relative targeting and material targeting.
 - Add "mm" parameter for modifying a material selection (e.g. "erase" with "schematic" for "material")
 - Add "clearcache" command to clear schematic and image map cache files.
 - Add "max_power" config.yml option to limit crazy uses of /wand configure power XXXXXXXXX.
 - Add "undo_max_persist_size" config.yml option to avoid huge player yml files.

## 2.9.5

 - Add Factions support for build perms.
 - Add "Blessing" spell.
 - Fix castp permission (target player doesn't need permission, only command executor needs it)
 - Fix alter on entities. (Superalter will still not target entities)
 - Some overall balance tweaks to various spells.

## 2.9.4

 - Fix Essentials' ItemDB integration
 - Fix using overridden command names (use label, not command name)
 - Reduce item pickup event priority (fixes using inventory mode with special pickups, like from MobMoney)
 - Add Regenerate spell (admins only, no undo!)
 - Fix blast and superblast ("destructible" spell property changed)
 - Add "SuperRing" spell, allow different ring/disc orientations.
 - Add "mana_display" config property, which can be used to display mana as a number rather than a bar.
 - An empty wand will fill on activate if fill_wands is set to true.
 - Allow "wand" on Essentials sign for an empty wand.
 - Some fixes to blink's ledge detection that would let you pass through something unintentionally.
 - Fix permissions if you have Magic.commands.wand.fill but not Magic.commands.wand, it should still work. (lathame)

## 2.9.3

 - Add configurable spell effects. See spells.default.yml for instructions.
 - Fix "magic load" command loading changes to spells.yml
 - Removed the "IronSkin" and "LeatherSkin" spells- not really useful.
 - Add "Stash" and "Flamethrower" spells.
 - Only load player data on demand, save on quit.

## 2.9.2

 - Add "schematic" brushes, requires WorldEdit for schematic loading.
 - Make superconvert work better for cleaning up lava and water.
 - Implement "load_defaults" parameter for spells.yml and wands.yml, if you don't want any of the default spells or wands.
 - Added a new wand mode for interaction using a chest inventory. Start the basics of per-player wand mechanics.
 - Fixed a really bad bug that could cause a wand to overwrite another wand when dropped. This may or
   may not have been a recent bug, but I'm releasing this as a patch fix for it just in case.
 - Several fixes for lesser wand inventory glitches.
 - Add a safety check for the Essentials Mailer integration. (for @ghosttractor's issue)

## 2.9.1

 - Respect PVP flags for WorldGuard regions.
 - Add global cost_reduction and cooldown_reduction parameters to config.yml
 - Add some hacks to prevent using wands while in creative mode.
 - Add "map" material brush. Experimental :)
 - Add Laser spell
 - Add "Chop" spell. Also make "Box" sit on the target. (MIGRATION NOTE)
 - Gather, push, push, force and disarm will ignore targets with Protection X
 - Material brushes will copy player skulls (clone, copy, replicate- not absorb though)
 - Add "Sunny Day" spell, remove day and night spells.
 - The camera spell will now work on most mobs (not zombies or creepers or skeletons, though...)
 - Shrink and camera will now work on some blocks (cactus, tnt, chests, melons, logs and pumpkins) (MIGRATION NOTE)
 - Some improvements to replicate and clone, safety checks for attachable blocks
 - Split alter up into SuperAlter and Alter
 - Some improvements to wand organization and owner display
 - Fix facial accessories not showing up in player portraits.

## 2.9.0

 - Completely re-organize the config files. (MIGRATION NOTE!)
 - Add file cache for URLMap images.
 - Added disc, superdisc, dome and superdome spells.
 - Add "/magic clean" command to remove unowned lost wands.
 - Add owner to wand description, if no other description is present.
 - Add owner filtering to "/magic list" command.
 - Make arrows fired with the arrow spell short-lived. Kinda hacky.
 - Add option to age dropped items. Might try to make more specific in the future.
 - Tag spell adds to undo queue.
 - Undo system (and clone+replicate) handle signs, chests, and command blocks. Remove those from the indestructible list.
 - Don't allow building anything at all from the building list. Affects copy, clone and replicate.
 - Superconvert now only replaces the target block's material.
 - Fix a glitch involving dropping spells out of wands.
 - The phase spell will return you from The End, should work better in general.
 - Replace reload command with save/load
 - Some improvements to the frost spell.
 - Reset player walk/fly speed each wand tick (to override Essentials :P)
 - Fix wands losing their effect colors.
 - Dynmap will now show spell casts (enabled by default)
 - Allow wand randomization for levels past 40 - e.g. "80 levels" will add level-40 enchants twice.
 - Added "Column" (superiterate) spell.
 - Added "Neutron Bomb" spell, make wither apply wither effects (MIGRATION NOTE)
 - Prevent destroying wands via crafting.

## 2.8.9.1

 - Fix right-click-to-cycle option.

## 2.8.9

 - Fix cancelled batches (via undo) not being undoable after cancelling.
 - Add active (mana per second) casting costs to spell descriptions
 - Add "self" parameter to disarm spell (for remote disarming with castp)
 - Fix the iterate spell using the replicate material. Strange effects though :)
 - Save lost wands for easier re-location.
 - Optimize the pending block construction task
 - Simplify config files. (MIGRATION NOTE!!)
 - Add /magic list command (WIP, currently lists lost
 - Add phase spell
 - Superblob will now replace more block types. Blob remains the same.
 - Some general fixes to the "find place to stand" code (ascend, descend, phase)
 - Add "wand" recall type, some general recall improvements.
 - Add spell casts to dynmap (WIP)
 - Fix not being able to drop items with a wand active.
 - Add a hard limit to range and radius multipliers
 - Make wands.yml and spells.yml additive
 - Restore 1.6 support. The blink spell needs some cleanup.
 - Add "bounce" spell

## 2.8.8

 - Add log to destructible material list
 - Implement global "auto_undo" configuration option. Disable undo on most spells by default.
 - Undo will now cancel any pending constructions before undoing a finished one.
 - Add "check_destructible" spell property to clearly indicate which construction spells use the destructible list.
 - Add /magic commit command
 - Add flag to disable WG protection
 - magic.yml is now additive to magic.defaults.yml, if present (MIGRATION NOTE)

## 2.8.7

 - Add /wand organize command
 - Override shift+click in wand inventory to quick-select a spell or material
 - Add "mail" spell, not made for wands, but for setting up "polling stations".
 - Fix permission on fire spell
 - Add visual effects to fling and levitate
 - Add message colorization (MIGRATION NOTE)
 - Make the blast spell a little more interesting.
 - Add "commitall" variant to UndoSpell, to clear everyone's undo queue.
 - Fix tag spell to use a better date formatter.
 - Refactor wands to not store materials by id (though the data byte is still rate)
 - Implement replicate and clone materials (!)
 - Nerf a lot of the construction spells. Wand's "power" can be used to create larger constructions.
 - Better labelling of spells in the wand inventory.
 - Fix "disabled map" spam

## 2.8.5

 - Tab completion improvements
 - Collapse and Toss will no longer drop blocks (thanks, Drkmaster83!)
 - Break max_power_multiplier up, allow a wider range of wand power effects (MIGRATION NOTE)
 - Separate out permission and indestructibility tests- weird behavior with bedrock, etc.
 - Some updates to the recall spell, add "death" type and reliable tp-to-death-point.

## 2.8.4

 - Added priority to map urls, default is to use mcserver throttling
 - Added visual effects to absorb spell
 - Add permission check to arrow spell
 - Add some work-arounds for players using the armor slots to smuggle items in/out of the wand inventory.
 - Add a work-around for a player placing a block out of their wand inventory.
 - Add Iterate spell. Make Earth spell temporary.
 - Add Collapse and SuperCollapse spells.
 - Add volume and dimension limits to SuperConstruct spells.
 - Fix a potential NPE when saving a player's undo list, if it is empty.
 - Fix ICBM Spell
 - Some tweaks to wand organizing
 - Make alter pass through entities that can't be altered.
 - Add tab-completion. Very basic at the moment, but very helpful for /castp and /wandp admin commands.

## 2.8.3

 - Add /wand combine command
 - Implement wand organization (using anvil)
 - Add more scripting ability to fling spell
 - Combining two wands takes ownership of the new wand
 - Wand effect colors will mix when combined
 - Match flare and boom effects to wand color
 - Use volume-based rendering triggers in dynmap for large constructions
 - Add earth and stream spells (MIGRATION NOTE: lava spell needs updating in spells.yml, LavaSpell -> IterateSpell)
 - Add "/magic search" and "/magic cancel" commands.
 - Add effects to pillar, earth, stream, lava, bridge and stalactite spells.
 - Add build permission check to the grenade, projectile and familiar spells.
 - Collapse properties and parameters (MIGRATION NOTE)

## 2.8.2

 - "name" parameter works with url and id maps.
 - Fix WG build permissions on boom spell. (Oops, sorry!)
 - Enable combining wands on an anvil- WIP, hacky.
 - Some fixes for the camera spell involving the world not getting saved after a new map was created.
 - Fix cooldowns on fill and superconstruct spells
 - Allow casting boon on another player (it's targeted now- aim up for yourself, like heal)
 - Implement wand descriptions and ownership
 - Fix limited-use wands (er, fix it so they break!)
 - Added better feedback to wand and wandp commands
 - Added /wand describe command (technical)
 - Add visual effects to boon and curse
 - Added additional projectile spell types (MIGRATION NOTE: the fireball and icbm spells need updating)
 - Added "wither" spell

## 2.8.1

 - The blob spell will now auto-undo after 30 seconds.
 - Some fixes to the Essentials integration.
 - Add /spellp command, for remotely casting a spell as another player.
 - Add y_offset and y_value parameters to the FlingSpell.
 - Add some additional safety checks to the Essentials integration.
 - WIP: Add double-click-to-reorganize wand inventory functionality.
 - Fix the farming wand, add additional safety for unusable materials.
 - Allow tesseract to pass through glass
 - Fix interaction with Essentials signs and Wands interfering with each other.
 - Add dropped wands to the dynmap (!)
 - Add permission nodes for Magic.wand.add.spell.<spellname>, Magic.wand.<wandname> and Magic.wand.add.material.

## 2.8.0

 - Make wands really indestructible (thanks JRL1004 and Jogy34)!
 - Add "keep_wands_on_death" option, on by default
 - Add "default" block in wands.yml to control the wand given with /wand
 - Add stained glass to the painter wand
 - Add click cooldown as a work-around for squirrely interact event behavior
 - Add "commit" spell to clear your undo queue.
 - Add "modifiable" wand property
 - Integrates with dynmap for tile updates.
 - Fix logger to use the standard Plugin logger.
 - Fix wand names reverting when closing the wand inventory.
 - Make the light spell targeted
 - Add /wand upgrade command
 - Add /wand fill command
 - Removed /magic reset command
 - Modified superblob spell to use a new "select" version of construct.
 - Add supershell, superbox, convert and superconvert spells.

## 2.7.6

 - Change players.yml undo format to be more sane.
 - Add /wandp command for remote wand manipulation, or command blocks.
 - Make wands indestructible (controlled via indestructible_wands config option) - except in lava ;(
 - Fix the camera spell
 - Persist blocks that are scheduled for cleanup.

## 2.7.5

 - Fix /magic populate never finishing.
 - Move all wand and spell names and descriptions to message.yml

## 2.7.4

 - Deactivating a spell bypasses cooldowns and costs.
 - Fix "Insufficient Mana" message to show mana instead of XP for mana-base wands.
 - Add /magic populate command to populate existing chests with wands
 - Persist player undo queues to players.yml

## 2.7.3

 - Add a "fill wand" feature which will add all known spells to a wand when creating.
 - Support buying and selling wands via Essentials.

## 2.7.2

 - Added effects to fill and blink.
 - Fix boon spell's icon.
 - Add effects to disintegrate, shrink, fire, frost, disarm.
 - Put a hack in to work-around annoying double-interact event breaking fill.
 - Add effects to recall, remove item.
 - Add messages.yml for localization

## 2.7.1

 - Added raw particle effects
 - Add effects to heal spell
 - Right-clicking an item in the wand inventory will cycle pages, never close the inventory.
 - Add a "size" parameter to the recurse spell
 - Fix saving new camera maps

## 2.7.0

 - Fix wand cooldown reduction
 - Fix adding a batch to an undo queue after the player has logged out.
 - Add a config option to disable hacky WIP wand-combining on an anvil.
 - Add a customizeable web site (like at http://mine.elmakers.com)
 - Change spell costs to be simpler YML. (** This is a breaking change for custom configs, sorry!**)
 - Removed the old wand state restore method. Make sure you've run a version since 2.5.0 before upgrading.
 - Re-work the wand inventory system completely, support multiple inventory pages.

## 2.6.4

 - Load player skins asynchronously, and various fixes/optimizations to the camera spell.
 - Player portraits show up immediately, instead of slowly loading.
 - Abstract map renderer to handle any URL image.

## 2.6.3

 - Make the undo system use batched block updates
 - Ensure chunks are loaded when processing batch block updates
 - Fix a potential issue with changes to magic.yml getting overwritten.
 - The "flare" spell now only spawns a firework effect
 - Allow two spells to use the same material icon.
 - Add a parameter to push/pull to specify how many entities to effect. Pull now does only 1 again (for Yoinking)
 - Add "camera" spell, which takes a portrait of the target player.
 - Fix a bug in XP tracking with an active Mana-based wand.

## 2.6.2

 - Add carpet to the special-case material variant list.
 - Make push + pull target multiple entities
 - Maybe fixed some issues with "force"
 - Added "bending" wands (yes, I love the Avatar!)
 - Fix "breach" and other auto-undo versions of construct
 - The frost spell will slow target entities
 - Fix an exception in the disarm spell when the target is not holding anything.

## 2.6.1

 - Use delayed block changes in batches to allow large construction without killing the server.
 - Fix issues with XP (non mana-based) wands
 - Add material names to magic build materials (including sub-types for certain materials, wool, stained glass, wood, etc)
 - Fix targeting issues related to stained glass (only blink should target through them)

## 2.6.0

 - Show maximum mana in Wand lore.
 - "damage_reduction" properties changed to "protection".
 - Add boon + curse spells (PotionEffectSpell)
 - Add "light" spell.

## 2.5.9

 - Fix cooldown and cost reduction being tied together.
 - Change the mana display to only use one XP bar.

## 2.5.8

 - Add disarm spell
 - Fix armor not dropping on death if the wand inventory is open
 - Some wand randomization fixes
 - Add duration property (supported by levitate and invincible)
 - Fix spawn spell when the actual spawn point is underground.
 - Cap enchanting wand levels to 40, and fix the way levels are presented when enchanting.
 - Add right-click-to-cycle option, for all the wand inventory haters out there (er, everyone but me?)

## 2.5.7

 - Make sure when a spell is removed that a wand still has an active spell (same with materials)
 - Implement activating and deactivating of spells like levitate and invincible, with cost draining.

## 2.5.6

 - Fixes for 1.7.2 release (woohoo!)
 - Fix the broken arrow spell.

## 2.5.5

 - Add "toss" spell.
 - Add "power" property to wands, supported by: arrow, boom, construct, disintegrate, familiar, fire, fireball, frost, grenade, lightning, shrink, toss, wolf.
 - Some fixes to wand randomization, provide limiting for added properties.
 - Enchanting (randomizing) a wand won't change the active spell. Seemed confusing and dangerous.
 - Add materials to random wands.
 - Random wands will always use the mana system.
 - TRY to: Fix spell and material names to be simpler when the inventory is open. (thwarted by client-side-only inventory open event)

## 2.5.4

 - Allow altering the profession of villagers
 - Update xp regeneration system, make it a separate "mana" system.
 - Fix some strange behavior with how material positions are saved when there are too many for the wand to hold.
 - When randomizing a wand, make sure it has at least enough max xp to cast its most expensive spell.
 - Fix some of the xp-related issues, particularly enchanting and the mana system

## 2.5.3

 - Fix "quiet" option to still show error messages and failures (e.g. cooldown)
 - Add throttle for messages, defaults to one every 5 seconds
 - Fire protection now puts out fires
 - Add break_blocks option to boom
 - Add speed parameter to levitate spell
 - Add destructible and indestructible material lists to magic.yml
 - The "alter" spell now works on some entities (horses, etc)

## 2.5.2

 - Fix right-click interact with beds, signs and command-blocks while holding a wand
 - Some fixes to the "haste" wand property
 - Add damage senders when possible for spell damage
 - Add config options for using casting costs and cooldowns with the /cast command

## 2.5.1

 - Add stricter checks to wand crafting
 - Keep trying to add spells to a wand if the randomly chosen one was already on it
 - Allow for crafting limited-use wands (off by default), and adding uses to wands via enchanting
 - Add randomized wand properties

## 2.5.0

 - Fix renaming wands on an anvil
 - Add basics of wand crafting mechanic
 - Add randomized wand functionality (used in world population and crafting)
 - Changed default wand item to blaze rod
 - Add functionality to enchant wands to add more spells

## 2.4.0

 - Add an optional block generator, which will randomly put wands in naturally spawned chests
 - Update spells with cooldowns
 - Add cooldown reduction option for wands
 - Add "/wand configure" command for setting wand properties
 - Bugfixes: NPE on last use of wand, wands with no inventory, displayed uses, NPE on player death
 - Don't let the player keep or use XP given by wand regeneration
 - Fix interaction with inventories, chests, etc
 - Prevent name jumpiness when switching spells/materials
 - Added "leap", "time" and "sniper" spells
 - Fix "sandblast"
 - Changed wand data NBT format, though old wands should get updated.

## 2.3.2

 - Fix absorb spell to work with new wand inventory system
 - Fix erase material
 - Add clone material for more explicit control over clone behavior
 - Fix alter spell, add new materials up to 1.7.2

## 2.3.1

 - Add WorldGuard integration for construction spells
 - Add sound effect feedback for spell failures

## 2.3.0

 - Implement new Wand inventory system.

## 2.2.6

 - Some blink fixes
 - Add special mode to "shrink" to give you your own head, or any named player's head.
 - Add emeralds and nether quartz to the mine spell
 - Make levitate just put you in fly mode. Saved the old spell as "ThrustSpell" just in case anyone wants it.

## 2.2.5
 - Implement XP as a casting cost
 - Implement wand properties for protection and cost reduction
 - Implement wand xp/health/hunger regeneration

## 2.2.4
 - Allow use of /wand list and /spells from the console
 - Colorize active spell text
 - Fix cycling materials if you use slot 8 to hold the wand
 - Add "cat" spell (OcelotSpell)
 - Add Head Shrinker spell
 - Add flare spell

## 2.2.3

 - Experiment with a hacky method of showing the active spell as you cycle spells and materials.
 - Add wands.yml configuration file

## 2.2.2

 - Implement sulpher-as-erase material
 - Fix issues taking wands out of chests
 - Some tweaks to absorb, make it so you don't collect a mass of materials unless you want to.

## 2.2.1

 - Fix materials system
 - Fix bogus enchantments on items to make them glow
 - Lots of miscellaneous bugs + fixes to the new spell inventory system.

## 2.2.0

 - First release with "Spell Inventory" system.

## 2.1.1

 - Use enchanted items, names and lore for a more immersive experience.

## 2.1.0

 - Updates for 1.6.4

## 2.0.8

 - Updates for mcserver 1.8

## 2.0.7

 - Add casting costs to spells

## 2.0.6

 - Another massive refactor, spells now loading out of spells.yml
 - Added /magic reset and /magic reload commands
 - Collapsed peek, breach, blast and superblast into variants of construct

## 2.0.5

 - Some experimental changes to fling and levitate
 - Drop leap
 - Add "breach", air-based peek variant
 - Nerf frost (shorter range, auto-rewind)
 - Nerf tesseract (no passing through things)

## 2.0.4

 - Massive refactor, in preparation for configurable spell variants
 - Some tweaks to pull and push
 - Fix familiar so it spawns a random mob again
 - Fix shell
 - Fix portal (?)
 - Fix levitate (?), it at least protects you from death now.

## 2.0.3

 - Add cloak spell (invisibility until you move).

## 2.0.2

 - Nerf frost and distegrate- not with cooldowns, but by making them "ping" spells (1/2 heart damage)
 - ++ wolf spell - can now target people to sick wolves on them. nerf'd by capping number of wolves.
 - fling (+leap) now protect from falling damage

## 2.0.1

 - Add kamikazee spell.

## 2.0

 - Merge everything together, toss Persistence.

## 1.18

 - Update for 1.7 and RB#953

## 1.17

 - Arrows shot with the arrow spell can't be picked up
 - Modify portal so that it creates two instant-travel connected portals
 - monster now spawns actual monsters (use /familiar mob for random evil mobs)
 - familiar targets entities, makes spawned creature attack target

## 1.16

 - Add leap
 - More levitate tweaks/changes

## 1.15

 - Add "erase" spell, a targeted version of "rewind"
 - Tweak blob, make it more sphere-y
 - Tweak levitate

## 1.14

 - Add "tag" spell, places a "You were here" sign at your target

## 1.13

 - levitate improvements
 - rename "goto" to "gather", change the way it works

## 1.12

 - Add map spell (WIP! Very broken right now.)
 - Add levitate spell
 - Add ironskin + leatherskin, always show messages on invincible variants

## 1.11

 - Re-enable fling spell - it works! YOU CAN FLY!
 - Add force (+push), only works on living entities right now (for some reason)
 - Turn back on tower + stairs, but give no one permission to use them
 - Fix torch underwater
 - Some tweaks to blink
 - Randomize tree spell
 - Fix wolf spell
 - Fix gills spell
 - Add up/down push/pull all variants to "force"
 - Don't ever remove a recall marker (no real reason to, and it's confusing)
 - goto should only target Players, use "pull" for other entities
 - rename "force" to "pull"

## 1.10

 - Fill (recurse, etc) will target water now.
 - Make "goto" get the person farthest from you when aimed up
 - Add paging to /spells list
 - Add arrowrain spell variant

## 1.09

 - Use a generic "coversurface" function to refactor several spells (fire, frost) and make lightning -> storm
 - Add grenade spell, drops a primed block of TNT

## 1.08

 - Fix material cycling (Wand), and filling with the native material.

## 1.07

 - Add portal, 1.6-style, remove rest of nether spells.
 - Add sign spell
 - Use bukkitsched for cleanup, fix cushion
 - Fix recurse (?) It's working now, anyway.

## 1.06

 - Entity targeting update, with LOS checks

## 1.05

 - Bring back NG integration
 - Favor targeting monsters over players (or wolves)

## 1.04

 - Fix filling with air!
 - Add count parameter to "familiar", add "mob" variant
 - Make disintegrate and construct target other entities.
 - Fix score function in entity targeting, only target living entities

## 1.03

 - Add weather and lightning spells, modify fireball.

## 1.02

 - Tame target wolves!

## 1.01

 - Add back in the "wolf" spell.

## 1.0

 - Try to get this working with latest Persistence.

## 0.991

 - Yes, I'm doing that with the version numbers until 1.0 :P
 - Update config.yml to support internal permissions

## 0.99

 - Bring back tunnel, torches disabled.
 - Update permissions support for Persistence 0.55, drop Groups
 - Simplify the spells list

## 0.98

 - But blast paramaters back in :)
 - Invincible!

## 0.97

 - Update for portal, NetherGate 0.45
 - More Gameplay integration - use BlockList from Gameplay
 - Auto-expanding undo (cave-in/breakage prevention) temporarily disabled
 - Finally fix findPlaceToStand so blink doesn't take you to 255 y!

## 0.96

 - Update for NetherGate 0.44
 - Add first-rev fire and lava spells - DANGEROUS!
 - Fix some torch bugs
 - Frost now puts out fires

## 0.95

 - Refactor to work with Persistence 0.49

## 0.94

 - Torch now casts "night" when pointing down. Don't know why I didn't do that earlier... (yes I do)

## 0.93

 - Mmmm... default constructor good!
 - Also, Mavenize!

## 0.92

 - Fix "shell", add "box"
 - Remove non-sticky materials like doors, torches, etc from the buildable list
 - Move material-giving code to common library

## 0.91

 - Make spell permission node names consistent
 - Colored wool! Yes! Thanks, SqualSeeD31
 - Add "with" command for construct, "sandblast" variant - thanks, anon!

## 0.90

 - Fix a really nasty material selection bug that allowed selection of items!

## 0.89

 - Merge "with" variant code to base fill- though I had done this already!
 - Separate "peek" and "window".

## 0.88

 - Keep trying to undo blocks in an unloaded chunk
 - Modify absorb to give you blocks starting at the right of your inventory
 - Always use the right-most inventory slot for construction, unless you have no building materials

## 0.87

 - Move BlockRequestListener to Persistence
 - Modify torch to turn netherrak to glowstone

## 0.86

 - Use NetherGate to create a portal-less portal for the portal spell!

## 0.85

 - First-round Persistence integration.

## 0.84

 - Add "world" variant of "peek" (!)

## 0.83

 - Add Netherrak and Slowsand to the destructible materials list.

## 0.82

 - Add "default" permission group.

## 0.81

 - Fix undo system - I was checking for chunk load in a bad way!
 - Add "portal" and "phase" spell, NetherGateintegration.

## 0.80

 - Check to see if a chunk is loaded before undoing a block, fail undo
 - Temporarily remove player death - the auto-recall drop is not multi-world compliant.
 - Fix a problem if you specify a player before its group

## 0.79

 - Add "peek" spell

## 0.78

 - Absorb and mine now handle variants properly (mine can mine LL now)- thanks to Firestar for sharing the code that clued me in!
 - Absorb and manifest now give you the material directly, instead of dropping it at your feet.

## 0.77

 - API release, many protected Spell methods made public. Some javadocs added.

## 0.76

 - Updated to work with Bukkit#210

## 0.75

 - Fix the familiar spell. I needed mc-dev, now!
 - Fix spell variants when used on the console.
 - Tree variants now work, by the way! So does auto-recall-on-death.

## 0.74

 - Fix a really heinous bug that was keeping all spells from saving/loading their properties.
 - Update to work with newest CraftBukkit changes.

## 0.73

 - Recall automatically drops a marker on death. (Requires a Craftbukkit update!)
 - Moved code out of plugin handler. LOTS of refactoring to make API cleaner.
 - Make ops automatically spell admins.

## 0.72

 - Fix "player tried command /cast" messages. Now only shown for unauthorized users.

## 0.71

 - Change around the way default material selection works will a few spells.
 - Make rewind and transmute targetable by default. Remove revert.
 - Remove wip spells. I can add them back as I test them- I'm tired of people reporting bugs on them...
 - Fix an NPE when trying to access permissions for a player who had none!

## 0.70

 - Disallow air selection by default- right now, only transmute and fillwith allow it. I'm not sure how intuitive this is!

## 0.69

 - Add revert, a targeted variant of rewind.
 - Add blob and superblob, variants of construct.
 - Add manifest, for getting a material by name.

## 0.68

 - Don't allow material selection for non-buildable materials (such as items!)

## 0.67

 - Fixed command-line use with spell variants!

## 0.66

 - Alter now knows what data values are valid for alterable materials.

## 0.65

 - More work on the undo system, make the cave-in-proof thing optional.
 - Add paint and shell spells.
 - Fix variants with multiple parameters.
 - Re-arrange spell materials, again- now that I can use right-clickable items again.

## 0.64

 - Improved the undo system to automatically add sticky blocks to the undo list, as well
  as auto-fill in sand and gravel that would fall with dirt.

## 0.63

- Added "selected material" system, which is more elegant than the "material selection" system :)
- Transmute now fills with the selected material in one click.
- Add "fillwith" variant to fill with the selected material.

## 0.62

- Added "disintegrate" spell.

## 0.61

- Added "map" spell, re-renders a dynmap tile.

## 0.60

- Added "recall" spell
- Removed the "upload" command from UndoableBlock, and all its uses. It seems it was unnecessary!

## 0.59

- Remove time, ascend and descend- make them variants of torch and blink instead.
- Add "night" spell, another torch variant.
- Make blink smart about putting you up on ledges.

## 0.58

- Fix the "allow-command-use" flag, which was backwards!

## 0.57

- Added a transformation list to "mine", so it can convert diamond ore to diamonds and coal ore to coal.

## 0.56

- Re-arrange the materials used for certain spells

## 0.55

- Some bug fixes, fix case-insenstive permissions
- Add "giants" to "familiar", add some spell variants: "monster" and "superblast"
- More "blink" awesome

## 0.50

- Support release, first release required by Wand
- Spells can now register more than one variant
- Each spell variant is associated with a unique material

## 0.41

- Update "blink", add awesomeness

## 0.40

- Fix "familiar"
- Add "transmute"

## 0.38

- Lots of bug fixes
- Added "construct"

## 0.36

- Added "familiar"

## 0.33

- Added "gills" spell, made lots of spells work well underwater

## 0.32

- Made "alter" recurse

## 0.31

- Added "frost"

## 0.30

- Added "arrow" and "tree"

## 0.29

- Fix multiplayer use of "fill"
- Added "mine"
- Added "quiet" and "silent" plugin options

## 0.28

- Added "blast"

## 0.27

- Added "rewind" and undo system

## 0.26

- Adopted player animation hook, requires Bukkit update.
- Added "cushion", "tunnel", "pillar down"
- "heal" now working
- Updated "blink" to "ascend" or "descend" automatically
- Updated "torch" to cast "time day" when pointed at the sky
- Implemented material choosing mechanic
- Added lots of configuration properties

## 0.2?

- Permissions system implemented

## 0.17

- Added "fill" and "time"

## 0.16

- Got "fireball" working
- Added "absorb"
- Renamed "extend" to "bridge"
- Shelving "tower"

## 0.10

- First release
