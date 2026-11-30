#!/bin/sh
# AT Lab one-click: fake cloud + bridge + auto-bind daemon + Burp.
# Thin shim: ALL logic lives in atlab.py (one core, every platform).
# Linux: the cloud binds privileged port 443 and asks for sudo when needed,
# so run this from a terminal, not a double-click.
exec python3 "$(dirname "$0")/atlab.py" start "$@"
