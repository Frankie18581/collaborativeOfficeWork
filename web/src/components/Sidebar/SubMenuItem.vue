<!-- 无限级菜递归 -->
<script setup lang="ts">
import type { MenuItem } from '@/api/menu';
defineProps<{
    menuList: MenuItem[];
}>();
</script>

<template>
    <template v-for="menu in menuList" :key="menu.id">
        <!-- 渲染可展开的子菜单 -->
        <el-sub-menu 
            v-if="menu.children && menu.children.length>0"
            :index="String(menu.id)"
        >
            <template #title>
                <el-icon v-if="menu.iconKey">
                    <component :is="menu.iconKey"/>
                </el-icon>
                <span>{{menu.title}}</span>
            </template>
            <!-- 递归，传入子菜单数组 -->
            <SubMenuItem :menu-list="menu.children"/>
        </el-sub-menu>

        <!-- 渲染可变换主要内容区域的菜单项 -->
        <el-menu-item
            v-else-if="menu.routePath":index="menu.routePath"
        >
            <template #title>
                <el-icon v-if="menu.iconKey">
                    <component :is="menu.iconKey"/>
                </el-icon>
                <span>{{menu.title}}</span>
            </template>
        </el-menu-item>
    </template>
</template>

<style scoped>
.el-icon{
    vertical-align: middle;
    margin-right: 8px;
}
span{
    vertical-align: middle;
}
</style>