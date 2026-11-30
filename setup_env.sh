#!/bin/sh
# AT Lab one-time environment setup: hosts entries + CA trust.
# Thin shim: atlab.py setup self-elevates via sudo. Run this ONCE after cloning.
exec python3 "$(dirname "$0")/atlab.py" setup "$@"
