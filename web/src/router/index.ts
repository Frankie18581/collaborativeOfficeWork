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
router.beforeEach(async (to, from, next) => {
    nProgress.start();
    const userStore = useUserStore();
    const permissionStore = usePermissionStore();

    // 只要 token 不为空，就视为已登录
    if (userStore.token) {
        if (to.path === '/login') {
            next({ path: '/' });
            nProgress.done();
        } else {
            // 检查是否已经拉取过权限
            const hasPermissions = permissionStore.allPermissions.length > 0;
            if (hasPermissions) {
                next();
            } else {
                try {
                    console.log('--- 守卫拦截：正在拉取权限数据 ---');
                    const permissions = await permissionStore.fetchUserPermissions();
                    if (permissions && permissions.length > 0){ 
                        next({ ...to, replace: true });
                    }
                    else{
                        console.warn('后端返回权限为空');
                        next();
                    }
                   
                } catch (error) {
                    console.error('权限拉取失败:', error);
                    userStore.logout();
                    next(`/login?redirect=${to.path}`);
                    nProgress.done();
                }
            }
        }
    } else {
        if (whiteList.includes(to.path)) {
            next();
        } else {
            next(`/login?redirect=${to.path}`);
            nProgress.done();
        }
    }
});

router.afterEach(() => {
    nProgress.done();
});

export default router;









