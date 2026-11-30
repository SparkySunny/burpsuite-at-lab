@echo off
rem AT Lab one-click: fake cloud + bridge + auto-bind daemon + Burp.
rem Thin shim: ALL logic lives in atlab.py (one core, every platform).
rem All components start HIDDEN; crash output goes to logs\ (diagnose via status.bat).
rem Place this folder inside your Burp Suite install dir (next to burpsuite_pro.jar), then double-click.
python -X utf8 "%~dp0atlab.py" start %* || pause
