<script setup lang="ts">
</script>

<template>
    <div class="building-container">
        <el-empty
          description="页面开发中…"
        >
            <template #extra>
                <el-button type="primary" @click="$router.push('/')">返回首页</el-button>
                <el-button @click="$router.go(-1)">返回上一页</el-button>
            </template>
        </el-empty>
    </div>
</template>

<style scoped lang="scss">
.building-container{
    height: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
    padding: 40px;
}
</style>