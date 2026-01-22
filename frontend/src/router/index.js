import { createRouter, createWebHistory } from 'vue-router'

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
        path: '/system-config',
        name: 'SystemConfig',
        component: () => import('@/views/SystemConfig.vue'),
        meta: { title: '系统配置管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
