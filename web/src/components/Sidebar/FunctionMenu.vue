<script setup lang="ts">
import type { PropType } from 'vue';
import { useRouter } from 'vue-router';
import type { MenuItem } from '@/api/menu';
import MenuTree from '../common/MenuTree.vue';

// 接收父组件传来的菜单数据
defineProps({
    menuData:{
        type:Array as PropType<MenuItem[]>,
        required:true,
    },
});

const router=useRouter();

// MenuTree的配置
const treeProps={
    children:'children',
    label:'title',
    type:'type',
    id:'id'
};

// 菜单节点点击事件
const handleNodeClick=(data:MenuItem)=>{
    console.log('Function Menu Clicked:',data);
    // 处理路由跳转
};

</script>

<template>
    <div class="function-menu-container">
        <el-tree
            ref="treeRef"
            :data="menuData"
            :props="treeProps"
            @node-click="handleNodeClick"
        ></el-tree>
    </div>
</template>

<style scoped lang="scss">
.function-menu-container{
    padding: 15px;
    box-sizing: border-box;
}
</style>