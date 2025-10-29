# build-and-run.ps1
# Helper script to download a temporary Maven distribution and run the project build and run.
# Usage: Open PowerShell in project root and run: .\build-and-run.ps1

param()

$ErrorActionPreference = 'Stop'

$mavenVersion = '3.9.6'
$zipName = "apache-maven-$mavenVersion-bin.zip"
$downloadUrl = "https://archive.apache.org/dist/maven/maven-3/$mavenVersion/binaries/$zipName"
$tmpDir = Join-Path $env:TEMP "maven-temp-$mavenVersion"
$zipPath = Join-Path $tmpDir $zipName
$mvnDir = Join-Path $tmpDir "apache-maven-$mavenVersion"

if (-not (Test-Path $tmpDir)) { New-Item -ItemType Directory -Path $tmpDir | Out-Null }

if (-not (Test-Path $mvnDir)) {
    Write-Host "Downloading Maven $mavenVersion..."
    Invoke-WebRequest -Uri $downloadUrl -OutFile $zipPath
    Write-Host "Extracting..."
    Expand-Archive -Path $zipPath -DestinationPath $tmpDir -Force
} else {
    Write-Host "Using cached Maven at $mvnDir"
}

$mvnCmd = Join-Path $mvnDir 'bin\mvn.cmd'
if (-not (Test-Path $mvnCmd)) { throw "Maven command not found at $mvnCmd" }

Write-Host "Running: $mvnCmd -v"
& $mvnCmd -v

Write-Host "Building project (clean package)"
& $mvnCmd clean package

Write-Host "Starting Spring Boot application (spring-boot:run)"
& $mvnCmd spring-boot:run
