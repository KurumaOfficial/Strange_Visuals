#requires -Version 5.1
<#
    Полный обфускационный пайплайн LinkenVisuals в один прогон:
        ProGuard (releaseObf)  ->  шифрование строк (StrEnc)  ->  J2C-виртуализация  ->  проверка

    Зачем StrEnc между ProGuard и J2C: ProGuard только ПЕРЕИМЕНОВЫВАЕТ, строки (URL, команды, пути
    пакетов, намёки логики) остаются открытым текстом в пуле констант. StrEnc шифрует их XOR'ом с
    кэширующим дешифратором (ru/method/linkenvisuals/obf/zz), пропуская миксины (их читает mixin-
    процессор) и класс, уходящий в нативную виртуализацию J2C (иначе нативный код звал бы Java-
    дешифратор). J2C затем прячет крон-жемчужину SyncSignature в машинный код.

    Имя SyncSignature после ProGuard НЕ стабильно (словарный ренейм) — берём его из карты каждый раз.

    Запуск:  powershell -ExecutionPolicy Bypass -File tools\obf\build-obf.ps1
    Без нативки (J2C выключен, дешифратор строк остаётся Java-байткодом — как фолбэк из mods/_disabled):
             powershell -ExecutionPolicy Bypass -File tools\obf\build-obf.ps1 -NoNative
#>
param([switch]$NoNative)
$ErrorActionPreference = 'Stop'
$repo = Split-Path (Split-Path $PSScriptRoot -Parent) -Parent  # ...\tools\obf -> repo
$repo = (Resolve-Path "$PSScriptRoot\..\..").Path

$JAVA = 'C:\Program Files\Java\jdk-21.0.5+11\bin'
$J2C  = 'C:\Users\m\Downloads\AyuGram Desktop\Java2CPP-main\Java2CPP-main\obfusactor\build\libs\obfuscator.jar'
$SYNC = 'ru.method.linkenvisuals.utils.net.SyncSignature'

# 0) не подменяем jar на запущенной игре — hot-swap рушит GifCache (ZipException) и крашит клиент
$game = Get-CimInstance Win32_Process -Filter "Name = 'javaw.exe'" |
        Where-Object { $_.CommandLine -match 'gameDir|mojang_jre|fabric' }
if ($game) { Write-Warning "Minecraft запущен (pid $($game.ProcessId -join ',')) — сборка соберётся, но НЕ деплоится. Закрой игру для копирования в mods."; }

# 1) ProGuard
Write-Host "[1/4] ProGuard (releaseObf)..." -ForegroundColor Cyan
& "$repo\gradlew.bat" -p $repo releaseObf --console=plain | Out-Null
if ($LASTEXITCODE -ne 0) { throw "releaseObf failed" }

$obfJar = "$repo\build\libs\linkenvisuals-2.0-obf.jar"
$encJar = "$repo\build\libs\linkenvisuals-2.0-obf-enc.jar"
$map    = "$repo\build\proguard\linkenvisuals-obf.map"

# обф-имя SyncSignature из карты
$line = Select-String -Path $map -Pattern ([regex]::Escape($SYNC) + ' -> (\S+):') | Select-Object -First 1
if (-not $line) { throw "SyncSignature not found in ProGuard map" }
$syncObf = $line.Matches[0].Groups[1].Value           # напр. ru.method.linkenvisuals.obf.lg
$syncInternal = $syncObf -replace '\.', '/'
Write-Host "      SyncSignature -> $syncObf"

# 2) StrEnc (компилируем при необходимости, ASM берём из кэша Gradle)
Write-Host "[2/4] Шифрование строк (StrEnc)..." -ForegroundColor Cyan
$asm = Get-ChildItem "$HOME\.gradle\caches\modules-2" -Recurse -Filter 'asm*-9.8.jar' -ErrorAction SilentlyContinue |
       Where-Object { $_.Name -match '^asm-9.8|^asm-tree-9.8|^asm-analysis-9.8|^asm-util-9.8' } |
       Select-Object -ExpandProperty FullName -Unique
if ($asm.Count -lt 4) { throw "ASM 9.8 jars not found in gradle cache (found $($asm.Count)/4). Собери проект хотя бы раз." }
$cp = ($asm -join ';')
$toolOut = "$repo\build\obf-tools"
New-Item -ItemType Directory -Force -Path $toolOut | Out-Null
& "$JAVA\javac.exe" -cp $cp -d $toolOut "$PSScriptRoot\StrEnc.java" "$PSScriptRoot\VerifyDec.java" "$PSScriptRoot\LoadCheck.java" "$PSScriptRoot\PutStaticCheck.java"
if ($LASTEXITCODE -ne 0) { throw "StrEnc compile failed" }
& "$JAVA\java.exe" -cp "$toolOut;$cp" StrEnc $obfJar $encJar $syncInternal
if ($LASTEXITCODE -ne 0) { throw "StrEnc run failed" }

# 3) J2C — в натив уходят: SyncSignature (крон-жемчужина) и дешифратор obf/zz.
#    Дешифратор нативный, чтобы XOR-алгоритм нельзя было прочитать и тривиально перереализовать
#    для оффлайн-распаковки всех строк. obf/zz зовут ВСЕ классы — высокий blast radius, поэтому
#    после сборки VerifyDec обязан подтвердить нативный round-trip (шаг 4), иначе сборка невалидна.
if ($NoNative) {
    Write-Host "[3/4] J2C ПРОПУЩЕН (-NoNative): дешифратор obf/zz остаётся Java-байткодом, машинного кода нет." -ForegroundColor Yellow
    $final = $encJar
} else {
    Write-Host "[3/4] J2C-виртуализация (SyncSignature + дешифратор)..." -ForegroundColor Cyan
    $j2cOut = "$repo\build\j2c-out-enc"
    if (Test-Path -LiteralPath $j2cOut) { Remove-Item -LiteralPath $j2cOut -Recurse -Force }
    & "$JAVA\java.exe" -jar $J2C $encJar $j2cOut --fabric --no-rename `
        --full-native-class $syncObf `
        --full-native-class ru.method.linkenvisuals.obf.zz | Out-Null
    if ($LASTEXITCODE -ne 0) { throw "J2C failed" }
    $final = "$j2cOut\linkenvisuals-2.0-obf-enc.jar"
    if (-not (Test-Path $final)) { throw "J2C produced no jar" }
}

# 4) проверки
Write-Host "[4/4] Проверка..." -ForegroundColor Cyan
# Нативный дешифратор зовут ВСЕ классы — если J2C его miscompile'ил, мод — кирпич. Round-trip
# ОБЯЗАН пройти: грузим obf/zz из финального jar (натив поднимается по требованию) и сверяем.
$vd = & "$JAVA\java.exe" -cp $toolOut VerifyDec $final
$vd | Select-Object -Last 1
if (($vd -join "`n") -notmatch 'ALL PASS') { throw "Нативный дешифратор НЕ прошёл round-trip — сборка невалидна, не деплоить" }
# PUTSTATIC по нестатическому полю (IncompatibleClassChangeError на линковке) — LoadCheck его НЕ
# ловит для MC-зависимых классов (они не грузятся без MC), поэтому статический скан обязателен.
$asmScan = ($asm | Where-Object { $_ -match 'asm-9.8|asm-tree-9.8' }) -join ';'
$ps = & "$JAVA\java.exe" -cp "$toolOut;$asmScan" PutStaticCheck $final
$ps | Select-Object -Last 1
if ($LASTEXITCODE -ne 0) { throw "PutStaticCheck: PUTSTATIC по нестатическому полю — линковка упадёт в игре, не деплоить" }
Add-Type -AssemblyName System.IO.Compression.FileSystem
$z = [System.IO.Compression.ZipFile]::OpenRead($final)
# Чувствительные строки, которых в финальной джарке быть НЕ должно (StrEnc обязан их зашифровать).
# Скан РАСШИРЕН: и ru/method, И unkw (тот идёт без ренейма), И текстовые ресурсы (fabric.mod.json,
# mixins.json, refmap). Старый гейт ловил 3 литерала только в ru/method — утечка в unkw/ресурсах/
# конкатенации проходила как «зелёная» сборка. По ресурсам дополнительно ищем токен Telegram-бота.
$leakLiterals = @('91.92.33.75', 't.me/linkenvisuals', 'dsc.gg/linkenvisuals', 'api.telegram.org', 'discord.gg', 'telegram.org')
$botTokenRe = [regex]'\d{8,10}:[A-Za-z0-9_-]{35}'
$leaks = 0
$leakWhere = @()
foreach ($e in $z.Entries) {
  $isClass = ($e.FullName -like 'ru/method/*.class') -or ($e.FullName -like 'unkw/*.class')
  $isRes   = ($e.FullName -eq 'fabric.mod.json') -or ($e.FullName -like '*.mixins.json') -or ($e.FullName -like '*refmap*.json')
  if (-not ($isClass -or $isRes)) { continue }
  $ms = New-Object System.IO.MemoryStream; $e.Open().CopyTo($ms)
  $t = [System.Text.Encoding]::ASCII.GetString($ms.ToArray()); $ms.Close()
  $hit = $false
  foreach ($lit in $leakLiterals) { if ($t.Contains($lit)) { $hit = $true; break } }
  if (-not $hit -and $isRes -and $botTokenRe.IsMatch($t)) { $hit = $true } # regex — только по тексту, не по байткоду
  if ($hit) { $leaks++; $leakWhere += $e.FullName }
}
$ias = [bool]($z.Entries | Where-Object { $_.FullName -like '*ias-9.0.7*jar' })
$z.Dispose()
$sz = [math]::Round((Get-Item $final).Length / 1MB, 1)
Write-Host ("      final={0} MB  ias-embedded={1}  sensitive-plaintext-leaks={2}" -f $sz, $ias, $leaks) -ForegroundColor Green
if ($leaks -ne 0) { throw "Утечки plaintext остались ($leaks): $($leakWhere -join ', ')" }

Write-Host ""
Write-Host "ГОТОВО: $final" -ForegroundColor Green
if (-not $game) {
  Copy-Item -LiteralPath $final -Destination 'E:\Programms\Minecraft\game\mods\linkenvisuals-2.0.jar' -Force
  Write-Host "Задеплоено в mods/linkenvisuals-2.0.jar" -ForegroundColor Green
} else {
  Write-Host "Игра запущена — деплой пропущен. Скопируй вручную после закрытия:" -ForegroundColor Yellow
  Write-Host "  Copy-Item '$final' 'E:\Programms\Minecraft\game\mods\linkenvisuals-2.0.jar' -Force"
}
