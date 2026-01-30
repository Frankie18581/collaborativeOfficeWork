<template>
  <el-dialog
    title="新建待办事项"
    v-model="visible"
    width="500px"
    @close="handleClose"
  >
    <el-form :model="form" label-width="100px" label-position="top">
      <el-form-item label="待办事项内容">
        <el-input 
          v-model="form.title" 
          type="textarea" 
          placeholder="请输入待办内容..." 
        />
      </el-form-item>
      
      <div style="display: flex; gap: 20px;">
        <el-form-item label="截止日期" style="flex: 1;">
          <el-date-picker v-model="form.deadline" type="date" placeholder="选择日期" style="width: 100%;" />
        </el-form-item>
        
        <el-form-item label="提醒时间" style="flex: 1;">
          <el-time-picker v-model="form.reminderTime" placeholder="选择时间" style="width: 100%;" />
        </el-form-item>
      </div>

      <el-form-item label="优先级">
        <el-select v-model="form.priority" placeholder="请选择优先级" style="width: 100%;">
          <el-option label="高" :value="1" />
          <el-option label="中" :value="2" />
          <el-option label="低" :value="3" />
        </el-select>
      </el-form-item>
    </el-form>

    <template #footer>
      <el-button @click="visible = false">取消</el-button>
      <el-button type="primary" :loading="loading" @click="handleConfirm">确认</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, reactive, watch } from 'vue'
import { addTodo } from '@/api/todo'
import { ElMessage } from 'element-plus'

const props = defineProps({
  modelValue: Boolean // 控制显示隐藏
})
const emit = defineEmits(['update:modelValue', 'success'])

const visible = ref(false)
const loading = ref(false)

// 响应式表单数据
const form = reactive({
  title: '',
  deadline: '',
  reminderTime: '',
  priority: 3
})

// 同步父组件传来的 v-model
watch(() => props.modelValue, (val) => {
  visible.value = val
})
watch(visible, (val) => {
  emit('update:modelValue', val)
})

const handleConfirm = async () => {
  if (!form.title) return ElMessage.warning('内容不能为空')
  
  loading.value = true
  try {
    await addTodo(form)
      ElMessage.success('创建成功')
      emit('success') // 通知父组件刷新
      visible.value=false
  }catch(error){
    console.error('提交失败',error)
  } 
  finally {
    loading.value = false
  }
}

const handleClose = () => {
  // 重置表单
  form.title = ''
  form.deadline = ''
  form.reminderTime = ''
  form.priority = 3
}
</script>