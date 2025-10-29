@echo off
REM Lightweight mvnw wrapper: runs .mvn\wrapper\maven-wrapper.jar if present
SETLOCAL
set SCRIPT_DIR=%~dp0
n
if exist "%SCRIPT_DIR%.mvn\wrapper\maven-wrapper.jar" (
  java -jar "%SCRIPT_DIR%.mvn\wrapper\maven-wrapper.jar" %*
) else (
  echo Maven wrapper jar not found at "%SCRIPT_DIR%.mvn\wrapper\maven-wrapper.jar".
  echo Run PowerShell script .\setup-maven-wrapper.ps1 to download it, then re-run this command.
  exit /b 1
)
ENDLOCAL
