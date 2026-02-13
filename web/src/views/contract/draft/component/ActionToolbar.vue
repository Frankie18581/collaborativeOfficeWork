<script setup lang="ts">
import { useContractStore } from '@/store/modules/contract'
import { storeToRefs } from 'pinia'
import { ElMessageBox } from 'element-plus'

const store = useContractStore()
const { isEditable } = storeToRefs(store)

const handleCancel = () => {
  ElMessageBox.confirm('确定要取消编辑并清空当前内容吗？', '提示', {
    type: 'warning'
  }).then(() => {
    store.resetForm()
  }).catch(() => {})
}

const onSaveClick = async () => {
  // 调用 store 中对接真实 API 的 action
  await store.handleSaveDraft()
}
</script>

<template>
  <div class="action-toolbar">
    <el-button @click="handleCancel">取消</el-button>
    <el-button
        type="primary"
        plain
        @click="onSaveClick"
        :loading="store.isLoading"
    >
      保存草稿
    </el-button>

    <el-button
        v-if="!isEditable"
        type="primary"
        @click="store.startEditing"
    >
      开始编辑
    </el-button>
  </div>
</template>

<style scoped lang="scss">
.action-toolbar {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}
</style>