param(
    [string]$SourceDirectory = 'C:\Temp\morecosmetics-import',
    [string]$ProjectRoot = (Split-Path -Parent $PSScriptRoot)
)

$ErrorActionPreference = 'Stop'
$excludedNames = @('Halo', 'Cow Horns', 'Cowboy Hat', 'Hard-Hat')
$slotPrefixes = @{
    1 = 'hat'
    2 = 'head'
    3 = 'body'
    4 = 'shield'
}
$anchors = @{
    1 = 'head'
    2 = 'head'
    3 = 'body'
    4 = 'left_arm'
}

function Convert-ToSlug([string]$name) {
    return (($name.ToLowerInvariant() -replace '[^a-z0-9]+', '_').Trim('_'))
}

$modelDirectory = Join-Path $ProjectRoot 'src\main\resources\assets\linkenvisuals\cosmetics\models'
$textureDirectory = Join-Path $ProjectRoot 'src\main\resources\assets\linkenvisuals\textures\cosmetics\models'
New-Item -ItemType Directory -Force -Path $modelDirectory, $textureDirectory | Out-Null

$imported = @()
foreach ($sourceFile in Get-ChildItem -LiteralPath $SourceDirectory -Filter '*.json') {
    $source = Get-Content -LiteralPath $sourceFile.FullName -Raw -Encoding UTF8 | ConvertFrom-Json
    $category = [int]$source.category
    if ($source.name -in $excludedNames -or $category -eq 5 -or -not $slotPrefixes.ContainsKey($category)) {
        continue
    }

    $slug = Convert-ToSlug $source.name
    $assetId = $slotPrefixes[$category] + '_' + $slug
    $textureFile = Join-Path $textureDirectory ($assetId + '.png')
    $modelFile = Join-Path $modelDirectory ($assetId + '.json')
    [IO.File]::WriteAllBytes($textureFile, [Convert]::FromBase64String([string]$source.texture))

    $wrapper = [ordered]@{
        source = 'morecosmetics-owner-authorized'
        sourceId = [int]$source.id
        texture = "linkenvisuals:cosmetics/models/$assetId.png"
        anchor = $anchors[$category]
        category = $category
        x = [float]$source.x
        y = [float]$source.y
        z = [float]$source.z
        scale = [float]$source.scale
        yaw = [float]$source.yaw
        pitch = [float]$source.pitch
        roll = [float]$source.roll
        previewY = [float]$source.previewY
        previewScale = [float]$source.previewScale
        geometry = $source.model
    }

    $json = $wrapper | ConvertTo-Json -Depth 100 -Compress
    [IO.File]::WriteAllText($modelFile, $json + [Environment]::NewLine, [Text.UTF8Encoding]::new($false))
    $imported += [pscustomobject]@{
        Id = [int]$source.id
        Name = [string]$source.name
        AssetId = $assetId
        Category = $category
        Anchor = $anchors[$category]
    }
}

$imported | Sort-Object Id | Format-Table -AutoSize
Write-Output "Imported $($imported.Count) cosmetics."
