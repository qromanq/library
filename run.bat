@echo off
:start
echo ========================================
echo   Система управления библиотекой
echo ========================================
echo.

echo Проверка Java...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ОШИБКА: Java не найдена!
    echo.
    echo Хотите автоматически установить все необходимое?
    echo 1. Да - запустить auto-install.bat
    echo 2. Нет - установить вручную
    echo.
    choice /c 12 /m "Выберите вариант"
    if %errorlevel%==1 (
        echo Запуск автоматической установки...
        call auto-install.bat
        echo Перезапуск приложения...
        goto :start
    ) else (
        echo Установите Java 17+ с https://adoptium.net/
        pause
        exit /b 1
    )
)

echo Проверка Maven...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ОШИБКА: Maven не найден!
    echo.
    echo Хотите автоматически установить все необходимое?
    echo 1. Да - запустить auto-install.bat  
    echo 2. Нет - установить вручную
    echo.
    choice /c 12 /m "Выберите вариант"
    if %errorlevel%==1 (
        echo Запуск автоматической установки...
        call auto-install.bat
        echo Перезапуск приложения...
        goto :start
    ) else (
        echo Установите Maven с https://maven.apache.org/download.cgi
        pause
        exit /b 1
    )
)

echo.
echo Запуск приложения...
echo Откройте браузер: http://localhost:8080
echo.
echo Для остановки нажмите Ctrl+C
echo.

mvn spring-boot:run