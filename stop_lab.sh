#!/bin/sh
# AT Lab stop: kill the lab stack (fake cloud + auto-bind daemon).
# Runs automatically when Burp exits (exit hook inside atlab.py burp),
# so a closed Burp leaves no orphan background processes. Safe to run directly.
exec python3 "$(dirname "$0")/atlab.py" stop "$@"
