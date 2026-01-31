@echo off
REM RealNest - Start Script for Windows
REM This script starts the entire application stack

echo.
echo ==========================================
echo RealNest - Real Estate Platform
echo ==========================================
echo.

REM Check if Docker is installed
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo X Docker is not installed. Please install Docker first.
    echo   https://www.docker.com/products/docker-desktop
    pause
    exit /b 1
)

REM Check if Docker Compose is installed
docker-compose --version >nul 2>&1
if %errorlevel% neq 0 (
    echo X Docker Compose is not installed. Please install it first.
    pause
    exit /b 1
)

echo + Docker is installed
echo + Docker Compose is installed
echo.

REM Start the application
echo Starting RealNest Application...
echo.

docker-compose up -d

echo.
echo Waiting for services to start...
timeout /t 10 /nobreak

echo.
echo ==========================================
echo Service Status:
echo ==========================================

docker inspect -f "{{.State.Running}}" realnest-backend >nul 2>&1
if %errorlevel% equ 0 (
    echo + Backend: Running (http://localhost:8080)
) else (
    echo X Backend: Not running
)

docker inspect -f "{{.State.Running}}" realnest-frontend >nul 2>&1
if %errorlevel% equ 0 (
    echo + Frontend: Running (http://localhost:3000)
) else (
    echo X Frontend: Not running
)

echo.
echo ==========================================
echo Quick Links:
echo ==========================================
echo. 
echo Frontend:    http://localhost:3000
echo Backend:     http://localhost:8080
echo API Docs:    http://localhost:8080/swagger-ui/index.html
echo.
echo ==========================================
echo Test Credentials:
echo ==========================================
echo.
echo Email:       admin@test.com
echo Password:    admin123
echo Role:        ADMIN (or CUSTOMER)
echo.
echo ==========================================
echo.
echo For more help, see:
echo   - QUICKSTART.md for quick start guide
echo   - DEPLOYMENT.md for deployment options
echo   - README.md for full documentation
echo.
echo View logs with: docker-compose logs -f
echo Stop services with: docker-compose down
echo.
echo RealNest is ready! Open http://localhost:3000 in your browser.
echo.
pause
