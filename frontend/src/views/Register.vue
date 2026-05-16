<template>
  <div class="min-h-screen w-full flex items-center justify-center bg-gray-900 relative overflow-hidden">
    <!-- Animated Background Shapes -->
    <div class="absolute top-0 left-0 w-full h-full overflow-hidden z-0">
      <div class="absolute top-[-10%] left-[-10%] w-96 h-96 bg-green-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob"></div>
      <div class="absolute top-[-10%] right-[-10%] w-96 h-96 bg-teal-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob animation-delay-2000"></div>
      <div class="absolute -bottom-32 left-20 w-96 h-96 bg-blue-600 rounded-full mix-blend-multiply filter blur-3xl opacity-30 animate-blob animation-delay-4000"></div>
    </div>

    <div class="relative z-10 w-full max-w-md px-6">
      <div class="bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 rounded-2xl shadow-2xl p-8 transform transition-all duration-300 hover:shadow-teal-500/20">
        <div class="mb-10 text-center">
          <h1 class="text-4xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-teal-400 to-emerald-400 tracking-tight mb-2">
            创建账号
          </h1>
          <p class="text-gray-400 text-sm">加入我们，体验智能签到</p>
        </div>

        <form @submit.prevent="handleRegister" class="space-y-6">
          <div class="space-y-2">
            <label class="text-xs font-semibold text-gray-300 uppercase tracking-wider ml-1">用户名</label>
            <div class="relative group">
              <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                <svg class="h-5 w-5 text-gray-400 group-focus-within:text-teal-400 transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                </svg>
              </div>
              <input 
                v-model="username" 
                type="text" 
                class="w-full pl-11 pr-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-teal-500 focus:border-transparent transition-all duration-200" 
                placeholder="设置您的用户名" 
                required 
              />
            </div>
          </div>

          <div class="space-y-2">
            <label class="text-xs font-semibold text-gray-300 uppercase tracking-wider ml-1">密码</label>
            <div class="relative group">
              <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                <svg class="h-5 w-5 text-gray-400 group-focus-within:text-teal-400 transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z" />
                </svg>
              </div>
              <input 
                v-model="password" 
                type="password" 
                class="w-full pl-11 pr-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-teal-500 focus:border-transparent transition-all duration-200" 
                placeholder="设置您的密码" 
                required 
              />
            </div>
          </div>

          <div class="space-y-2">
             <label class="text-xs font-semibold text-gray-300 uppercase tracking-wider ml-1">角色</label>
             <div class="relative group">
               <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                 <svg class="h-5 w-5 text-gray-400 group-focus-within:text-teal-400 transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                   <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" />
                 </svg>
               </div>
               <select v-model="role" class="w-full pl-11 pr-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 focus:outline-none focus:ring-2 focus:ring-teal-500 focus:border-transparent transition-all duration-200 appearance-none cursor-pointer">
                 <option value="STUDENT" class="bg-gray-800 text-gray-100">学生 (Student)</option>
                 <option value="ADMIN" class="bg-gray-800 text-gray-100">教师 (Teacher)</option>
               </select>
               <div class="absolute inset-y-0 right-0 flex items-center px-4 pointer-events-none">
                 <svg class="w-4 h-4 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path></svg>
               </div>
             </div>
          </div>

          <button 
            type="submit" 
            class="w-full bg-gradient-to-r from-teal-500 to-emerald-600 hover:from-teal-400 hover:to-emerald-500 text-white font-bold py-3.5 rounded-xl shadow-lg shadow-teal-500/30 transform transition-all duration-200 hover:scale-[1.02] active:scale-[0.98] flex items-center justify-center space-x-2"
          >
           <span>注册账号</span>
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M18 9v3m0 0v3m0-3h3m-3 0h-3m-2-5a4 4 0 11-8 0 4 4 0 018 0zM3 20a6 6 0 0112 0v1H3v-1z"></path></svg>
          </button>
        </form>

        <div class="mt-8 pt-6 border-t border-gray-700 text-center">
          <p class="text-gray-400 text-sm">
            已经有账号？ 
            <router-link to="/login" class="text-teal-400 font-semibold hover:text-teal-300 transition-colors no-underline">
              直接登录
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
const role = ref('STUDENT')
const router = useRouter()
const showModal = ref(false)
const modalTitle = ref('')
const modalMessage = ref('')

const handleRegister = async () => {
  try {
    const res = await axios.post('/api/auth/register', {
      username: username.value,
      password: password.value,
      role: role.value
    })
    const { token, role: userRole, username: user, userId } = res.data
    localStorage.setItem('token', token)
    localStorage.setItem('user', JSON.stringify({ username: user, role: userRole, userId }))
     
    // Set axios default
    axios.defaults.headers.common['Authorization'] = `Bearer ${token}`

    if (userRole === 'ADMIN') {
      router.push('/admin')
    } else {
      router.push('/dashboard')
    }
  } catch (e) {
    modalTitle.value = '注册失败'
    modalMessage.value = e.response?.data || '无法完成注册，请重试'
    showModal.value = true
  }
}
</script>
