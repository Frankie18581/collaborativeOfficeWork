<script setup lang="ts">
import {storeToRefs} from "pinia";
import {useContractStore} from "@/store/modules/contract";
//import {useDictStore} from "@/store/modules/dict";
import {getDictOptions} from "@/api/dict";

const contractTypes=ref<any[]>([]); // 存放从字典加载的分类
//const dictStore=useDictStore();
const store=useContractStore();
const {contractForm,isEditable}=storeToRefs(store);

onMounted(async ()=>{
  //const res=await dictStore.getDict('CONTRACT_CATEGORY');
  try {
    const res=await getDictOptions('CONTRACT_CATEGORY');
    contractTypes.value = res.data || [];
  }catch (error){
    console.error("加载合同类型失败",error);
  }
});
</script>

<template>
  <div class="section-container">
    <div class="section-title">基础信息</div>

    <el-form
    ref="formRef"
    :model="contractForm"
    label-position="left"
    label-width="auto"
    class="basic-form"
    :disabled="!isEditable">
      <!-- 第一行 -->
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="合同类型">
            <el-select v-model="contractForm.contractType" placeholder="请选择">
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
            <el-input id="contractNameInput" v-model="contractForm.contractName" placeholder="请输入"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="金额总额">
            <el-input id="totalAmount" v-model="contractForm.totalAmount" placeholder="请输入"></el-input>
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 第二行 -->
      <el-row :gutter="20">
        <el-col :span="6">
          <el-form-item label="甲方">
            <el-input id="partyA" v-model="contractForm.partyA" placeholder="请输入" />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="乙方">
            <el-input id="partyB" v-model="contractForm.partyB" placeholder="请输入" />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="开始日期">
            <el-date-picker
                id="startDatePicker"
                v-model="contractForm.startDate"
                type="date"
                placeholder="请选择"
                style="width: 100%"
            />
          </el-form-item>
        </el-col>
        <el-col :span="6">
          <el-form-item label="结束日期">
            <el-date-picker
                id="endDatePicker"
                v-model="contractForm.endDate"
                type="date"
                placeholder="请选择"
                style="width: 100%"
            />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 第三行 -->
      <el-row>
        <el-col :span="24">
          <el-form-item label="合同描述">
            <el-input
                id="contractDescription"
                v-model="contractForm.description"
                type="textarea"
                :rows="4"
                placeholder="请输入"
            />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
  </div>
</template>

<style scoped lang="scss">
.section-title{
  font-size: 23px;
  font-weight: bold;
}
</style>