param(
    [string]$JavaHome = "C:\Program Files\Zulu\zulu-21",
    [string]$ModsDir = "E:\Programms\Minecraft\game\mods",
    [string]$JarName = "linkenvisuals-1.0-obf.jar",
    [switch]$NoInstall,
    [switch]$KillMinecraft,
    [switch]$Clean
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
Set-Location $Root

if (-not (Test-Path -LiteralPath $JavaHome)) {
    throw "Java 21 was not found: $JavaHome"
}

$env:JAVA_HOME = $JavaHome
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

if ($Clean) {
    & .\gradlew.bat --no-daemon clean
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
}

& .\gradlew.bat --no-daemon --max-workers=1 "-Dorg.gradle.jvmargs=-Xmx1536m -XX:+UseSerialGC -Dfile.encoding=UTF-8" --rerun-tasks obfuscateJar
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

$jar = Join-Path $Root "build\libs\$JarName"
if (-not (Test-Path -LiteralPath $jar)) {
    $fallback = Get-ChildItem -LiteralPath (Join-Path $Root "build\libs") -Filter "*-obf.jar" | Sort-Object LastWriteTime -Descending | Select-Object -First 1
    if ($null -eq $fallback) {
        throw "Built obfuscated jar was not found in build\libs"
    }
    $jar = $fallback.FullName
}

if ($NoInstall) {
    Get-Item -LiteralPath $jar | Select-Object FullName, Length, LastWriteTime
    return
}

if ($KillMinecraft) {
    Get-Process javaw -ErrorAction SilentlyContinue | Stop-Process -Force -ErrorAction SilentlyContinue
}

New-Item -ItemType Directory -Force -Path $ModsDir | Out-Null
$destination = Join-Path $ModsDir (Split-Path -Leaf $jar)
Copy-Item -LiteralPath $jar -Destination $destination -Force
Get-Item -LiteralPath $destination | Select-Object FullName, Length, LastWriteTime
