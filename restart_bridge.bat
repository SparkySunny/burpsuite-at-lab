@echo off
rem AT Lab bridge restart: REAL kill by port + verified restart.
rem Use this instead of manual taskkill/start -- "thought I restarted" is the #1 failure source.
rem || pause keeps a double-clicked console open on the FAIL paths (exit 1).
python -X utf8 "%~dp0atlab.py" restart %* || pause
