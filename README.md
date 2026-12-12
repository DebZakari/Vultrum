<p align="center">
  <img src="docs/images/logo.svg" width="112" alt="">
</p>

<h1 align="center">Vultrum</h1>

<p align="center">
  More FPS with shader packs and smoother chunk loading for Minecraft 26.4 on Vulkan.<br>
  For Minecraft 26.3, use 0.1.0-alpha.11.<br>
  A Sodium add-on for Fabric.
</p>

<p align="center">
  <a href="https://github.com/DebZakari/Vultrum/releases">GitHub</a> ·
  <a href="https://modrinth.com/mod/vultrum">Modrinth</a> ·
  <a href="CHANGELOG.md">Changelog</a> ·
  <a href="#install">Install</a> ·
  <a href="#settings">Settings</a> ·
  <a href="#compatibility">Compatibility</a> ·
  <a href="https://github.com/DebZakari/Vultrum/issues">Report a bug</a>
</p>

<p align="center">
  <img src="docs/images/hero.webp" alt="The same view without Vultrum on the left and with it on the right, with a divider sweeping across. Dark forest 272 to 354 FPS (+30%); Snowy peaks 264 to 299 FPS (+13%); Savanna hillside 332 to 376 FPS (+13%). Both sides look the same.">
  <br>
  <sub>Left without Vultrum, right with it. Measured with Alpha.5 and custom Vitrail .1; full setup below.</sub>
</p>

> [!NOTE]
> Vultrum is in alpha. Version 0.1.0-alpha.12 has been tested on one PC: Windows 11, an NVIDIA RTX 3090 and a Ryzen 5 5600X. If something breaks or looks wrong, please [open an issue](https://github.com/DebZakari/Vultrum/issues) and say which GPU you have.

## What it does

Minecraft 26.4 can draw with Vulkan instead of OpenGL. Vultrum adds two things on top of Sodium there.

**With a Vitrail shader pack**, it works out on the GPU, every frame, which terrain is hidden behind hills, trees and buildings, and skips drawing it. It also leaves block faces out of the shadow map when they can't change a shadow. Dense scenes gain the most: 30% more FPS in a dark forest at render distance 32. Terrain and shadows look the same.

**With or without shaders**, it smooths out chunk loading. Sodium does some of its loading work in bursts: a pile of new chunks from the server, the chunks that leave your view, the cleanup after Java's garbage collector runs. Vultrum spreads that work over several frames, so flying into new terrain stutters less. Alpha.3 also spreads already-loaded terrain registration across frames after F3+A or a render distance change, reducing reload freezes.

Most features are on by default and can be turned off in Sodium's video settings. Skip Sunless Terrain, Faster Punchy Hands and EMF Shadow Frame Skip are off by default.

Inspired by [Nvidium](https://github.com/MCRcortex/nvidium) and [Vercidium's voxel optimisation work](https://vercidium.com/blog/voxel-world-optimisations/).

## Performance

In alpha.3, median peak frames during repeated terrain reloads at 32 chunks were 27–47% shorter across three comparisons on the RTX 3090. A longer comparison confirmed the improvement. Average FPS stayed essentially unchanged; the change reduces reload freezes. The FPS charts and flight results below were measured with alpha.5.

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/fps-dark.svg">
  <img src="docs/images/fps-light.svg" alt="Bar chart of average FPS with shaders at 32 chunks, without and with Vultrum. Dark forest 272 to 354 (+30%); Snowy peaks 264 to 299 (+13%); Savanna hillside 332 to 376 (+13%); Jungle 311 to 347 (+12%); Savanna valley 299 to 331 (+11%); Village 390 to 424 (+9%); High in the sky 270 to 275 (+2%).">
</picture>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/flight-dark.svg">
  <img src="docs/images/flight-light.svg" alt="Bar chart of 1% low FPS while flying into new terrain, without and with Vultrum. Jungle at 32 chunks 87 to 107 (+24%); Dark forest at 32 chunks 88 to 104 (+17%); Jungle at 16 chunks 170 to 177 (+4%); Dark forest at 16 chunks 152 to 168 (+11%).">
</picture>

Complementary Unbound through Vitrail, 1920×1080 fullscreen, RTX 3090 and Ryzen 5 5600X, measured with Vultrum 0.1.0-alpha.5 and Vitrail 0.13.0-beta.vultrum.1. "Without Vultrum" is the same game with all of Vultrum's settings off, which is plain Sodium and Vitrail. Every number is the mean of two runs of the benchmark in this repository ([`tools/bench.ps1`](tools/bench.ps1)), after a discarded warm-up. Static scenes wait until terrain finishes building before recording.

These performance results use Sodium 0.9.3-alpha.1 and Fabric API 0.162.0+26.3. The newer dependency versions below were checked for compatibility; their performance has not been compared here.

How much you gain depends on how much of the view is hidden. In a dark forest most of the terrain behind the first trees never gets drawn. High in the sky almost nothing is hidden, so the culling switches itself off and FPS stays where it was. At 16 chunks there's less to hide, and the gains are smaller (0 to 13%).

While flying at 32 chunks, 1% low FPS was 17 to 24% higher with Vultrum. These lows and the longest frames fluctuate between runs.

Vitrail in these runs was [Vultrum's build of Vitrail](https://github.com/DebZakari/vitrail-shaders/releases/tag/0.13.0-beta.vultrum.1). The results apply to that exact build and dependency set.

<details>
<summary>All numbers</summary>

Standing still, 10 seconds per scene:

| Scene | Render distance | FPS without | FPS with | Change | 1% low without | 1% low with |
|---|---:|---:|---:|---:|---:|---:|
| Dark forest | 32 | 272 | 354 | +30% | 229 | 282 |
| Snowy peaks | 32 | 264 | 299 | +13% | 224 | 247 |
| Savanna hillside | 32 | 332 | 376 | +13% | 270 | 297 |
| Jungle | 32 | 311 | 347 | +12% | 257 | 281 |
| Savanna valley | 32 | 299 | 331 | +11% | 245 | 267 |
| Village | 32 | 390 | 424 | +9% | 304 | 329 |
| High in the sky | 32 | 270 | 275 | +2% | 226 | 233 |
| Dark forest | 16 | 323 | 364 | +13% | 266 | 291 |
| Snowy peaks | 16 | 345 | 360 | +4% | 279 | 289 |
| Savanna hillside | 16 | 361 | 390 | +8% | 285 | 303 |
| Jungle | 16 | 322 | 348 | +8% | 262 | 282 |
| Savanna valley | 16 | 340 | 359 | +6% | 258 | 272 |
| Village | 16 | 408 | 427 | +5% | 320 | 319 |
| High in the sky | 16 | 388 | 387 | 0% | 303 | 307 |

Flying straight ahead at 30 blocks a second for 10 seconds, into terrain the game hasn't loaded yet:

| Flight | Render distance | FPS without | FPS with | 1% low without | 1% low with | 0.1% low without | 0.1% low with | Longest frame without | Longest frame with |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Jungle | 32 | 231 | 241 | 87 | 107 | 73 | 85 | 14.7 ms | 12.7 ms |
| Dark forest | 32 | 195 | 210 | 88 | 104 | 66 | 87 | 16.5 ms | 13.4 ms |
| Jungle | 16 | 326 | 334 | 170 | 177 | 140 | 152 | 8.1 ms | 6.9 ms |
| Dark forest | 16 | 292 | 302 | 152 | 168 | 95 | 136 | 17.2 ms | 8.5 ms |

</details>

## Install

You need a Fabric instance for Minecraft 26.4 on Java 25, with these mods:

| Mod | Version | |
|---|---|---|
| [Sodium](https://modrinth.com/mod/sodium) | 0.9.4+mc26.4 | required |
| [Fabric API](https://modrinth.com/mod/fabric-api) | 0.169.3+26.4 or later | required by Sodium |
| [Vitrail Shaders](https://modrinth.com/mod/vitrail-shaders) | 0.12 or 0.13 | optional, for shader packs on Vulkan and for Vultrum's shadow culling |
| Vultrum | 0.1.0-alpha.12 | from [GitHub Releases](https://github.com/DebZakari/Vultrum/releases) or [Modrinth](https://modrinth.com/mod/vultrum) |

Fabric Loader 0.20.1 or later.

This build is for Minecraft 26.4 and Sodium 0.9.4. For Minecraft 26.3 with Sodium 0.9.3, use 0.1.0-alpha.11 instead.

<a id="vitrail"></a>For shader packs you can use Vitrail from Modrinth, or [Vultrum's build of Vitrail](https://github.com/DebZakari/vitrail-shaders/releases/tag/0.13.0-beta.vultrum.8) on Minecraft 26.3, or [build `.9`](https://github.com/DebZakari/vitrail-shaders/releases/tag/0.13.0-beta.vultrum.9) on Minecraft 26.4. It's the build Vultrum is tested with: Vitrail 0.13.0-beta, plus faster drawing of mobs and chests, fixes for mipmapped shader targets and missing or flickering glow overlays from Entity Texture Features, support for Wakes Reforged trails with shaders on Minecraft 26.3, terrain drawn in the right place with Sodium 0.9.3-beta.2 or newer, and support for Sodium 0.9.3-beta.5. Build `.8` also fixes clear glass casting solid shadows with Complementary's Very Low shadows. Build `.9` adds Minecraft 26.4 support. If you use Sleep Trails on Minecraft 26.3, update it to [Alpha 9](https://github.com/DebZakari/Sleep-Trails/releases/tag/v0.1.0-alpha.9) for star trails with this build. Since 0.13.0-beta.vultrum.6, on Minecraft 26.3 the shadows of mobs and displays in view reuse what was already drawn for the picture: in a field of mobs with Entity Model Features and Fresh Animations under Complementary it gave about 26% more FPS, and about 20% in a field of item and block displays. It replaces Vitrail in your `mods` folder. If something goes wrong with it, report it on [Vultrum's issues](https://github.com/DebZakari/Vultrum/issues), not Vitrail's.

Which Vitrail works depends on your Sodium version:

| Sodium | Vitrail 0.13.0-beta from Modrinth | Vultrum's build of Vitrail |
|---|---|---|
| 0.9.3-alpha.1 to beta.1 | works | any build |
| 0.9.3-beta.2 to beta.4 | starts, but terrain and its shadows are drawn up to a block out of place and slide as you move | 0.13.0-beta.vultrum.5 or newer |
| 0.9.3-beta.5 | the game crashes when you join a world | 0.13.0-beta.vultrum.7 or newer |
| 0.9.4 on Minecraft 26.4 | no build for Minecraft 26.4 | 0.13.0-beta.vultrum.9 |

What each Vultrum release was checked with:

- Alpha.6: Sodium 0.9.3-beta.1, Fabric API 0.163.0+26.3 and Vitrail 0.13, on the RTX 3090 with the existing 32-mod setup, including terrain reloads, shader switching, dimension changes, window changes and rejoining. Alpha.5 also supports these versions.
- Alpha.9: Sodium 0.9.3-beta.3 and Vultrum's build of Vitrail 0.13.0-beta.vultrum.5, on the same setup. The world loads, terrain completes, mobs and chests draw in place, and both settings pages open.
- Alpha.10: Sodium 0.9.3-beta.4, Fabric API 0.165.2+26.3 and Vultrum's build of Vitrail 0.13.0-beta.vultrum.6, in a full mod setup. Then Sodium 0.9.3-beta.5, Fabric API 0.166.2+26.3 and Vultrum's build of Vitrail 0.13.0-beta.vultrum.7, in the same setup with its mods updated. That build was also checked with Sodium 0.9.3-beta.4.

Vitrail build `.8` was checked separately with Sodium beta.5 for glass, water, resource reloads and rejoining, and with Vultrum Alpha.10 and Sleep Trails Alpha 8 under Complementary Unbound r5.9.3. These were capped correctness checks in a small mod setup.

Vitrail build `.9` was checked on Minecraft 26.4 with Sodium 0.9.4 and Vultrum Alpha.12 under Complementary Unbound r5.10, including the F3 lines and rain with a pack that asks rain to write depth.

What changed in each version is in the [changelog](CHANGELOG.md).

Then switch the game to Vulkan: **Options → Video Settings → Graphics API → Prefer Vulkan (Experimental)**, and restart. The game's default is OpenGL. Vultrum's loading fixes still work there, but its culling doesn't.

## Settings

Vultrum adds two pages to Sodium's video settings, **Culling** and **Loading**. A change is saved right away and applies the next time you start the game. Each setting's tooltip says what it does and what it was measured to do.

**Culling** needs Vitrail and is greyed out without it. The shadow settings work while a shader pack is on. GPU Occlusion Culling needs a pack enabled when the game starts and can keep working if you switch the pack off during play.

| Setting | Default | |
|---|---|---|
| GPU Occlusion Culling | on | Skips terrain hidden behind other terrain. It turns itself off in open scenes, where it would cost more than it saves. |
| Light-Facing Shadow Faces | on | Draws only the sides of solid blocks that face the sun or moon into the shadow map. |
| Skip Sunless Terrain | off | Leaves terrain that sunlight can't reach, such as caves, out of the shadow map. About 1% more FPS. |
| Display Shadow Limit | on | Leaves item and block displays out of the shadow map once they are too far away for the shader pack to keep their shadow. About 18% more FPS in a test with rows of displays past that distance, and shadows looked the same. It only acts on packs that set a shorter shadow distance for entities than for the world. |

GPU Occlusion Culling falls back to ordinary terrain drawing when the device is unsupported or its cull fails. A runtime failure disables it for the rest of the session. The log reports whether the setting was requested, whether it is active, and why it is off. A shader pack must be enabled and its saved launch state readable when the game starts; enabling it later needs a restart.

The **Compatibility** group on the Culling page also offers **Faster Punchy Hands**, off by default. It reduces Punchy's first-person shader-check overhead without skipping hand animations. It needs Punchy 2.8f-hotfix or 2.8g and a supported Vitrail version, with Iris absent. Other versions leave the hook disabled. Changing it takes effect after a restart.

**EMF Shadow Frame Skip**, in the same group and off by default, lets Entity Model Features reuse a mob's last pose in Vitrail's shadow map instead of animating it a second time each frame, as EMF already does under Iris. In a test with 260 animated mobs in view it gave about 6% more FPS, and a view without mobs didn't change. A mob out of view whose shadow falls into view can hold its last pose. With Vultrum's build of Vitrail 0.13.0-beta.vultrum.6 or newer, mobs in view already reuse their pose in the shadow map, so the setting then helps only with mobs out of view. It needs Entity Model Features 3.3.12 or a later 3.3 version and a supported Vitrail version, with Iris absent, and follows EMF's own setting for skipping shadow frames. Changing it takes effect after a restart.

Resource-pack reloads now refresh player-head icons. Alpha.8 fixes the crash reproduced when subsequently switching shaders off and back on in the tested full mod setup.

**Loading** needs only Sodium, and works without shaders.

| Setting | Default | |
|---|---|---|
| Spread Chunk Arrivals | on | Handles at most 1 ms of the server's packets a frame, so a burst of new chunks is spread out. |
| Smaller Terrain Buffers | on | Caps each new terrain buffer at 96 MiB. A bigger one stalled the GPU for up to 5 ms. Uses up to 0.6 GB more video memory when flying fast at 32 chunks. |
| Spread Chunk Unloads | on | Removes about 0.25 ms worth of chunks a frame instead of all of them at once. |
| Spread Terrain Reloads | on | Registers about 2 ms of already-loaded terrain columns a frame after F3+A or a render distance change. Terrain reappears over several frames while the reload completes. |
| Background Buffer Cleanup | on | Moves Sodium's buffer cleanup to its own thread. After a garbage collection it could take up to 33 ms of one frame. |

## Compatibility

Vultrum is client-side. It works in singleplayer and on servers, and the server doesn't need it.

GPU occlusion culling automatically adapts to the GPU's compute limits, including devices without subgroup arithmetic or with 128-thread workgroups. Both compute paths have been checked on the RTX 3090; AMD and Intel hardware remain untested.

The mods below were checked together on Vulkan with Vitrail and Complementary Unbound, with no errors from Vultrum. Checked versions are listed under Install; newer mod releases can change compatibility.

These compatibility checks use default settings. Skip Sunless Terrain additionally passed light-update, reload and shadow-image checks with ScalableLux 0.3.0-alpha.0.6+26.3, Vitrail 0.13.0-beta.vultrum.1 and Complementary Unbound r5.9.3. It remains off by default.

- **Performance mods:** Lithium, FerriteCore, ImmediatelyFast, Entity Culling, More Culling, C2ME, ScalableLux, Distant Horizons, Sodium Extra, Bobby, Dynamic FPS, BadOptimizations, Krypton, Debugify, Particle Core, FastQuit and Language Reload.
- **Other popular mods:** Xaero's Minimap and World Map, JourneyMap, AppleSkin, Zoomify, Mod Menu, YACL, Cloth Config, ViaFabricPlus, LambDynamicLights, Continuity, Entity Model Features, Entity Texture Features, 3D Skin Layers, Not Enough Animations, First-person Model, JEI, Jade, Litematica, Freecam, Mouse Tweaks, Inventory Profiles Next, Controlling, Chat Heads, Shulker Box Tooltip, Wavey Capes, Sound Physics Remastered, Presence Footsteps, BetterF3 and Visuality.

When combining BadOptimizations 2.4.1 with Xaero's Minimap, player head icons can become dots. Set `enable_entity_renderer_caching: false` in `config/badoptimizations.txt` and restart Minecraft to restore the icons. This is a [known BadOptimizations compatibility issue](https://github.com/imthosea/BadOptimizations/issues/145).

Wakes Reforged 1.4.1 wake trails passed shader toggle, resource reload and rejoin checks with Vitrail 0.13.0-beta.vultrum.4 and Complementary Unbound r5.9.3 on Minecraft 26.3. Leave Wakes' render type on `AUTO`.

[Iris 1.12.3 for Fabric](https://modrinth.com/mod/iris/version/fvZhQOqk) can run shader packs on Vulkan. Complementary Unbound r5.10 rendered with Iris and Sodium 0.9.4 on an RTX 3090 in Minecraft 26.4. Vultrum's terrain culling works under Iris on Vulkan; shadow culling still requires Vitrail.

Doesn't work with:

- **Nvidium** and **Reese's Sodium Options.** Both need Sodium 0.9.2, so the game won't start with them and Vultrum. Nvidium is also OpenGL only.
- **Polytone 26.3-6.8.6-alpha with Sodium 0.9.3-beta.5.** This combination crashes when joining a world because Polytone's Sodium hook no longer matches. It is the latest Polytone build available for Fabric 26.3 as checked on 17 November 2026. Leave it out of this combination until a compatible build is available.
- **Iris 1.11.7** requires OpenGL for shader packs.
- **Distant Horizons 3.3.4 with Iris 1.11.7** on Vulkan. This combination selects OpenGL and stops the game with a dialog.
- Other mods that only render with OpenGL.

## FAQ

**Do I need a shader pack?**
No. Without one, the loading fixes still work. The culling only runs under a Vitrail shader pack, because that's where terrain costs the most to draw.

**Will it work on my AMD or Intel GPU?**
It hasn't been tested on them yet. Vultrum uses plain Vulkan features, nothing NVIDIA-only. If you try it, please open an issue and say how it went, good or bad.

**Is it like Nvidium?**
Similar goal. Nvidium needs an NVIDIA GPU and OpenGL. Vultrum runs on Minecraft's Vulkan renderer and isn't tied to one GPU brand.

**Can I put it in a modpack?**
Yes. See the licence below.

## Reporting bugs

Open an issue with:

- what happened, and a screenshot if it's visual (with the place, the time of day and your render distance),
- your GPU and driver version,
- `logs/latest.log` and your mod list.

## Building

`./gradlew build` with JDK 25. The jar ends up in `build/libs/`.

To help test another GPU, use the [reproducible tester setup](bench/TESTING.md). It pins the shader build, pack and settings and saves results locally.

The Modrinth project page is generated from this README by `tools/sync_modrinth_project.py`, with project metadata in `docs/modrinth-project.json`. The **Update Modrinth project page** workflow can audit the stored page, preview a change or apply it. It verifies the saved content and preserves project moderation status and published versions. Benchmark charts are drawn from the recorded series in `tools/readme_charts.py`.

## Licence

Vultrum is licensed under the [GNU LGPL 3.0](LICENSE). You can use it in modpacks and other projects. If you change Vultrum itself and share the result, share your changes under the same licence.
