@echo off
rem AT Lab Burp launcher shim: patched classpath via atlab.py burp (foreground; when
rem Burp exits, atlab.py stops the rest of the lab stack -- no orphan processes).
rem Personal JVM flags go into launch_extra.bat next to this file (gitignored), e.g.:
rem   set JAVA_EXTRA=-javaagent:your-loader.jar
set JAVA_EXTRA=
if exist "%~dp0launch_extra.bat" call "%~dp0launch_extra.bat"
python -X utf8 "%~dp0atlab.py" burp %*
