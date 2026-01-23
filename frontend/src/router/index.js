import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    component: () => import('@/views/Layout.vue'),
    redirect: '/reservation-logs',
    children: [
      {
        path: '/reservation-logs',
        name: 'ReservationLogs',
        component: () => import('@/views/ReservationLogs.vue'),
        meta: { title: '预约操作记录查询' }
      },
      {
        path: '/reminder-list',
        name: 'ReminderList',
        component: () => import('@/views/ReminderList.vue'),
        meta: { title: '超期提醒查询' }
      },
      {
        path: '/system-config',
        name: 'SystemConfig',
        component: () => import('@/views/SystemConfig.vue'),
        meta: { title: '系统配置管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHashHistory(), // 使用Hash模式，避免与后端路由冲突
  routes
})

export default router
