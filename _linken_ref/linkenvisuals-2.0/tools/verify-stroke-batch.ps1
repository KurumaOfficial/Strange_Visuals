param(
    [string]$Java = 'java',
    [string]$GradleCache = "$env:USERPROFILE/.gradle/caches/modules-2/files-2.1"
)
$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path $PSScriptRoot -Parent
$jars = foreach ($module in @('lwjgl', 'lwjgl-glfw', 'lwjgl-opengl')) {
    Get-ChildItem -LiteralPath "$GradleCache/org.lwjgl/$module/3.3.3" -Recurse -Filter '*.jar' |
        Where-Object { $_.Name -eq "$module-3.3.3.jar" -or $_.Name -eq "$module-3.3.3-natives-windows.jar" }
}
Push-Location $projectRoot
try {
    & $Java -cp ($jars.FullName -join ';') tools/VerifyStrokeBatch.java
    if ($LASTEXITCODE -ne 0) { throw 'Stroke rendering regression test failed.' }
} finally {
    Pop-Location
}
