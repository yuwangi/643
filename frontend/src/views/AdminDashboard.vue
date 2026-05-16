<template>
  <div class="min-h-screen w-full bg-gray-900 relative overflow-hidden text-gray-100 font-sans">
    <!-- Animated Background Shapes -->
    <div class="fixed top-0 left-0 w-full h-full overflow-hidden z-0 pointer-events-none">
      <div class="absolute top-[-10%] left-[-10%] w-96 h-96 bg-teal-900 rounded-full mix-blend-screen filter blur-[100px] opacity-20 animate-blob"></div>
      <div class="absolute top-[20%] right-[-10%] w-96 h-96 bg-blue-900 rounded-full mix-blend-screen filter blur-[100px] opacity-20 animate-blob animation-delay-2000"></div>
      <div class="absolute -bottom-32 left-20 w-96 h-96 bg-purple-900 rounded-full mix-blend-screen filter blur-[100px] opacity-20 animate-blob animation-delay-4000"></div>
    </div>

    <div class="relative z-10 max-w-6xl mx-auto p-6 space-y-8">
      <!-- Header -->
      <div class="flex flex-col md:flex-row justify-between items-center bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 p-8 rounded-2xl shadow-xl">
        <div class="mb-4 md:mb-0 text-center md:text-left">
          <h1 class="text-3xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-teal-400 to-blue-400">
            教师仪表盘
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

      <!-- Actions Grid -->
      <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
        <!-- Create Session Form -->
        <div class="bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 p-8 rounded-2xl shadow-xl md:col-span-1">
          <h2 class="text-xl font-bold mb-6 flex items-center text-teal-300">
            <svg class="w-6 h-6 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6"></path></svg>
            创建新课程
          </h2>
          <form @submit.prevent="createSession" class="space-y-5">
            <div>
              <label class="text-xs font-semibold text-gray-400 uppercase tracking-wider ml-1">课程名称</label>
              <input 
                v-model="newSession.name" 
                type="text" 
                class="w-full mt-1 px-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-teal-500 focus:border-transparent transition-all" 
                required 
              />
            </div>
            <div>
              <label class="text-xs font-semibold text-gray-400 uppercase tracking-wider ml-1">时长 (分钟)</label>
              <input 
                v-model="newSession.duration" 
                type="number" 
                class="w-full mt-1 px-4 py-3 bg-gray-800 bg-opacity-50 border border-gray-700 rounded-xl text-gray-100 placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-teal-500 focus:border-transparent transition-all" 
                required 
              />
            </div>
            <button type="submit" class="w-full bg-gradient-to-r from-teal-600 to-blue-600 hover:from-teal-500 hover:to-blue-500 text-white font-bold py-3 rounded-xl shadow-lg shadow-teal-500/30 transform transition-all duration-200 hover:scale-[1.02] active:scale-[0.98]">
              创建课程
            </button>
          </form>
        </div>

        <!-- Sessions List -->
        <div class="bg-white bg-opacity-5 backdrop-filter backdrop-blur-xl border border-white border-opacity-10 p-8 rounded-2xl shadow-xl md:col-span-2 flex flex-col">
          <h2 class="text-xl font-bold mb-6 flex items-center text-blue-300">
            <svg class="w-6 h-6 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"></path></svg>
            我的课程
          </h2>
          <div class="space-y-4 flex-grow overflow-y-auto max-h-[600px] pr-2 scrollbar-thin scrollbar-thumb-gray-700 scrollbar-track-gray-800">
            <div v-for="session in sessions" :key="session.id" class="group bg-gray-800 bg-opacity-40 border border-gray-700 p-5 rounded-xl flex justify-between items-center hover:bg-opacity-60 transition-all duration-200 hover:border-blue-500/50">
              <div>
                <h3 class="font-bold text-lg text-gray-100 group-hover:text-blue-300 transition-colors">{{ session.name }}</h3>
                <p class="text-xs text-gray-500 mt-1">创建时间: {{ formatTime(session.createdAt) }}</p>
                <div class="mt-2 inline-block px-3 py-1 bg-gray-900 rounded-lg text-teal-400 font-mono text-lg font-bold tracking-widest border border-gray-700">
                  {{ session.code }}
                </div>
              </div>
              <button @click="viewDetails(session)" class="bg-gray-700 text-gray-300 px-5 py-2.5 rounded-lg hover:bg-blue-600 hover:text-white transition-all duration-200 font-medium text-sm shadow-md">
                查看详情
              </button>
            </div>
          </div>
        </div>
      </div>

      <!-- Modal -->
      <div v-if="selectedSession" class="fixed inset-0 z-50 flex items-center justify-center p-4">
        <div class="absolute inset-0 bg-black bg-opacity-80 backdrop-filter backdrop-blur-sm" @click="selectedSession = null"></div>
        <div class="bg-gray-800 border border-gray-700 p-8 rounded-2xl shadow-2xl max-w-lg w-full relative z-10 transform transition-all scale-100">
          <div class="flex justify-between items-start mb-8">
             <h2 class="text-2xl font-bold text-transparent bg-clip-text bg-gradient-to-r from-teal-400 to-blue-400">{{ selectedSession.name }}</h2>
             <button @click="selectedSession = null" class="text-gray-400 hover:text-white transition-colors bg-gray-700 hover:bg-gray-600 rounded-full p-1">
               <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path></svg>
             </button>
          </div>
          
          <div class="flex flex-col items-center mb-10">
            <div class="bg-white p-4 rounded-xl shadow-inner border-4 border-teal-500/30 mb-4">
               <QrcodeVue :value="selectedSession.code" :size="200" level="H" />
            </div>
            <p class="text-gray-400 text-center text-sm font-mono mt-2 tracking-widest text-lg">{{ selectedSession.code }}</p>
            <p class="text-gray-500 text-center text-xs mt-1">扫描上方二维码进行签到</p>
          </div>

          <div class="border-t border-gray-700 pt-6">
            <h3 class="font-bold mb-4 text-gray-200 flex justify-between items-center">
              <span>已签到学生</span>
              <span class="bg-gray-700 px-2 py-0.5 rounded-full text-xs text-gray-300">{{ sessionRecords.length }}</span>
            </h3>
            <div class="max-h-48 overflow-y-auto space-y-2 pr-2 scrollbar-thin scrollbar-thumb-gray-600">
              <div v-for="rec in sessionRecords" :key="rec.id" class="flex justify-between text-sm p-3 bg-gray-700/50 rounded-lg hover:bg-gray-700 transition-colors">
                <span class="font-medium text-gray-200">{{ rec.user.username }}</span>
                <span class="text-gray-500 text-xs">{{ formatTime(rec.checkInTime) }}</span>
              </div>
              <p v-if="sessionRecords.length === 0" class="text-gray-500 italic text-center py-4">暂无学生签到。</p>
            </div>
          </div>
        </div>
      </div>

    </div>
    <BaseModal 
      :isOpen="showModal" 
      :title="modalTitle" 
      :message="modalMessage" 
      :type="modalType"
      @confirm="showModal = false" 
    />
  </div>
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

/* Custom Scrollbar */
.scrollbar-thin::-webkit-scrollbar {
  width: 6px;
}
.scrollbar-thin::-webkit-scrollbar-track {
  background: transparent; 
}
.scrollbar-thin::-webkit-scrollbar-thumb {
  background-color: rgba(75, 85, 99, 0.5); 
  border-radius: 20px;
}
</style>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'
import BaseModal from '../components/BaseModal.vue'
import QrcodeVue from 'qrcode.vue'

const user = ref(JSON.parse(localStorage.getItem('user') || '{}'))

const sessions = ref([])
const newSession = ref({ name: '', duration: 60 })
const selectedSession = ref(null)
const sessionRecords = ref([])
const router = useRouter()
const showModal = ref(false)
const modalTitle = ref('')
const modalMessage = ref('')
const modalType = ref('info')

const logout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  router.push('/login')
}

const formatTime = (isoString) => {
  return new Date(isoString).toLocaleString()
}

const fetchSessions = async () => {
  try {
    const res = await axios.get('/api/checkin/sessions')
    sessions.value = res.data
  } catch (e) {
    if (e.response && e.response.status === 403) {
      modalTitle.value = '拒绝访问'
      modalMessage.value = '登录已过期或权限不足，请重新登录'
      modalType.value = 'error'
      showModal.value = true
      setTimeout(() => router.push('/login'), 2000)
    }
  }
}

const createSession = async () => {
  try {
    await axios.post('/api/checkin/session', newSession.value)
    newSession.value = { name: '', duration: 60 }
    fetchSessions()
  } catch (e) {
    modalTitle.value = '错误'
    modalMessage.value = '创建课程失败'
    modalType.value = 'error'
    showModal.value = true
  }
}

const viewDetails = async (session) => {
  selectedSession.value = session
  sessionRecords.value = [] // clear previous
  try {
    const res = await axios.get(`/api/checkin/session/${session.id}/records`)
    sessionRecords.value = res.data
  } catch (e) {
    console.error(e)
  }
}

onMounted(fetchSessions)
</script>
