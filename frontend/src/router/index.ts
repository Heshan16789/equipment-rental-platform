import { createRouter, createWebHashHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import EquipmentView from '../views/EquipmentView.vue'
import RegisterView from '../views/RegisterView.vue'
import DashboardView from '../views/DashboardView.vue'
import { currentUser } from '../lib/api'

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    { path: '/', name: 'home', component: HomeView },
    { path: '/login', name: 'login', component: LoginView, meta: { guest: true } },
    { path: '/register', name: 'register', component: RegisterView, meta: { guest: true } },
    { path: '/equipment', name: 'equipment', component: EquipmentView },
    { path: '/dashboard', name: 'dashboard', component: DashboardView, meta: { auth: true } },
    { path: '/:pathMatch(.*)*', redirect: '/' },
  ]
})

router.beforeEach(to => {
  const user = currentUser()
  if (to.meta.auth && !user) return { name: 'login', query: { redirect: to.fullPath } }
  if (to.meta.guest && user) return { name: 'dashboard' }
})

export default router