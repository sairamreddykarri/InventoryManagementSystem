# setup-maven-wrapper.ps1
# Downloads the Takari Maven Wrapper JAR into .mvn/wrapper/maven-wrapper.jar so mvnw.cmd can run.
# Usage: Open PowerShell in project root and run: .\setup-maven-wrapper.ps1

param()
$ErrorActionPreference = 'Stop'

$wrapperVersion = '0.5.6'
$wrapperBase = "https://repo1.maven.org/maven2/io/takari/maven-wrapper/$wrapperVersion"
$wrapperJarName = "maven-wrapper-$wrapperVersion.jar"
$targetDir = Join-Path (Get-Location) ".mvn\wrapper"
$targetJar = Join-Path $targetDir "maven-wrapper.jar"

if (-not (Test-Path $targetDir)) { New-Item -ItemType Directory -Path $targetDir | Out-Null }

$downloadUrl = "$wrapperBase/$wrapperJarName"
Write-Host "Downloading Maven wrapper jar from: $downloadUrl"
Invoke-WebRequest -Uri $downloadUrl -OutFile $targetJar
Write-Host "Saved wrapper jar to $targetJar"
Write-Host "You can now run .\mvnw.cmd -v to verify the wrapper and then .\mvnw.cmd clean package"