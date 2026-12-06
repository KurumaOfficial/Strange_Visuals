# Shared by shots.ps1 and perf.ps1: the game goes to another monitor and is never brought to the front -
# no SetForegroundWindow, no key presses, so whatever the owner has in front keeps the focus.
Add-Type -AssemblyName System.Drawing, System.Windows.Forms
Add-Type @'
using System; using System.Runtime.InteropServices;
public class Bg {
  [StructLayout(LayoutKind.Sequential)] public struct RECT { public int L, T, R, B; }
  [DllImport("user32.dll")] public static extern bool GetWindowRect(IntPtr h, out RECT r);
  [DllImport("user32.dll")] public static extern bool SetWindowPos(IntPtr h, IntPtr after, int x, int y, int w, int hh, uint f);
  [DllImport("user32.dll")] public static extern bool PrintWindow(IntPtr h, IntPtr dc, uint f);
  [DllImport("user32.dll")] public static extern bool SetProcessDPIAware();
}
'@
[Bg]::SetProcessDPIAware() | Out-Null
function Get-GameWindow {
  Get-Process java -ErrorAction SilentlyContinue | Where-Object { $_.MainWindowHandle -ne 0 -and $_.MainWindowTitle -like 'Minecraft*' } | Select-Object -First 1
}
function Move-GameWindow($game, [string]$Monitor) {
  $screen = [System.Windows.Forms.Screen]::AllScreens | Where-Object { $_.DeviceName -eq $Monitor } | Select-Object -First 1
  if (-not $screen) { $screen = [System.Windows.Forms.Screen]::AllScreens | Where-Object { -not $_.Primary } | Select-Object -First 1 }
  if (-not $screen) { return }
  # SWP_NOSIZE | SWP_NOZORDER | SWP_NOACTIVATE
  [Bg]::SetWindowPos($game.MainWindowHandle, [IntPtr]::Zero, $screen.Bounds.X + 40, $screen.Bounds.Y + 40, 0, 0, 0x0015) | Out-Null
}
# Starts the client hidden, moves its window to $Monitor as soon as it exists, waits for the world.
function Start-Game([string]$repo, [string]$log, [string[]]$extra, [string]$Monitor) {
  $gargs = @(':devrun:runClient', '-Pwindow=1280x720', '-PquickPlay=probe') + $extra + @('-Dorg.gradle.jvmargs=-Xmx4g', '--console=plain')
  $proc = Start-Process -FilePath "$repo\gradlew.bat" -ArgumentList $gargs -WorkingDirectory $repo -RedirectStandardOutput $log -RedirectStandardError "$log.err" -PassThru -WindowStyle Hidden
  $moved = $false
  $deadline = (Get-Date).AddSeconds(180)
  while ((Get-Date) -lt $deadline) {
    Start-Sleep -Milliseconds 500
    $game = Get-GameWindow
    if ($game -and -not $moved) { Move-GameWindow $game $Monitor; $moved = $true }
    if ((Select-String -Path $log -Pattern 'Resizing Chunk' -ErrorAction SilentlyContinue).Count -ge 3) { break }
  }
  $game = Get-GameWindow
  if ($game) { Move-GameWindow $game $Monitor }
  return @{ proc = $proc; game = $game }
}
# The window's own picture (PrintWindow with full content), so nothing in front of it gets in.
function Save-GameShot($game, [string]$path) {
  $r = New-Object Bg+RECT; [Bg]::GetWindowRect($game.MainWindowHandle, [ref]$r) | Out-Null
  $bmp = New-Object System.Drawing.Bitmap ($r.R - $r.L), ($r.B - $r.T)
  $g = [System.Drawing.Graphics]::FromImage($bmp); $dc = $g.GetHdc()
  $ok = [Bg]::PrintWindow($game.MainWindowHandle, $dc, 2); $g.ReleaseHdc($dc)
  if (-not $ok) { $g.CopyFromScreen($r.L, $r.T, 0, 0, $bmp.Size) }
  $bmp.Save($path, [System.Drawing.Imaging.ImageFormat]::Png); $g.Dispose(); $bmp.Dispose()
  "$($r.R - $r.L)x$($r.B - $r.T)"
}
function Stop-Game($started) {
  $game = $started.game
  if ($game) { $game.CloseMainWindow() | Out-Null; if (-not $game.WaitForExit(40000)) { Stop-Process -Id $game.Id -Force } }
  $started.proc.WaitForExit(60000) | Out-Null
}
