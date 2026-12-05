# Lowping

A client-side Fabric mod for Minecraft 26.2 focused on improving perceived input responsiveness and reducing avoidable client-side delay.

## Scope

Lowping does **not** claim to reduce the actual network round-trip time to a server. It will focus on client-side responsiveness, lightweight diagnostics, and safe local feedback. It will not forge, suppress, or manipulate packets to bypass server-side mechanics or anti-cheat.

## Development status

Initial project setup. Features will be added and tested incrementally.

## Target

- Minecraft Java Edition 26.2
- Fabric Loader
- Fabric API
- Java 25 (Minecraft 26.1+ toolchain)

## Build

This repository is being set up with Fabric Loom. Once the Gradle wrapper is added, build with `./gradlew build` (Windows: `gradlew.bat build`).
