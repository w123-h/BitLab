@echo off
set HOME=%USERPROFILE%
start "" "%LOCALAPPDATA%\Android\Sdk\emulator\emulator.exe" -avd Pixel_Light -gpu swiftshader -no-snapshot-load
