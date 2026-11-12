param(
    [Parameter(Mandatory = $true)]
    [string]$Token,
    [string]$Output = "tests/golden/kuruma-1.21.11/current-hud"
)

$ErrorActionPreference = 'Stop'
$headers = @{ 'X-Kuruma-Token' = $Token; 'Content-Type' = 'application/json' }
$baseUrl = 'http://127.0.0.1:8765'

function Cmd([hashtable]$body) {
    $json = $body | ConvertTo-Json -Compress -Depth 8
    return Invoke-RestMethod "$baseUrl/command" -Method Post -Headers $headers -Body $json
}

function Shot([string]$name) {
    Cmd @{ command = 'clear_chat' } | Out-Null
    Start-Sleep -Milliseconds 300
    $shot = Cmd @{ command = 'screenshot' }
    Start-Sleep -Milliseconds 900
    Copy-Item $shot.path (Join-Path $Output "$name.png") -Force
    Write-Output $name
}

function ResetScene {
    Cmd @{ command = 'close_menu' } | Out-Null
    Cmd @{ command = 'target'; remove = $true } | Out-Null
    Cmd @{ command = 'hide_gui'; hidden = $false } | Out-Null
    Cmd @{ command = 'perspective'; mode = 'FIRST_PERSON' } | Out-Null
    Cmd @{ command = 'server_command'; value = 'gamemode spectator' } | Out-Null
    Cmd @{ command = 'server_command'; value = 'time set 6000' } | Out-Null
    Cmd @{ command = 'server_command'; value = 'weather clear' } | Out-Null
    Cmd @{ command = 'server_command'; value = 'kill @e[type=!player]' } | Out-Null
    Cmd @{ command = 'server_command'; value = 'fill -80 100 -120 0 100 -40 minecraft:air' } | Out-Null
    Cmd @{ command = 'server_command'; value = 'fill -80 100 -120 0 100 -40 minecraft:stone' } | Out-Null
    Cmd @{ command = 'server_command'; value = 'tp @s -36.87 115 -74.49 0 90' } | Out-Null
    Cmd @{ command = 'clear_chat' } | Out-Null

    $state = Invoke-RestMethod "$baseUrl/state" -Headers $headers
    foreach ($feature in $state.features) {
        Cmd @{ command = 'set_feature'; feature = $feature.id; enabled = $false } | Out-Null
    }
    Start-Sleep -Seconds 1
}

function Show([string]$feature, [string[]]$also = @('hotbar', 'crosshair')) {
    ResetScene
    foreach ($id in $also) {
        Cmd @{ command = 'set_feature'; feature = $id; enabled = $true } | Out-Null
    }
    if ($feature -notin $also) {
        Cmd @{ command = 'set_feature'; feature = $feature; enabled = $true } | Out-Null
    }
    Start-Sleep -Seconds 2
}

New-Item -ItemType Directory -Force -Path $Output | Out-Null
Show 'watermark'
Shot 'watermark'
Show 'moduleslist'
Shot 'moduleslist'
Show 'moduleslist' -also @(
    'hotbar', 'crosshair', 'nameprotect', 'hitsounds', 'killeffect', 'endcrystal', 'balancer'
)
Shot 'moduleslist-populated'
Show 'playerinfo'
Shot 'playerinfo'
Show 'hotbar' -also @()
Shot 'hotbar'
Show 'crosshair' -also @()
Shot 'crosshair'

Show 'targethud'
Cmd @{ command = 'server_command'; value = 'fill -80 100 -60 10 140 -60 minecraft:stone' } | Out-Null
Cmd @{ command = 'server_command'; value = 'tp @s -36.87 115 -74.49 0 0' } | Out-Null
Start-Sleep -Milliseconds 300
Cmd @{ command = 'target'; name = 'Target'; distance = 2.5 } | Out-Null
Start-Sleep -Seconds 2
Shot 'targethud'
Cmd @{ command = 'target'; remove = $true } | Out-Null
Cmd @{ command = 'server_command'; value = 'fill -80 100 -60 10 140 -60 minecraft:air' } | Out-Null

Show 'potions'
Cmd @{ command = 'server_command'; value = 'effect give @s minecraft:speed 9999 1 true' } | Out-Null
Cmd @{ command = 'server_command'; value = 'effect give @s minecraft:luck 9999 1 true' } | Out-Null
Start-Sleep -Seconds 1
Shot 'potions'

Show 'bossbars'
Cmd @{ command = 'server_command'; value = 'bossbar add golden {"text":"Golden"}' } | Out-Null
Cmd @{ command = 'server_command'; value = 'bossbar set golden players @s' } | Out-Null
Cmd @{ command = 'server_command'; value = 'bossbar set golden color yellow' } | Out-Null
Cmd @{ command = 'server_command'; value = 'bossbar set golden max 100' } | Out-Null
Cmd @{ command = 'server_command'; value = 'bossbar set golden value 63' } | Out-Null
Start-Sleep -Seconds 1
Shot 'bossbars'
Cmd @{ command = 'server_command'; value = 'bossbar remove golden' } | Out-Null

Show 'scoreboard'
Cmd @{ command = 'server_command'; value = 'scoreboard objectives add kuruma_test dummy {"text":"Kuruma"}' } | Out-Null
Cmd @{ command = 'server_command'; value = 'scoreboard objectives setdisplay sidebar kuruma_test' } | Out-Null
Cmd @{ command = 'server_command'; value = 'scoreboard players set @s kuruma_test 10' } | Out-Null
Start-Sleep -Seconds 1
Shot 'scoreboard'
Cmd @{ command = 'server_command'; value = 'scoreboard objectives remove kuruma_test' } | Out-Null

Cmd @{ command = 'close_menu' } | Out-Null
Write-Output "captured to $Output"
