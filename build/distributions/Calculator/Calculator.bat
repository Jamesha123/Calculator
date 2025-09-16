@echo off
title Calculator
echo Starting Calculator...
"%~dp0bin\java.exe" -jar "%~dp0calculator-1.0.jar"
if errorlevel 1 (
    echo.
    echo Calculator encountered an error.
    pause
)