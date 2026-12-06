#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
mkdir -p server/build/classes
javac --release 21 -d server/build/classes server/src/main/java/Wire.java server/src/main/java/Main.java server/src/main/java/Accounts.java
exec java -cp server/build/classes Main server/server.properties
