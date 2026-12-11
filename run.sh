#!/usr/bin/env bash
# Compiles and runs the Student Management System on Linux / macOS.
# Usage:  ./run.sh
set -e

mkdir -p out
echo "Compiling..."
javac -d out src/*.java
echo "Running..."
java -cp out Main
