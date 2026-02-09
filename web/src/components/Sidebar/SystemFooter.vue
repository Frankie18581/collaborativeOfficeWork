<script setup lang="ts">
import { useRouter } from 'vue-router';
import { usePermissionStore } from '@/store/modules/permission';
import type { SystemItem } from '@/api/menu';
import { MenuItem } from '@/api/menu';

const permissionStore=usePermissionStore();
const router=useRouter();

function findFirstValidRoute(menus:MenuItem[]):string | null{
    for(const menu of menus){
        if(menu.routePath){
            return menu.routePath;
        }
        if(menu.children && menu.children.length>0){
            const childRoute=findFirstValidRoute(menu.children);
            if(childRoute){
                return childRoute;
            }
        }
    }
    return null;
};


// 处理系统切换的点击事件
const handleSystemChange=(system:SystemItem)=>{
    permissionStore.setActiveSystem(system.id);
    //获取切换后的系统信息，展示该系统默认首页—————— 现在还没有
    //现：切换到第一个有routePath的菜单
    const targetPath=findFirstValidRoute(system.menuTree);
    if(targetPath){
        router.push(targetPath);
    }else{
        console.warn(`系统"${system.name}"下没有可访问的菜单页面`);
        router.push('/');
    }
};
</script>

<template>
    <div class="system-button">
        <div
            v-for="system in permissionStore.allPermissions"
            :key="system.id"
            class="system-btn"
            :class="{'is-active':system.id===permissionStore.activeSystemId}"
            @click="handleSystemChange(system)"
        >
            <span class="menu-footer-text">{{system.name}}</span>
        </div>
    </div>
</template>

<style scoped lang="scss">
@import '../../styles/variables.scss';
.system-button{
    display: flex;
    flex-direction: column;
    gap:1px;
    width:100%;
    padding: 8px 12px;
    box-sizing: border-box;
}
.system-btn{
    position: relative;
    display: flex;
    justify-content: center;
    align-items: center;
    width: 100%;
    height: 36px;
    padding: 0 12px;
    box-sizing: border-box;
    cursor: pointer;

    background: linear-gradient(180deg,#8ab5f0 0%,#4687d8 100%);
    border-radius: $border-radius-sm;
    box-shadow: $shadow-sm;

    color: #ffffff;
    font-size: 12px;
    font-weight: 600;

    transition: 0 1px 1px rgba(0,0,0,0.2);
}
.system-btn:hover{
    transform: translateY(-2px);
    background: #5698c3;
}
</style>