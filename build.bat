@echo off
setlocal
cd /d "%~dp0"
if not exist out mkdir out
dir /s /b src\main\java\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt
set RESULT=%ERRORLEVEL%
del sources.txt
if not "%RESULT%"=="0" (
  echo Build failed. Check the Java compiler messages above.
  exit /b %RESULT%
)
echo Build completed successfully.
