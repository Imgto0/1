@echo off
setlocal
cd /d "%~dp0"

where java >nul 2>nul || (
  echo Java was not found on PATH. Install JDK 25 and reopen this window.
  pause
  exit /b 1
)

for /f "tokens=2 delims=\" %%V in ('java -version 2^>^&1 ^| findstr /i "version"') do set JAVA_VERSION=%%V
echo Detected Java: %JAVA_VERSION%
echo This project requires JDK 25.

if not exist "%TEMP%\gradle-9.7.1\bin\gradle.bat" (
  echo Downloading Gradle 9.7.1...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$u='https://services.gradle.org/distributions/gradle-9.7.1-bin.zip'; $z=Join-Path $env:TEMP 'gradle-9.7.1-bin.zip'; Invoke-WebRequest $u -OutFile $z; Expand-Archive -Force $z $env:TEMP"
  if errorlevel 1 (
    echo Gradle download failed. Check your internet connection.
    pause
    exit /b 1
  )
)

call "%TEMP%\gradle-9.7.1\bin\gradle.bat" build
if errorlevel 1 (
  echo Build failed. Send the full error output for troubleshooting.
  pause
  exit /b 1
)

echo.
echo Build complete. Your mod jar is in: build\libs\
pause
