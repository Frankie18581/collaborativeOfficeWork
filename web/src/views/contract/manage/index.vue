<script setup lang="ts">
import {ref,reactive,onMounted} from "vue";
import { Document,Plus,CircleCheck } from "@element-plus/icons-vue";
import {getContractList} from "@/api/contract";
import {ElMessage} from "element-plus";
import {getDictOptions} from "@/api/dict";
import { useRouter} from "vue-router";

// 查询参数
const initialParams=reactive({
  current:1,
  size:10,
  contractCode:'',
  contractName:'',
  contractType:'',
  partyA:'',
  partyB:'',
  approveUserName:'',
  startDate:'',
  endDate:'',
  statusCode:null
});
const queryParams=reactive({...initialParams});

// 响应数据
const tableData=ref([]);
const total=ref(0);
const loading=ref(false);

const contractTypes=ref<any[]>([]);
const router=useRouter();

// 获取数据
const fetchData=async ()=>{
  loading.value=true;
  try {
    const res=await getContractList(queryParams);
    if(res.code===200){
      tableData.value=res.data.records;
      total.value=res.data.total;
    }
  }catch (e){
    console.error("获取合同列表失败:",e);
    ElMessage.error("获取数据失败");
  }finally {
    loading.value=false;
  }
}

const handleSearch=()=>{
  queryParams.current=1;
  fetchData();
};

const resetQuery=()=>{
  Object.assign(queryParams,initialParams);
  handleSearch();
};

const handlePageChange=(page:number)=>{
  queryParams.current=page;
  fetchData();
};

// 初始化加载
onMounted(async ()=>{
  fetchData();
  loadDicts();
});

// 加载字典
const loadDicts=async ()=>{
  try {
    const res=await getDictOptions('CONTRACT_CATEGORY');
    contractTypes.value=res.data || [];
  }catch (e){
    console.error("加载合同类型字典失败");
  }
}

const handleContractDraft=()=>{
  try {
    router.push('/contract/draft');
  }catch(e){
    ElMessage.warning('跳转失败');
    console.error(e);
  }
}

const handleContractApprove=()=>{
  try {
    router.push('/contract/approve');
  }catch (e){
    ElMessage.warning('跳转失败');
    console.error(e);
  }
}

const getDictLabel=(value:string)=>{
  if(!value) return '-';
  const dict=contractTypes .value.find(item=>item.dictValue===value);
  return dict?dict.dictLabel:value;
}
</script>

<template>
  <div class="page-container">
    <div class="manage-card">
      <div class="page-header">
        <el-icon class="page-icon"><Document/></el-icon>
        <span class="page-title">合同管理</span>

        <div class="button-group">
          <el-button
          class="custom-btn"
          :icon="Plus"
          @click="handleContractDraft">合同编辑</el-button>
          <el-button
              class="custom-btn"
              :icon="CircleCheck"
              @click="handleContractApprove">合同审批</el-button>
        </div>
      </div>

      <el-card shadow="never" class="search-wrapper">
        <el-form
            :model="queryParams"
            label-width="80px"
            label-position="right"
            class="search-form">
          <el-row :gutter="80">
            <el-col :span="8">
              <el-form-item label="合同编号">
                <el-input v-model="queryParams.contractCode" placeholder="请输入" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="合同名称">
                <el-input v-model="queryParams.contractName" placeholder="请输入" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="合同类型">
                <el-select v-model="queryParams.contractType" placeholder="请选择" style="width: 100%" clearable>
                  <el-option
                      v-for="item in contractTypes"
                      :key="item.dictValue"
                      :label="item.dictLabel"
                      :value="item.dictValue"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="80">
            <el-col :span="8">
              <el-form-item label="甲方">
                <el-input v-model="queryParams.partyA" placeholder="请输入" clearable></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="乙方">
                <el-input v-model="queryParams.partyB" placeholder="请输入" clearable></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="审批人">
                <el-input v-model="queryParams.approveUserName" placeholder="请输入" clearable></el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="80">
            <el-col :span="8">
              <el-form-item label="开始日期">
                <el-date-picker id="startDatePicker" v-model="queryParams.startDate" type="date" placeholder="请选择" style="width:100%"></el-date-picker>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="结束日期">
                <el-date-picker id="endDatePicker" v-model="queryParams.endDate" type="date" placeholder="请选择" style="width:100%"></el-date-picker>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="状态">
                <el-select v-model="queryParams.statusCode" placeholder="请选择" style="width: 100%" clearable>
                  <el-option label="草稿" :value="0" />
                  <el-option label="待审批" :value="1" />
                  <el-option label="已通过" :value="2" />
                  <el-option label="已驳回" :value="3"/>
                </el-select>
              </el-form-item>

              <div style="display: flex; justify-content: flex-end; margin-top: 18px;">
                <el-button class="search-btn" @click="handleSearch">查询</el-button>
                <el-button class="reset-btn" @click="resetQuery">重置</el-button>
              </div>
            </el-col>
          </el-row>
        </el-form>
      </el-card>

      <!-- 数据表格 -->
      <el-card shadow="never" class="table-wrapper">
        <el-table v-loading="loading" :data="tableData" border style="width: 100%">
          <el-table-column prop="contractCode" label="合同编号" width="135" />
          <el-table-column prop="contractType" label="合同类型" width="135">
            <template #default="scope">{{getDictLabel(scope.row.contractType)}}</template>
          </el-table-column>
          <el-table-column prop="contractName" label="合同名称" min-width="150" />
          <el-table-column prop="partyA" label="甲方" width="100" />
          <el-table-column prop="partyB" label="乙方" width="100" />
          <el-table-column prop="department" label="起草部门" width="150"/>
          <el-table-column prop="totalAmount" label="金额总额" width="90"/>
          <el-table-column prop="statusDesc" label="状态" width="100"/>
          <el-table-column prop="startData" label="开始时间" width="160"/>
          <el-table-column prop="endData" label="结束时间" width="160"/>
          <el-table-column prop="createUserName" label="起草人" width="80"/>
          <el-table-column prop="approver" label="审批人" width="80"/>
        </el-table>

        <!-- 分页 -->
        <div class="pagination-container">
          <el-pagination
              v-model:current-page="queryParams.current"
              v-model:page-size="queryParams.size"
              layout="total, prev, pager, next"
              :total="total"
              @current-change="handlePageChange"
          />
        </div>
      </el-card>
    </div>
  </div>
</template>

<style scoped lang="scss">
.page-container{
  min-height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
  background-color: #eeeeee;
  padding: 40px 20px;
  box-sizing: border-box;

  .manage-card{
    background-color: white;
    height: auto;
    border: 3px solid #000;
    border-radius: 8px;
    box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    display: flex;
    flex-direction: column;
  }

  .page-header{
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

    .button-group{
      display: flex;
      gap: 15px;
      margin-top: 5px;
      margin-left: 10px;
    }
  }
}
.custom-btn{
  background-color: #3e76a3 !important;
  border-color: #3e76a3 !important;
  color: #ffffff !important;
  border-radius: 6px !important;
  font-weight: 600;
  padding: 8px 16px;
  height: 34px;
  transition: all 0.3s;

  &:hover {
    background-color: #2d5a81 !important;
    border-color: #2d5a81 !important;
    opacity: 0.9;
  }

  &:active {
    transform: scale(0.98);
  }

  :deep(.el-icon) {
    margin-right: 4px;
    font-size: 16px;
  }
}

.search-wrapper {
  border: none;
}

.pagination-container {
  display: flex;
  justify-content: flex-end;
}

.table-wrapper{
  border: none;
}

.search-btn{
  background-color: #3e76a3 !important;
  border-color: #3e76a3 !important;
  color: #ffffff !important;
  padding: 8px 16px;
  height: 30px;
  transition: all 0.3s;

  &:hover {
    background-color: #2d5a81 !important;
    border-color: #2d5a81 !important;
    opacity: 0.9;
  }

  &:active {
    transform: scale(0.98);
  }

  :deep(.el-icon) {
    margin-right: 4px;
    font-size: 16px;
  }
}

.reset-btn{
  height: 30px;
}
</style>