@echo off
setlocal enabledelayedexpansion

set PROJECT_DIR=%~dp0
set PROJECT_DIR=%PROJECT_DIR:~0,-1%

REM Try common Android Studio paths
set STUDIO_EXE=
if exist "C:\Program Files\Android\Android Studio\bin\studio64.exe" (
  set "STUDIO_EXE=C:\Program Files\Android\Android Studio\bin\studio64.exe"
) else if exist "C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe" (
  set "STUDIO_EXE=C:\Program Files (x86)\Android\Android Studio\bin\studio64.exe"
) else if exist "C:\Program Files\Android Studio\bin\studio64.exe" (
  set "STUDIO_EXE=C:\Program Files\Android Studio\bin\studio64.exe"
)

if "!STUDIO_EXE!"=="" (
  echo Android Studio not found. Please open it manually.
  echo Then go to File ^> Open and select:
  echo %PROJECT_DIR%
  pause
  exit /b 1
)

start "" "!STUDIO_EXE!" "%PROJECT_DIR%"

