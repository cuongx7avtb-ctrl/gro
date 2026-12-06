# GoiRong local startup server

This Java server implements only the verified startup exchange. It listens on IPv4 loopback, recognizes the original client's identity and client-type packets, sends a diagnostic UI notice, and closes the connection. This is not a playable private server. It does not read login credentials, authenticate, enter the world, or persist player data.

## Run

Use a JDK 21 or newer (tested on 23). From the project root, run `start-server.bat` on Windows or `sh start-server.sh` on Linux. The scripts compile with `javac` and launch `Main`; there are no server runtime dependencies. Change `port` in `server/server.properties` if needed (default 2907). The client is unmodified; **do not use actual account credentials** for compatibility work.

## Test on Windows (PowerShell, from the project root)

```powershell
New-Item -ItemType Directory -Force server/build/classes | Out-Null
javac --release 21 -cp 'lib/*' -d server/build/classes server/src/main/java/Wire.java server/src/main/java/Main.java server/src/test/java/StartupTest.java
if ($LASTEXITCODE -eq 0) { java -cp 'server/build/classes;lib/*' StartupTest }
```

The harness uses the supplied `gro.Message`, `gro.Reader`, and `gro.mSocket` over localhost. It does not run game UI or simulate actual login. See `reports/network_protocol.md` for verified fields and unresolved packet schemas. For the next stage, obtain known-good initial login/world fixtures from an authorized environment or matching server source; derive initialization order and nested profile/resource payloads before adding accounts or database tables. A future GUI test needs an isolated endpoint override for both the game connection and remote server/asset discovery; changing the constructor default alone does not accomplish that.
