<script setup lang="ts">
import { computed } from 'vue';
import { useRoute } from 'vue-router';
import { PieChart, Calendar, User, Setting, Help, InfoFilled, Document, FolderOpened } from '@element-plus/icons-vue'
import { usePermissionStore } from '@/store/modules/permission';
import SubMenuItem from './SubMenuItem.vue';
import MenuTree from '../common/MenuTree.vue';

//获取permission store
const permissionStore = usePermissionStore();
const defaultProps = {
    children: 'children',
    label: 'label',
    type: 'type',
    id: 'id'
}

const treeIndent = 20;

const sidebarMenus = ref([
    {
        "id": "2369adcd2b2a4e27861d872cd6093adf",
        "parentId": "8c8476b78b39452ba225bac31ee049fa",
        "name": "退药管理",
        "code": "2222",
        "icon": null,
        "type": "",
        "routerId": "",
        "description": "",
        "sort": 2,
        "isHidden": 0,
        "homePage": 0,
        "router": null,
        "createTime": "2025-11-24 18:43:46",
        "isPenultimate": null,
        "childrenList": [
            {
                "id": "49274ec033a8439eadbad46eafee618f",
                "parentId": "2369adcd2b2a4e27861d872cd6093adf",
                "name": "退药申请",
                "code": "1231231",
                "icon": null,
                "type": "1",
                "routerId": "8251243a9ac0420bbd8c5b3d222b138f",
                "description": "",
                "sort": 0,
                "isHidden": 0,
                "homePage": 0,
                "router": {
                    "id": "8251243a9ac0420bbd8c5b3d222b138f",
                    "parentId": "0",
                    "parentName": null,
                    "path": "/returnTheMedicine/apply",
                    "name": "returnTheMedicineApply",
                    "component": "@/views/medical/pharmacy/returnTheMedicine/apply.vue",
                    "redirect": "",
                    "children": null,
                    "meta": null,
                    "sort": 0,
                    "createTime": null
                },
                "createTime": null,
                "isPenultimate": null,
                "childrenList": null,
                "isPermission": null,
                "permission": [
                    {
                        "id": null,
                        "name": "查看",
                        "code": "return_the_medicine_apply_view",
                        "isPenultimate": null,
                        "isPermission": null,
                        "sysManageDirectoryId": null
                    }
                ],
                "hasPermission": null
            },
            {
                "id": "f927aa7b3f274eceb99dab825dd3f07b",
                "parentId": "2369adcd2b2a4e27861d872cd6093adf",
                "name": "退药审核",
                "code": "1111",
                "icon": null,
                "type": "1",
                "routerId": "6f58835996474b068ef795a654e47751",
                "description": "",
                "sort": 1,
                "isHidden": 0,
                "homePage": 0,
                "router": {
                    "id": "6f58835996474b068ef795a654e47751",
                    "parentId": "0",
                    "parentName": null,
                    "path": "/returnTheMedicine/approval",
                    "name": "returnTheMedicineApproval",
                    "component": "@/views/medical/pharmacy/returnTheMedicine/approval.vue",
                    "redirect": "",
                    "children": null,
                    "meta": null,
                    "sort": 1,
                    "createTime": null
                },
                "createTime": null,
                "isPenultimate": null,
                "childrenList": null,
                "isPermission": null,
                "permission": [
                    {
                        "id": null,
                        "name": "查看",
                        "code": "return_the_medicine_approval_view",
                        "isPenultimate": null,
                        "isPermission": null,
                        "sysManageDirectoryId": null
                    }
                ],
                "hasPermission": null
            }
        ],
        "isPermission": null,
        "permission": null,
        "hasPermission": null
    },
    {
        "id": "5a0779e1010e4b7c8dde93f0acf6f377",
        "parentId": "8c8476b78b39452ba225bac31ee049fa",
        "name": "耗材管理",
        "code": "123123",
        "icon": null,
        "type": "0",
        "routerId": "",
        "description": "",
        "sort": 4,
        "isHidden": 0,
        "homePage": 0,
        "router": null,
        "createTime": "2026-01-19 11:05:23",
        "isPenultimate": null,
        "childrenList": [
            {
                "id": "f4fa8d1ee28f4c1c838999876e7eead7",
                "parentId": "5a0779e1010e4b7c8dde93f0acf6f377",
                "name": "耗材审核",
                "code": "1010101010",
                "icon": null,
                "type": "1",
                "routerId": "44aadb18db124b3e91231e9480a8ed5f",
                "description": "",
                "sort": 0,
                "isHidden": 0,
                "homePage": 0,
                "router": {
                    "id": "44aadb18db124b3e91231e9480a8ed5f",
                    "parentId": "0",
                    "parentName": null,
                    "path": "/consumable/approval",
                    "name": "consumableApproval",
                    "component": "@/views/medical/pharmacy/consumable/approval.vue",
                    "redirect": "",
                    "children": null,
                    "meta": null,
                    "sort": 0,
                    "createTime": null
                },
                "createTime": null,
                "isPenultimate": null,
                "childrenList": null,
                "isPermission": null,
                "permission": [
                    {
                        "id": null,
                        "name": "查看",
                        "code": "consumable_approval_view",
                        "isPenultimate": null,
                        "isPermission": null,
                        "sysManageDirectoryId": null
                    }
                ],
                "hasPermission": null
            },
            {
                "id": "9a3f76dfb1ac4dc8961a65c4d60ba3d7",
                "parentId": "5a0779e1010e4b7c8dde93f0acf6f377",
                "name": "耗材申请",
                "code": "11111",
                "icon": null,
                "type": "1",
                "routerId": "acbe7d2e3986473abaf80acc980c2448",
                "description": "",
                "sort": 3,
                "isHidden": 0,
                "homePage": 0,
                "router": {
                    "id": "acbe7d2e3986473abaf80acc980c2448",
                    "parentId": "0",
                    "parentName": null,
                    "path": "/pharmacy/consumable/apply",
                    "name": "pharmacyConsumableApply",
                    "component": "@/views/medical/pharmacy/consumable/apply.vue",
                    "redirect": "",
                    "children": null,
                    "meta": null,
                    "sort": 3,
                    "createTime": null
                },
                "createTime": null,
                "isPenultimate": null,
                "childrenList": null,
                "isPermission": null,
                "permission": [
                    {
                        "id": null,
                        "name": "查看",
                        "code": "11111",
                        "isPenultimate": null,
                        "isPermission": null,
                        "sysManageDirectoryId": null
                    }
                ],
                "hasPermission": null
            }
        ],
        "isPermission": null,
        "permission": null,
        "hasPermission": null
    },
    {
        "id": 20,
        "parentId": "8c8476b78b39452ba225bac31ee049fa",
        "name": "调拨管理",
        "code": "223233",
        "icon": null,
        "type": "0",
        "routerId": "",
        "description": "",
        "sort": 3,
        "isHidden": 0,
        "homePage": 0,
        "router": null,
        "createTime": "2025-11-24 18:44:07",
        "isPenultimate": null,
        "childrenList": [
            {
                "id": 18,
                "parentId": "e41fede484ea47a1809c30b841833cf0",
                "name": "调拨申请",
                "code": "1111",
                "icon": null,
                "type": "1",
                "routerId": "52ab158fb2314366bfef3a0edd521114",
                "description": "",
                "sort": 4,
                "isHidden": 0,
                "homePage": 0,
                "router": {
                    "id": 15,
                    "parentId": "0",
                    "parentName": null,
                    "path": "/pharmacy/allocation",
                    "name": "allocation",
                    "component": "@/views/medical/pharmacy/allocation/apply.vue",
                    "redirect": "",
                    "children": null,
                    "meta": null,
                    "sort": 4,
                    "createTime": null
                },
                "createTime": null,
                "isPenultimate": null,
                "childrenList": null,
                "isPermission": null,
                "permission": [
                    {
                        "id": null,
                        "name": "查看",
                        "code": "allocation_view",
                        "isPenultimate": null,
                        "isPermission": null,
                        "sysManageDirectoryId": null
                    }
                ],
                "hasPermission": null
            },
            {
                "id": 13,
                "parentId": "e41fede484ea47a1809c30b841833cf0",
                "name": "调拨审核",
                "code": "12321",
                "icon": null,
                "type": "1",
                "routerId": "b4d112322c6a4fed85fa80cc577d3adb",
                "description": "",
                "sort": 1,
                "isHidden": 0,
                "homePage": 0,
                "router": {
                    "id": 12,
                    "parentId": "0",
                    "parentName": null,
                    "path": "/allocation/approval",
                    "name": "allocationApproval",
                    "component": "@/views/medical/pharmacy/allocation/approval.vue",
                    "redirect": "",
                    "children": null,
                    "meta": null,
                    "sort": 1,
                    "createTime": null
                },
                "createTime": null,
                "isPenultimate": null,
                "childrenList": null,
                "isPermission": null,
                "permission": [
                    {
                        "id": null,
                        "name": "查看",
                        "code": "allocation_approval_view",
                        "isPenultimate": null,
                        "isPermission": null,
                        "sysManageDirectoryId": null
                    }
                ],
                "hasPermission": null
            }
        ],
        "isPermission": null,
        "permission": null,
        "hasPermission": null
    }


])


const systemManageList = ref([
    {
        id: 1,
        name: '111'

    },
    {
        id: 2,
        name: '222'

    }
])

//获取当前路由信息
const route = useRoute();

const findMenus = async () => {

}



const handleSystemManageClick = () => {
    console.log("点击了菜单")
}


// 图标组件映射
const iconMap = {
    'PieChart': PieChart,
    'Calendar': Calendar,
    'User': User,
    'Setting': Setting,
    'Help': Help,
    'InfoFilled': InfoFilled,
    'Document': Document,
    'FolderOpened': FolderOpened
}

// 根据图标名称获取图标组件
const getIconComponent = (iconName) => {
    const icon = iconMap[iconName] || Document;
    return iconMap[iconName] || Document
}



//高亮
const activePath = computed(() => route.path);
</script>

<template>
    <el-scrollbar>
        <div style="color:white; padding:20px;">
            <menu-tree :data="sidebarMenus" :props="defaultProps" @node-click="handleTreeNodeClick"
                :indent="treeIndent"></menu-tree>
        </div>
        <div>
            <div class="nav-section">
                <el-menu mode="vertical" default-active="dashboard" class="sidebar-menu">
                    <el-menu-item v-for="item in systemManageList" :key="item.id" :index="item.id"
                        @click="handleSystemManageClick(item.id)">
                        <el-icon>
                            <component :is="getIconComponent(item.systemManageIcon)" />
                        </el-icon>
                        <span>{{ item.name }}</span>
                    </el-menu-item>
                </el-menu>
            </div>
        </div>
        <el-menu :default-active="activePath" :router="true" :unique-opened="true" class="menu-content">
            <!-- 将从pinia获取的菜单树传给递归子组件 -->
            <sub-menu-item :menu-list="sidebarMenus" />
        </el-menu>
    </el-scrollbar>
</template>

<style scoped lang="scss">
:deep(.el-menu-item) {
    &:hover {
        background-color: #8bb2e7;
    }
}

:deep(.el-menu),
:deep(.el-sub-menu__title) {
    background-color: transparent !important; //强制透明
}

// 点击状态
:deep(.el-menu-item.is-active) {
    background-color: rgba(69, 106, 185, 0.2);
}
</style>