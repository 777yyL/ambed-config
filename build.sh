#!/bin/bash

echo "=========================================="
echo "前后端合并打包脚本"
echo "=========================================="
echo ""

echo "[1/4] 清理旧文件..."
if [ -d "backend/src/main/resources/static" ]; then
    rm -rf "backend/src/main/resources/static"
fi
echo "清理完成"
echo ""

echo "[2/4] 打包前端项目..."
cd frontend
npm run build
if [ $? -ne 0 ]; then
    echo "前端打包失败！"
    exit 1
fi
echo "前端打包完成"
cd ..
echo ""

echo "[3/4] 复制前端资源到后端..."
cp -r frontend/dist backend/src/main/resources/static
echo "复制完成"
echo ""

echo "[4/4] 打包后端项目..."
cd backend
mvn clean package -DskipTests
if [ $? -ne 0 ]; then
    echo "后端打包失败！"
    exit 1
fi
echo "后端打包完成"
cd ..
echo ""

echo "=========================================="
echo "打包完成！"
echo "可执行文件位置：backend/target/ambed-config-1.0.0.jar"
echo "运行命令：java -jar backend/target/ambed-config-1.0.0.jar"
echo "访问地址：http://localhost:8080"
echo "=========================================="
