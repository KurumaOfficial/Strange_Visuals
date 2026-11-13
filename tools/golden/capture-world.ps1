param(
    [Parameter(Mandatory = $true)]
    [string]$Token,
    [string]$Output = "tests/golden/kuruma-1.21.11/current-world"
)

$ErrorActionPreference = 'Stop'
$headers = @{ 'X-Kuruma-Token' = $Token; 'Content-Type' = 'application/json' }
$baseUrl = 'http://127.0.0.1:8765'

function Cmd([hashtable]$body) {
    $json = $body | ConvertTo-Json -Compress -Depth 8
    return Invoke-RestMethod "$baseUrl/command" -Method Post -Headers $headers -Body $json
}

function Server([string]$value) {
    Cmd @{ command = 'server_command'; value = $value } | Out-Null
}

function Shot([string]$name) {
    Cmd @{ command = 'clear_chat' } | Out-Null
    Cmd @{ command = 'clear_toasts' } | Out-Null
    Start-Sleep -Milliseconds 300
    $shot = Cmd @{ command = 'screenshot' }
    Start-Sleep -Milliseconds 900
    Copy-Item $shot.path (Join-Path $Output "$name.png") -Force
    Write-Output $name
}

function ResetScene {
    Server 'tick unfreeze'
    Cmd @{ command = 'close_menu' } | Out-Null
    Cmd @{ command = 'target'; remove = $true } | Out-Null
    Cmd @{ command = 'hide_gui'; hidden = $true } | Out-Null
    Cmd @{ command = 'perspective'; mode = 'FIRST_PERSON' } | Out-Null
    Cmd @{ command = 'select_slot'; slot = 0 } | Out-Null
    Cmd @{ command = 'vanilla_particles'; mode = 'MINIMAL' } | Out-Null
    Cmd @{ command = 'clouds'; mode = 'OFF' } | Out-Null
    Server 'gamemode spectator'
    Server 'clear @s'
    Server 'effect clear @s'
    Server 'time set 6000'
    Server 'weather clear'
    Server 'kill @e[type=!player]'
    Server 'kill @e[type=item]'
    Server 'fill -80 100 -60 10 140 -60 minecraft:air'
    Server 'fill -120 90 -40 40 160 -40 minecraft:air'
    Server 'setblock -37 101 -71 minecraft:air'
    Server 'fill -80 100 -120 0 100 -40 minecraft:air'
    Server 'fill -80 100 -120 0 100 -40 minecraft:stone'
    Server 'fill -80 100 -40 0 100 20 minecraft:air'
    Server 'fill -80 100 -40 0 100 20 minecraft:stone'
    Server 'tp @s -36.87 101 -74.49 0 0'
    Cmd @{ command = 'clear_chat' } | Out-Null

    $state = Invoke-RestMethod "$baseUrl/state" -Headers $headers
    foreach ($feature in $state.features) {
        Cmd @{ command = 'set_feature'; feature = $feature.id; enabled = $false } | Out-Null
    }
    Start-Sleep -Seconds 1
}

function Show([string]$feature, [string]$time = '6000', [scriptblock]$setup = $null) {
    Server 'tick unfreeze'
    ResetScene
    Server "time set $time"
    Server 'weather clear'
    Cmd @{ command = 'set_feature'; feature = $feature; enabled = $true } | Out-Null
    if ($null -ne $setup) {
        & $setup
    }
    Start-Sleep -Seconds 2
    Server 'tick freeze'
    Start-Sleep -Seconds 1
}

$state = Invoke-RestMethod "$baseUrl/state" -Headers $headers
$playerName = $state.player.name
if ($playerName -ne 'KurumaDev') {
    throw "World captures require the fixed dev username 'KurumaDev' so the BlockHighlight hand/skin is byte-stable; current player is '$playerName'. Launch the client with --username KurumaDev."
}
Write-Output "player=$playerName"

New-Item -ItemType Directory -Force -Path $Output | Out-Null
ResetScene
Start-Sleep -Seconds 8

Show 'bright' '18000'
Shot 'bright'

Show 'fog'
Shot 'fog'

Show 'light'
Shot 'light'

Show 'time'
Shot 'time'

Show 'aspectratio' '6000' {
    Cmd @{ command = 'set_setting'; feature = 'aspectratio'; setting = 'factor'; value = 1.5 } | Out-Null
}
Shot 'aspectratio'

Show 'aspectratio' '6000' {
    Cmd @{ command = 'set_setting'; feature = 'aspectratio'; setting = 'factor'; value = 0.5 } | Out-Null
}
Shot 'aspectratio-squeeze'

Show 'blockhighlight' '6000' {
    Cmd @{ command = 'hide_gui'; hidden = $false } | Out-Null
    Server 'gamemode survival'
    Server 'effect clear @s'
    Server 'tp @s -36.87 101 -74.49 0 12'
    Server 'setblock -37 101 -71 minecraft:stone'
}
$hit = Cmd @{ command = 'hit_result' }
Write-Output "blockhighlight hit=$($hit.type) block=$($hit.block)"
Shot 'blockhighlight'

Show 'blockhighlight' '6000' {
    Cmd @{ command = 'hide_gui'; hidden = $false } | Out-Null
    Server 'gamemode survival'
    Server 'effect clear @s'
    Server 'tp @s -36.87 101 -74.49 0 12'
    Server 'setblock -37 101 -71 minecraft:stone_stairs[facing=south,half=bottom]'
}
$hit = Cmd @{ command = 'hit_result' }
Write-Output "blockhighlight-partial hit=$($hit.type) block=$($hit.block)"
Shot 'blockhighlight-partial'

Show 'hitboxes' '6000' {
    Cmd @{ command = 'hide_gui'; hidden = $true } | Out-Null
    Cmd @{ command = 'set_feature'; feature = 'hitboxes'; enabled = $false } | Out-Null
    Server 'difficulty normal'
    Server 'summon minecraft:husk -36.5 101 -70.5 {NoAI:1b,Silent:1b,Invulnerable:1b,PersistenceRequired:1b,DeathLootTable:"minecraft:empty",Rotation:[180f,0f]}'
}
Shot 'hitboxes-off'
Cmd @{ command = 'set_feature'; feature = 'hitboxes'; enabled = $true } | Out-Null
Start-Sleep -Seconds 1
Shot 'hitboxes-on'
Server 'difficulty peaceful'

Show 'chinahat' '6000' {
    Cmd @{ command = 'hide_gui'; hidden = $true } | Out-Null
    Cmd @{ command = 'perspective'; mode = 'THIRD_PERSON_BACK' } | Out-Null
    Server 'gamemode survival'
    Server 'effect give @s minecraft:invisibility 999999 0 true'
    Cmd @{ command = 'set_setting'; feature = 'chinahat'; setting = 'rotationspeed'; value = 0.0 } | Out-Null
    Cmd @{ command = 'set_feature'; feature = 'chinahat'; enabled = $false } | Out-Null
}
Shot 'chinahat-off'
Cmd @{ command = 'set_feature'; feature = 'chinahat'; enabled = $true } | Out-Null
Start-Sleep -Seconds 1
Shot 'chinahat-on'
Cmd @{ command = 'set_setting'; feature = 'chinahat'; setting = 'rotationspeed'; value = -0.2 } | Out-Null
Cmd @{ command = 'set_feature'; feature = 'chinahat'; enabled = $false } | Out-Null
Cmd @{ command = 'perspective'; mode = 'FIRST_PERSON' } | Out-Null
Server 'effect clear @s'
Server 'gamemode spectator'

Server 'tick unfreeze'
Cmd @{ command = 'set_setting'; feature = 'aspectratio'; setting = 'factor'; value = 1.0 } | Out-Null
Cmd @{ command = 'clouds'; mode = 'FANCY' } | Out-Null
Cmd @{ command = 'vanilla_particles'; mode = 'ALL' } | Out-Null
Cmd @{ command = 'hide_gui'; hidden = $false } | Out-Null
Server 'setblock -37 101 -71 minecraft:air'
Server 'gamemode spectator'
Server 'tp @s -36.87 115 -74.49 0 90'
ResetScene

Write-Output "captured to $Output"
