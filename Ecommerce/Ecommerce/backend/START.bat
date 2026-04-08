@echo off
REM Quick Start Script for eCommerce Backend

echo.
echo ==================================================
echo    ECOMMERCE BACKEND - QUICK START
echo ==================================================
echo.

REM Check Java
echo [1/3] Checking Java installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java not found! Install Java JDK 17+
    pause
    exit /b 1
)
echo OK: Java found

REM Check MySQL
echo [2/3] Checking MySQL installation...
mysql -u root -p root -e "USE ecommerce_db" >nul 2>&1
if errorlevel 1 (
    echo WARNING: Cannot connect to ecommerce_db
    echo Run: mysql -u root -p
    echo Then: CREATE DATABASE ecommerce_db;
    echo.
)
echo OK: Database check done

REM Start backend
echo [3/3] Starting Spring Boot backend...
echo.
cd /D "%~dp0"
mvn spring-boot:run

pause
