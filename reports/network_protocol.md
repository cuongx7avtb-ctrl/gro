# Network protocol: observed client behavior

IDs below are signed bytes. `C→S` and `S→C` denote direction. Evidence is static unless marked tested. The packet index in `dispatcher_index.tsv` lists non-default bytecode switch branches for the main inbound dispatcher and direct session receiver; it is not a complete specification of the nested command families.

## Endpoints and framing

`DataCenter` initializes `180.93.42.30:2907`, but `vdtt_e` loads a server list from `URL_SERVER_ASSET` or falls back to `AppListener.q`; `DataCenter.a(Server)` can overwrite both fields and save the selection as `arr_server`. `DataCenter.f()` passes them to `Session.connect`. `mSocket` uses TCP, 30s connect timeout, TCP keepalive, no-delay, and 90s read timeout. `RWaitTimeOut` also applies a 20s connection-state watchdog. `TRecvMessage` closes on receive failure. No application heartbeat has been verified; TCP keepalive is not an application heartbeat.

`Message.read()` emits `i8 id | u16be length | payload` for ordinary packets, and may try zlib when payload exceeds 99 bytes. The short compression envelope is `i8 -80 | i8 innerId | u16be size | zlib`; the long envelope is `i8 -128 | i8 innerId | i32be size | zlib`. These C→S forms were tested with original bytecode. `Session.a(Reader,boolean)` also reads a server→client `-79` batch (`i16be count | i16be size | zlib`, recursively parsed frames); that path is not implemented by the server. Some IDs are fixed-width instead of length-prefixed. No cryptographic transform was found in `Message.read`, `RSendMessage.run`, or the session frame reader. This does not establish the purpose of individual payload tokens.

Byte/short/int/long use big-endian Java data streams. The game string format (`Reader/Writer.readUTF/writeUTF`) is a one-byte character count followed by character-table indices (`vdtt_dd.m`), or a zero marker followed by Java `DataInput/DataOutput` modified UTF, including its two-byte byte-length. Blobs (`Message.write(byte[])`, `Reader.read()`) are `i32be byte count | bytes`. Counts and integers are signed where client uses the signed Java reads.

## Startup and login

| ID / sub-ID | Dir. | Purpose and fields in order | Evidence / confidence |
|---|---|---|---|
| `-127` | C→S | Startup identity: game string `AppListener.b`, blob containing UTF-8 path bytes | `Session.a(Session,String)`, queues at index 0; high, framing tested; content not recorded by server |
| `-113` | C→S | Client type: `i8 m, i8 t, i16 n, i16 o, i8 p, i8 mConfig.b(2), i8 r` | `RSendTypeClient.run`; high for layout, individual field semantics not fully established; framing tested |
| `-113` | S→C | Voice configuration: `i16 portServerRecv, i16 portServerSend, game string ipServerMic, blob passed to AppEventListener` | `Controller.a(Message)`, bytecode offset 1116; high for layout, blob semantics UNKNOWN |
| `-110` | S→C | UI notice, one game string | `Controller.a` offset 1171 → `MainScreen.b(String)`; high, original `Message` parser tested, GUI not tested |
| `-123/-127` | C→S | Desktop login: `i8 sub=-127`, game string username, game string password, `i32 ver1`, game string from `Binary.randomz`, boolean screen flag | `vdtt_cp.run`, `Message.c`, `Message.k`; high for layout; token and flag semantics and required validation UNKNOWN |
| `-123/-121` | C→S | Link request: `i8 sub=-121` | `LoginPCScreen`, `Message.c`; high |
| `-123/-121` | S→C | `i8 sub=-121`, game string passed to `AppListener.openExternal` | `Controller.d`; high |
| `-123/-126` | C→S | Reset request, `i8 sub=-126` | `DataCenter.g`; high |
| `-123/-126` | S→C | Switches to the screen returned by `LoginPCScreen.v()`; only sub-ID consumed by this case | `Controller.d`; high for behavior, full session context UNKNOWN |
| `-122/-128` | S→C | Delegated to `Controller.g`; full initialization payload and prerequisites UNKNOWN | `Controller.f`; high for routing only |
| `-122/-127` | S→C | Full profile, not a character list: starts with game string username, `i32 entity ID`, game string name, six `i8` appearance/class values, `i32 an`, `i16 PK value`, four `i32` HP/MP values, `i64 exp`, then currencies, quest fields and nested inventories/social state | `Controller.f` → `Char.c` → `GameSrc.A`; high for prefix, full payload and initialization prerequisites not verified |
| `-86` | S→C | Clear queue, disconnect and return to login-associated screen; no payload read | `Session.a(Reader,boolean)`; high |

## Fixed-size client frames

These sizes exclude the command byte and use no length header. Direct `Session` writers establish high confidence for sizes; gameplay tests have not been run.

| C→S ID | Fields | Evidence / interpretation |
|---|---|---|
| `125`, `124`, `-82`, `-83`, `61` | `i8 value` | `Session.a/b/c/d/e(int)`; individual gameplay semantics UNKNOWN |
| `123`, `-84` | `u8 region, u8 x % 255, u8 y % 255` | `Session.a/b(short,short)`; packed coordinates use `region=(y/255)*ceil(maxX/255)+x/255`; inbound forms include a leading `i32 entityId` |
| `-65`, `-64` | two `i8` values | `Session.a/b(int,int)`; short combat variants |
| `-60`, `-87` | `i8, i16` | `Session.a/b(int,int)`; extended combat variants |
| `-81`, `20` | `i8, i32` | `Session.c/d(int,int)`; inbound `20` reads `i32`, `i16`, `i32` for a character skill action |

Unverified IDs in the index are UNKNOWN at the field level. Do not treat index output or decompiled switch labels alone as evidence of a complete packet schema or authentic login. No live traffic was captured and no third-party service was contacted.
