@echo off
setlocal EnableExtensions
chcp 65001 >nul
cd /d "%~dp0"

echo ================================================
echo   PulseVisuals Extended - automatic build
echo ================================================

where java >nul 2>nul
if errorlevel 1 (
  echo [ERROR] Java was not found. Install JDK 21 first:
  echo https://adoptium.net/temurin/releases/?version=21
  pause
  exit /b 1
)

java -version 2>&1 | findstr /C:"21." >nul
if errorlevel 1 (
  echo [WARNING] Java 21 is recommended. Check JAVA_HOME and PATH.
)

set "GRADLE_VERSION=9.2.1"
set "TOOLS_DIR=%LOCALAPPDATA%\PulseVisualsBuildTools"
set "GRADLE_HOME=%TOOLS_DIR%\gradle-%GRADLE_VERSION%"
set "GRADLE_EXE=%GRADLE_HOME%\bin\gradle.bat"

if not exist "%GRADLE_EXE%" (
  echo [INFO] Gradle is missing. Downloading Gradle %GRADLE_VERSION%...
  if not exist "%TOOLS_DIR%" mkdir "%TOOLS_DIR%"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest -Uri 'https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip' -OutFile '%TOOLS_DIR%\gradle.zip'"
  if errorlevel 1 (
    echo [ERROR] Could not download Gradle. Check your internet connection.
    pause
    exit /b 1
  )
  powershell -NoProfile -ExecutionPolicy Bypass -Command "Expand-Archive -LiteralPath '%TOOLS_DIR%\gradle.zip' -DestinationPath '%TOOLS_DIR%' -Force"
  if errorlevel 1 (
    echo [ERROR] Could not extract Gradle.
    pause
    exit /b 1
  )
  del "%TOOLS_DIR%\gradle.zip" >nul 2>nul
)

echo [INFO] Building project. The first build may take several minutes...
call "%GRADLE_EXE%" --no-daemon clean build
if errorlevel 1 (
  echo.
  echo [ERROR] Build failed. Please send the complete error text.
  pause
  exit /b 1
)

echo.
echo [SUCCESS] Build finished. Check build\libs\ for the JAR.
explorer "%CD%\build\libs"
pause
