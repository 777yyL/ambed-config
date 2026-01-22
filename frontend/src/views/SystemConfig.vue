<template>
  <div class="system-config-container">
    <el-card class="config-card">
      <template #header>
        <div class="card-header">
          <span>系统配置管理</span>
          <el-button type="primary" @click="handleFetchData" :icon="Refresh">刷新</el-button>
        </div>
      </template>

      <el-form
        v-if="configData"
        ref="configFormRef"
        :model="configForm"
        :rules="rules"
        label-width="180px"
        class="config-form"
      >
        <el-divider content-position="left">
          <h3>基础配置</h3>
        </el-divider>

        <el-form-item label="配置ID" prop="id">
          <el-input v-model="configForm.id" disabled />
        </el-form-item>

        <el-form-item label="看板标题" prop="titleName">
          <el-input v-model="configForm.titleName" placeholder="请输入看板标题名称" clearable style="width: 400px" />
          <div class="field-description">留置看板的显示标题</div>
        </el-form-item>

        <el-form-item label="刷新间隔" prop="refreshInterval">
          <el-input-number
            v-model="configForm.refreshInterval"
            :min="1"
            :max="3600"
            controls-position="right"
          />
          <span class="unit-text">秒</span>
          <div class="field-description">看板数据自动刷新的时间间隔，默认30秒</div>
        </el-form-item>

        <el-form-item label="滚动行数" prop="lines">
          <el-input-number
            v-model="configForm.lines"
            :min="1"
            :max="100"
            controls-position="right"
          />
          <div class="field-description">每次滚动的行数，默认为2行</div>
        </el-form-item>

        <el-form-item label="滚动速度" prop="step">
          <el-input-number
            v-model="configForm.step"
            :min="0.01"
            :max="1.0"
            :step="0.01"
            :precision="2"
            controls-position="right"
          />
          <div class="field-description">
            <el-tooltip effect="dark" placement="right">
              <template #content>
                滚动速度范围：0-1<br/>
                值越大，滚动速度越快<br/>
                默认值：0.5
              </template>
              <el-icon class="info-icon"><QuestionFilled /></el-icon>
            </el-tooltip>
            <span>值越大滚动越快（范围0-1），默认0.5</span>
          </div>
        </el-form-item>

        <el-form-item label="停顿时间" prop="delay">
          <el-input-number
            v-model="configForm.delay"
            :min="0"
            :max="60000"
            :step="100"
            controls-position="right"
          />
          <span class="unit-text">毫秒</span>
          <div class="field-description">滚动后的停顿时间，默认1000毫秒（1秒）</div>
        </el-form-item>

        <el-divider content-position="left">
          <h3>超期提醒配置</h3>
        </el-divider>

        <el-form-item label="开启超期提醒" prop="enableReminder">
          <el-switch
            v-model="configForm.enableReminder"
            active-text="开启"
            inactive-text="关闭"
          />
          <div class="field-description">开启后将根据配置时间发送超期提醒通知</div>
        </el-form-item>

        <template v-if="configForm.enableReminder">
          <el-form-item label="提前提醒时间" prop="remindAdvanceMinutes">
            <el-input-number
              v-model="configForm.remindAdvanceMinutes"
              :min="1"
              :max="1440"
              controls-position="right"
            />
            <span class="unit-text">分钟</span>
            <div class="field-description">在预约到期前多少分钟发送提醒，默认30分钟</div>
          </el-form-item>

          <el-form-item label="提醒内容" prop="remindContent">
            <el-input
              v-model="configForm.remindContent"
              type="textarea"
              :rows="3"
              placeholder="请输入提前提醒内容"
              clearable
              style="width: 500px"
            />
            <div class="field-description">预约到期前发送的提醒消息内容</div>
          </el-form-item>

          <el-form-item label="到时提醒内容" prop="dueRemindContent">
            <el-input
              v-model="configForm.dueRemindContent"
              type="textarea"
              :rows="3"
              placeholder="请输入到时提醒内容"
              clearable
              style="width: 500px"
            />
            <div class="field-description">预约刚好到期时发送的提醒消息内容</div>
          </el-form-item>

          <el-form-item label="超期提醒内容" prop="overdueRemindContent">
            <el-input
              v-model="configForm.overdueRemindContent"
              type="textarea"
              :rows="3"
              placeholder="请输入超期提醒内容"
              clearable
              style="width: 500px"
            />
            <div class="field-description">预约已超期时发送的提醒消息内容</div>
          </el-form-item>
        </template>

        <el-form-item label="更新用户" prop="updateUser">
          <el-input v-model="configForm.updateUser" placeholder="请输入更新用户" clearable style="width: 400px" />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="submitLoading" size="large">
            保存配置
          </el-button>
          <el-button @click="handleFetchData" size="large">重置</el-button>
        </el-form-item>

        <el-divider />

        <el-form-item label="最后更新信息">
          <div class="info-text">
            <p><strong>创建时间：</strong>{{ configData.createTime }}</p>
            <p><strong>更新时间：</strong>{{ configData.updateTime }}</p>
            <p><strong>创建用户：</strong>{{ configData.createUser || '-' }}</p>
          </div>
        </el-form-item>
      </el-form>

      <el-empty v-else description="暂无配置数据" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Refresh, QuestionFilled } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { systemConfigApi } from '@/api'

// 配置数据
const configData = ref(null)
const configFormRef = ref(null)
const submitLoading = ref(false)

// 配置表单
const configForm = reactive({
  id: 'default-config',
  titleName: '',
  refreshInterval: 30,
  lines: 2,
  step: 0.5,
  delay: 1000,
  enableReminder: false,
  remindAdvanceMinutes: 30,
  remindContent: '',
  dueRemindContent: '',
  overdueRemindContent: '',
  updateUser: ''
})

// 表单验证规则
const rules = {
  titleName: [{ required: true, message: '标题名称不能为空', trigger: 'blur' }],
  refreshInterval: [{ required: true, message: '刷新间隔不能为空', trigger: 'blur' }],
  lines: [{ required: true, message: '行数不能为空', trigger: 'blur' }],
  step: [{ required: true, message: '步长不能为空', trigger: 'blur' }],
  delay: [{ required: true, message: '延迟不能为空', trigger: 'blur' }],
  remindAdvanceMinutes: [{ required: true, message: '提前提醒时间不能为空', trigger: 'blur' }],
  remindContent: [{ required: true, message: '提醒内容不能为空', trigger: 'blur' }],
  dueRemindContent: [{ required: true, message: '到时提醒内容不能为空', trigger: 'blur' }],
  overdueRemindContent: [{ required: true, message: '超期提醒内容不能为空', trigger: 'blur' }],
  updateUser: [{ required: true, message: '更新用户不能为空', trigger: 'blur' }]
}

// 获取配置
const handleFetchData = async () => {
  try {
    const result = await systemConfigApi.getSystemConfig()
    configData.value = result

    // 填充表单
    Object.assign(configForm, {
      id: result.id,
      titleName: result.titleName || '',
      refreshInterval: result.refreshInterval || 30,
      lines: result.lines || 2,
      step: result.step || 0.5,
      delay: result.delay || 1000,
      enableReminder: result.enableReminder || false,
      remindAdvanceMinutes: result.remindAdvanceMinutes || 30,
      remindContent: result.remindContent || '',
      dueRemindContent: result.dueRemindContent || '',
      overdueRemindContent: result.overdueRemindContent || '',
      updateUser: result.updateUser || ''
    })
  } catch (error) {
    console.error('获取配置失败:', error)
  }
}

// 提交
const handleSubmit = async () => {
  try {
    await configFormRef.value.validate()
    submitLoading.value = true

    await systemConfigApi.updateConfig(configForm)

    ElMessage.success('配置保存成功')
    handleFetchData()
  } catch (error) {
    if (error !== false) {
      console.error('保存配置失败:', error)
    }
  } finally {
    submitLoading.value = false
  }
}

// 初始化
onMounted(() => {
  handleFetchData()
})
</script>

<style scoped>
.system-config-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.config-card {
  min-height: 500px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
}

.config-form {
  padding: 20px 0;
}

.config-form :deep(.el-divider__text) {
  font-size: 16px;
  font-weight: bold;
  color: #409eff;
}

.config-form h3 {
  margin: 0;
}

.unit-text {
  margin-left: 10px;
  color: #999;
  font-size: 14px;
}

.field-description {
  margin-top: 4px;
  color: #909399;
  font-size: 12px;
  line-height: 1.5;
  display: flex;
  align-items: center;
}

.info-icon {
  margin-right: 4px;
  color: #409eff;
  cursor: help;
  font-size: 14px;
}

.info-text {
  color: #606266;
  line-height: 1.8;
}

.info-text p {
  margin: 5px 0;
}

.info-text strong {
  color: #303133;
  display: inline-block;
  min-width: 120px;
}
</style>
