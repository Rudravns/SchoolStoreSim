<#
.SYNOPSIS
Builds or runs the School Store Simulator with the Gradle wrapper.

.PARAMETER Task
The Gradle task to execute. Valid values are run, build, test, and clean.
#>
[CmdletBinding()]
param(
    [ValidateSet("run", "build", "test", "clean")]
    [string]$Task = "run"
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"
$projectRoot = $PSScriptRoot
$gradlew = Join-Path $projectRoot "gradlew.bat"

if (-not (Test-Path -LiteralPath $gradlew -PathType Leaf)) {
    throw "Gradle wrapper not found: $gradlew"
}

Clear-Host
Push-Location $projectRoot
try {
    & $gradlew $Task
    if ($LASTEXITCODE -ne 0) {
        exit $LASTEXITCODE
    }
}
finally {
    Pop-Location
}