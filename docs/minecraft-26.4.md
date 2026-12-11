# Minecraft 26.4 support

Build the Paper plugin using Java 25 (with a Java 21 toolchain available):

```powershell
.\gradlew "-PonlyVersions=26.4" :plug-in:shadowJar
```

The output is `plug-in/build/libs/plug-in-all.jar`. `26.4.0` is also accepted,
and `26.4` is the new `LAST_VERSION`, so the YAML resource-pack CLIs default to it.
The 26.x bridge (`kci-nms26`) serves 26.1.x through 26.4 and still compiles
against Paper API `26.3.build.200-stable`: on December 11, 2026 Paper 26.4 had
only alpha builds. It also compiles unchanged against `26.4.build.64-alpha`.
`scripts/paper-versions.json` lists the 26.4 alpha build for test servers;
`latest` stays 26.3 until Paper marks a 26.4 build stable.

## What changed

- **Version gates.** `MCVersions` has `VERSION26_4`; the bridge's NMS candidate
  and the `onlyVersions` module map accept 26.4.
- **Vanilla registries.** The additions were taken from the vanilla 26.4 server's
  own reports (`--reports`), compared with 26.3, and agree with the Paper API:
  28 materials (calcite, packed ice and snow brick sets, brittle ice, icicle,
  ice crystal, chiseled soulshale, ice ball, the Frostbite spawn egg, the
  "Flurry" music disc) with their stack sizes, 25 blocks, the Frostbite and Ice
  Ball entities, the Ice Caves biome, the Freezing particle and effect, and 59
  sounds. Entries 26.4 removed now end at 26.3: the `item_snowball` particle and
  the `intentionally_empty` sound. No stack size, fuel or cooking recipe changed.
- **Resource packs.** Both generators read a release's pack version from one
  table, `ResourcepackFormat` in `shared-code`, which holds the major and minor
  numbers of each 26.x release's own `version.json` (26.1: 84.0, 26.2: 88.0,
  26.3: 97.1, 26.4: 104.0). `pack_format` is the major; `min_format` and
  `max_format` are the major alone, or `[major, minor]` when the minor is not 0.
  Output for 26.1 to 26.3 is unchanged; 26.4 packs declare 104. Model files need
  no new conversion: the 26.3 `shade_direction_override` form still applies.
- **NBT-API** 2.16.2, the first release that knows 26.4 (`MC26_4`).

## Validation

- Passed 79 tests across shared code, the plugin, the editor, and the YAML
  CLIs (both CLIs and their shaded JARs export a 26.4 pack with format 104).
- Compiled `kci-nms26plus` and `kci-nms26` against Paper API
  `26.4.build.64-alpha`.
- Ran Paper 26.4 build 64 (alpha) on Java 25 with the plugin and a test plugin
  that embeds a YAML pack whose item uses `SNOW_BRICKS`: the pack was imported,
  the resource pack was generated with format 104, the custom item was created
  and read back by id, the custom block was placed and read back, and the new
  materials report their vanilla stack sizes.

Client-side rendering, a full multi-version plugin JAR (which needs BuildTools
output for the older modules) and optional third-party integrations were not
exercised.

## References

- [Minecraft 26.4 release notes](https://www.minecraft.net/en-us/article/minecraft-java-edition-26-4)
- [Paper 26.4 API](https://jd.papermc.io/paper/26.4/)
