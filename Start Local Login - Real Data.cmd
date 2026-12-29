@echo off
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File "%~dp0dev\local-login.ps1" -Populated
if errorlevel 1 pause
