# Lowping

A client-side Fabric mod for Minecraft 26.2 focused on improving perceived input responsiveness and reducing avoidable client-side delay.

## Scope

Lowping does **not** claim to reduce actual network round-trip time. It focuses on client-side responsiveness, lightweight diagnostics, and safe local feedback. It will not forge, suppress, or manipulate packets to bypass server-side mechanics or anti-cheat.

## Development status

- [x] Initial Fabric project scaffold
- [x] Minecraft 26.2 / Java 25 toolchain configuration
- [ ] First in-game diagnostic feature
- [ ] Responsiveness improvements, measured and tested individually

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
