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
    {
        path:'/building',
        name:'Building',
        component:()=>import('@/views/error/building.vue'),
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

// 全局前置守卫
router.beforeEach(async (to,from,next)=>{
    const permissionStore=usePermissionStore();
    const userStore=useUserStore();
    const hasToken=userStore.token;
    if(hasToken){
        if(to.path==='/login'){
            next({path:'/'});
        }else{
            if(permissionStore.isRoutesAdded){
                next();
            }else{
                try {
                    // 生成路由
                    const permission=await permissionStore.buildRoutesAction();
                    next({...to,replace:true});
                }catch (error){
                    console.error('Failed to build routes:',error);
                    userStore.logout();
                    next(`/login?redirect=${to.path}`);
                }
            }
        }
    }else{
        // 没有token
        if(to.path!=='/login'){
            next('/login');
        }else{
            next();
        }
    }
})

export default router;









