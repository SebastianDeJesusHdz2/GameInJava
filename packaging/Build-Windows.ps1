param(
    [Parameter(Mandatory)]
    [string] $JdkPath
)

$ErrorActionPreference = 'Stop'
$repo = Split-Path -Parent $PSScriptRoot
$jdk = (Resolve-Path -LiteralPath $JdkPath).Path
$csc = Join-Path $env:WINDIR 'Microsoft.NET/Framework64/v4.0.30319/csc.exe'
$buildRoot = (New-Item -ItemType Directory -Path (Join-Path $repo 'out') -Force).FullName
$stage = Join-Path $buildRoot ('windows-' + [Guid]::NewGuid().ToString('N'))
$classes = Join-Path $stage 'classes'
$payload = Join-Path $stage 'payload'
$runtime = Join-Path $payload 'runtime'
$jar = Join-Path $payload 'HikariRebellion.jar'
$archive = Join-Path $stage 'game.zip'
$launcher = Join-Path $stage 'HikariRebellion.exe'
$dist = Join-Path $repo 'dist'

function Invoke-BuildTool {
    param(
        [string] $Executable,
        [string[]] $ToolArguments
    )
    & $Executable @ToolArguments
    if ($LASTEXITCODE -ne 0) {
        throw "$Executable falló con el código $LASTEXITCODE"
    }
}

try {
    New-Item -ItemType Directory -Path $classes, $payload, $dist -Force | Out-Null
    $javaSources = Get-ChildItem -LiteralPath (Join-Path $repo 'src') -Recurse -Filter '*.java' -File
    $sourceList = Join-Path $stage 'java-sources.txt'
    $sourcePaths = @($javaSources | ForEach-Object { '"' + $_.FullName.Replace('\', '/') + '"' })
    [IO.File]::WriteAllLines($sourceList, [string[]] $sourcePaths, [Text.UTF8Encoding]::new($false))
    Invoke-BuildTool (Join-Path $jdk 'bin/javac.exe') @('-encoding', 'UTF-8', '-d', $classes, "@$sourceList")
    Invoke-BuildTool (Join-Path $jdk 'bin/jar.exe') @(
        '--create', '--file', $jar, '--main-class', 'MainPackage.Main',
        '-C', $classes, '.', '-C', (Join-Path $repo 'Resource'), '.', '-C', $repo, 'Licencias'
    )
    Invoke-BuildTool (Join-Path $jdk 'bin/jlink.exe') @(
        '--module-path', (Join-Path $jdk 'jmods'), '--add-modules', 'java.desktop',
        '--strip-debug', '--no-header-files', '--no-man-pages', '--output', $runtime
    )
    Copy-Item -LiteralPath (Join-Path $repo 'Licencias') -Destination $payload -Recurse
    Copy-Item -LiteralPath (Join-Path $jdk 'release') -Destination (Join-Path $payload 'Licencias/Temurin-release.txt')
    Add-Type -AssemblyName System.IO.Compression.FileSystem
    [IO.Compression.ZipFile]::CreateFromDirectory($payload, $archive, [IO.Compression.CompressionLevel]::Optimal, $false)
    Invoke-BuildTool $csc @(
        '/nologo', '/target:winexe', '/platform:x64', '/optimize+', '/codepage:65001',
        '/reference:System.IO.Compression.dll', '/reference:System.IO.Compression.FileSystem.dll',
        '/reference:System.Windows.Forms.dll', "/resource:$archive,GameArchive", "/out:$launcher",
        (Join-Path $PSScriptRoot 'WindowsLauncher.cs')
    )
    $output = Join-Path $dist 'HikariRebellion.exe'
    Copy-Item -LiteralPath $launcher -Destination $output -Force
    Get-Item -LiteralPath $output
}
finally {
    if (Test-Path -LiteralPath $stage) {
        $actualStage = (Resolve-Path -LiteralPath $stage).Path
        $prefix = $buildRoot.TrimEnd('\') + '\'
        if ($actualStage.StartsWith($prefix, [StringComparison]::OrdinalIgnoreCase)) {
            Remove-Item -LiteralPath $actualStage -Recurse -Force
        }
    }
}
