<script setup lang="ts">
import { ref } from 'vue'
import { UserFilled } from '@element-plus/icons-vue'
import { useContractStore } from '@/store/modules/contract'
import { storeToRefs } from 'pinia'

const store = useContractStore()
const { collaborators } = storeToRefs(store)
const dialogVisible = ref(false)

const handleAdd = () => {
  dialogVisible.value = true
}

const confirmAdd = () => {
  //collaborators.value.push({ id: 1, name: '张三' })
  dialogVisible.value = false
}
</script>

<template>
  <div class="section-container">
    <h3 class="section-title">协办人设置</h3>

    <div class="collaborator-box">
      <div v-if="collaborators.length === 0" class="empty-state">
        <el-icon :size="40" color="#909399"><UserFilled /></el-icon>
        <p class="empty-text">暂未添加协办人</p>
        <el-button @click="handleAdd" plain>添加协办人</el-button>
      </div>

      <!-- 有数据则展示列表  -->
      <div v-else>
        <!-- 渲染头像列表 -->
      </div>
    </div>

    <!-- 模拟选人弹窗 -->
    <el-dialog v-model="dialogVisible" title="选择人员" width="30%">
      <span>选人组件...</span>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmAdd">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped lang="scss">
.section-container {
  margin-bottom: 20px;
}
.section-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 15px;
  color: #333;
}
.collaborator-box {
  border: 1px dashed #dcdfe6;
  border-radius: 4px;
  padding: 30px;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #fafafa;
}
.empty-state {
  text-align: center;
  .empty-text {
    margin: 10px 0 15px;
    color: #606266;
    font-size: 14px;
  }
}
</style>