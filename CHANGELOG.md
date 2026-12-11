# Changelog

What each release changed, for players. Newest first. Downloads are on [GitHub](https://github.com/DebZakari/Vultrum/releases) and [Modrinth](https://modrinth.com/mod/vultrum).

## 0.1.0-alpha.12 (2026-12-12)

- Added support for **Minecraft 26.4**: this is now the main build, made for Sodium 0.9.4, Fabric API 0.169.3+26.4 and Fabric Loader 0.20.1, and it needs Minecraft 26.4 exactly. For Minecraft 26.3, use 0.1.0-alpha.11.
- **GPU terrain occlusion culling now works under Iris** on the Vulkan backend, as it already did under Vitrail, and the cull turns itself off instead of risking a crash when its setup fails. In tests on the RTX 3090 with Iris 1.12.3 and Complementary Unbound r5.10 it gave about 30% more FPS in dark forest at render distance 32, with GPU terrain time roughly halved. Shadow culling still requires Vitrail; a 26.4 build of Vultrum's Vitrail is available from the fork.
- Checked on the RTX 3090 with Sodium 0.9.4+mc26.4, Fabric API 0.169.3+26.4, Iris 1.12.3+mc26.4 and Complementary Unbound r5.10 at render distances 16 and 32, and with the 26.4 Vitrail build at render distance 8. The published performance charts still describe alpha.5.

## 0.1.0-alpha.11 (2026-12-12)

- Added **GPU terrain occlusion culling under Iris** on the Vulkan backend. With a shader pack running through Iris 1.12.3, terrain hidden behind other terrain is no longer drawn, as it already was under Vitrail. In tests on the RTX 3090 with Complementary Unbound r5.10 it raised FPS by about 26-34% in dense jungle and dark forest at render distance 16, and by about 33-70% at render distance 32. Open scenes where little is hidden are unchanged, and the cull still turns itself off on any failure. Shadow culling still requires Vitrail.
- This needs the Vulkan graphics backend (on Minecraft 26.3, select Vulkan in the graphics settings; the default is OpenGL) and Sodium 0.9.3 or later: Iris 1.12.3 does not work with the earlier 0.9.3 beta builds. Checked on the RTX 3090 with Iris 1.12.3, Complementary Unbound r5.10, Sodium 0.9.3 and Fabric API 0.163.0+26.3. For Minecraft 26.4, use 0.1.0-alpha.12.

## 0.1.0-alpha.10 (2026-11-13)

- Added **Display Shadow Limit** on Vultrum's Culling page in Sodium's video settings, **on by default**. With a shader pack that keeps entity shadows to a shorter distance than terrain shadows, item and block displays past that distance now leave the shadow map, as other entities already do. In a test with rows of displays past that distance it gave about 18% more FPS and a 25% better 1% low, and shadows looked the same. Text displays are not affected, and packs without a shorter entity shadow distance are unchanged.
- Added **EMF Shadow Frame Skip** in the Compatibility group on the same page, **off by default**. It lets Entity Model Features reuse a mob's last pose in Vitrail's shadow map instead of animating it a second time each frame, as EMF already does under Iris. In a test with 260 animated mobs in view it gave about 6% more FPS. With Vultrum's build of Vitrail 0.13.0-beta.vultrum.6, mobs in view already reuse their pose there, so the setting then helps only with mobs out of view. It needs Entity Model Features 3.3.12 or a later 3.3 version, with Iris absent.

Both settings take effect after a restart. Checked on the RTX 3090 with Sodium 0.9.3-beta.4, Fabric API 0.165.2+26.3, Vultrum's build of Vitrail 0.13.0-beta.vultrum.6 and a full mod setup. The published performance charts still describe alpha.5.

## 0.1.0-alpha.9 (2026-10-22)

- Faster Punchy Hands now supports Punchy 2.8g as well as 2.8f-hotfix. Settings and defaults are unchanged.

This is a compatibility update. The published performance charts still describe alpha.5.

## 0.1.0-alpha.8 (2026-10-19)

- Fixed cached player-head icons retaining textures from before a resource-pack reload. This could cause a Vulkan device-loss crash when switching shaders off and back on.

Settings and defaults are unchanged. Checked on the RTX 3090 with the full Fresh Animations setup, resource-pack reloads, shader switching and world rejoin. The published performance charts still describe alpha.5.

## 0.1.0-alpha.7 (2026-10-19)

- Added **Faster Punchy Hands** in the Compatibility group on Vultrum's Culling page in Sodium's video settings. It reduces repeated shader compatibility checks when using Punchy 2.8f-hotfix with Vitrail, without skipping hand animations.
- The option is **off by default** and takes effect after a restart. It stays inactive with Iris, other Punchy versions, or an unsupported Vitrail version.

Checked on the RTX 3090 with Fresh Animations enabled, including held items, swings, resource-pack reload, world rejoin and mod compatibility. The FPS benefit depends on the scene and mod setup. The published performance charts still describe alpha.5.

Known issue in the tested full mod setup: switching shaders off and back on caused a Vulkan device-loss crash with this option both enabled and disabled. This release does not fix that shader-switching issue.

## 0.1.0-alpha.6 (2026-10-16)

- Reworked coordination of terrain reloads and chunk unloading, preserving the existing loading settings and budgets.
- Checked compatibility with Sodium 0.9.3-beta.1 and Fabric API 0.163.0+26.3.
- Added a [reproducible setup for testing on other GPUs](https://github.com/DebZakari/Vultrum/blob/v0.1.0-alpha.6/bench/TESTING.md), with fixed shader settings and correctness checks before performance testing.

This is a maintenance and compatibility update. Settings and defaults are unchanged. Reloads, shader switching, dimension changes, window changes and rejoining passed across all four combinations of Spread Terrain Reloads and Spread Chunk Unloads. Checked on the RTX 3090; other GPUs remain untested. The published performance charts still describe alpha.5.

## 0.1.0-alpha.5 (2026-10-14)

- Vultrum's culling now works with Vitrail 0.13. With Vitrail 0.13 installed, earlier versions greyed out the Culling settings and left the culling off.

This is a compatibility update. Settings and defaults are unchanged. Checked on the RTX 3090 with Vitrail 0.13.0-beta; other GPUs remain untested.

## 0.1.0-alpha.4 (2026-10-13)

- Improved recovery from GPU Occlusion Culling failures, preserving terrain and transparent blocks before falling back to ordinary drawing for the rest of the session.
- Improved cleanup when culling initialization fails or the game closes. The log now reports whether culling is active and explains why it fell back.

This is a stability update. Settings and defaults are unchanged. Checked on the RTX 3090; other GPUs remain untested.

## 0.1.0-alpha.3 (2026-10-13)

- Added **Spread Terrain Reloads** to the Loading page, enabled by default. It spreads already-loaded terrain registration across frames after F3+A or a render distance change, reducing reload freezes.
- Terrain reappears over several frames during the reload. New chunk arrivals are handled immediately as before. The setting can be turned off and takes effect after a restart.

On the RTX 3090, median peak frames during repeated reloads at 32 chunks fell by 27–47% across three comparisons, with a longer comparison confirming the improvement. Average FPS stayed essentially unchanged. Other GPUs remain untested.

## 0.1.0-alpha.2 (2026-10-12)

- GPU Occlusion Culling now adapts automatically to GPUs with lower compute limits instead of switching off. The fallback was checked on the RTX 3090; AMD and Intel GPUs remain untested.

This is a compatibility update. Performance on the RTX 3090 stayed within the variation between runs.

## 0.1.0-alpha.1 (2026-10-12)

First public release, for Minecraft 26.3 on Fabric. Tested on one PC (Windows 11, RTX 3090), so please report anything odd with your GPU.

- GPU Occlusion Culling for Vitrail shader packs: terrain hidden behind other terrain isn't drawn. On by default, and it turns itself off in open scenes.
- Light-Facing Shadow Faces: only the sides of solid blocks that face the sun or moon go into the shadow map. On by default.
- Skip Sunless Terrain: caves and other terrain sunlight can't reach stay out of the shadow map. Off by default.
- Smoother chunk loading, with or without shaders: Spread Chunk Arrivals, Smaller Terrain Buffers, Spread Chunk Unloads and Background Buffer Cleanup. All on by default.
- Every setting is on Vultrum's two pages in Sodium's video settings. Changes apply after a restart.

Needs Sodium 0.9.3-alpha.1 or later and Fabric API. The culling also needs Minecraft's Graphics API set to Vulkan, and Vitrail.
