@echo off
setlocal
set ROOT=%~dp0
cd /d "%ROOT%"
set LOCALDIR=%ROOT%workspace\client-local
if not exist "%LOCALDIR%" mkdir "%LOCALDIR%"
if not exist "%LOCALDIR%\lib" xcopy /e /i /y lib "%LOCALDIR%\lib" >nul || exit /b 1
if not exist "%LOCALDIR%\jre" xcopy /e /i /y jre "%LOCALDIR%\jre" >nul || exit /b 1
if not exist "%LOCALDIR%\vdtt" xcopy /e /i /y vdtt "%LOCALDIR%\vdtt" >nul || exit /b 1
if not exist "%LOCALDIR%\client_exit.log" type nul > "%LOCALDIR%\client_exit.log"
if not exist "%LOCALDIR%\shim\classes" mkdir "%LOCALDIR%\shim\classes"
javac --release 8 -d "%LOCALDIR%\shim\classes" "%LOCALDIR%\shim\gro\mSocket.java" || exit /b 1
set CP=%LOCALDIR%\shim\classes
set CP=%CP%;%ROOT%GoiRongClient.exe
for %%j in ("%LOCALDIR%\lib\*.jar") do call set "CP=%%CP%%;%%~fj"
"%LOCALDIR%\jre\bin\javaw.exe" -Xms64m -Xmx1280m -Dfile.encoding=UTF-8 -XX:+UseSerialGC -XX:MinHeapFreeRatio=10 -XX:MaxHeapFreeRatio=30 -Xss512k -XX:ErrorFile=hs_err_jvm.log -XX:+ShowCodeDetailsInExceptionMessages -cp "%CP%" com.mygdx.game.DesktopLauncher
exit /b %errorlevel%
