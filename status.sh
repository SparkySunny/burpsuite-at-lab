#!/bin/sh
# AT Lab one-shot chain status: tells you which link is dead.
# Rule: this is the ONLY diagnosis entry. Never hunt processes one by one.
exec python3 "$(dirname "$0")/atlab.py" status "$@"
