#!/bin/bash

echo "=========================================="
echo "Ambed配置管理系统 - 启动脚本"
echo "=========================================="
echo ""

echo "[1/2] 启动后端服务..."
cd backend
gnome-terminal -- bash -c "mvn spring-boot:run; exec bash"
echo "后端服务正在启动，请等待..."
sleep 10

echo ""
echo "[2/2] 启动前端服务..."
cd ../frontend
gnome-terminal -- bash -c "npm run dev; exec bash"

echo ""
echo "=========================================="
echo "启动完成！"
echo "后端地址: http://localhost:8080/api"
echo "前端地址: http://localhost:3000"
echo "API文档: http://localhost:8080/api/swagger-ui.html"
echo "=========================================="
