<script setup lang="ts">
//import MenuContent from './MenuContent.vue';
import SystemMenu from './SystemMenu.vue';
import { Ref,onMounted } from 'vue';
import { type SystemItem,type MenuItem, getUserFullPermissions } from '@/api/menu';
import FunctionMenu from './FunctionMenu.vue';
import MenuTree from '../common/MenuTree.vue';

// 所有系统
const systemManageList=ref<SystemItem[]>([]);
// 当前显示的菜单树
const sidebarMenus=ref<MenuItem[]>([]);
// 当前选中的系统ID
const currentSystemId=ref<number | null>(null);

const treeProps={
    children:'children',
    label:'title'
};

// 默认选第一个系统
onMounted(async()=>{
    try{
        const res=await getUserFullPermissions();
        if(res.code===200 && res.data?.length>0){
            systemManageList.value=res.data;
            handleSystemSelect(res.data[0].id);
        }
    }catch(error){
        console.log("获取目录失败",error);
    }
});

// 监听来自SystemMenu子组件的事件
const handleSystemSelect=(systemId:number)=>{
    console.log("点击了菜单");

    currentSystemId.value=systemId;
    // 查找对应系统
    const targetSystem=systemManageList.value.find(item=>item.id===systemId);
    sidebarMenus.value=targetSystem?.menuTree||[];
};
</script>

<template>
    <div class="nav-bar admin-menu">
        <button class="nav-bar-header menu-header"><span>功能菜单</span></button>
        <main class="menu-scroll menu-content">
            <!-- <menu-content/> -->
            <menu-tree
            :menu-data="sidebarMenus"
            :props="treeProps"
            />
        </main>
        <footer class="menu-footer">
            <!-- <system-footer/> -->
            <system-menu
            :systems="systemManageList"
            :current-system-id="currentSystemId"
            @select-system="handleSystemSelect"
            />
        </footer>
    </div>
</template>

<style scoped lang="scss">
.nav-bar{
    height: 100vh;
    background: linear-gradient(to bottom, #8dacd0, #2a587c);    
    color: #fff;
    display: flex;
    flex-direction: column;
    align-items: center;
}

.nav-bar-header{
    
    width: 160px;
    margin-top:6px;

    justify-content: center;
    background-color: #5c90b6;
    border:none;
    border-radius:20px;

    color:white;
    font-size:16px;
    font-weight: 600;
    white-space:nowrap;

    cursor:pointer;
    transition:background-color 0.2s ease-in-out;

    &:hover {
      background-color: #5c98c3; 
      span{
          transform: translateY(1px); 
      }
    }
}

.nav-bar-header span{
    transition: transform 0.2s ease-in-out;
}

.menu-content{
    padding-top: 3px;
    padding-left: 5%;
    width: 100%;
}
.menu-footer{
    width: 100%;
}
</style>