Write-Host "=== Setup Check ===" -ForegroundColor Green

Write-Host "Checking Java:" -ForegroundColor Yellow
try {
    java -version
    Write-Host "Java found" -ForegroundColor Green
} catch {
    Write-Host "Java not found" -ForegroundColor Red
}

Write-Host "Checking Maven:" -ForegroundColor Yellow  
try {
    mvn -version
    Write-Host "Maven found" -ForegroundColor Green
} catch {
    Write-Host "Maven not found" -ForegroundColor Red
}

Write-Host "Installation links:" -ForegroundColor Yellow
Write-Host "1. Java 17: https://adoptium.net/"
Write-Host "2. Maven: https://maven.apache.org/download.cgi"