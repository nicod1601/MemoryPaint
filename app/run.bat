@echo off
setlocal
cd /d "%~dp0"

if not exist "bin" mkdir "bin"

javac -encoding UTF-8 -d "bin" @compil.list
if errorlevel 1 (
    echo.
    echo La compilation a echoue.
    pause
    exit /b 1
)

java -cp "bin" app.Controleur
if errorlevel 1 (
    echo.
    echo Le lancement de MemoryPaint a echoue.
    pause
    exit /b 1
)