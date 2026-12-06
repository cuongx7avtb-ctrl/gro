@echo off
setlocal
cd /d "%~dp0"
if not exist server\build\classes mkdir server\build\classes
javac --release 21 -d server\build\classes server\src\main\java\Wire.java server\src\main\java\Main.java server\src\main\java\Accounts.java || exit /b 1
java -cp server\build\classes Main server\server.properties
exit /b %errorlevel%
