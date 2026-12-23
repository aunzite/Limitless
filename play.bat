@echo off
rem Compiles Limitless and starts it
cd /d "%~dp0"
if not exist "%TEMP%\limitless" mkdir "%TEMP%\limitless"
dir /s /b src\*.java > "%TEMP%\limitless\files.txt"
javac -encoding UTF-8 -d "%TEMP%\limitless" @"%TEMP%\limitless\files.txt" || (pause & exit /b 1)
start "" javaw -cp "%TEMP%\limitless" main.Main
