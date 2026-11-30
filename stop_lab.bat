@echo off
rem AT Lab stop: kill the lab stack (fake cloud + auto-bind daemon).
rem Runs automatically when Burp exits (exit hook inside atlab.py burp),
rem so a closed Burp leaves no orphan background processes. Safe to double-click.
python -X utf8 "%~dp0atlab.py" stop %*
