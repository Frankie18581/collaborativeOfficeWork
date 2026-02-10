<!-- 展示系统列表 -->
    <!-- - 接收一个系统列表数组作为 props -->
    <!-- - 用户点击某个系统时，通过 emit 告诉父组件：“用户选择了ID为X的系统” -->
<script setup lang="ts">
import type { PropType } from 'vue';
import type { MenuItem, SystemItem } from '@/api/menu';

// 接收系统列表
const props = defineProps({
    // 系统列表
    systems:{
        type:Array as PropType<SystemItem[]>,
        required:true,
    },
    // 当前系统id
    currentSystemId:{
        type:Number as PropType<number | null>,
        required:true,
    },
});

// 通知父组件的事件
const emit = defineEmits(['select-system']);

const handleSystemClick=(systemId:number)=>{
    emit('select-system',systemId);
};
</script>


<template>
    <div class="system-menu-container">
        <el-scrollbar>
            <div style="color:white;padding: 2px;" class="nav-section">
                <el-menu mode="vertical" default-active="dashboard" class="system-menu">
                    <el-menu-item 
                        v-for="item in systems" 
                        :key="item.id" 
                        :index="String(item.id)"
                        :class="{'is-active':currentSystemId===item.id}"
                        @click="handleSystemClick(item.id)">
                        <span>{{item.name}}</span>
                    </el-menu-item>
                </el-menu>
            </div>
        </el-scrollbar>
    </div>
</template>

<style scoped lang="scss">
.system-menu-container{
    background-color: transparent !important;
}

:deep(.el-menu){
    border-right: none;
    background-color: transparent;
}

:deep(.el-menu-item){
    color: white;
    background: linear-gradient(to bottom, #4b75b7, #c6ddfd);    
    user-select: none;
    border-radius: 10px;
    height: 47px;
    width: 100%;

    display: flex;
    justify-content: center;
    align-items: center;

    // 动画
    transition: background-color 0.2s ease, transform 0.2s ease;

    margin-top: 2px;
    // 鼠标悬停
    &:hover{
        background: #5698c3;
        transform: translateY(-2px);
    }
    // 选中时
    &.is-active{
        background: #4b75b7;
        font-weight: bold;
    }

}
</style>