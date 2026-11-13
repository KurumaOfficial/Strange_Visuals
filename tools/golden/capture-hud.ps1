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

function Server([string]$value) {
    Cmd @{ command = 'server_command'; value = $value } | Out-Null
}

function Give([string]$slot, [string]$item, [int]$count = 1) {
    Server "item replace entity @s $slot with $item $count"
}

function Shot([string]$name) {
    Server 'time set 6000'
    Server 'weather clear'
    Cmd @{ command = 'clear_chat' } | Out-Null
    Cmd @{ command = 'clear_toasts' } | Out-Null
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
    Cmd @{ command = 'select_slot'; slot = 0 } | Out-Null
    Cmd @{ command = 'vanilla_particles'; mode = 'ALL' } | Out-Null
    Server 'gamemode spectator'
    Server 'clear @s'
    Server 'effect clear @s'
    Server 'time set 6000'
    Server 'weather clear'
    Server 'kill @e[type=!player]'
    Server 'fill -80 100 -120 0 100 -40 minecraft:air'
    Server 'fill -80 100 -120 0 100 -40 minecraft:stone'
    Server 'tp @s -36.87 115 -74.49 0 90'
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

function ItemScene([string]$feature, [string[]]$also = @('hotbar')) {
    Show $feature -also $also
    Server 'gamemode creative'
    Server 'tp @s -36.87 101 -74.49 0 0'
    Server 'fill -80 100 -60 10 140 -60 minecraft:stone'
    Start-Sleep -Seconds 1
}

function FireScene([string]$name, [bool]$enabled, [bool]$hidden) {
    Show 'nofire' -also @('hotbar', 'crosshair')
    Cmd @{ command = 'set_feature'; feature = 'nofire'; enabled = $enabled } | Out-Null
    if ($enabled) {
        Cmd @{ command = 'set_setting'; feature = 'nofire'; setting = 'hidefire'; value = $hidden } | Out-Null
    }
    Server 'gamemode creative'
    Server 'fill -80 100 -60 10 140 -60 minecraft:stone'
    Server 'setblock -36 100 -74 minecraft:netherrack'
    Server 'setblock -36 101 -74 minecraft:fire'
    Server 'tp @s -35.5 101 -73.5 0 0'
    Cmd @{ command = 'vanilla_particles'; mode = 'MINIMAL' } | Out-Null
    Start-Sleep -Seconds 2
    Shot $name
}

$state = Invoke-RestMethod "$baseUrl/state" -Headers $headers
$playerName = $state.player.name
if ($playerName -ne 'KurumaDev') {
    throw "HUD captures require the fixed dev username 'KurumaDev' because scoreboard and tablist embed the player name; current player is '$playerName'. Launch the client with --username KurumaDev."
}
Write-Output "player=$playerName"

New-Item -ItemType Directory -Force -Path $Output | Out-Null
ResetScene
Start-Sleep -Seconds 8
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

Show 'tablist'
$playerName = (Invoke-RestMethod "$baseUrl/state" -Headers $headers).player.name
Cmd @{ command = 'friend'; action = 'add'; name = $playerName } | Out-Null
Cmd @{ command = 'client_user'; action = 'add'; name = $playerName } | Out-Null
Cmd @{ command = 'tablist'; visible = $true } | Out-Null
Start-Sleep -Seconds 2
Shot 'tablist'
Cmd @{ command = 'tablist'; visible = $false } | Out-Null
Cmd @{ command = 'friend'; action = 'remove'; name = $playerName } | Out-Null
Cmd @{ command = 'client_user'; action = 'remove'; name = $playerName } | Out-Null

Show 'notifications'
Cmd @{ command = 'set_feature'; feature = 'playerinfo'; enabled = $true } | Out-Null
Start-Sleep -Milliseconds 250
Shot 'notifications'

Show 'hotkeys'
Cmd @{ command = 'set_bind'; feature = 'watermark'; key = 82 } | Out-Null
Cmd @{ command = 'set_bind'; feature = 'playerinfo'; key = 71 } | Out-Null
Cmd @{ command = 'set_bind'; feature = 'potions'; key = 86 } | Out-Null
Start-Sleep -Seconds 2
Shot 'hotkeys'

ItemScene 'inventory'
Give 'inventory.9' 'minecraft:stone' 64
Give 'inventory.10' 'minecraft:oak_log' 32
Give 'inventory.11' 'minecraft:diamond' 5
Give 'inventory.12' 'minecraft:golden_apple' 3
Give 'inventory.13' 'minecraft:ender_pearl' 16
Give 'inventory.14' 'minecraft:cooked_beef' 12
Give 'inventory.15' 'minecraft:torch' 64
Give 'inventory.16' 'minecraft:arrow' 32
Give 'inventory.17' 'minecraft:emerald_block' 2
Start-Sleep -Milliseconds 400
Server 'gamemode spectator'
Start-Sleep -Seconds 2
Shot 'inventory'

ItemScene 'armor'
Give 'armor.head' 'minecraft:diamond_helmet[minecraft:damage=100]'
Give 'armor.chest' 'minecraft:netherite_chestplate[minecraft:damage=200]'
Give 'armor.legs' 'minecraft:iron_leggings[minecraft:damage=50]'
Give 'armor.feet' 'minecraft:golden_boots[minecraft:damage=10]'
Start-Sleep -Milliseconds 400
Server 'gamemode spectator'
Start-Sleep -Seconds 2
Shot 'armor'

ItemScene 'consumable'
Give 'hotbar.0' 'minecraft:golden_apple' 16
Give 'hotbar.1' 'minecraft:enchanted_golden_apple' 3
Give 'hotbar.2' 'minecraft:totem_of_undying' 1
Give 'hotbar.3' 'minecraft:ender_pearl' 16
Start-Sleep -Milliseconds 400
Server 'gamemode spectator'
Start-Sleep -Seconds 2
Shot 'consumable'

ItemScene 'itemoverlay'
Give 'hotbar.0' 'minecraft:diamond_pickaxe[minecraft:damage=1400]'
Give 'hotbar.1' 'minecraft:golden_apple' 16
Give 'hotbar.2' 'minecraft:goat_horn[minecraft:instrument="minecraft:ponder_goat_horn"]'
Cmd @{ command = 'select_slot'; slot = 2 } | Out-Null
Start-Sleep -Seconds 3
Cmd @{ command = 'use_item' } | Out-Null
Start-Sleep -Milliseconds 300
Server 'gamemode spectator'
Start-Sleep -Milliseconds 300
Shot 'itemoverlay'

ItemScene 'cooldowns'
Give 'hotbar.2' 'minecraft:goat_horn[minecraft:instrument="minecraft:ponder_goat_horn"]'
Cmd @{ command = 'select_slot'; slot = 2 } | Out-Null
Start-Sleep -Seconds 3
Cmd @{ command = 'use_item' } | Out-Null
Start-Sleep -Milliseconds 300
Server 'gamemode spectator'
Start-Sleep -Milliseconds 300
Shot 'cooldowns'
Server 'fill -80 100 -60 10 140 -60 minecraft:air'

Show 'gps'
Server 'fill -120 90 -40 40 160 -40 minecraft:stone'
Server 'tp @s -36.87 115 -74.49 0 45'
Server 'gps -36 100 -54'
Start-Sleep -Seconds 2
Shot 'gps'
Server 'gps clear'
Server 'fill -120 90 -40 40 160 -40 minecraft:air'

Show 'trinket' -also @()
Server 'gamemode survival'
Server 'tp @s -36.87 101 -74.49 0 0'
Cmd @{ command = 'perspective'; mode = 'THIRD_PERSON_BACK' } | Out-Null
Give 'inventory.9' 'minecraft:stone' 64
Give 'inventory.10' 'minecraft:diamond' 5
Give 'inventory.11' 'minecraft:golden_apple' 3
Cmd @{ command = 'open_inventory' } | Out-Null
Start-Sleep -Seconds 2
Shot 'trinket'
Cmd @{ command = 'close_menu' } | Out-Null
Cmd @{ command = 'perspective'; mode = 'FIRST_PERSON' } | Out-Null
Server 'gamemode spectator'

FireScene 'nofire-off' $false $false
FireScene 'nofire-default' $true $false
FireScene 'nofire-hidden' $true $true
Cmd @{ command = 'set_feature'; feature = 'nofire'; enabled = $false } | Out-Null
Cmd @{ command = 'set_setting'; feature = 'nofire'; setting = 'hidefire'; value = $false } | Out-Null
Cmd @{ command = 'vanilla_particles'; mode = 'ALL' } | Out-Null
Server 'effect clear @s'
Server 'setblock -36 100 -74 minecraft:stone'
Server 'setblock -36 101 -74 minecraft:air'
ResetScene

Cmd @{ command = 'close_menu' } | Out-Null
Write-Output "captured to $Output"
