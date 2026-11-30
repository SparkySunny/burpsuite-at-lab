@echo off
rem AT Lab one-time environment setup: hosts entries + CA trust (self-elevates via UAC).
rem Run this ONCE after cloning, before start_atlab.bat.
python -X utf8 "%~dp0atlab.py" setup %*
