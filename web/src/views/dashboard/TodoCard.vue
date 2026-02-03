<template>
  <el-card class="todo-card">
    <template #header>
      <div class="card-header">
        <span>待办事项 <span class="total-count">{{ todoList.length }}条</span></span>
        <el-button type="primary" size="small" @click="showAddModal = true">+ 新建待办</el-button>
      </div>
    </template>

    <!--卡片内容-->
    <div v-loading="loading" class="todo-list">
      <div v-for="item in todoList" :key="item.id" class="todo-item">
        <div class="item-left">
          <el-checkbox v-model="item.isCompleted" />
          <div class="item-info">
            <div class="item-title" :class="{ 'completed': item.isCompleted }">{{ item.title }}</div>
            <div class="item-time">截止时间：{{ item.deadline }}</div>
          </div>
        </div>
        <div class="item-right">
          <el-tag :type="item.priorityTagType" size="small">
            {{ item.priorityLabel }}
          </el-tag>
        </div>
      </div>
    </div>

    <!--弹窗-->
    <TodoAddModal v-model="showAddModal" @success="fetchData" />
  </el-card>  <!--todo卡片-->
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getTodoList } from '@/api/todo'
import TodoAddModal from './TodoAddModal.vue'

const todoList = ref([])
const loading = ref(false)
const showAddModal = ref(false)

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getTodoList()
    todoList.value = res.data
  } finally {
    loading.value = false
  }
}

//把业务放到后端了
// const getPriorityText = (p) => {
//   const map = { 1: '高', 2: '中', 3: '低' }
//   return map[p]
// }

// const getPriorityTag = (p) => {
//   const map = { 1: 'danger', 2: 'warning', 3: 'success' }
//   return map[p]
// }

onMounted(fetchData)
</script>

<style scoped lang="scss">
.todo-card {
  //height: 100%;
  min-height:400px;
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    .total-count { color: #f56c6c; font-weight: bold; margin-left: 8px; }
  }
  .todo-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 12px 0;
    border-bottom: 1px solid #f0f0f0;
    .item-left {
      display: flex;
      gap: 12px;
      .item-title { font-size: 14px; &.completed { text-decoration: line-through; color: #999; } }
      .item-time { font-size: 12px; color: #999; margin-top: 4px; }
    }
  }
}
</style>