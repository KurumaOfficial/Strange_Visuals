param(
    [Parameter(Mandatory = $true)]
    [string]$InputModel,

    [Parameter(Mandatory = $true)]
    [string]$OutputModel,

    [Parameter(Mandatory = $true)]
    [string]$OutputTexture,

    [Parameter(Mandatory = $true)]
    [string]$TextureIdentifier,

    [ValidateSet('head', 'body', 'left_arm', 'right_arm', 'pet')]
    [string]$Anchor = 'head',

    [string[]]$ExcludeElementName = @(),

    [float]$OffsetX = 0,
    [float]$OffsetY = 0,
    [float]$OffsetZ = 0,
    [float]$Scale = 1,
    [float]$Yaw = 0,
    [float]$Pitch = 0,
    [float]$Roll = 0,
    [float]$PreviewY = 0.5,
    [float]$PreviewScale = 1,

    [string]$IdleAnimationPattern = '',
    [string]$MovingAnimationPattern = '',

    [switch]$FlattenGroups
)

$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing

function Get-NextPowerOfTwo([int]$value) {
    $result = 1
    while ($result -lt $value) {
        $result *= 2
    }
    return $result
}

function Convert-Face($face, $textures, $placements) {
    if ($null -eq $face -or $null -eq $face.texture -or $null -eq $face.uv -or $face.uv.Count -lt 4) {
        return $null
    }

    $textureIndex = [int]$face.texture
    if ($textureIndex -lt 0 -or $textureIndex -ge $textures.Count) {
        return $null
    }

    $texture = $textures[$textureIndex]
    $placement = $placements[$textureIndex]
    $scaleU = [float]$placement.Width / [float]$texture.uv_width
    $scaleV = [float]$placement.Height / [float]$texture.uv_height
    $u1 = [float]$placement.X + [float]$face.uv[0] * $scaleU
    $v1 = [float]$placement.Y + [float]$face.uv[1] * $scaleV
    $u2 = [float]$placement.X + [float]$face.uv[2] * $scaleU
    $v2 = [float]$placement.Y + [float]$face.uv[3] * $scaleV

    return [ordered]@{
        uv = @($u1, $v1)
        uv_size = @(
            ($u2 - $u1)
            ($v2 - $v1)
        )
    }
}

$inputPath = (Resolve-Path -LiteralPath $InputModel).Path
$model = Get-Content -LiteralPath $inputPath -Raw -Encoding UTF8 | ConvertFrom-Json
$textures = @($model.textures)
if ($textures.Count -eq 0) {
    throw 'The Blockbench model has no embedded textures.'
}

$decoded = @()
$totalWidth = 0
$maxHeight = 1
foreach ($texture in $textures) {
    if ($texture.source -notmatch '^data:image/png;base64,(.+)$') {
        throw "Texture '$($texture.name)' is not an embedded PNG."
    }
    $bytes = [Convert]::FromBase64String($Matches[1])
    $stream = [System.IO.MemoryStream]::new($bytes, $false)
    $image = [System.Drawing.Bitmap]::FromStream($stream)
    $decoded += [pscustomobject]@{ Image = $image; Stream = $stream }
    $totalWidth += $image.Width
    $maxHeight = [Math]::Max($maxHeight, $image.Height)
}

$atlasWidth = Get-NextPowerOfTwo $totalWidth
$atlasHeight = Get-NextPowerOfTwo $maxHeight
$atlas = [System.Drawing.Bitmap]::new($atlasWidth, $atlasHeight, [System.Drawing.Imaging.PixelFormat]::Format32bppArgb)
$graphics = [System.Drawing.Graphics]::FromImage($atlas)
$placements = @()
try {
    $graphics.Clear([System.Drawing.Color]::Transparent)
    $cursorX = 0
    foreach ($entry in $decoded) {
        $image = $entry.Image
        $graphics.DrawImageUnscaled($image, $cursorX, 0)
        $placements += [pscustomobject]@{ X = $cursorX; Y = 0; Width = $image.Width; Height = $image.Height }
        $cursorX += $image.Width
    }

    $textureDirectory = Split-Path -Parent $OutputTexture
    New-Item -ItemType Directory -Force -Path $textureDirectory | Out-Null
    $atlas.Save($OutputTexture, [System.Drawing.Imaging.ImageFormat]::Png)
}
finally {
    $graphics.Dispose()
    $atlas.Dispose()
    foreach ($entry in $decoded) {
        $entry.Image.Dispose()
        $entry.Stream.Dispose()
    }
}

$cubes = @()
$cubeByUuid = @{}
foreach ($element in @($model.elements)) {
    if ($element.type -ne 'cube' -or $null -eq $element.from -or $null -eq $element.to) {
        continue
    }
    if ($ExcludeElementName -contains [string]$element.name) {
        continue
    }

    $cube = [ordered]@{
        origin = @([float]$element.from[0], [float]$element.from[1], [float]$element.from[2])
        size = @(
            ([float]$element.to[0] - [float]$element.from[0])
            ([float]$element.to[1] - [float]$element.from[1])
            ([float]$element.to[2] - [float]$element.from[2])
        )
    }
    if ($null -ne $element.origin) {
        $cube.pivot = @([float]$element.origin[0], [float]$element.origin[1], [float]$element.origin[2])
    }
    if ($null -ne $element.rotation) {
        $cube.rotation = @([float]$element.rotation[0], [float]$element.rotation[1], [float]$element.rotation[2])
    }
    if ($null -ne $element.inflate -and [float]$element.inflate -ne 0) {
        $cube.inflate = [float]$element.inflate
    }

    $uv = [ordered]@{}
    foreach ($faceName in @('north', 'east', 'south', 'west', 'up', 'down')) {
        $converted = Convert-Face $element.faces.$faceName $textures $placements
        if ($null -ne $converted) {
            $uv[$faceName] = $converted
        }
    }
    $cube.uv = $uv
    $cubes += $cube
    if (-not [string]::IsNullOrWhiteSpace([string]$element.uuid)) {
        $cubeByUuid[[string]$element.uuid] = $cube
    }
}

if ($cubes.Count -eq 0) {
    throw 'The Blockbench model contains no supported cubes.'
}

# Keep Blockbench's group hierarchy. Generic .bbmodel files store group metadata in
# `groups` and only UUID references in `outliner`; flattening those groups breaks
# rotated limbs, wings, heads, and tails.
$groupByUuid = @{}
foreach ($group in @($model.groups)) {
    if (-not [string]::IsNullOrWhiteSpace([string]$group.uuid)) {
        $groupByUuid[[string]$group.uuid] = $group
    }
}
$boneNameByUuid = @{}
$usedBoneNames = @{}
function Get-BoneName([string]$uuid) {
    if ($boneNameByUuid.ContainsKey($uuid)) {
        return $boneNameByUuid[$uuid]
    }
    $group = $groupByUuid[$uuid]
    $base = if ($null -ne $group -and -not [string]::IsNullOrWhiteSpace([string]$group.name)) {
        ([string]$group.name -replace '[^A-Za-z0-9_\-]', '_')
    } else {
        'bone'
    }
    $name = $base
    $suffix = 2
    while ($usedBoneNames.ContainsKey($name)) {
        $name = "${base}_$suffix"
        $suffix++
    }
    $usedBoneNames[$name] = $true
    $boneNameByUuid[$uuid] = $name
    return $name
}

$bones = [System.Collections.ArrayList]::new()
function Add-OutlinerBone($node, [string]$parentName) {
    if ($node -is [string]) {
        return
    }
    $uuid = [string]$node.uuid
    $group = $groupByUuid[$uuid]
    $name = Get-BoneName $uuid
    $bone = [ordered]@{ name = $name }
    if (-not [string]::IsNullOrWhiteSpace($parentName)) {
        $bone.parent = $parentName
    }
    if ($null -ne $group -and $null -ne $group.origin) {
        $bone.pivot = @([float]$group.origin[0], [float]$group.origin[1], [float]$group.origin[2])
    } else {
        $bone.pivot = @(0, 0, 0)
    }
    if ($null -ne $group -and $null -ne $group.rotation -and
            ([float]$group.rotation[0] -ne 0 -or [float]$group.rotation[1] -ne 0 -or [float]$group.rotation[2] -ne 0)) {
        $bone.rotation = @([float]$group.rotation[0], [float]$group.rotation[1], [float]$group.rotation[2])
    }
    $directCubes = @()
    foreach ($child in @($node.children)) {
        if ($child -is [string] -and $cubeByUuid.ContainsKey([string]$child)) {
            $directCubes += $cubeByUuid[[string]$child]
        }
    }
    if ($directCubes.Count -gt 0) {
        $bone.cubes = $directCubes
    }
    [void]$bones.Add($bone)
    foreach ($child in @($node.children)) {
        if ($child -isnot [string]) {
            Add-OutlinerBone $child $name
        }
    }
}
if (-not $FlattenGroups) {
    foreach ($node in @($model.outliner)) {
        Add-OutlinerBone $node ''
    }
}
if ($bones.Count -eq 0) {
    [void]$bones.Add([ordered]@{ name = 'cosmetic'; pivot = @(0, 0, 0); cubes = $cubes })
}

function Convert-AnimationClip([string]$pattern) {
    if ([string]::IsNullOrWhiteSpace($pattern)) {
        return $null
    }
    $sourceAnimation = @($model.animations) | Where-Object { [string]$_.name -match $pattern } | Select-Object -First 1
    if ($null -eq $sourceAnimation) {
        return $null
    }
    $clipBones = [ordered]@{}
    foreach ($property in $sourceAnimation.animators.PSObject.Properties) {
        $uuid = [string]$property.Name
        if (-not $boneNameByUuid.ContainsKey($uuid)) {
            continue
        }
        $channels = [ordered]@{}
        foreach ($channelName in @('rotation', 'position', 'scale')) {
            $track = [ordered]@{}
            foreach ($keyframe in @($property.Value.keyframes) | Where-Object { $_.channel -eq $channelName } | Sort-Object { [double]$_.time }) {
                if ($null -eq $keyframe.data_points -or @($keyframe.data_points).Count -eq 0) {
                    continue
                }
                $point = @($keyframe.data_points)[0]
                $timeKey = ([double]$keyframe.time).ToString('0.#####', [System.Globalization.CultureInfo]::InvariantCulture)
                $track[$timeKey] = [ordered]@{
                    vector = @([float]$point.x, [float]$point.y, [float]$point.z)
                    lerp_mode = if ([string]$keyframe.interpolation -match 'catmull') { 'catmullrom' } else { 'linear' }
                }
            }
            if ($track.Count -gt 0) {
                $channels[$channelName] = $track
            }
        }
        if ($channels.Count -gt 0) {
            $clipBones[$boneNameByUuid[$uuid]] = $channels
        }
    }
    return [ordered]@{
        animation_length = [float]$sourceAnimation.length
        loop = ([string]$sourceAnimation.loop -eq 'loop')
        bones = $clipBones
    }
}

$rootName = if ([string]::IsNullOrWhiteSpace($model.model_identifier)) { 'cosmetic' } else { [string]$model.model_identifier }
$textureResource = if ($TextureIdentifier.Contains(':')) { $TextureIdentifier } else { "linkenvisuals:$TextureIdentifier" }
$output = [ordered]@{
    source = 'blockbench-workshop'
    texture = $textureResource
    anchor = $Anchor
    category = switch ($Anchor) {
        'body' { 3 }
        'left_arm' { 4 }
        'right_arm' { 6 }
        'pet' { 7 }
        default { 1 }
    }
    x = $OffsetX
    y = $OffsetY
    z = $OffsetZ
    scale = $Scale
    yaw = $Yaw
    pitch = $Pitch
    roll = $Roll
    previewY = $PreviewY
    previewScale = $PreviewScale
    geometry = [ordered]@{
        format_version = '1.12.0'
        'minecraft:geometry' = @(
            [ordered]@{
                description = [ordered]@{
                    identifier = "geometry.$rootName"
                    texture_width = $atlasWidth
                    texture_height = $atlasHeight
                    visible_bounds_width = 2
                    visible_bounds_height = 2
                    visible_bounds_offset = @(0, 1, 0)
                }
                bones = @($bones)
            }
        )
    }
}

$idleClip = Convert-AnimationClip $IdleAnimationPattern
$movingClip = Convert-AnimationClip $MovingAnimationPattern
if ($null -ne $idleClip -or $null -ne $movingClip) {
    $clips = [ordered]@{}
    if ($null -ne $idleClip) { $clips.idle = $idleClip }
    if ($null -ne $movingClip) { $clips.moving = $movingClip }
    $output.animation = [ordered]@{ animations = $clips }
}

$modelDirectory = Split-Path -Parent $OutputModel
New-Item -ItemType Directory -Force -Path $modelDirectory | Out-Null
$json = $output | ConvertTo-Json -Depth 30
[System.IO.File]::WriteAllText($OutputModel, $json + [Environment]::NewLine, [System.Text.UTF8Encoding]::new($false))

Write-Output "Imported $($cubes.Count) cubes into a ${atlasWidth}x${atlasHeight} texture atlas."
