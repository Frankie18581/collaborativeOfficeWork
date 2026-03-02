<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import approveList from './components/approveList.vue'
import detail from './components/detail.vue'

const route = useRoute()

// 根据 url 上有没有 contractId 来决定显示哪个视图
const currentContractId = computed(() => {
  return route.query.contractId ? Number(route.query.contractId) : null
})
const currentTaskId = computed(() => {
  return (route.query.taskId as string) || ''
})

// 有 contractId → 显示详情，没有 → 显示列表
const isDetailView = computed(() => !!currentContractId.value)
</script>

<template>
  <div>
    <!-- 列表视图 -->
    <approveList v-if="!isDetailView" />

    <!-- 详情视图 -->
    <detail
        v-else
        :contract-id="currentContractId!"
        :task-id="currentTaskId"
    />
  </div>
</template>