<template>
  <el-container class="layout-container">
    <el-header class="layout-header">
      <div class="logo">Ambed配置管理系统</div>
      <el-menu
        :default-active="activeMenu"
        mode="horizontal"
        router
        background-color="#409eff"
        text-color="#fff"
        active-text-color="#ffd04b"
        class="layout-menu"
      >
        <el-menu-item index="/reservation-logs">预约操作记录</el-menu-item>
        <el-menu-item index="/reminder-list">超期提醒查询</el-menu-item>
        <el-menu-item index="/system-config">系统配置管理</el-menu-item>
      </el-menu>
    </el-header>
    <el-main class="layout-main">
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const activeMenu = computed(() => route.path)
</script>

<style scoped>
.layout-container {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.layout-header {
  background-color: #409eff;
  padding: 0;
  display: flex;
  align-items: center;
}

.logo {
  color: #fff;
  font-size: 20px;
  font-weight: bold;
  padding: 0 30px;
  white-space: nowrap;
}

.layout-menu {
  flex: 1;
  border: none;
}

.layout-main {
  background-color: #f5f5f5;
  overflow: auto;
}
</style>
