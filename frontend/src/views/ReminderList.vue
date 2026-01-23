<template>
  <div class="reminder-list-container">
    <el-card class="search-card">
      <el-form :inline="true" :model="queryForm" class="search-form">
        <el-form-item label="预约ID">
          <el-input v-model="queryForm.reservationId" placeholder="请输入预约ID" clearable />
        </el-form-item>
        <el-form-item label="提醒类型">
          <el-select v-model="queryForm.type" placeholder="请选择提醒类型" clearable>
            <el-option label="全部" :value="null" />
            <el-option label="提前提醒" value="提前提醒" />
            <el-option label="到时提醒" value="到时提醒" />
            <el-option label="超期提醒" value="超期提醒" />
          </el-select>
        </el-form-item>
        <el-form-item label="目标用户">
          <el-input v-model="queryForm.targetUserName" placeholder="请输入目标用户姓名" clearable />
        </el-form-item>
        <el-form-item label="提醒状态">
          <el-select v-model="queryForm.reminded" placeholder="请选择提醒状态" clearable>
            <el-option label="全部" :value="null" />
            <el-option label="未提醒" :value="false" />
            <el-option label="已提醒" :value="true" />
          </el-select>
        </el-form-item>
        <el-form-item label="提醒时间">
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
        <el-table-column prop="reminderId" label="提醒ID" width="150" />
        <el-table-column prop="reservationId" label="预约ID" width="150" />
        <el-table-column prop="type" label="提醒类型" width="120">
          <template #default="{ row }">
            <el-tag v-if="row.type === '提前提醒'" type="info">提前提醒</el-tag>
            <el-tag v-else-if="row.type === '到时提醒'" type="warning">到时提醒</el-tag>
            <el-tag v-else-if="row.type === '超期提醒'" type="danger">超期提醒</el-tag>
            <el-tag v-else type="default">{{ row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="message" label="提醒内容" min-width="300" show-overflow-tooltip />
        <el-table-column prop="targetUserName" label="目标用户" width="120" />
        <el-table-column prop="remindTime" label="提醒时间" width="180" />
        <el-table-column prop="reminded" label="提醒状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.reminded ? 'success' : 'info'">
              {{ row.reminded ? '已提醒' : '未提醒' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdTime" label="创建时间" width="180" />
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
import { reminderApi } from '@/api'

// 查询表单
const queryForm = reactive({
  reservationId: '',
  type: null,
  targetUserId: '',
  targetUserName: '',
  reminded: null,
  remindTimeStart: null,
  remindTimeEnd: null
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
    queryForm.remindTimeStart = value[0] + ' 00:00:00'
    queryForm.remindTimeEnd = value[1] + ' 23:59:59'
  } else {
    queryForm.remindTimeStart = null
    queryForm.remindTimeEnd = null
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
    const result = await reminderApi.queryPage(params)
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
  queryForm.type = null
  queryForm.targetUserId = ''
  queryForm.targetUserName = ''
  queryForm.reminded = null
  queryForm.remindTimeStart = null
  queryForm.remindTimeEnd = null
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
.reminder-list-container {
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
