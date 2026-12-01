@echo off
setlocal
cd /d "%~dp0"
if not exist out mkdir out
dir /s /b src\main\java\*.java src\test\java\*.java > test-sources.txt
javac -encoding UTF-8 -d out @test-sources.txt
set RESULT=%ERRORLEVEL%
del test-sources.txt
if not "%RESULT%"=="0" exit /b %RESULT%
java -cp out vehiclerental.ProjectSelfTest
