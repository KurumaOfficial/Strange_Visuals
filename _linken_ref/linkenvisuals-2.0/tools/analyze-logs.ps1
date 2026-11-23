param(
    [string]$GameDir = "E:\Programms\Minecraft\game",
    [int]$Lines = 260,
    [int]$MaxFiles = 5
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)

function Show-Matches {
    param(
        [System.IO.FileInfo]$File,
        [string]$Pattern,
        [int]$LinesToRead
    )

    if ($null -eq $File -or -not (Test-Path -LiteralPath $File.FullName)) { return }

    Write-Host ""
    Write-Host "== $($File.FullName) ==" -ForegroundColor Cyan
    $tail = Get-Content -LiteralPath $File.FullName -Tail $LinesToRead -ErrorAction SilentlyContinue
    $matches = $tail | Select-String -Pattern $Pattern -CaseSensitive:$false

    if ($matches.Count -eq 0) {
        Write-Host "No known error patterns in the last $LinesToRead lines."
        return
    }

    $matches | Select-Object -Last 80 | ForEach-Object {
        Write-Host ("{0}: {1}" -f $_.LineNumber, $_.Line.Trim())
    }
}

$pattern = "MixinApplyError|InvalidMixin|InjectionError|NoSuchMethod|NoSuchField|ClassNotFound|NullPointerException|IllegalStateException|IllegalArgumentException|ExceptionInInitializerError|UnsatisfiedLinkError|EXCEPTION_|Problematic frame|Caused by:|^\[.*ERROR\]|ERROR|FATAL|Crash|hs_err|OutOfMemory"

$targets = New-Object System.Collections.Generic.List[System.IO.FileInfo]

$latestLog = Join-Path $GameDir "logs\latest.log"
if (Test-Path -LiteralPath $latestLog) {
    $targets.Add((Get-Item -LiteralPath $latestLog))
}

$crashDir = Join-Path $GameDir "crash-reports"
if (Test-Path -LiteralPath $crashDir) {
    Get-ChildItem -LiteralPath $crashDir -Filter "*.txt" |
        Sort-Object LastWriteTime -Descending |
        Select-Object -First $MaxFiles |
        ForEach-Object { $targets.Add($_) }
}

foreach ($dir in @($GameDir, $Root)) {
    if (Test-Path -LiteralPath $dir) {
        Get-ChildItem -LiteralPath $dir -Filter "hs_err_pid*.log" -ErrorAction SilentlyContinue |
            Sort-Object LastWriteTime -Descending |
            Select-Object -First $MaxFiles |
            ForEach-Object { $targets.Add($_) }
    }
}

if ($targets.Count -eq 0) {
    Write-Host "No logs found. GameDir=$GameDir"
    return
}

$targets |
    Sort-Object FullName -Unique |
    Sort-Object LastWriteTime -Descending |
    Select-Object -First ($MaxFiles + 2) |
    ForEach-Object { Show-Matches -File $_ -Pattern $pattern -LinesToRead $Lines }
