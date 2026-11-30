#!/bin/sh
# AT Lab Burp launcher shim: patched classpath via atlab.py burp (foreground; when
# Burp exits, atlab.py stops the rest of the lab stack -- no orphan processes).
# Personal JVM flags go into launch_extra.sh next to this file (gitignored), e.g.:
#   JAVA_EXTRA="-javaagent:your-loader.jar"
LABDIR=$(cd "$(dirname "$0")" && pwd) || exit 1
JAVA_EXTRA=
[ -f "$LABDIR/launch_extra.sh" ] && . "$LABDIR/launch_extra.sh"
export JAVA_EXTRA
exec python3 "$LABDIR/atlab.py" burp "$@"
