# Chain Dupe

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1%20%7C%201.21.1-3C8B3C?style=flat-square)
![Loaders](https://img.shields.io/badge/loaders-Forge%20%7C%20NeoForge-DD6B20?style=flat-square)
![Create](https://img.shields.io/badge/Create-6.x-E0A526?style=flat-square)
![Side](https://img.shields.io/badge/side-client%20only-4A5568?style=flat-square)

A small client-side proof of concept for an item duplication bug in Create's chain conveyors. It's a bug demo, and it's the only thing in this repo.

> **Heads up.** Only run this on a world or server you own or run. If you find the bug on someone else's server, tell the owner or the Create devs instead of using it.

## Versions

Each Minecraft version has its own branch and its own release.

| Minecraft | Loader         | Create | Branch            |
|-----------|----------------|--------|-------------------|
| 1.20.1    | Forge 47.4+    | 6.0.8  | `forge-1.20.1`    |
| 1.21.1    | NeoForge 21.1+ | 6.0.11 | `neoforge-1.21.1` |

The mod only runs on the client. The server only needs Create installed.

## Installing

1. Grab the jar for your version from the [releases page](../../releases).
2. Drop it in `mods/` next to Create.
3. Start the game.

## Controls

| Key | Action                                   |
|-----|------------------------------------------|
| `,` | Place the held stack on a chain conveyor |
| `.` | Take the package back off                |

Both are under **Controls → Chain Dupe** if you want to rebind them.

If you aren't looking at a chain conveyor, or your hand is empty, a short message shows up above the hotbar.

## What's going on

Create lets you hang a package on a chain conveyor. The server builds that package from the whole stack in your hand, but it only takes one item out of your hand. The package it stores still holds the full stack, so taking it back gives you more than you put in.

The mod doesn't change any network protocol. It sends Create's own packet at the right moment. If you want to see exactly what goes out, read [`ConveyorInteraction.java`](common/src/main/java/com/steal/chaindupe/client/ConveyorInteraction.java).

## Building

You need JDK 17 for the Forge build and JDK 21 for NeoForge. The Gradle wrapper is included.

```sh
./gradlew build
```

The jars end up in `forge-1.20.1/build/libs/` and `neoforge-1.21.1/build/libs/`.

## Project layout

```
common/            keybinds, the shared send logic and the language file
forge-1.20.1/      Forge entry point, events and metadata
neoforge-1.21.1/   NeoForge entry point, events and metadata
```

Versions live in `gradle.properties`, so bumping Create or the loader only means editing that one file.

## Status

Both targets compile. I haven't run it in a live game yet, so the in-game behaviour is untested.

## Credits

- [Create](https://github.com/Creators-of-Create/Create) and its team, whose chain conveyor code this talks to.
- [ModDevGradle](https://github.com/neoforged/ModDevGradle) for the build setup.

## License

No license has been picked yet.
