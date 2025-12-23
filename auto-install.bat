@echo off
echo ========================================
echo    Автоматическая установка
echo    Система управления библиотекой  
echo ========================================
echo.

echo Этот скрипт установит:
echo - Java 17
echo - Maven
echo - Git
echo.
echo Требуется подключение к интернету!
echo.
pause

echo Проверка Chocolatey...
choco --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Установка Chocolatey...
    powershell -Command "Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))"
    call refreshenv
)

echo Установка Java 17...
choco install openjdk17 -y
call refreshenv

echo Установка Maven...
choco install maven -y  
call refreshenv

echo Установка Git...
choco install git -y
call refreshenv

echo.
echo ========================================
echo    Установка завершена!
echo ========================================
echo.

echo Проверка версий:
java -version
echo.
mvn -version
echo.
git --version
echo.

echo Теперь можно запустить: run.bat
pause