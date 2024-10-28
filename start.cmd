@echo off
REM Navigate to the Spring Boot module directory

cd app/restserver
if %errorlevel% neq 0 (
    echo Spring Boot module not found
    exit /b
)

REM Start the Spring Boot server
start mvn spring-boot:run

REM Wait for a few seconds to ensure the server starts
timeout /t 8 /nobreak

cd ..

REM Navigate to the JavaFX module directory
cd fxui
if %errorlevel% neq 0 (
    echo JavaFX module not found
    exit /b
)

REM Start the JavaFX application
mvn clean javafx:run -Premoteapp
