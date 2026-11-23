param(
    [string]$GameDir = "E:\Programms\Minecraft\game",
    [string]$ConfigPath
)

$ErrorActionPreference = "Stop"

if (-not $ConfigPath) {
    $configs = @(
        Join-Path $GameDir "linkenvisuals\configs"
        Join-Path $GameDir "linkenvisuals"
        Join-Path $GameDir "config"
    ) | Where-Object { Test-Path -LiteralPath $_ }

    $file = $configs |
        ForEach-Object { Get-ChildItem -LiteralPath $_ -Filter "*.linken" -ErrorAction SilentlyContinue } |
        Sort-Object LastWriteTime -Descending |
        Select-Object -First 1

    if ($null -eq $file) {
        throw "No .linken config found. Pass -ConfigPath explicitly."
    }
    $ConfigPath = $file.FullName
}

Write-Host "Config: $ConfigPath" -ForegroundColor Cyan
$raw = Get-Content -LiteralPath $ConfigPath -Raw

try {
    $json = $raw | ConvertFrom-Json
    $json | ConvertTo-Json -Depth 8
    return
} catch {
    Write-Host "Config is not JSON or cannot be parsed. Showing useful text matches."
}

$raw -split "`r?`n" |
    Select-String -Pattern "UI|Scoreboard|Armor|Dynamic|Hud|enabled|bind|x:|y:|scale|theme|NoRender" -CaseSensitive:$false |
    Select-Object -First 200 |
    ForEach-Object { $_.Line }
