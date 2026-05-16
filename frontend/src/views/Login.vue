<template>
  <div class="min-h-screen w-full flex items-center justify-center bg-gray-900 relative overflow-hidden">
    <!-- Animated Background Shapes -->
    <div class="absolute top-0 left-0 w-full h-full overflow-hidden z-0">
      <div class="absolute top-[-10%] left-[-10%] w-96 h-96 bg-purple-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob"></div>
      <div class="absolute top-[-10%] right-[-10%] w-96 h-96 bg-indigo-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob animation-delay-2000"></div>
      <div class="absolute -bottom-32 left-20 w-96 h-96 bg-pink-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob animation-delay-4000"></div>
    </div>

    <div class="relative z-10 w-full max-w-md px-6">
      <div class="bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 rounded-2xl shadow-2xl p-8 transform transition-all duration-300 hover:shadow-purple-500/20">
        <div class="mb-10 text-center">
          <h1 class="text-4xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-purple-400 to-pink-400 tracking-tight mb-2">
            欢迎回来
          </h1>
          <p class="text-gray-400 text-sm">登录智能签到系统</p>
        </div>

        <form @submit.prevent="handleLogin" class="space-y-6">
          <div class="space-y-2">
            <label class="text-xs font-semibold text-gray-300 uppercase tracking-wider ml-1">用户名</label>
            <div class="relative group">
              <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                <svg class="h-5 w-5 text-gray-400 group-focus-within:text-purple-400 transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                </svg>
              </div>
              <input 
                v-model="username" 
                type="text" 
                class="w-full pl-11 pr-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-purple-500 focus:border-transparent transition-all duration-200" 
                placeholder="请输入用户名" 
                required 
              />
            </div>
          </div>

          <div class="space-y-2">
            <label class="text-xs font-semibold text-gray-300 uppercase tracking-wider ml-1">密码</label>
            <div class="relative group">
              <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                <svg class="h-5 w-5 text-gray-400 group-focus-within:text-purple-400 transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z" />
                </svg>
              </div>
              <input 
                v-model="password" 
                type="password" 
                class="w-full pl-11 pr-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-purple-500 focus:border-transparent transition-all duration-200" 
                placeholder="请输入密码" 
                required 
              />
            </div>
          </div>

          <button 
            type="submit" 
            class="w-full bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-500 hover:to-purple-500 text-white font-bold py-3.5 rounded-xl shadow-lg shadow-indigo-500/30 transform transition-all duration-200 hover:scale-[1.02] active:scale-[0.98] flex items-center justify-center space-x-2"
          >
            <span>登 录</span>
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 5l7 7m0 0l-7 7m7-7H3"></path></svg>
          </button>
        </form>

        <div class="mt-8 pt-6 border-t border-gray-700 text-center">
          <p class="text-gray-400 text-sm">
            还没有账号？ 
            <router-link to="/register" class="text-purple-400 font-semibold hover:text-purple-300 transition-colors no-underline">
              立即注册
            </router-link>
          </p>
        </div>
      </div>
    </div>
  </div>

  <BaseModal 
    :isOpen="showModal" 
    :title="modalTitle" 
    :message="modalMessage" 
    type="error" 
    @confirm="showModal = false" 
  />
</template>

<style scoped>
.animate-blob {
  animation: blob 7s infinite;
}
.animation-delay-2000 {
  animation-delay: 2s;
}
.animation-delay-4000 {
  animation-delay: 4s;
}
@keyframes blob {
  0% { transform: translate(0px, 0px) scale(1); }
  33% { transform: translate(30px, -50px) scale(1.1); }
  66% { transform: translate(-20px, 20px) scale(0.9); }
  100% { transform: translate(0px, 0px) scale(1); }
}
</style>

<script setup>
import { ref } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'
import BaseModal from '../components/BaseModal.vue'

const username = ref('')
const password = ref('')
const router = useRouter()
const showModal = ref(false)
const modalTitle = ref('')
const modalMessage = ref('')

const handleLogin = async () => {
  try {
    const res = await axios.post('/api/auth/login', {
      username: username.value,
      password: password.value
    })
    const { token, role, username: user, userId } = res.data
    localStorage.setItem('token', token)
    localStorage.setItem('user', JSON.stringify({ username: user, role, userId }))
    
    // Set axios default header
    axios.defaults.headers.common['Authorization'] = `Bearer ${token}`

    if (role === 'ADMIN') {
      router.push('/admin')
    } else {
      router.push('/dashboard')
    }
  } catch (e) {
    modalTitle.value = '登录失败'
    modalMessage.value = e.response?.data || '用户名或密码错误'
    showModal.value = true
  }
}
</script>
