@echo off
REM Compiles and runs the Student Management System on Windows.
REM Usage:  run.bat
if not exist out mkdir out
echo Compiling...
javac -d out src\*.java
if errorlevel 1 goto :error
echo Running...
java -cp out Main
goto :end

:error
echo Compilation failed. Please check that the JDK is installed.

:end
pause
