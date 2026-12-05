# Builds the media helper (ADR-0461) with the C# compiler of the .NET Framework 4.x that ships with Windows 10/11.
# Output: modules/core/src/main/resources/dev/kuruma/core/media/media-helper.exe (committed, so that the Gradle build
# runs on any OS). Run from the repository root:  powershell -ExecutionPolicy Bypass -File tools\media\smtc\build.ps1
$ErrorActionPreference = 'Stop'
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$root = Resolve-Path (Join-Path $here '..\..\..')
$fw = Join-Path $env:WINDIR 'Microsoft.NET\Framework64\v4.0.30319'
$csc = Join-Path $fw 'csc.exe'
$meta = Join-Path $env:WINDIR 'System32\WinMetadata'
$facades = @(Get-ChildItem 'C:\Program Files (x86)\Reference Assemblies\Microsoft\Framework\.NETFramework' -Directory -ErrorAction SilentlyContinue |
    Sort-Object Name -Descending | ForEach-Object { Join-Path $_.FullName 'Facades' } | Where-Object { Test-Path (Join-Path $_ 'System.Runtime.dll') })
$runtime = if ($facades.Count -gt 0) { Join-Path $facades[0] 'System.Runtime.dll' } else { Join-Path $fw 'System.Runtime.dll' }
$out = Join-Path $root 'modules\core\src\main\resources\dev\kuruma\core\media\media-helper.exe'
New-Item -ItemType Directory -Force (Split-Path $out) | Out-Null
& $csc /nologo /target:winexe /optimize+ /platform:anycpu "/out:$out" `
    "/r:$runtime" `
    "/r:$(Join-Path $fw 'System.Drawing.dll')" `
    "/r:$(Join-Path $meta 'Windows.Foundation.winmd')" `
    "/r:$(Join-Path $meta 'Windows.Media.winmd')" `
    "/r:$(Join-Path $meta 'Windows.Storage.winmd')" `
    (Join-Path $here 'MediaHelper.cs')
if ($LASTEXITCODE -ne 0) { throw "csc failed with $LASTEXITCODE" }
Get-Item $out | Select-Object FullName, Length

