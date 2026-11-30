@echo off
rem AT Lab one-shot chain status: tells you which link is dead.
rem Rule: this is the ONLY diagnosis entry. Never hunt processes one by one.
python -X utf8 "%~dp0atlab.py" status %*
