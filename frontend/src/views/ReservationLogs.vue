<template>
  <div class="reservation-logs-container">
    <el-card class="search-card">
      <el-form :inline="true" :model="queryForm" class="search-form">
        <el-form-item label="预约ID">
          <el-input v-model="queryForm.reservationId" placeholder="请输入预约ID" clearable />
        </el-form-item>
        <el-form-item label="操作类型">
          <el-select v-model="queryForm.operationType" placeholder="请选择操作类型" clearable>
            <el-option label="全部" :value="null" />
            <el-option label="类型1" :value="1" />
            <el-option label="类型2" :value="2" />
            <el-option label="类型3" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="操作状态">
          <el-select v-model="queryForm.operationStatus" placeholder="请选择操作状态" clearable>
            <el-option label="全部" :value="null" />
            <el-option label="成功" :value="1" />
            <el-option label="失败" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item label="创建用户">
          <el-input v-model="queryForm.createUser" placeholder="请输入创建用户" clearable />
        </el-form-item>
        <el-form-item label="创建时间">
          <el-date-picker
            v-model="dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
            @change="handleDateChange"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleQuery" :icon="Search">查询</el-button>
          <el-button @click="handleReset" :icon="Refresh">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card class="table-card">
      <el-table :data="tableData" v-loading="loading" border stripe>
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="reservationId" label="预约ID" width="150" />
        <el-table-column prop="operationType" label="操作类型" width="100" />
        <el-table-column prop="operationDesc" label="操作描述" min-width="200" show-overflow-tooltip />
        <el-table-column prop="operationStatus" label="操作状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.operationStatus === 1 ? 'success' : 'danger'">
              {{ row.operationStatus === 1 ? '成功' : '失败' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="failureReason" label="失败原因" min-width="150" show-overflow-tooltip />
        <el-table-column prop="remark" label="备注" min-width="150" show-overflow-tooltip />
        <el-table-column prop="createUser" label="创建用户" width="120" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
      </el-table>

      <el-pagination
        v-model:current-page="pagination.current"
        v-model:page-size="pagination.size"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleQuery"
        @current-change="handleQuery"
        class="pagination"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Refresh } from '@element-plus/icons-vue'
import { reservationLogApi } from '@/api'

// 查询表单
const queryForm = reactive({
  reservationId: '',
  operationType: null,
  operationStatus: null,
  createUser: '',
  createTimeStart: null,
  createTimeEnd: null
})

const dateRange = ref([])

// 表格数据
const tableData = ref([])
const loading = ref(false)

// 分页
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 处理日期范围变化
const handleDateChange = (value) => {
  if (value && value.length === 2) {
    queryForm.createTimeStart = value[0] + ' 00:00:00'
    queryForm.createTimeEnd = value[1] + ' 23:59:59'
  } else {
    queryForm.createTimeStart = null
    queryForm.createTimeEnd = null
  }
}

// 查询
const handleQuery = async () => {
  loading.value = true
  try {
    const params = {
      ...queryForm,
      current: pagination.current,
      size: pagination.size
    }
    const result = await reservationLogApi.queryPage(params)
    tableData.value = result.records || []
    pagination.total = result.total || 0
  } catch (error) {
    console.error('查询失败:', error)
  } finally {
    loading.value = false
  }
}

// 重置
const handleReset = () => {
  queryForm.reservationId = ''
  queryForm.operationType = null
  queryForm.operationStatus = null
  queryForm.createUser = ''
  queryForm.createTimeStart = null
  queryForm.createTimeEnd = null
  dateRange.value = []
  pagination.current = 1
  handleQuery()
}

// 初始化
onMounted(() => {
  handleQuery()
})
</script>

<style scoped>
.reservation-logs-container {
  padding: 20px;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.search-card {
  margin-bottom: 20px;
}

.search-form {
  display: flex;
  flex-wrap: wrap;
}

.table-card {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.table-card :deep(.el-card__body) {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.el-table {
  flex: 1;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
