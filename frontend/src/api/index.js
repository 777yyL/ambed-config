import request from '@/utils/request'

/**
 * 预约操作记录API
 */
export const reservationLogApi = {
  /**
   * 分页查询预约操作记录
   */
  queryPage(data) {
    return request({
      url: '/reservation-operation-logs/page',
      method: 'post',
      data
    })
  }
}

/**
 * 系统配置API（单配置模式）
 */
export const systemConfigApi = {
  /**
   * 获取系统配置
   */
  getSystemConfig() {
    return request({
      url: '/system-config',
      method: 'get'
    })
  },

  /**
   * 更新系统配置
   */
  updateConfig(data) {
    return request({
      url: '/system-config',
      method: 'put',
      data
    })
  }
}

/**
 * 超期提醒API
 */
export const reminderApi = {
  /**
   * 分页查询超期提醒记录
   */
  queryPage(data) {
    return request({
      url: '/reminders/page',
      method: 'post',
      data
    })
  }
}
