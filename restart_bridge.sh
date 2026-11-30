#!/bin/sh
# AT Lab bridge restart: REAL kill by port + verified restart.
# Use this instead of manual kill/start -- "thought I restarted" is the #1 failure source.
exec python3 "$(dirname "$0")/atlab.py" restart "$@"
