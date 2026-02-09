<script setup lang="ts">
import { computed } from 'vue';
import { useRoute } from 'vue-router';
import { usePermissionStore } from '@/store/modules/permission';
import SubMenuItem from './SubMenuItem.vue';

//获取permission store
const permissionStore=usePermissionStore();

//获取当前路由信息
const route=useRoute();

//高亮
const activePath=computed(()=>route.path);
</script>

<template>
    <el-scrollbar>
        <div v-if="permissionStore.sidebarMenus.length === 0" style="color:white; padding:20px;">
            暂无菜单数据 (ID: {{ permissionStore.activeSystemId }})
        </div>
        <el-menu
            :default-active="activePath"
            :router="true"
            :unique-opened="true"
            class="menu-content"
        >
            <!-- 将从pinia获取的菜单树传给递归子组件 -->
            <sub-menu-item :menu-list="permissionStore.sidebarMenus"/>
        </el-menu>
    </el-scrollbar>
</template>

<style scoped lang="scss">
:deep(.el-menu-item){
    &:hover{
        background-color: #8bb2e7;
    }
}
:deep(.el-menu),
:deep(.el-sub-menu__title){
    background-color: transparent !important; //强制透明
}

// 点击状态
:deep(.el-menu-item.is-active){
    background-color: rgba(69, 106, 185, 0.2);
}
</style>