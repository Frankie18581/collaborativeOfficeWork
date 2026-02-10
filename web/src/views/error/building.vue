<script setup lang="ts">
import {useRouter} from 'vue-router';
const router=useRouter();
const goHome=()=>{
  router.push({name:'Dashboard'});
};
const goBack=()=>{
  router.back();
};
</script>

<template>
    <div class="building-container">
        <el-empty description="页面开发中…">
          <button @click="goHome">返回首页</button>
          <button @click="goBack">返回上一页</button>
<!--            <template #extra>-->
<!--                <el-button type="primary" @click="goHome">返回首页</el-button>-->
<!--                <el-button @click="goBack">返回上一页</el-button>-->
<!--            </template>-->
        </el-empty>
    </div>
</template>

<style scoped lang="scss">
.building-container{
    height: 100%;
    width: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
    padding: 40px;
  box-sizing: border-box;
}
</style>