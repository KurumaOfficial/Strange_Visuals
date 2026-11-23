# LinkenVisuals Tools

Small local helper scripts for building, installing, launch checks, logs, mixins, configs, and media detection.

Run from the project root:

```powershell
powershell -ExecutionPolicy Bypass -File tools\build-and-install.ps1 -KillMinecraft
powershell -ExecutionPolicy Bypass -File tools\analyze-logs.ps1
powershell -ExecutionPolicy Bypass -File tools\check-mixins.ps1
powershell -ExecutionPolicy Bypass -File tools\media-probe.ps1
powershell -ExecutionPolicy Bypass -File tools\smoke-run-client.ps1 -Seconds 45
powershell -ExecutionPolicy Bypass -File tools\show-config.ps1
```

## Scripts

- `build-and-install.ps1` builds the obfuscated jar and copies it to the Minecraft mods folder.
- `analyze-logs.ps1` prints the newest useful crash/log errors.
- `check-mixins.ps1` checks mixin declarations against source files and catches risky public static mixin helpers.
- `media-probe.ps1` shows the media window titles that DynamicIsland can detect.
- `smoke-run-client.ps1` launches `runClient` for a short time, stops it, then analyzes logs.
- `show-config.ps1` prints useful values from the active `.linken` config.

All scripts have overridable parameters. Use `Get-Help .\tools\<script>.ps1 -Detailed` to inspect them.

`verify-stroke-batch.ps1` uses Java 21 and the cached Windows LWJGL 3.3.3 jars to
compare the old rounded-rectangle shader with batched icon strokes in a hidden
OpenGL window. It requires exact RGBA equality across 640 rotated, overlapping,
translucent strokes. Run after Gradle has resolved the game dependencies:

```powershell
.\tools\verify-stroke-batch.ps1 -Java 'C:/Program Files/Java/jdk-21.0.5+11/bin/java.exe'
```

This checks shader output and draw-call reduction, not Minecraft frame rate or
the full GUI integration.
