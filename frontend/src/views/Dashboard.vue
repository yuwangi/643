<template>
  <div class="min-h-screen w-full bg-gray-900 relative overflow-hidden text-gray-100 font-sans">
    <!-- Animated Background Shapes -->
    <div class="fixed top-0 left-0 w-full h-full overflow-hidden z-0 pointer-events-none">
      <div class="absolute top-[-10%] left-[-10%] w-96 h-96 bg-purple-900 rounded-full mix-blend-screen filter blur-[100px] opacity-20 animate-blob"></div>
      <div class="absolute top-[20%] right-[-10%] w-96 h-96 bg-indigo-900 rounded-full mix-blend-screen filter blur-[100px] opacity-20 animate-blob animation-delay-2000"></div>
      <div class="absolute -bottom-32 left-20 w-96 h-96 bg-blue-900 rounded-full mix-blend-screen filter blur-[100px] opacity-20 animate-blob animation-delay-4000"></div>
    </div>

    <div class="relative z-10 max-w-5xl mx-auto p-6 space-y-8">
      <!-- Header -->
      <div class="flex flex-col md:flex-row justify-between items-center bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 p-8 rounded-2xl shadow-xl">
        <div class="mb-4 md:mb-0 text-center md:text-left">
          <h1 class="text-3xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-purple-400 to-pink-400">
            学生仪表盘
          </h1>
          <p class="text-gray-400 mt-1">欢迎回来, {{ user.username }}</p>
        </div>
        <button 
          @click="logout" 
          class="group relative px-6 py-2.5 overflow-hidden rounded-xl bg-red-500/10 text-red-400 border border-red-500/20 hover:bg-red-500 hover:text-white transition-all duration-300"
        >
          <span class="relative z-10 font-semibold">退出登录</span>
        </button>
      </div>

      <!-- Main Content Grid -->
      <div class="grid grid-cols-1 lg:grid-cols-3 gap-8">
        
        <!-- Check-in Action Card -->
        <div class="lg:col-span-1 bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 p-8 rounded-2xl shadow-xl flex flex-col justify-center">
          <h2 class="text-2xl font-bold mb-6 flex items-center">
            <span class="bg-indigo-500 w-1.5 h-6 rounded-full mr-3"></span>
            快速签到
          </h2>
          <div class="space-y-4">
            <div class="relative group">
               <div class="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                <svg class="h-5 w-5 text-gray-400 group-focus-within:text-purple-400 transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v1m6 11h2m-6 0h-2v4m0-11v3m0 0h.01M12 12h4.01M16 20h4M4 12h4m12 0h.01M5 8h2a1 1 0 001-1V5a1 1 0 00-1-1H5a1 1 0 00-1 1v2a1 1 0 001 1zm12 0h2a1 1 0 001-1V5a1 1 0 00-1-1h-2a1 1 0 00-1 1v2a1 1 0 001 1zM5 20h2a1 1 0 001-1v-2a1 1 0 00-1-1H5a1 1 0 00-1 1v2a1 1 0 001 1z" />
                </svg>
              </div>
              <input 
                v-model="code" 
                type="text" 
                placeholder="在此输入签到码" 
                class="w-full pl-11 pr-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-purple-500 focus:border-transparent transition-all" 
              />
            </div>
            <button 
              @click="doCheckIn" 
              class="w-full bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-500 hover:to-purple-500 text-white font-bold py-3 rounded-xl shadow-lg shadow-indigo-500/30 transform transition-all duration-200 hover:scale-[1.02] active:scale-[0.98]"
            >
              提交签到
            </button>
            <div class="relative flex py-2 items-center">
                <div class="flex-grow border-t border-gray-700"></div>
                <span class="flex-shrink-0 mx-4 text-gray-500 text-xs uppercase">或者</span>
                <div class="flex-grow border-t border-gray-700"></div>
            </div>
            <button 
              @click="startScan"
              class="w-full bg-gray-700 hover:bg-gray-600 text-gray-200 font-bold py-3 rounded-xl shadow-lg border border-gray-600 transition-all duration-200 flex items-center justify-center space-x-2"
            >
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 9a2 2 0 012-2h.93a2 2 0 001.664-.89l.812-1.22A2 2 0 0110.07 4h3.86a2 2 0 011.664.89l.812 1.22A2 2 0 0018.07 7H19a2 2 0 012 2v9a2 2 0 01-2 2H5a2 2 0 01-2-2V9z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 13a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
              <span>扫描二维码</span>
            </button>
          </div>
        </div>

        <!-- History Card -->
        <div class="lg:col-span-2 bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 p-8 rounded-2xl shadow-xl flex flex-col">
          <h2 class="text-2xl font-bold mb-6 flex items-center">
            <span class="bg-purple-500 w-1.5 h-6 rounded-full mr-3"></span>
            签到记录
          </h2>
          <div class="flex-grow overflow-x-auto">
            <table class="w-full text-left border-collapse">
              <thead>
                <tr class="text-gray-400 text-xs uppercase tracking-wider border-b border-gray-700">
                  <th class="p-4 font-semibold">课程 / 场次</th>
                  <th class="p-4 font-semibold">时间</th>
                  <th class="p-4 font-semibold">状态</th>
                </tr>
              </thead>
              <tbody class="divide-y divide-gray-700 text-gray-300">
                <tr v-for="record in records" :key="record.id" class="hover:bg-white hover:bg-opacity-5 transition duration-150">
                  <td class="p-4 font-medium text-white">{{ record.session.name }}</td>
                  <td class="p-4">{{ formatTime(record.checkInTime) }}</td>
                  <td class="p-4">
                    <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-green-500/10 text-green-400 border border-green-500/20">
                      已签到
                    </span>
                  </td>
                </tr>
                <tr v-if="records.length === 0">
                  <td colspan="3" class="p-12 text-center text-gray-500 italic">暂无签到记录</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

      </div>
    </div>
  </div>

  <div v-if="showScanner" class="fixed inset-0 z-50 flex items-center justify-center p-4">
    <div class="absolute inset-0 bg-black bg-opacity-90 backdrop-filter backdrop-blur-sm" @click="stopScanner"></div>
    <div class="relative z-10 w-full max-w-md bg-gray-800 rounded-2xl p-6 shadow-2xl border border-gray-700">
      <div class="flex justify-between items-center mb-4">
        <h3 class="text-xl font-bold text-gray-100">扫描二维码</h3>
        <button @click="stopScanner" class="text-gray-400 hover:text-white">
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path></svg>
        </button>
      </div>
      <div class="relative bg-black rounded-lg overflow-hidden border-2 border-dashed border-gray-600 min-h-[300px] flex items-center justify-center">
         <div v-show="isLoadingCamera" class="absolute inset-0 z-20 flex flex-col items-center justify-center bg-gray-900 bg-opacity-80 pb-4">
            <svg class="animate-spin h-10 w-10 text-purple-500 mb-3" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
              <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
              <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
            </svg>
            <span class="text-purple-400 font-medium animate-pulse">正在启动摄像头...</span>
         </div>
         <div id="reader" class="w-full h-full"></div>
      </div>
      <p class="text-gray-400 text-center mt-4 text-sm">请对准教师展示的二维码</p>
    </div>
  </div>

  <BaseModal 
    :isOpen="showModal" 
    :title="modalTitle" 
    :message="modalMessage" 
    :type="modalType"
    @confirm="showModal = false" 
  />
</template>

<style scoped>
.animate-blob {
  animation: blob 10s infinite;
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
import { ref, onMounted, onBeforeUnmount } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'
import BaseModal from '../components/BaseModal.vue'
import { Html5Qrcode } from 'html5-qrcode'

const user = ref(JSON.parse(localStorage.getItem('user') || '{}'))
const code = ref('')
const records = ref([])
const router = useRouter()
const showModal = ref(false)
const modalTitle = ref('')
const modalMessage = ref('')
const modalType = ref('info')

const showScanner = ref(false)
const isLoadingCamera = ref(false) // New loading state
let html5QrCode = null // renamed for clarity

const logout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  router.push('/login')
}

const formatTime = (isoString) => {
  return new Date(isoString).toLocaleString()
}

const doCheckIn = async () => {
  if (!code.value) {
    modalTitle.value = '提示'
    modalMessage.value = '请输入签到码'
    modalType.value = 'error'
    showModal.value = true
    return
  }
  try {
    await axios.post('/api/checkin/scan', { code: code.value })
    modalTitle.value = '成功'
    modalMessage.value = '签到成功！'
    modalType.value = 'success'
    showModal.value = true
    code.value = ''
    fetchRecords()
  } catch (e) {
    modalTitle.value = '签到失败'
    modalMessage.value = e.response?.data || '无法完成签到，请重试'
    modalType.value = 'error'
    showModal.value = true
  }
}

const startScan = async () => {
  // Check for Secure Context (HTTPS or localhost)
  if (!window.isSecureContext) {
    modalTitle.value = '环境不安全'
    modalMessage.value = '摄像头访问需要 HTTPS 环境或 localhost。当前环境不安全，浏览器已阻止摄像头启动。'
    modalType.value = 'error'
    showModal.value = true
    return
  }

  // Check for MediaDevices API
  if (!navigator.mediaDevices || !navigator.mediaDevices.getUserMedia) {
    modalTitle.value = '不支持'
    modalMessage.value = '您的浏览器不支持访问摄像头，或没有权限。请尝试使用现代浏览器（如 Chrome, Safari）并检查权限设置。'
    modalType.value = 'error'
    showModal.value = true
    return
  }

  showScanner.value = true
  isLoadingCamera.value = true
  
  // Wait for DOM
  setTimeout(async () => {
    try {
        html5QrCode = new Html5Qrcode("reader")
        await html5QrCode.start(
            { facingMode: "environment" }, 
            { fps: 10, qrbox: 250 }, 
            onScanSuccess, 
            onScanFailure // Optional, handles per-frame errors
        )
        isLoadingCamera.value = false
    } catch (err) {
        console.error("Camera start error:", err)
        isLoadingCamera.value = false
        showScanner.value = false
        
        modalTitle.value = '启动失败'
        modalMessage.value = '无法启动摄像头: ' + err
        modalType.value = 'error'
        showModal.value = true
    }
  }, 100)
}

const stopScanner = async () => {
  if (html5QrCode) {
    try {
        await html5QrCode.stop()
        html5QrCode.clear()
    } catch (err) {
        console.error("Failed to stop html5QrCode.", err)
    }
    html5QrCode = null
  }
  showScanner.value = false
  isLoadingCamera.value = false
}

const onScanSuccess = (decodedText, decodedResult) => {
  // Handle the scanned code as you like, for example:
  code.value = decodedText
  stopScanner()
  doCheckIn()
}

const onScanFailure = (error) => {
  // handle scan failure, usually better to ignore and keep scanning.
  // console.warn(`Code scan error = ${error}`);
}

const fetchRecords = async () => {
  try {
    const res = await axios.get('/api/checkin/sessions')
    records.value = res.data
  } catch (e) {
    console.error(e)
  }
}

onMounted(fetchRecords)
onBeforeUnmount(() => {
  stopScanner()
})
</script>
