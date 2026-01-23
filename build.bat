@echo off
echo ==========================================
echo 前后端合并打包脚本
echo ==========================================
echo.

echo [1/4] 清理旧文件...
if exist "backend\src\main\resources\static" (
    rmdir /s /q "backend\src\main\resources\static"
)
echo 清理完成
echo.

echo [2/4] 打包前端项目...
cd frontend
call npm run build
if errorlevel 1 (
    echo 前端打包失败！
    pause
    exit /b 1
)
echo 前端打包完成
cd ..
echo.

echo [3/4] 复制前端资源到后端...
xcopy /s /e /i /y "frontend\dist" "backend\src\main\resources\static"
echo 复制完成
echo.

echo [4/4] 打包后端项目...
cd backend
call mvn clean package -DskipTests
if errorlevel 1 (
    echo 后端打包失败！
    pause
    exit /b 1
)
echo 后端打包完成
cd ..
echo.

echo ==========================================
echo 打包完成！
echo 可执行文件位置：backend\target\ambed-config-1.0.0.jar
echo 运行命令：java -jar backend\target\ambed-config-1.0.0.jar
echo 访问地址：http://localhost:8080
echo ==========================================
pause
