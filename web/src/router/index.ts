import {createRouter, createWebHistory, RouteRecordRaw} from 'vue-router'
import { ElMessage } from 'element-plus';
import { useUserStore } from '@/store/modules/user';
import { usePermissionStore } from '@/store/modules/permission';
import nProgress from 'nprogress';
import 'nprogress/nprogress.css'
// 静态路由
export const constantRoutes: RouteRecordRaw[] = [
    {
        path:"/",
        component: () => import("@/views/layout/index.vue"),
        name:"Layout",
        redirect: '/dashboard', 
        children: [{
                path: 'dashboard', 
                name: 'Dashboard',
                // 加载到layout/index.vue 里的 <router-view> 中
                component: () => import("@/views/dashboard/index.vue"), 
                meta: {
                    title: '首页' // 页面标题
                }
            },
        ]
    },
];

/**
 * 创建路由
 */
const router = createRouter({
    history: createWebHistory(),
    routes: constantRoutes,
    scrollBehavior: () => ({left: 0, top: 0}),
});

const whiteList=['/login','404']

export default router;









