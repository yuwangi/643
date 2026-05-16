<template>
  <div v-if="isOpen" class="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50 backdrop-blur-sm transition-opacity duration-300">
    <div class="bg-white rounded-lg shadow-xl w-full max-w-sm mx-4 transform transition-all scale-100 p-6 relative">
      <h3 :class="titleClass" class="text-xl font-bold mb-4">{{ title }}</h3>
      <p class="text-gray-600 mb-6">{{ message }}</p>
      <div class="flex justify-end space-x-3">
        <button 
          v-if="type === 'confirm'" 
          @click="$emit('cancel')" 
          class="px-4 py-2 rounded-lg border border-gray-300 text-gray-700 hover:bg-gray-100 transition"
        >
          取消
        </button>
        <button 
          @click="$emit('confirm')" 
          :class="buttonClass"
          class="px-4 py-2 rounded-lg text-white font-medium shadow-md transition transform active:scale-95"
        >
          确定
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  isOpen: Boolean,
  title: {
    type: String,
    default: '提示'
  },
  message: String,
  type: {
    type: String,
    default: 'info', // info, error, success, confirm
    validator: (value) => ['info', 'error', 'success', 'confirm'].includes(value)
  }
})

const emit = defineEmits(['confirm', 'cancel'])

const titleClass = computed(() => {
  switch (props.type) {
    case 'error': return 'text-red-600'
    case 'success': return 'text-green-600'
    default: return 'text-gray-800'
  }
})

const buttonClass = computed(() => {
  switch (props.type) {
    case 'error': return 'bg-red-500 hover:bg-red-600'
    case 'success': return 'bg-green-500 hover:bg-green-600'
    default: return 'bg-indigo-600 hover:bg-indigo-700'
  }
})
</script>
