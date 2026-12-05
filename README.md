# Lowping

A client-side Fabric mod for Minecraft 26.2 focused on improving perceived responsiveness during fast movement and AOTV gameplay.

## Current features

- **F8 — AOTV performance mode:** temporarily lowers render distance to at most 8 chunks and simulation distance to at most 5 chunks. It never raises either setting above the user's original value. Press F8 again to restore the exact previous values.
- **P — Ping check:** displays the server-reported ping in chat.

## Important limitations

Lowping does **not** reduce actual network round-trip time or make Hypixel process AOTV teleports faster. It does not alter, spoof, or spam packets. Performance mode only reduces client rendering and simulation workload; whether that improves input responsiveness depends on the machine and current settings.

## Development status

This is an early test build. It has not yet been verified in a live Minecraft 26.2 client or on Hypixel.

## Target

- Minecraft Java Edition 26.2
- Fabric Loader 0.20.1
- Fabric API 0.161.0+26.2
- Java 25
- Fabric Loom 1.19-SNAPSHOT

## Build on Windows

1. Install a Java 25 JDK.
2. Clone this repository.
3. Open a terminal in the project folder.
4. Run `gradlew.bat build`.
5. The mod JAR will be in `build/libs/`.
