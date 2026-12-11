#!/usr/bin/env bash
# Compiles the project, runs the automated test suite and then starts the app.
# Usage:  ./test.sh   (runs only the tests)
set -e

mkdir -p out out-test

echo "Compiling the project..."
javac -d out src/*.java

echo "Compiling the test suite..."
javac -cp out -d out-test tests/*.java

echo "Running the tests..."
java -cp "out:out-test" StudentManagementSystemTest
