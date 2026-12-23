# Babric HUD

A client-side HUD mod for Minecraft **Beta 1.7.3**, release **1.3.0**. The HUD dims as the light near your character drops. At light level 15, it looks like the unmodified HUD.

- **Brightness:** Soft, Balanced and Atmospheric keep 54%, 32% and 20% of normal brightness in complete darkness. They apply the same multiplier to the whole HUD pass; no special highlight is added to the selected item. With compatible EmberLight versions, a lit torch in your hand counts as local light. Without EmberLight, ordinary game lighting is used. The mod never writes to the world's lighting data.
- **Auto-hide:** after 1–120 seconds of inactivity, the hotbar, health and armor slide off-screen together. Air bubbles stay visible. Selecting a slot, using an item or gaining/losing health brings the bar back. The idle crosshair can shrink a pixel at a time to a dot or a small cross, or stay unchanged.
- **Controls:** open **Mod Menu → Babric HUD → Configure**, or press **Ctrl+Shift+H** in-game. Defaults: Balanced brightness; auto-hide off; idle delay eight seconds. Save writes to `config/babric-hud.properties`.

## Build and install

Use Bash and a JDK (17+). The sources already use Babric intermediary names; an unmodified obfuscated Minecraft JAR is **not** a substitute. Start your legally installed Beta 1.7.3 Babric instance once and look for the loader's mapped `client-intermediary.jar` under its `.fabric/remappedJars` directory, or remap your own client to the Babric intermediary namespace using your modding toolchain.

Set the following environment variables to absolute paths to JARs you supply:

| Variable | Required build input |
| --- | --- |
| `MC_INTER` | Minecraft Beta 1.7.3 client, Babric intermediary namespace |
| `LOADER` | Babric Fabric Loader (tested with `0.15.6-babric.2`) |
| `MIXIN` | Sponge Mixin for that loader (Fabric fork `0.12.5+mixin.0.8.5` works) |
| `LWJGL` | LWJGL 2 core, not the native library archive |
| `MODMENU` | DanyGames2014's **ModMenu Babric 1.1.1**, which provides the legacy `io.github.prospector.modmenu.api` API |

Run `bash build.sh`. The script needs no network, compiles the mod and runs the animation/configuration and light-selection tests. Set `JDK_BIN` if the Java tools are not on your PATH. Copy **`build/babric-hud-1.3.0.jar`** into the instance's `mods/` directory, replacing older HUD versions. No server install is needed. Mod Menu is needed to compile its optional integration, but not to run Babric HUD; StationAPI and EmberLight are also not required at runtime.

The repository contains only mod source, configuration and tests. The UI uses Minecraft's existing HUD textures at runtime. There are no bundled game assets, third-party libraries or custom shaders. The mod code is [MIT licensed](LICENSE).
