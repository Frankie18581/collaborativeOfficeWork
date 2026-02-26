<script setup lang="ts">
import { ref, reactive } from "vue";
import { DocumentCopy } from "@element-plus/icons-vue";
import { ElMessage } from "element-plus";
import { useContractStore } from "@/store/modules/contract";
import { saveAsTemplate } from "@/api/contract";
import TemplateSidebar from "./component/TemplateSidebar.vue";
import ContractBasicForm from "./component/ContractBasicForm.vue";
import CollaboratorSettings from "./component/CollaboratorSettings.vue";
import ActionToolbar from "./component/ActionToolbar.vue";
// import {useDictStore} from "@/store/modules/dict";
import {getDictOptions} from "@/api/dict";

const store = useContractStore();
// const dictStore=useDictStore();
const folders=ref<any[]>([]); // 存放从字典加载的分类
const saveDialogVisible = ref(false);
const saving = ref(false);
const templateForm = reactive({
  name: '',
  scope: 1,
  category: 'PURCHASE' // 默认分类
});

const handleSaveAsTemplate=async () => {
  if (!store.contractForm.contractName) {
    return ElMessage.warning('请先在右侧表单填写合同名称');
  }

  //const data = await dictStore.getDict('CONTRACT_CATEGORY');
  //folders.value = data || [];

  try {
    const res = await getDictOptions('CONTRACT_CATEGORY');
    folders.value = res.data || [];

    //  初始化弹窗表单值
    templateForm.name = store.contractForm.contractName;
    if (folders.value.length > 0) {
      // 默认选中第一个分类
      templateForm.category = folders.value[0].dictValue;
    }
    saveDialogVisible.value = true;
  }catch (error){
    console.error("获取字典失败",error);
    ElMessage.error("获取字典数据失败");
  }
};

// 确认保存模板
const confirmSaveTemplate = async () => {
  if (!templateForm.name) return ElMessage.warning('模板名称不能为空');
  if (!templateForm.category) return ElMessage.warning('请选择模板分类');
  saving.value = true;
  try {
    const payload = {
      ...store.contractForm,
      contractName: templateForm.name,
      scope: templateForm.scope,
      categoryCode: templateForm.category || 'NONE',
    };
    await saveAsTemplate(payload);
    ElMessage.success('已保存至模板库');
    saveDialogVisible.value = false;
    store.refreshTrigger++; // 触发左侧侧边栏刷新
  }catch (error){
    console.error("保存模板失败",error);
  } finally {
    saving.value = false;
  }
};
</script>

<template>
  <div class="page-container">
    <div class="contract-card">
      <div class="page-header">
        <div class="header-left">
          <el-icon class="page-icon"><DocumentCopy /></el-icon>
          <span class="page-title">合同起草</span>
        </div>
        <div class="header-right">
          <el-button @click="handleSaveAsTemplate">保存此模板</el-button>
          <el-button @click="() => {}">合同模板维护</el-button>
        </div>
      </div>

      <div class="main-content">
        <div class="left-panel"><TemplateSidebar /></div>
        <div class="right-panel">
          <el-card class="form-card" v-loading="store.isLoading">
            <ContractBasicForm />
            <CollaboratorSettings />
            <ActionToolbar />
          </el-card>
        </div>
      </div>
    </div>

    <el-dialog v-model="saveDialogVisible" title="保存为模板" width="400px" append-to-body>
      <el-form label-width="80px" label-position="right">
        <el-form-item label="模板名称">
          <el-input
              id="templateNameInput"
              v-model="templateForm.name"
              placeholder="请输入模板名称"
              clearable/>
        </el-form-item>
        <el-form-item label="适用范围">
          <el-radio-group v-model="templateForm.scope">
            <el-radio :label="1">个人</el-radio>
            <el-radio :label="2">部门</el-radio>
            <el-radio :label="3">全司</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="模板分类">
          <el-select
              v-model="templateForm.category"
              placeholder="请选择分类"
              style="width: 100%">
            <el-option
                v-for="item in folders"
                :key="item.dictValue"
                :label="item.dictLabel"
                :value="item.dictValue"/>
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="saveDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="confirmSaveTemplate">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped lang="scss">
.page-container{
  min-height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
  background-color: #eeeeee;
  padding: 40px 20px 40px 20px;
  box-sizing: border-box;
  overflow: hidden;

  .contract-card{
    background-color: white;
    height: auto;
    border: 3px solid #000;
    border-radius: $border-radius-lg;
    box-shadow: $shadow-md;

    display: flex;
    flex-direction: column;
  }

  .page-header{
    flex-shrink: 0;
    min-height: 60px;
    display: flex;
    flex-direction: column;
    justify-content: center;
    padding: 10px 20px;
    box-sizing: border-box;

    .header-left{
      display: flex;
      align-items: center;
      gap: 10px;
      .page-icon{
        font-size: 35px;
        color: #2873ae;
        flex-shrink: 0;
      }
      .page-title{
        // 字体不对
        font-size: 32px;
        font-weight: bold;
        color: black;
        line-height: 1.2;
      }
    }
    .header-right{
      display: flex;
      align-items: center;
      margin-left: 110px;
      margin-top: 15px;
    }
  }
  .main-content{
    height: 0;
    display: flex;
    gap: 20px;
    overflow: hidden;
    padding: 10px 20px 0 20px;
    align-items: flex-start;

    .left-panel{
      background: white;
      border: 1px solid #dcdfe6;
      overflow-x: hidden;
      overflow-y: auto;
      width: 280px;

      border-radius: $border-radius-md;
      box-shadow: $shadow-md;
      border: 2px solid #000;

      position: sticky;
      height: calc(100vh - 100px);
      overflow-y: auto;

      flex-shrink: 0;
      display: flex;
      flex-direction: column;
    }
    .right-panel{
      flex:1;
      height: auto;
      display: flex;
      flex-direction: column;

      .form-card{
        background: white;
        border-radius: $border-radius-sm;
        box-shadow: $shadow-md;
        border: 2px solid #000;
        margin-bottom: 15px;

        height: auto;
        min-height: 500px;
        display: flex;
        flex-direction: column;

        :deep(.el-card__body){
          flex: 1;
          padding: 20px;
          height: auto;
          box-sizing: border-box;
        }
      }
    }
  }
}
</style>