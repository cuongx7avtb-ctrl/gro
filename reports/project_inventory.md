# GoiRongClient1 inventory

The supplied project is a compiled Windows Java SE desktop distribution, not a MIDlet or a server source tree. The exhaustive original-file listing (1,954 files with byte lengths) is `file_inventory.txt`. `core_archive.txt` and `desktop_archive.txt` list the application archives, including classes and embedded assets.

| Original path | Files | Contents |
|---|---:|---|
| `GoiRongClient.exe` | 1 | Windows PE with a readable appended ZIP (1,943 ZIP entries); launcher bytecode and resources |
| `lib/` | 59 | Game core, libGDX 1.12.1, LWJGL 3.3.6, desktop natives, audio libraries |
| `jre/` | 153 | Bundled Java SE 23.0.2 runtime, modules, native binaries, configuration and licenses |
| `vdtt/` | 1,740 | Extensionless game data/cache and 5 MP3 files; most common prefixes `ci`, `ca`, `am`, `ms`, `tr`, `mi`. Prefixes alone do not establish semantics. |
| `client_exit.log` | 1 | Previous launcher/session logs, including TCP resets and teardown |

No loose application Java source or class files, JAD, application database, server project, or Maven/Gradle build descriptor was present. Installed Java and javac are 23.0.2; Maven and Gradle were not found. The core contains 416 classes and the appended launcher ZIP contains five. All application class headers inspected are major version 52 (Java 8 bytecode); the supplied runtime is newer. The launcher ZIP has no `Main-Class` manifest entry, but the executable's classes and historical stack trace identify `com.mygdx.game.DesktopLauncher.main`. It initializes LWJGL3 with `gro.AppListener`; libGDX owns the render loop. The launcher archive groups resources under `vdtt`, `sound`, `music`, and `resource` alongside icons.

## Architecture map

- `com.mygdx.game`: desktop bootstrap, LWJGL3 configuration and audio wrappers. `gro.AppListener`: libGDX lifecycle; `DataCenter`: resources, current screen and endpoint state.
- `LoginPCScreen`, `vdtt_cp`: credential UI and login request. `vdtt_e`: initial server-list fetch and fallback. `vdtt_cs`: server UI. Exact character selection/creation flow needs further validation.
- `GameSrc`, `MapTemplate`, `Char`, `Mob`, `Npc`, `Skill`, `Item`, `ItemMap`: world presentation and local game models. `Char.c(Message)` consumes server-sent character/profile data, including equipment, inventory, quest progress and social lists. Movement and combat have client-side presentation and separate network updates (`Session`). Shop, quest, chat and synchronization handlers have not all been mapped; the client is not evidence of the authoritative server rules for those mechanics.
- `Session`, `mSocket`, `RSendTypeClient`, `RSendMessage`, `TRecvMessage`, `Reader`, `Writer`, `Message` and `Controller`: connection and protocol. `core.listener`: application integration interfaces. `javazoom` and `vn`: bundled library/support packages, not the game server.

## Decompilation

`workspace/extracted/core/` preserves extracted bytecode; `workspace/extracted/desktop/` contains launcher bytecode and manifest only (embedded assets are listed but not duplicated). Original files were not overwritten or launched. CFR 0.152 produced 413 core Java files; nested classes can be emitted inside enclosing files. `workspace/decompiled/summary.txt` records structuring errors in `Controller`, `Char`, `LoginPCScreen`, `Mob` and obfuscated UI classes. Initial external-class warnings refer to dependencies supplied separately in `lib/`. Vineflower 1.11.1 recovered `Controller` and `LoginPCScreen` into `workspace/vineflower/`. Bytecode for cross-checking is `workspace/extracted/network-bytecode.txt`. Decompiled sources are reference material, not a rebuild of the original game.

Original SHA-256:
- `lib/core-1.0.jar`: `7E9F4F9521624466E139F4DCF25E1235498C8E20FFC30A5A5B1756A210EDBA97`
- `GoiRongClient.exe`: `0ADCE0477B6B734C27F11C53C19C614C4AF9BFB7CCA1A4BD02AD6F6B38B9FC06`
