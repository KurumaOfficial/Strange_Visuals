param([string]$Runs, [string]$Monitor = '\.\DISPLAY2', [string]$Out = 'C:\Users\gameg\AppData\Local\Temp\claude\s\724906727580\scratchpad\qa\clips')
# Each run: "<qa>|<worn>|<name>|<seconds>|<extra>"; records the client area with PrintWindow at the rate it manages,
# frames saved as JPEG with their times, the window never brought forward.
$ErrorActionPreference = 'Continue'
$repo = 'C:\Users\gameg\Desktop\WeTTeA_Projects\Kuruma_Visuals'
$qa = 'C:\Users\gameg\AppData\Local\Temp\claude\s\724906727580\scratchpad\qa'
$cfg = "$repo\devrun\run\config\kuruma"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"; $env:Path = "$env:JAVA_HOME\bin;$env:Path"
$env:JAVA_TOOL_OPTIONS = "-Dfile.encoding=UTF-8 -Dsun.jnu.encoding=UTF-8"
. "$qa\bg.ps1"
$codec = [System.Drawing.Imaging.ImageCodecInfo]::GetImageEncoders() | Where-Object { $_.MimeType -eq 'image/jpeg' }
$params = New-Object System.Drawing.Imaging.EncoderParameters 1
$params.Param[0] = New-Object System.Drawing.Imaging.EncoderParameter ([System.Drawing.Imaging.Encoder]::Quality), 92L
New-Item -ItemType Directory -Force $Out | Out-Null
foreach ($run in ($Runs -split ',')) {
  $screen, $worn, $name, $seconds, $extra = $run.Split('|')
  Copy-Item "$qa\client.json.orig" "$cfg\client.json" -Force
  Copy-Item "$qa\default.json.orig" "$cfg\profiles\default.json" -Force
  if ($worn) { python "$qa\cfg.py" "$cfg\client.json" "$cfg\profiles\default.json" $worn "$extra" | Out-Null }
  else { python "$qa\cfg.py" "$cfg\client.json" "$cfg\profiles\default.json" "$extra" | Out-Null }
  $log = "$qa\$name.log"
  $gargs = @(':devrun:runClient', '-Pwindow=1280x720', '-PquickPlay=probe', "-Pqa=$screen", '-Dorg.gradle.jvmargs=-Xmx4g', '--console=plain')
  $proc = Start-Process -FilePath "$repo\gradlew.bat" -ArgumentList $gargs -WorkingDirectory $repo -RedirectStandardOutput $log -RedirectStandardError "$log.err" -PassThru -WindowStyle Hidden
  $game = $null
  $deadline = (Get-Date).AddSeconds(240)
  while ((Get-Date) -lt $deadline) {
    Start-Sleep -Milliseconds 200
    if (-not $game) { $game = Get-GameWindow; if ($game) { Move-GameWindow $game $Monitor }; continue }
    if ((Select-String -Path $log -Pattern 'Resizing Chunk' -ErrorAction SilentlyContinue).Count -ge 3) { break }
  }
  if (-not $game) { "$name no window"; Stop-Process -Id $proc.Id -Force; continue }
  Move-GameWindow $game $Monitor
  Start-Sleep -Seconds 4
  $dir = "$Out\$name"; Remove-Item -Recurse -Force $dir -ErrorAction SilentlyContinue; New-Item -ItemType Directory $dir | Out-Null
  $r = New-Object Bg+RECT; [Bg]::GetWindowRect($game.MainWindowHandle, [ref]$r) | Out-Null
  $w = $r.R - $r.L; $h = $r.B - $r.T
  $bmp = New-Object System.Drawing.Bitmap $w, $h
  $crop = New-Object System.Drawing.Rectangle 8, 31, 1280, 720
  $watch = [System.Diagnostics.Stopwatch]::StartNew(); $i = 0; $times = New-Object System.Collections.Generic.List[string]
  while ($watch.Elapsed.TotalSeconds -lt [double]$seconds) {
    $g = [System.Drawing.Graphics]::FromImage($bmp); $dc = $g.GetHdc()
    [Bg]::PrintWindow($game.MainWindowHandle, $dc, 2) | Out-Null; $g.ReleaseHdc($dc); $g.Dispose()
    $t = $watch.Elapsed.TotalSeconds
    $part = $bmp.Clone($crop, $bmp.PixelFormat)
    $part.Save(("$dir\{0:D5}.jpg" -f $i), $codec, $params); $part.Dispose()
    $times.Add(("{0:F4}" -f $t)); $i++
  }
  $times | Set-Content "$dir\times.txt"
  $bmp.Dispose()
  "$name frames $i in $seconds s"
  Stop-Game @{ proc = $proc; game = $game }
}
Copy-Item "$qa\client.json.orig" "$cfg\client.json" -Force
Copy-Item "$qa\default.json.orig" "$cfg\profiles\default.json" -Force
"done"
