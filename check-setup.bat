@echo off
echo === Setup Check ===
echo.

echo Checking Java:
java -version 2>nul
if %errorlevel% == 0 (
    echo Java found
) else (
    echo Java not found
)
echo.

echo Checking Maven:
mvn -version 2>nul
if %errorlevel% == 0 (
    echo Maven found
) else (
    echo Maven not found
)
echo.

echo Installation needed:
echo 1. Java 17: https://adoptium.net/
echo 2. Maven: https://maven.apache.org/download.cgi
echo.
echo See INSTALL.md for detailed instructions
pause