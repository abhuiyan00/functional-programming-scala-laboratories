[CmdletBinding()]
param()

$ErrorActionPreference = "Stop"
$projectRoot = Split-Path -Parent $PSScriptRoot
$requiredFiles = @(
    "project.scala",
    "README.md",
    "LICENSE",
    "NOTICE",
    "AGENTS.md",
    "TASKS.md",
    ".github/workflows/ci.yml",
    "docs/CONCEPT_MAP.md",
    "docs/CLEAN_ROOM_PROVENANCE.md",
    "docs/DESIGN_NOTES.md",
    "assets/README.md",
    "src/main/scala/fplab/LabError.scala",
    "src/main/scala/fplab/Recursion.scala",
    "src/main/scala/fplab/FunctionalList.scala",
    "src/main/scala/fplab/ImmutableCollections.scala",
    "src/main/scala/fplab/Expressions.scala",
    "src/main/scala/fplab/Trees.scala",
    "src/main/scala/fplab/Domain.scala",
    "src/main/scala/fplab/Concurrency.scala",
    "src/main/scala/fplab/Main.scala",
    "src/test/scala/fplab/RecursionSuite.test.scala",
    "src/test/scala/fplab/FunctionalListSuite.test.scala",
    "src/test/scala/fplab/ImmutableCollectionsSuite.test.scala",
    "src/test/scala/fplab/ExpressionSuite.test.scala",
    "src/test/scala/fplab/TreeSuite.test.scala",
    "src/test/scala/fplab/DomainSuite.test.scala",
    "src/test/scala/fplab/ConcurrencySuite.test.scala"
)

$missingFiles = $requiredFiles | Where-Object {
    -not (Test-Path -LiteralPath (Join-Path $projectRoot $_) -PathType Leaf)
}

$forbiddenExtensions = @(".class", ".jar", ".pdf", ".ppt", ".pptx", ".doc", ".docx", ".zip", ".rar", ".7z")
$ignoredDirectoryPattern = '[\\/](?:\.git|\.scala-build|\.bsp|\.metals|target|out)[\\/]'
$repositoryFiles = Get-ChildItem -LiteralPath $projectRoot -Recurse -File | Where-Object {
    $_.FullName -notmatch $ignoredDirectoryPattern
}
$forbiddenFiles = $repositoryFiles | Where-Object {
    $forbiddenExtensions -contains $_.Extension.ToLowerInvariant()
}

$scalaFiles = Get-ChildItem -LiteralPath (Join-Path $projectRoot "src") -Recurse -File -Filter "*.scala"
$duplicateGroups = $scalaFiles |
    Get-FileHash -Algorithm SHA256 |
    Group-Object Hash |
    Where-Object Count -gt 1

$problems = [System.Collections.Generic.List[string]]::new()
foreach ($missing in $missingFiles) {
    $problems.Add("missing required file: $missing")
}
foreach ($file in $forbiddenFiles) {
    $problems.Add("forbidden archived or compiled file: $($file.FullName)")
}
foreach ($group in $duplicateGroups) {
    $paths = ($group.Group.Path -join ", ")
    $problems.Add("exact duplicate Scala sources: $paths")
}

if ($scalaFiles.Count -lt 16) {
    $problems.Add("expected at least 16 Scala source and test files; found $($scalaFiles.Count)")
}

if ($problems.Count -gt 0) {
    Write-Output "Layout verification failed:"
    $problems | ForEach-Object { Write-Output "- $_" }
    exit 1
}

Write-Output "Layout verification passed: $($scalaFiles.Count) Scala files, no archived artifacts, no exact duplicate sources."
