#!/usr/bin/env bash
# Minimal mvnw wrapper: runs the maven-wrapper.jar if present
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd -P)"
if [ -f "$SCRIPT_DIR/.mvn/wrapper/maven-wrapper.jar" ]; then
  java -jar "$SCRIPT_DIR/.mvn/wrapper/maven-wrapper.jar" "$@"
else
  echo "Maven wrapper jar not found at $SCRIPT_DIR/.mvn/wrapper/maven-wrapper.jar"
  echo "Run ./setup-maven-wrapper.ps1 (on Windows PowerShell) or manually place the jar into .mvn/wrapper/"
  exit 1
fi
