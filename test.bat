@echo off
REM Compiles the project and runs the automated test suite on Windows.
REM Usage:  test.bat
if not exist out mkdir out
if not exist out-test mkdir out-test

echo Compiling the project...
javac -d out src\*.java
if errorlevel 1 goto :error

echo Compiling the test suite...
javac -cp out -d out-test tests\*.java
if errorlevel 1 goto :error

echo Running the tests...
java -cp "out;out-test" StudentManagementSystemTest
goto :end

:error
echo Compilation failed. Please check that the JDK is installed.

:end
pause
