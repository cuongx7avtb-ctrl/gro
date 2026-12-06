# Progress log

## Re-verification: Windows startup server

- Clean build of server and test sources with `javac --release 21` into `server/build/verify-classes`: exit 0.
- `StartupTest` using the original JAR on loopback: exit 0. Verified frame variants, malformed input handling, disconnect, and reconnect.
- `start-server.bat` started on `127.0.0.1:2907`. An independent TCP probe sent startup packets `-127` and `-113`, verified the `-110` diagnostic notice, and observed EOF after the response. The launched process was stopped after the test.
- No code fixes were needed. The full game UI, login, gameplay, and persistence were not tested. Evidence: `reports/final-test.log`, `reports/final-launcher.log`, and `reports/final-launcher-probe.log`.


| Date (local) | Completed | Files created / modified | Commands executed | Build result | Errors | Next |
|---|---|---|---|---|---|---|
| 2026-11-26 | Phase 1: project discovery and inventory. Identified a Windows Java SE (libGDX/LWJGL3) desktop distribution, not a MIDlet or server tree. | `reports/project_inventory.md`, `reports/file_inventory.txt`, `reports/core_archive.txt`, `reports/desktop_archive.txt` | Directory scan, `Get-FileHash`, ZIP inspection with Python `zipfile` (no extraction over original files) | n/a (no build) | None. No Maven/Gradle on PATH; JDK 23.0.2 available. | Phase 2: decompile. |
| 2026-11-26 | Phase 2: extracted `lib/core-1.0.jar` and launcher classes into `workspace/extracted/`; decompiled with CFR 0.152 (413 core Java files) and Vineflower 1.11.1 for `Controller`/`LoginPCScreen`. Originals untouched (SHA-256 unchanged). | `workspace/extracted/**`, `workspace/decompiled/**`, `workspace/vineflower/**`, `workspace/extracted/network-bytecode.txt`, `workspace/decompiled/summary.txt` | `curl` tool download, `java -jar cfr`, `javap -p -c`, `jar --create` | n/a (analysis) | CFR could not structure `Controller.a(Message)` and several obfuscated classes; Vineflower recovered the dispatcher. | Phase 3: protocol analysis. |
| 2026-11-26 | Phase 3: traced TCP `Session`/`mSocket`, framing (`i8 id | u16be len`, `-80`/`-128` zlib envelopes, fixed-width game frames), game-string encoding (`vdtt_dd.m` indexed or modified-UTF with `0` marker), default endpoint `180.93.42.30:2907` with server-list override, startup `-127`/`-113`, login `-123/-127`, profile `-122/-127`, disconnect `-86`. | `reports/network_protocol.md`, `reports/dispatcher_index.tsv` (206 non-default inbound branches), `workspace/tools/build_dispatcher_index.py` | `javap` disassembly, decompiled-source cross-checks, Python switch-table parser | n/a (analysis) | First index run failed on a truncated UTF-16 read; regenerated `javap` output as UTF-8 and reran. Nested login/world sub-command payload schemas remain UNKNOWN. | Phase 4-5: server skeleton. |
| 2026-11-26 | Phase 4-5 (Stage A): implemented loopback-only startup server with bounded frame reader, zlib support, strict identity/client-type validation, `-110` diagnostic notice, safe disconnect handling. No credential handling, authentication, or persistence. | `server/src/main/java/Wire.java`, `server/src/main/java/Main.java`, `server/server.properties`, `server/README.md`, `start-server.bat`, `start-server.sh` | `javac --release 21` (JDK 23) | Compiled cleanly, zero warnings shown | None | Phase 7: automated tests. |
| 2026-11-26 | Phase 7: interop test drives original `gro.Message`/`gro.mSocket` against the server on loopback. Covers ordinary/compressed/fixed-width frames, malformed/truncated input rejection, disconnect-before-response, and reconnect; second reconnect uses the original `mSocket` handshake. | `server/src/test/java/StartupTest.java`, `reports/test-output.log`, `reports/test-stderr.log` | `javac -cp 'lib/*'`, `java StartupTest` (exit 0) | PASS (verified twice) | None. First interactive run's exit code was unreadable because the terminal closed; rerun captured output and exit code. | Phase 8: deployment check. |
| 2026-11-26 | Phase 8: Windows launcher compiled and bound to `127.0.0.1:2907`; loopback TCP connection accepted. Linux script provided (not executed here). | `reports/startup-output.log`, `reports/startup-stderr.log` | `start-server.bat` via `cmd /c` with log redirection; test TCP client connect | PASS | None. PowerShell one-liner form of the switch parser was abandoned for a script file (quoting). | Blockers below. |

## Stage status against the plan

- Stage A (network foundation): implemented and tested on loopback only.
- Stage B (login), Stage C (gameplay), Stage D (mechanics), Stage E (persistence): not implemented. The client evidence available covers packet framing and a handful of layouts, but not the server-side request validation, session, world, or persistence rules; proceeding without authorized references would mean guessing protocol payloads.

## Remaining blockers

1. **No authoritative protocol references.** Only the compiled client is available. Packet semantics beyond the startup exchange (for example exact `-122/-127` profile construction, world entry, and nested resource payloads) are UNKNOWN; see `reports/network_protocol.md`.
2. **No access to an authorized matching server or live-capture environment.** Without known-good request/response fixtures, login/world behavior cannot be validated, and reverse-engineering only from the client risks incorrect assumptions.
3. **No client endpoint override is currently implemented.** The default constructor endpoint is `180.93.42.30:2907`, but server/asset discovery also uses `URL_SERVER_ASSET`/`AppListener.q`; changing only the constructor default would not fully redirect the client, and the original executable must not be modified.
4. **No Maven/Gradle installed.** The server uses direct `javac`/`java`; if a build tool is required, install one and add a descriptor.

## Resume instructions

1. Re-run the Phase 7 test (commands in `server/README.md`) to confirm the environment still passes.
2. Provide authorized protocol references or fixtures for login/world entry, or extend the dispatcher index and protocol report from new evidence.
3. Only after the above, extend Stage B with an explicit, user-approved endpoint override strategy and account persistence design.
