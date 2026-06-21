@echo off
set SRC=src
set OUT=bin
if not exist %OUT% mkdir %OUT%
javac -encoding UTF-8 -source 8 -target 8 -d %OUT% %SRC%\modelo\*.java %SRC%\threads\*.java %SRC%\simulacao\*.java %SRC%\Main.java %SRC%\MainSincronizado.java %SRC%\MainComparativo.java %SRC%\StressTest.java
if %ERRORLEVEL% EQU 0 (
    echo Compilacao OK.
) else (
    echo Erro na compilacao.
    exit /b 1
)
