Write-Host "=== Java Installation Check ===" -ForegroundColor Green

Write-Host "Current Java version:" -ForegroundColor Yellow
java -version

Write-Host "`nSearching for Java installations..." -ForegroundColor Yellow

# Check common installation paths
$paths = @(
    "C:\Program Files\Java\*",
    "C:\Program Files\Eclipse Adoptium\*",
    "C:\Program Files\OpenJDK\*",
    "C:\Program Files\Amazon Corretto\*"
)

foreach ($path in $paths) {
    if (Test-Path $path) {
        Write-Host "Found Java in: $path" -ForegroundColor Green
        Get-ChildItem $path | ForEach-Object { Write-Host "  - $($_.Name)" }
    }
}

Write-Host "`nCurrent PATH entries with 'java':" -ForegroundColor Yellow
$env:PATH -split ';' | Where-Object { $_ -like "*java*" } | ForEach-Object { Write-Host "  - $_" }

Write-Host "`nTo install Java 17:" -ForegroundColor Cyan
Write-Host "1. Download from: https://adoptium.net/temurin/releases/"
Write-Host "2. Choose: OpenJDK 17 (LTS) -> Windows x64 -> .msi"
Write-Host "3. Run installer and follow instructions"
Write-Host "4. Add to PATH: [Java Install Dir]\bin"