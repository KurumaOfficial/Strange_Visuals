param(
    [int]$Top = 20
)

$ErrorActionPreference = "Stop"

function Get-MediaScore {
    param([string]$ProcessName, [string]$Title)

    $haystack = (($ProcessName + " " + $Title).ToLowerInvariant())
    $yandexRu = [string]([char]0x044F) + [char]0x043D + [char]0x0434 + [char]0x0435 + [char]0x043A + [char]0x0441
    $musicRu = [string]([char]0x043C) + [char]0x0443 + [char]0x0437 + [char]0x044B + [char]0x043A + [char]0x0430
    $score = 0
    $lowerProcess = $ProcessName.ToLowerInvariant()
    $lowerTitle = $Title.ToLowerInvariant()
    if ($lowerProcess.Contains("spotify")) { $score += 100 }
    if ($lowerProcess.Contains("yandex") -or $lowerProcess.Contains("music") -or $lowerProcess.Contains($yandexRu) -or $lowerProcess.Contains($musicRu)) { $score += 90 }
    if ($lowerProcess.Contains("aimp") -or $lowerProcess.Contains("foobar") -or $lowerProcess.Contains("vlc") -or $lowerProcess.Contains("winamp")) { $score += 85 }
    if ($lowerProcess.Contains("chrome") -or $lowerProcess.Contains("msedge") -or $lowerProcess.Contains("firefox") -or $lowerProcess.Contains("browser") -or $lowerProcess.Contains("zen") -or $lowerProcess.Contains("opera")) { $score += 55 }
    if ($lowerTitle.Contains("youtube") -or $lowerTitle.Contains("spotify") -or $lowerTitle.Contains("$yandexRu $musicRu")) { $score += 25 }
    if ($Title.Contains(" - ") -or $Title.Contains(" | ") -or $Title.Contains(" " + [char]0x2014 + " ")) { $score += 10 }
    return $score
}

$rows = Get-Process |
    Where-Object { $_.MainWindowTitle -and $_.MainWindowTitle.Trim().Length -gt 0 } |
    ForEach-Object {
        $title = $_.MainWindowTitle.Trim()
        [pscustomobject]@{
            Score = Get-MediaScore -ProcessName $_.ProcessName -Title $title
            Process = $_.ProcessName
            Title = $title
        }
    } |
    Sort-Object -Property @{ Expression = "Score"; Descending = $true }, "Process", "Title" |
    Select-Object -First $Top

if ($null -eq $rows) {
    Write-Host "No visible media/window titles found."
    return
}

$rows | Format-Table -AutoSize
