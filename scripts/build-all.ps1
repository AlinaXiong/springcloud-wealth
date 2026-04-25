$root = Split-Path -Parent $PSScriptRoot
Set-Location $root
& "$root\mvnw.cmd" clean package -DskipTests
