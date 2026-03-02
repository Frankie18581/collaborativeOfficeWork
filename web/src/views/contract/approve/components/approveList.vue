<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Document, Search, Refresh } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getPendingList } from '@/api/contract'

const router = useRouter()
const loading = ref(false)

interface PendingContract {
  taskId: string
  contractId: number
  contractName: string
  contractCode: string
  submitterName: string
  createTime: string
}

const pendingList = ref<PendingContract[]>([])
const searchKeyword = ref('')

onMounted(() => {
  loadPendingList()
})

const loadPendingList = async () => {
  loading.value = true
  try {
    const res = await getPendingList()
    pendingList.value = res.data || []
  } catch (e) {
    console.error(e)
    ElMessage.error('获取待审批列表失败')
  } finally {
    loading.value = false
  }
}

// 搜索过滤
const filteredList = computed(() => {
  if (!searchKeyword.value) return pendingList.value
  const keyword = searchKeyword.value.toLowerCase()
  return pendingList.value.filter(item =>
      item.contractName?.toLowerCase().includes(keyword) ||
      item.contractCode?.toLowerCase().includes(keyword) ||
      item.submitterName?.toLowerCase().includes(keyword)
  )
})

// ★ 关键：不跳新路由，只加 query 参数
const handleApprove = (row: PendingContract) => {
  router.push({
    path: '/contract/approve',          // ★ 还是同一个路由
    query: {
      contractId: row.contractId,
      taskId: row.taskId
    }
  })
}

const handleRefresh = () => {
  searchKeyword.value = ''
  loadPendingList()
}

const formatTime = (time: string) => {
  if (!time) return '-'
  return time.replace('T', ' ').substring(0, 16)
}
</script>

<template>
  <div class="page-container">
    <div class="approve-card">

      <!-- 标题 -->
      <div class="page-header">
        <div class="header-left">
          <el-icon class="page-icon"><Document /></el-icon>
          <span class="page-title">合同审批</span>
        </div>
        <div class="header-right">
          <el-tag type="warning" size="large" effect="dark">
            待审批：{{ filteredList.length }} 条
          </el-tag>
        </div>
      </div>

      <!-- 搜索栏 -->
      <div class="search-bar">
        <el-input
            v-model="searchKeyword"
            placeholder="搜索合同名称 / 合同编号 / 提交人"
            :prefix-icon="Search"
            clearable
            style="width: 350px"
        />
        <el-button :icon="Refresh" @click="handleRefresh">刷新</el-button>
      </div>

      <!-- 列表 -->
      <div class="table-area" v-loading="loading">
        <div v-if="!loading && filteredList.length === 0" class="empty-state">
          <el-empty description="暂无待审批合同 🎉" />
        </div>

        <div v-else class="contract-list">
          <div
              v-for="item in filteredList"
              :key="item.taskId"
              class="contract-item"
              @click="handleApprove(item)"
          >
            <div class="item-left">
              <div class="item-name">{{ item.contractName }}</div>
              <div class="item-meta">
                <span class="meta-label">合同编号：</span>
                <span class="meta-value">{{ item.contractCode || '暂无' }}</span>
                <el-divider direction="vertical" />
                <span class="meta-label">提交人：</span>
                <span class="meta-value">{{ item.submitterName }}</span>
                <el-divider direction="vertical" />
                <span class="meta-label">提交时间：</span>
                <span class="meta-value">{{ formatTime(item.createTime) }}</span>
              </div>
            </div>
            <div class="item-right">
              <el-button type="primary" plain @click.stop="handleApprove(item)">
                去审批
              </el-button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.page-container {
  min-height: 100vh;
  width: 100%;
  background-color: #f0f2f5;
  padding: 30px 40px;
  box-sizing: border-box;
}
.approve-card {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  padding: 30px;
}
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #ebeef5;
  .header-left {
    display: flex;
    align-items: center;
    gap: 10px;
  }
  .page-icon { font-size: 28px; color: #2873ae; }
  .page-title { font-size: 24px; font-weight: bold; color: #303133; }
}
.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
}
.empty-state {
  padding: 60px 0;
  text-align: center;
}
.contract-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}
.contract-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 24px;
  border: 1px solid #ebeef5;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  &:hover {
    border-color: #409eff;
    box-shadow: 0 4px 12px rgba(64, 158, 255, 0.15);
    transform: translateY(-2px);
  }
  .item-left {
    flex: 1;
    .item-name { font-size: 16px; font-weight: 600; color: #303133; margin-bottom: 8px; }
    .item-meta {
      font-size: 13px; color: #909399;
      display: flex; align-items: center;
      .meta-value { color: #606266; margin-right: 4px; }
    }
  }
  .item-right { flex-shrink: 0; margin-left: 20px; }
}
</style>