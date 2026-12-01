@echo off
rem AT Lab one-shot chain status: tells you which link is dead.
rem Rule: this is the ONLY diagnosis entry. Never hunt processes one by one.
rem || pause keeps a double-clicked console open when the chain is dead (exit 1)
rem -- the diagnosis is exactly what the user needs to read then.
python -X utf8 "%~dp0atlab.py" status %* || pause
