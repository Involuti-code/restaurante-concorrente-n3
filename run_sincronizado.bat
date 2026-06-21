@echo off
call compile.bat
if %ERRORLEVEL% NEQ 0 exit /b 1
java -cp bin MainSincronizado
