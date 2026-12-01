@echo off
setlocal
cd /d "%~dp0"
if not exist "VehicleRentalManagementSystem.jar" call build.bat
if errorlevel 1 (
  echo Build failed. Please check that JDK 17 or later is installed.
  pause
  exit /b 1
)
java -jar "VehicleRentalManagementSystem.jar"
if errorlevel 1 (
  echo The application could not start. Check your Java installation.
  pause
)
