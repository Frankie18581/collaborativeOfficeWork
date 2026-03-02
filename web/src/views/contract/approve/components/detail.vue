<script setup lang="ts">
import { ref, reactive, onMounted, watch } from "vue";
import { useRoute, useRouter } from "vue-router";
import { Document, UserFilled, Delete } from "@element-plus/icons-vue";
import { Collaborator } from "@/store/modules/contract";
import { ElMessage, ElMessageBox } from "element-plus";
import { getApprovalContractDetail, submitApproveResult } from '@/api/contract';
import { getDictOptions} from "@/api/dict";

const props = defineProps<{
  contractId?: number;
  taskId?: string;
}>();

const route = useRoute();
const router = useRouter();

const loading = ref(false);

// 合同详情
const contractDetail = ref({
  contractType: '',
  contractName: '',
  totalAmount: '',
  partyA: '',
  partyB: '',
  startDate: '',
  endDate: '',
  description: '',
});

const collaborators = ref<Collaborator[]>([]);
const approveRecords = ref<any[]>([]);

// 字典数组
const contractTypes=ref<any[]>([]);

// 审批意见
const approveComment = reactive({
  comment: ''
});

const currentTaskId=ref<string>('');
const contractId = ref<number>(0);

// ====== 自定义快捷回复 ======
const customShortcuts = ref<string[]>([]);
const dialogVisible = ref(false);

const loadShortcuts = () => {
  const saved = localStorage.getItem('approve_shortcuts');
  if (saved) {
    try {
      customShortcuts.value = JSON.parse(saved);
    } catch (e) {
      customShortcuts.value =[];
    }
  }
};

const openShortcutDialog = () => {
  dialogVisible.value = true;
};

const addShortcut = () => {
  customShortcuts.value.push('');
};

const removeShortcut = (index: number) => {
  customShortcuts.value.splice(index, 1);
};

const saveShortcuts = () => {
  const validShortcuts = customShortcuts.value
      .map(s => s.trim())
      .filter(s => s !== '');
  customShortcuts.value = validShortcuts;
  localStorage.setItem('approve_shortcuts', JSON.stringify(validShortcuts));
  dialogVisible.value = false;
  ElMessage.success('自定义快捷意见保存成功');
};

// ====== 加载数据 ======
onMounted(async () => {
  contractId.value = props.contractId || Number(route.query.contractId || route.params.id);
  currentTaskId.value=props.taskId || (route.query.taskId as string) || '';
  if (!contractId.value) {
    ElMessage.warning('缺少合同ID');
    return;
  }

  // 并行加载字典和详情
  await Promise.all([loadDicts(),loadDetail()]);
  loadShortcuts();
});

// 加载字典
const loadDicts=async ()=>{
  try {
    const res=await getDictOptions('CONTRACT_CATEGORY');
    contractTypes.value=res.data ||[];
  }catch (e){
    console.error("加载合同类型字典失败",e);
  }
};

watch(() => props.contractId, (newVal) => {
  if (newVal && newVal !== contractId.value) {
    contractId.value = newVal;
    loadDetail();
  }
});

const loadDetail = async () => {
  loading.value = true;
  try {
    const res = await getApprovalContractDetail(contractId.value);
    const data = res.data || {};
    const info = data.contractInfo || {};

    // 填充合同基础信息
    contractDetail.value = {
      contractType: info.contractType || '',
      contractName: info.contractName || '',
      totalAmount: info.totalAmount || '',
      partyA: info.partyA || '',
      partyB: info.partyB || '',
      startDate: info.startDate || '',
      endDate: info.endDate || '',
      description: info.description || '',
    }

    collaborators.value = data.collaborators ||[];
    approveRecords.value = data.approvalRecords ||[];
  } catch (e) {
    console.error(e);
    ElMessage.error('加载合同详情失败');
  } finally {
    loading.value = false;
  }
}

// 审批操作
const handleApprove = async () => {
  if (!approveComment.comment) {
    approveComment.comment = "通过";
  }
  await ElMessageBox.confirm('确认通过该合同？', '提示');
  await doSubmit(2);
}

const handleReject = async () => {
  if (!approveComment.comment) {
    ElMessage.warning('请填写审批意见');
    return;
  }
  await ElMessageBox.confirm('确认驳回该合同？', '提示');
  await doSubmit(3);
}

const doSubmit = async (actionValue: number) => {
  loading.value = true;
  try {
    if(!currentTaskId.value){
      ElMessage.warning('缺少任务ID');
      return;
    }
    await submitApproveResult({
      contractId: contractId.value,
      taskId:currentTaskId.value,
      action:actionValue,
      // approvalResult: result,
      comment: approveComment.comment
    });
    // ElMessage.success(actionValue === 2 ? '审批通过' : '已驳回');
    ElMessage.success(approvalResultMap[actionValue] || '');
    // router.back();  换成replace 回到approveList.vue
    router.replace('/contract/approve');
  } catch (e) {
    ElMessage.error('提交失败');
  } finally {
    loading.value = false;
  }
}

const handleCancel = () => {
  router.back();
}

const approvalResultMap: Record<number, string> = {
  1: '待审批',
  2: '通过',
  3: '已驳回',
};
</script>

<template>
  <div class="page-container" v-loading="loading">
    <div class="approve-card">
      <div class="page-header">
        <el-icon class="page-icon"><Document/></el-icon>
        <span class="page-title">合同审批</span>
      </div>

      <div class="base-info">
        <div class="section-title">基础信息</div>
        <el-form
            ref="formRef"
            :model="contractDetail"
            label-position="left"
            label-width="auto"
            class="basic-form"
            disabled
        >
          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item label="合同类型">
                <el-select v-model="contractDetail.contractType" placeholder="请选择">
                  <el-option
                  v-for="item in contractTypes"
                  :key="item.dictValue"
                  :label="item.dictLabel"
                  :value="item.dictValue"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="合同名称">
                <el-input id="contractName" v-model="contractDetail.contractName" placeholder="请输入"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="金额总额">
                <el-input id="totalAmount" v-model="contractDetail.totalAmount" placeholder="请输入"></el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="甲方">
                <el-input id="partyA" v-model="contractDetail.partyA" placeholder="请输入"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="乙方">
                <el-input id="partyB" v-model="contractDetail.partyB" placeholder="请输入"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="开始日期">
                <el-date-picker id="startDatePicker" v-model="contractDetail.startDate" type="date" placeholder="请选择" style="width:100%"></el-date-picker>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="结束日期">
                <el-date-picker id="endDatePicker" v-model="contractDetail.endDate" type="date" placeholder="请选择" style="width:100%"></el-date-picker>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row>
            <el-col :span="24">
              <el-form-item label="合同描述">
                <el-input
                    id="contractDescription"
                    v-model="contractDetail.description"
                    type="textarea"
                    :rows="4"
                    placeholder="请输入"
                ></el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <div class="collaborator-section">
          <div class="collaborator-label">协作人设置</div>
          <div class="collaborator-display">
            <div v-if="collaborators.length === 0" class="empty-collaborator">
              <el-icon :size="24" color="#c0c4cc"></el-icon>
              <span>暂无协作人</span>
            </div>
            <div v-else class="collaborator-box">
              <div class="collaborator-card" v-for="person in collaborators" :key="person.id">
                <div class="avatar-icon">
                  <el-icon><UserFilled /></el-icon>
                </div>
                <div class="person-name">{{ person.name }}</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="approve-comment" style="margin-top: 20px;">
        <div class="section-title">合同审核</div>
        <el-form label-width="80px" label-position="left">
          <el-form-item label="审批意见">
            <el-input
                id="approveComment"
                v-model="approveComment.comment"
                :rows="4"
                type="textarea"
                placeholder="请输入"
            />
          </el-form-item>
          <el-form-item label="">
            <div class="comment-button">
              <el-button style="color: #287143; border-color: #287143; background: #fff;" @click="approveComment.comment='通过'">通过</el-button>
              <el-button style="color: #9E2727; border-color:#9E2727; background: #fff;" @click="approveComment.comment='不通过'">不通过</el-button>

              <el-button
                  v-for="(shortcut, idx) in customShortcuts"
                  :key="idx"
                  style="color: #E6A23C; border-color:#E6A23C; background: #fff;"
                  @click="approveComment.comment=shortcut"
              >
                {{ shortcut }}
              </el-button>

              <el-button style="color: #266fff; border-color:#266fff; background: #fff;" @click="openShortcutDialog">自定义</el-button>
            </div>
          </el-form-item>
        </el-form>
      </div>

      <div class="action-button">
        <el-button class="action-btn" @click="handleCancel">取消</el-button>
        <el-button class="action-btn" @click="handleApprove">通过</el-button>
        <el-button class="action-btn" @click="handleReject">驳回</el-button>
      </div>

      <div class="approve-records">
        <div class="section-title">审批记录</div>
        <el-table :data="approveRecords" border stripe style="width:100%">
          <el-table-column prop="approverName" label="审批人" align="center"/>
          <el-table-column label="审批结果" align="center">
            <template #default="{row}">
              <el-tag :type="row.approvalResult === 2 ? 'success': row.approvalResult === 1 ? 'danger' : 'info'">
                {{ approvalResultMap[row.approvalResult] || '未知' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="审批意见" align="left">
            <template #default="{row}">
              {{ row.approvalComment || '-' }}
            </template>
          </el-table-column>
          <el-table-column label="审批日期" align="center">
            <template #default="{row}">
              {{ row.approvalTime || '-' }}
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <!-- 自定义短语 Dialog 弹窗 -->
    <el-dialog v-model="dialogVisible" title="自定义快捷审批意见" width="450px" destroy-on-close>
      <div class="shortcut-list">
        <div v-for="(item, index) in customShortcuts" :key="index" class="shortcut-item">
          <el-input v-model="customShortcuts[index]" placeholder="请输入常用的快捷意见..." />
          <el-button type="danger" :icon="Delete" circle plain @click="removeShortcut(index)" />
        </div>
        <el-button type="primary" plain @click="addShortcut" style="width: 100%; margin-top: 10px;">
          + 新增快捷语
        </el-button>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveShortcuts">保存设置</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped lang="scss">
.page-container {
  min-height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
  background-color: #eeeeee;
  padding: 40px 20px;
  box-sizing: border-box;

  .approve-card {
    background-color: white;
    height: auto;
    border: 3px solid #000;
    border-radius: 8px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    display: flex;
    flex-direction: column;
  }

  .page-header {
    flex-shrink: 0;
    min-height: 60px;
    padding: 10px 20px;
    box-sizing: border-box;
    display: flex;
    align-items: center;
    gap: 10px;

    .page-icon {
      font-size: 35px;
      color: #2873ae;
      flex-shrink: 0;
    }
    .page-title {
      font-size: 32px;
      font-weight: bold;
      color: black;
      line-height: 1.2;
    }
  }

  .base-info {
    padding-left: 30px;
    padding-right: 30px;
  }

  .collaborator-section {
    border: 1px solid #a8a8a8;
    border-radius: 6px;
    padding: 15px 20px;
    margin-top: 10px;

    .collaborator-label {
      font-size: 15px;
      font-weight: bold;
      margin-bottom: 15px;
      color: #333;
    }

    .collaborator-box {
      display: flex;
      flex-wrap: wrap;
      gap: 15px;
    }

    .collaborator-card {
      width: 55px;
      height: 70px;
      border: 1px solid #555;
      border-radius: 4px;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      background-color: #fff;
      padding: 5px;

      .avatar-icon {
        width: 26px;
        height: 26px;
        background-color: #222;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-bottom: 6px;

        .el-icon {
          color: #fff;
          font-size: 16px;
        }
      }

      .person-name {
        font-size: 12px;
        color: #333;
        text-align: center;
        width: 100%;
        white-space: nowrap;
        overflow: hidden;
        text-overflow: ellipsis;
      }
    }

    .empty-collaborator {
      display: flex;
      gap: 5px;
      align-items: center;
      color: #909399;
    }
  }

  .approve-comment {
    padding-left: 30px;
    padding-right: 30px;
    .comment-button {
      display: flex;
      gap: 10px;
      flex-wrap: wrap;
      .el-button {
        transition: all 0.3s ease;
        position: relative;
        overflow: hidden;

        &:hover {
          transform: translateY(-3px);
        }
        &:active {
          transform: translateY(0);
        }
      }
    }
  }

  .approve-records {
    padding-left: 30px;
    padding-right: 394px;
    padding-bottom: 30px;
  }
}

.section-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 10px;
}

.action-button {
  display: flex;
  justify-content: flex-end;
  padding: 20px 30px;
  gap: 10px;

  .action-btn {
    transition: all 0.3s ease;
    position: relative;
    overflow: hidden;
    width: 80px;
    height: 32px;
    color: #266fff;
    border-color: #266fff;
    background: #fff;
    &:hover {
      color: white;
      border-color: #266fff;
      background-color: #266fff;
    }
    &:active {
      background-color: #1a4fbf;
    }
  }
}

.shortcut-list {
  display: flex;
  flex-direction: column;
  gap: 12px;

  .shortcut-item {
    display: flex;
    gap: 10px;
    align-items: center;
  }
}
</style>