# Автоматическая установка всех зависимостей для системы управления библиотекой
# Требует запуска от имени администратора

param(
    [switch]$Force
)

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Автоматическая установка" -ForegroundColor Cyan
Write-Host "   Система управления библиотекой" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Проверка прав администратора
$isAdmin = ([Security.Principal.WindowsPrincipal] [Security.Principal.WindowsIdentity]::GetCurrent()).IsInRole([Security.Principal.WindowsBuiltInRole] "Administrator")
if (-not $isAdmin) {
    Write-Host "⚠️  Требуются права администратора!" -ForegroundColor Red
    Write-Host "Перезапустите PowerShell от имени администратора" -ForegroundColor Yellow
    Read-Host "Нажмите Enter для выхода"
    exit 1
}

# Функция для проверки установки
function Test-Command($command) {
    try {
        & $command --version 2>$null | Out-Null
        return $true
    } catch {
        return $false
    }
}

# Установка Chocolatey (менеджер пакетов для Windows)
Write-Host "🍫 Проверка Chocolatey..." -ForegroundColor Yellow
if (-not (Get-Command choco -ErrorAction SilentlyContinue)) {
    Write-Host "Установка Chocolatey..." -ForegroundColor Green
    Set-ExecutionPolicy Bypass -Scope Process -Force
    [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
    iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
    refreshenv
} else {
    Write-Host "✓ Chocolatey уже установлен" -ForegroundColor Green
}

# Установка Java 17
Write-Host ""
Write-Host "☕ Проверка Java..." -ForegroundColor Yellow
if (-not (Test-Command java) -or $Force) {
    Write-Host "Установка Java 17..." -ForegroundColor Green
    choco install openjdk17 -y
    refreshenv
} else {
    Write-Host "✓ Java уже установлена" -ForegroundColor Green
}

# Установка Maven
Write-Host ""
Write-Host "📦 Проверка Maven..." -ForegroundColor Yellow
if (-not (Test-Command mvn) -or $Force) {
    Write-Host "Установка Maven..." -ForegroundColor Green
    choco install maven -y
    refreshenv
} else {
    Write-Host "✓ Maven уже установлен" -ForegroundColor Green
}

# Установка Git (если нужен)
Write-Host ""
Write-Host "🔧 Проверка Git..." -ForegroundColor Yellow
if (-not (Test-Command git) -or $Force) {
    Write-Host "Установка Git..." -ForegroundColor Green
    choco install git -y
    refreshenv
} else {
    Write-Host "✓ Git уже установлен" -ForegroundColor Green
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "   ✅ Установка завершена!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

# Финальная проверка
Write-Host "Проверка установленных версий:" -ForegroundColor Cyan
Write-Host ""

try {
    Write-Host "Java: " -NoNewline -ForegroundColor Yellow
    java -version 2>&1 | Select-Object -First 1
} catch {
    Write-Host "❌ Java не найдена" -ForegroundColor Red
}

try {
    Write-Host "Maven: " -NoNewline -ForegroundColor Yellow
    mvn -version | Select-Object -First 1
} catch {
    Write-Host "❌ Maven не найден" -ForegroundColor Red
}

try {
    Write-Host "Git: " -NoNewline -ForegroundColor Yellow
    git --version
} catch {
    Write-Host "❌ Git не найден" -ForegroundColor Red
}

Write-Host ""
Write-Host "🚀 Теперь можно запустить проект:" -ForegroundColor Green
Write-Host "   .\run.ps1" -ForegroundColor Cyan
Write-Host ""
Read-Host "Нажмите Enter для продолжения"