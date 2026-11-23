param(
    [string]$MixinConfig = "src\main\resources\linkenvisuals.mixins.json"
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
Set-Location $Root

if (-not (Test-Path -LiteralPath $MixinConfig)) {
    throw "Mixin config was not found: $MixinConfig"
}

$json = Get-Content -LiteralPath $MixinConfig -Raw | ConvertFrom-Json
$packagePath = Join-Path "src\main\java" (($json.package -replace "\.", "\"))
$missing = New-Object System.Collections.Generic.List[string]
$warnings = New-Object System.Collections.Generic.List[string]

function Test-MixinName {
    param([string]$Name)

    $relative = $Name -replace "\.", "\"
    $path = Join-Path $packagePath "$relative.java"
    if (-not (Test-Path -LiteralPath $path)) {
        $missing.Add($Name)
        return
    }

    $content = Get-Content -LiteralPath $path -Raw
    if ($content -match "@Mixin" -and $content -match "public\s+static\s+") {
        $warnings.Add("$Name contains public static members. Prefer private static helpers or move helpers outside mixins.")
    }
}

@($json.mixins) | Where-Object { $_ } | ForEach-Object { Test-MixinName $_ }
@($json.client) | Where-Object { $_ } | ForEach-Object { Test-MixinName $_ }

if ($missing.Count -gt 0) {
    Write-Host "Missing mixin source files:" -ForegroundColor Red
    $missing | Sort-Object | ForEach-Object { Write-Host "  $_" }
} else {
    Write-Host "All declared mixin source files exist." -ForegroundColor Green
}

if ($warnings.Count -gt 0) {
    Write-Host ""
    Write-Host "Warnings:" -ForegroundColor Yellow
    $warnings | Sort-Object | ForEach-Object { Write-Host "  $_" }
}

if ($missing.Count -gt 0) { exit 1 }
