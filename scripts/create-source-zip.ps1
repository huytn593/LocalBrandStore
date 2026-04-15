param(
    [string]$OutputPath
)

$ErrorActionPreference = 'Stop'

$root = Split-Path -Parent $PSScriptRoot
$artifactsDir = Join-Path $root 'artifacts'

if (-not $OutputPath) {
    $timestamp = Get-Date -Format 'yyyyMMdd-HHmmss'
    $OutputPath = Join-Path $artifactsDir "LocalBrandOnlineStore-source-$timestamp.zip"
}

$resolvedOutputPath = [System.IO.Path]::GetFullPath($OutputPath)
$stagingRoot = Join-Path ([System.IO.Path]::GetTempPath()) ([System.Guid]::NewGuid().ToString())
$stagingProjectRoot = Join-Path $stagingRoot 'LocalBrandOnlineStore'

New-Item -ItemType Directory -Path $artifactsDir -Force | Out-Null
New-Item -ItemType Directory -Path $stagingProjectRoot -Force | Out-Null

try {
    $trackedFiles = git -C $root ls-files --cached --others --exclude-standard -z
    if (-not $trackedFiles) {
        throw 'Khong tim thay file nao de dong goi.'
    }

    $files = ($trackedFiles -split "`0") | Where-Object { $_ }
    foreach ($relativePath in $files) {
        $sourcePath = Join-Path $root $relativePath
        if (-not (Test-Path -LiteralPath $sourcePath -PathType Leaf)) {
            continue
        }

        $destinationPath = Join-Path $stagingProjectRoot $relativePath
        $destinationDir = Split-Path -Parent $destinationPath
        if ($destinationDir) {
            New-Item -ItemType Directory -Path $destinationDir -Force | Out-Null
        }

        Copy-Item -LiteralPath $sourcePath -Destination $destinationPath -Force
    }

    if (Test-Path -LiteralPath $resolvedOutputPath) {
        Remove-Item -LiteralPath $resolvedOutputPath -Force
    }

    $archiveItems = Get-ChildItem -LiteralPath $stagingRoot -Force
    Compress-Archive -Path $archiveItems.FullName -DestinationPath $resolvedOutputPath -CompressionLevel Optimal

    Write-Output "Created $resolvedOutputPath"
} finally {
    if (Test-Path -LiteralPath $stagingRoot) {
        Remove-Item -LiteralPath $stagingRoot -Recurse -Force
    }
}
