[CmdletBinding()]
param()

$ErrorActionPreference = "Stop"
$projectRoot = Split-Path -Parent $PSScriptRoot
$buildFile = Join-Path $projectRoot "project.scala"
$problems = [System.Collections.Generic.List[string]]::new()

if (-not (Test-Path -LiteralPath $buildFile -PathType Leaf)) {
    $problems.Add("project.scala is missing")
} else {
    $buildText = Get-Content -LiteralPath $buildFile -Raw
    if ($buildText -notmatch '//> using scala "3\.3\.8"') {
        $problems.Add("project.scala must pin Scala 3.3.8")
    }
    if ($buildText -notmatch '//> using jvm "21"') {
        $problems.Add("project.scala must pin JVM 21")
    }
    if ($buildText -notmatch 'org\.scalameta::munit::1\.3\.4') {
        $problems.Add("project.scala must pin MUnit 1.3.4")
    }
}

$javaCommand = Get-Command java -ErrorAction SilentlyContinue
if ($null -eq $javaCommand) {
    $problems.Add("java is not available on PATH")
} else {
    $previousPreference = $ErrorActionPreference
    $ErrorActionPreference = "Continue"
    $javaLines = & $javaCommand.Source -version 2>&1
    $javaOutput = ($javaLines | ForEach-Object { $_.ToString() }) -join [Environment]::NewLine
    $javaExitCode = $LASTEXITCODE
    $ErrorActionPreference = $previousPreference

    if ($javaExitCode -ne 0) {
        $problems.Add("java -version exited with code $javaExitCode")
    } elseif ($javaOutput -notmatch 'version "21(?:\.|\")') {
        $problems.Add("Java 21 is required; detected: $($javaOutput.Trim())")
    } else {
        Write-Output "Java: $($javaOutput.Split([Environment]::NewLine)[0].Trim())"
    }
}

$scalaCliCommand = Get-Command scala-cli -ErrorAction SilentlyContinue
if ($null -eq $scalaCliCommand) {
    $problems.Add("scala-cli is not available on PATH")
} else {
    $scalaCliOutput = (& $scalaCliCommand.Source version 2>&1 | Out-String)
    if ($LASTEXITCODE -ne 0) {
        $problems.Add("scala-cli version exited with code $LASTEXITCODE")
    } else {
        Write-Output $scalaCliOutput.Trim()
    }
}

if ($problems.Count -gt 0) {
    Write-Output "Toolchain verification failed:"
    $problems | ForEach-Object { Write-Output "- $_" }
    exit 1
}

Write-Output "Toolchain verification passed (Scala 3.3.8 / Java 21 / MUnit 1.3.4)."
