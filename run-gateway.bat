@echo off
title API Gateway (Port 8888)
cd /d "%~dp0backend\gateway"
echo ============================================================
echo Demarrage de l API Gateway sur le port 8888
echo Routes : http://localhost:8888/actuator/gateway/routes
echo ============================================================
call .\mvnw.cmd spring-boot:run
pause
