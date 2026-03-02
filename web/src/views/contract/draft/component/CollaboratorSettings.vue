<script setup lang="ts">
import { ref } from 'vue'
import { UserFilled,Plus,CircleCloseFilled } from '@element-plus/icons-vue'
import { useContractStore } from '@/store/modules/contract'
import type{Collaborator} from "@/store/modules/contract";
import { storeToRefs } from 'pinia'

const store = useContractStore()
const { collaborators } = storeToRefs(store)
const dialogVisible = ref(false)

// todo:从接口获取
const candidateList=ref<Collaborator[]>([
  { id: 1, name: '张三', department: '法务部'},
  { id: 2, name: '李四', department: '财务部' },
  { id: 3, name: '王五', department: '采购部' },
  { id: 4, name: '赵六', department: '总经理办公室' },
])

const selectedIds=ref<number[]>([])

const handleAdd = () => {
  selectedIds.value=collaborators.value.map(c=>c.id)
  dialogVisible.value = true
}

const confirmAdd = () => {
  const selected=candidateList.value.filter(c=>selectedIds.value.includes(c.id))
  store.setCollaborators(selected)
  dialogVisible.value = false
}

const handleRemove=(id:number)=>{
  store.removeCollaborator(id)
}
const getInitial=(name:string)=>name.charAt(name.length-1)
</script>

<template>
  <div class="section-container">
    <h3 class="section-title">协办人设置</h3>

    <div class="collaborator-box">
      <div v-if="collaborators.length === 0" class="empty-state">
        <el-icon class="empty-icon"><UserFilled /></el-icon>
        <div class="empty-text">暂未添加协办人</div>
        <el-button class="add-btn" @click="handleAdd">添加协办人</el-button>
      </div>

      <!-- 有数据则展示列表  -->
      <div v-else class="list-state">
        <div
            class="person-card"
            v-for="person in collaborators"
            :key="person.id">
        <!--    删除按钮悬浮显示      -->
          <el-icon class="remove-icon" @click="handleRemove(person.id)"><CircleCloseFilled/></el-icon>

          <div class="avatar-box">
            <el-icon><UserFilled/></el-icon>
          </div>
          <div class="person-name">{{person.name}}</div>
        </div>

          <!--    追加按钮    -->
        <div class="add-more-card" @click="handleAdd">
          <el-icon><Plus/></el-icon>
        </div>

      </div>
    </div>

    <!-- 选人弹窗 -->
    <el-dialog v-model="dialogVisible" title="选择协办人" width="30%">
      <el-checkbox-group v-model="selectedIds">
        <div class="candidate-list">
          <div v-for="person in candidateList" :key="person.id" class="candidate-item">
            <el-checkbox :value="person.id">
              <div class="candidate-info">
                <el-avatar :size="32">{{getInitial(person.name)}}</el-avatar>
                <span>{{person.name}}</span>
                <el-tag size="small" type="info">{{person.department}}</el-tag>
              </div>
            </el-checkbox>
          </div>
        </div>
      </el-checkbox-group>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmAdd">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped lang="scss">
/* 外层边框容器 */
.section-container {
  border: 1px solid #606266; /* 深灰色边框 */
  border-radius: 4px;
  padding: 20px;
  background-color: #fff;
  min-height: 200px;
  display: flex;
  flex-direction: column;
}

.section-title {
  font-size: 16px;
  font-weight: bold;
  color: #000;
  margin-bottom: 20px;
}

.content-area {
  flex: 1;
  display: flex;
  justify-content: center; /* 水平居中 */
  align-items: center;     /* 垂直居中 */
}

/* === 空状态样式 (截图还原) === */
.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;

  .empty-icon {
    font-size: 48px;
    color: #303133; /* 深色图标 */
    margin-bottom: 10px;
  }

  .empty-text {
    font-size: 14px;
    font-weight: bold;
    color: #303133;
    margin-bottom: 15px;
  }

  .add-btn {
    border-color: #606266;
    color: #303133;
    padding: 8px 20px;
    &:hover {
      background-color: #f5f7fa;
    }
  }
}

/* === 有数据时的列表样式 === */
.list-state {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  align-items: flex-start;
  justify-content: flex-start; /* 列表左对齐 */
}

.person-card {
  position: relative;
  width: 60px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 5px;

  .avatar-box {
    width: 48px;
    height: 48px;
    border: 1px solid #000;
    border-radius: 4px;
    display: flex;
    align-items: center;
    justify-content: center;
    background-color: #fff;

    .el-icon {
      font-size: 24px;
      color: #000;
    }
  }

  .person-name {
    font-size: 12px;
    color: #333;
    text-align: center;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
    width: 100%;
  }

  .remove-icon {
    position: absolute;
    top: -6px;
    right: 0px;
    font-size: 16px;
    color: #f56c6c;
    background: #fff;
    border-radius: 50%;
    cursor: pointer;
    display: none; /* 默认隐藏 */
  }

  &:hover .remove-icon {
    display: block;
  }
}

/* 添加更多按钮 */
.add-more-card {
  width: 48px;
  height: 48px;
  border: 1px dashed #dcdfe6;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  color: #909399;
  transition: all 0.3s;

  &:hover {
    border-color: #409eff;
    color: #409eff;
  }
}

/* === 弹窗样式 === */
.candidate-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
  max-height: 300px;
  overflow-y: auto;
}

.candidate-item {
  padding: 5px;
  &:hover {
    background-color: #f5f7fa;
  }

  .el-checkbox {
    width: 100%;
    height: auto;
    :deep(.el-checkbox__label) {
      width: 100%;
    }
  }
}

.candidate-info {
  display: flex;
  align-items: center;
  width: 100%;
  gap: 10px;

  .dialog-avatar {
    background-color: #409eff;
  }

  .info-text {
    display: flex;
    flex-direction: column;

    .name {
      font-weight: bold;
      color: #303133;
    }
    .dept {
      font-size: 12px;
      color: #909399;
    }
  }
}
</style>