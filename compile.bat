@echo off
if not exist classes mkdir classes
echo Compiling with JDK 21...
"C:\Program Files\Java\jdk-21\bin\javac.exe" -d classes src/core/*.java src/ui/*.java src/TestLogic.java
if %errorlevel% neq 0 (
    echo Compilation Failed!
    pause
    exit /b %errorlevel%
)
echo Compilation Complete.
