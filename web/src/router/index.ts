import {createRouter, createWebHistory, RouteRecordRaw} from 'vue-router'
import { ElMessage } from 'element-plus';
// 静态路由
export const constantRoutes: RouteRecordRaw[] = [
    // {
    //     path: "/",
    //     name: 'index',
    //     component: () => import("@/views/layout/index.vue"),
    //     meta: {
    //         title: '首页'
    //     },
    //     children: []
    // }
    {
        path:"/",
        component: () => import("@/views/layout/index.vue"),
        redirect: '/dashboard', 
        children: [
            {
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

export default router;









