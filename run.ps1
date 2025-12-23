Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Система управления библиотекой" -ForegroundColor Cyan  
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "Проверка Java..." -ForegroundColor Yellow
try {
    $null = java -version 2>&1
    Write-Host "✓ Java найдена" -ForegroundColor Green
} catch {
    Write-Host "✗ Java не найдена!" -ForegroundColor Red
    Write-Host "Установите Java 17+ с https://adoptium.net/" -ForegroundColor Red
    Read-Host "Нажмите Enter для выхода"
    exit 1
}

Write-Host "Проверка Maven..." -ForegroundColor Yellow
try {
    $null = mvn -version 2>&1
    Write-Host "✓ Maven найден" -ForegroundColor Green
} catch {
    Write-Host "✗ Maven не найден!" -ForegroundColor Red
    Write-Host "Запустите check-setup.ps1 для автоматической установки" -ForegroundColor Red
    Read-Host "Нажмите Enter для выхода"
    exit 1
}

Write-Host ""
Write-Host "🚀 Запуск приложения..." -ForegroundColor Green
Write-Host "📱 Откройте браузер: http://localhost:8080" -ForegroundColor Cyan
Write-Host ""
Write-Host "Для остановки нажмите Ctrl+C" -ForegroundColor Yellow
Write-Host ""

mvn spring-boot:run