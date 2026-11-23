param(
    [int]$Seconds = 45,
    [string]$JavaHome = "C:\Program Files\Zulu\zulu-21",
    [string]$GameDir = ""
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
Set-Location $Root

if ([string]::IsNullOrWhiteSpace($GameDir)) {
    $GameDir = Join-Path $Root "run"
}

if (-not (Test-Path -LiteralPath $JavaHome)) {
    throw "Java 21 was not found: $JavaHome"
}

$env:JAVA_HOME = $JavaHome
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

$out = Join-Path $Root "runclient.out.log"
$err = Join-Path $Root "runclient.err.log"
Remove-Item -LiteralPath $out, $err -Force -ErrorAction SilentlyContinue

$process = Start-Process -FilePath ".\gradlew.bat" `
    -ArgumentList @("--no-daemon", "--max-workers=1", "runClient") `
    -WorkingDirectory $Root `
    -PassThru `
    -NoNewWindow `
    -RedirectStandardOutput $out `
    -RedirectStandardError $err

Write-Host "runClient started, waiting $Seconds seconds. PID=$($process.Id)"
Start-Sleep -Seconds $Seconds

if (-not $process.HasExited) {
    Write-Host "Stopping runClient process tree..."
    & taskkill.exe /PID $process.Id /T /F | Out-Null
}

Write-Host ""
Write-Host "Gradle stdout tail:"
Get-Content -LiteralPath $out -Tail 80 -ErrorAction SilentlyContinue

Write-Host ""
Write-Host "Gradle stderr tail:"
Get-Content -LiteralPath $err -Tail 80 -ErrorAction SilentlyContinue

Write-Host ""
& (Join-Path $Root "tools\analyze-logs.ps1") -GameDir $GameDir -Lines 180 -MaxFiles 3
