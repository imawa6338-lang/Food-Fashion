@echo off
setlocal

set PROJECT_DIR=%~dp0
set GRADLEW=%PROJECT_DIR%gradlew.bat

if not exist "%GRADLEW%" (
  echo gradlew.bat was not found.
  echo Open this project once in Android Studio and sync/build.
  echo Then run this script again.
  pause
  exit /b 1
)

pushd "%PROJECT_DIR%"
call gradlew.bat assembleDebug
if errorlevel 1 (
  echo Build failed.
  popd
  pause
  exit /b 1
)

echo Build completed.
echo APK: app\build\outputs\apk\debug\app-debug.apk
start "" "%PROJECT_DIR%app\build\outputs\apk\debug"
popd
pause

