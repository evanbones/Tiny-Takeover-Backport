# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.10.0] - 2027-01-02

### Added

- Added baby textures for Atmospheric's camel (arid and hybrid) and wolf (bush, cream, golden, maned, and masked)
  variants.

### Fixed

- Fixed small armor stands having a missing texture.
- Fixed baby sheep having a scrambled texture with More Mob Variants.
- Fixed More Mob Variants' sheep horns and pig mud rendering incorrectly on baby mobs.
- Fixed broken baby mobs when More Mob Variants and Vanilla Backport both give a mob a variant.

## [1.9.0] - 2026-12-30

### Added

- Golden dandelions now work on tadpoles.
- Added the `cannot_be_age_locked` entity tag. Skeleton horses and zombie horses can no longer be paused with golden
  dandelions.

### Changed

- Using a golden dandelion now resets the baby's age.
- Baby dolphins with paused growth now accept fish.

### Fixed

- Fixed baby pandas, horses, donkeys, mules, llamas and camels with paused growth eating food for no benefit.
- Fixed baby bees with paused growth aging inside beehives.
- Fixed axolotls losing their paused growth when picked up in a bucket.
- Fixed baby trader llamas with paused growth despawning.

## [1.8.4] - 2026-12-08

### Fixed

- Fixed baby piglin and zombified piglin armor being too big.
- Fixed Piglin Proliferation clothing rendering adult-sized on baby zombified piglins.

## [1.8.3] - 2026-11-23

### Fixed

- Fixed pumpkins, skulls and other blocks worn on the head showing at the waist of baby zombies and piglins.
- Fixed armor with its own model rendering at adult size on baby mobs.

## [1.8.2] - 2026-10-28

### Fixed

- Fixed crash with Ecologics.
- Fixed "Apply to Modded Mobs" option not changing baby mob textures.

## [1.8.1] - 2026-10-26

### Fixed

- Fixed adult rabbits' heads being tilted upward instead of following their line of sight (MC-306682).

## [1.8.0] - 2026-10-24

### Added

- Added baby textures for modded mob variants from Environmental, Autumnity, No Man's Land, Nature's Spirit,
  Neapolitan, Quark, and Nirvana (wolves, cats, foxes, bees, goats, donkeys, turtles, husks, rabbits and villager
  types), plus new adult rabbit textures for some modded rabbit variants.

### Fixed

- Mobs without a matching baby texture now fall back to the old baby model instead.

## [1.7.2] - 2026-10-24

### Fixed

- Fixed crash when rendering baby mobs on 1.20.1 without Vanilla Backport installed.

## [1.7.1] - 2026-10-19

### Fixed

- Actually fixed baby Armadillo texture on 1.20.

## [1.7.0] - 2026-10-18

### Fixed

- Fixed baby Armadillo texture.
- Fixed baby zombie horse texture with Vanilla Backport.
- Updated to most recent Vanilla Backport version.

## [1.6.3] - 2026-10-12

### Fixed

- Fixed hand swing when spawning baby dolphins.

## [1.6.2] - 2026-10-11

### Added

- Added baby squid, glow squid, and dolphin variant textures with No Man's Land installed.

## [1.6.1] - 2026-10-11

### Fixed

- Fixed further issues with Upgrade Aquatic.

## [1.6.0] - 2026-10-03

### Fixed

- Fixed baby wolf models with Let Sleeping Dogs Lie.
- Fixed baby walk speeds being too fast.
- Fixed baby strider bodies separating from their legs when hit.
- Adjusted all baby animations to closer match 26.1.

## [1.5.2] - 2026-10-02

### Added

- Added Jade compat for displaying paused mob growth.

## [1.5.1] - 2026-10-01

### Fixed

- Fixed hitbox sizes on 1.20.

## [1.5.0] - 2026-09-29

### Added

- Added a "Mod Compatibility" config category.
- Added an "Apply to Modded Mobs" option (off by default).
- Added a model blacklist config option for making specific mobs use their original models.

### Changed

- Mobs from other mods no longer get the new models by default.
- Zoglins now follow the Baby Hoglin Model option.
- Skeleton and zombie horses now follow the Baby Horse Model option.

### Fixed

- Fixed modded mobs that reuse vanilla models being given the new baby models, textures and hitboxes.

## [1.4.0] - 2026-09-28

### Added

- Backported copper trumpet note block sounds.
- Backported stone and deepslate Stonecutter recipes.
- Backported pig, cow, chicken and cat sound variants.
- Backported the new rabbit hop and idle head tilt animations.
- Backported new rabbit AI.

### Changed

- Switched to stonecutter for building.
- 1.21 and 1.20 are now in parity.

### Fixed

- Fixed baby Villager being tiny on 1.20.

## [1.3.2] - 2026-09-14

### Fixed

- Fixed rare service loading crash.

## [1.3.1] - 2026-08-14

### Fixed

- Fixed missing Golden Dandelion loot table.

## [1.3.0] - 2026-07-28

### Fixed

- Fixed baby Sheep undercoat.
- Fixed baby Wolf collars.
- Fixed baby Horse markings.

## [1.2.3] - 2026-07-21

### Fixed

- Reverted Rabbit AI changes.
- Fixed baby Sheep aging when eating grass, even after using a Golden Dandelion on them.

## [1.2.2] - 2026-07-17

### Fixed

- Fixed crash on recent versions of NeoForge.

## [1.2.1] - 2026-07-14

### Fixed

- Tweaks to baby humanoid mobs' armor.

## [1.2.0] - 2026-07-14

### Fixed

- Reworked baby humanoid mobs.

## [1.1.1] - 2026-07-13

### Fixed

- Fixed baby Camel clipping while sitting.
- Adjusted baby Camel and Armadillo hitboxes.

## [1.1.0] - 2026-07-13

### Fixed

- Fixed certain mobs not working with the Golden Dandelion.
- Fixed Dolphins not being ageable with raw fish.
- Adjusted baby dolphin and squid hitboxes.

## [1.0.7] - 2026-07-12

### Fixed

- Fixed baby Wolf and baby Fox sitting models.
- Fixed humanoid baby mods using the wrong sized armor.

## [1.0.6] - 2026-06-30

### Fixed

- Fixed Baby Axolotl animations.
- Fixed issues with Ghastlings and Sheep when using Vanilla Backport.

## [1.0.5] - 2026-06-28

### Fixed

- Fixed Baby Villager model.

## [1.0.4] - 2026-06-27

### Added

- Added config options to enable/disable baby dolphins and squids.

## [1.0.3] - 2026-06-27

### Fixed

- Improved mixins for better mod compatibility.

## [1.0.2] - 2026-06-27

### Fixed

- Fixed crash with Upgrade Aquatic.

## [1.0.1] - 2026-06-27

### Fixed

- Fixed baby Polar Bear model.

## [1.0.0] - 2026-06-27

- Initial release.