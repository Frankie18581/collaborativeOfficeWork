import router from './index'
import { useUserStore } from '@/store/modules/user'
import { usePermissionStore } from '@/store/modules/permission'
import { SystemItem } from '@/api/menu'
import { MenuItem } from '@/api/menu'
import {RouteLocationNormalized,NavigationGuardNext,RouteRecordRaw} from 'vue-router'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

NProgress.configure({showSpinner:false})

//不用登录就能访问
const whiteList=['/login','/404']

//路由前置守卫
router.beforeEach(async(to: RouteLocationNormalized, from: RouteLocationNormalized, next: NavigationGuardNext)=>{
    //开启页面加载进度条
    NProgress.start()

    //获取pinia stores
    const userStore=useUserStore()
    const permissionStore=usePermissionStore()
    debugger
    const hasToken=userStore.token
    /* if(hasToken){
        if(to.path==='/login'){
            next({path:'/'})
            NProgress.done()
        }else{
            const hasPermissions=permissionStore.allPermissions.length>0
            if(hasPermissions){
                next()
            }else{
                try{
                    const permission=await permissionStore.fetchUserPermissions()
                    
                    //根据权限数据，动态生成路由
                    const dynamicRoutes=generateRoutesFromPermissions(permission)
                    dynamicRoutes.forEach(route=>{
                        router.addRoute(route)
                    })

                    next({...to,replace:true})
                }catch(error){
                    userStore.logout()
                    next(`/login?redirect=${to.path}`)
                    NProgress.done()
                }
            }
            
        }
    }else{
        //未登录
        if(whiteList.indexOf(to.path)!==-1){
            next()
        }else{
            //重定向到登录页
            next(`/login?redirect=${to.path}`)
            NProgress.done()
        }
    } */
})

/**
 * 路由后置钩子
 */
router.afterEach(()=>{
    NProgress.done()
})

const viewModules=import.meta.glob('@/views/**/*.vue');

//将后端返回的权限树，扁平化并转换为前端的路由配置
function generateRoutesFromPermissions(permissions:SystemItem[]):RouteRecordRaw[]{
    const allMenuRoutes:any[]=[];

    //递归 遍历菜单树
    const recourseMenus=(menus:MenuItem[])=>{
        for(const menu of menus){
            if(menu.routePath){
                const componentPath = `/src/views${menu.routePath}/index.vue`;
                let routeComponent=viewModules[componentPath];
                if(!routeComponent){
                    routeComponent=()=>import('@/views/error/building.vue');
                }

                const route={
                    path:menu.routePath,
                    name:menu.routePath.replace(/\//g,'-').slice(1), //ex. /supplier/list->supplier-list
                    // component:viewModules[`/src/views${menu.routePath}/index.vue`],
                    component: routeComponent,
                    meta:{
                        title: menu.title,
                        icon: menu.iconKey,
                    }
                }
                allMenuRoutes.push(route);
            }
            if(menu.children && menu.children.length>0){
                recourseMenus(menu.children);
            }
        }
    }
    //遍历所有系统
    permissions.forEach(system=>{
        recourseMenus(system.menuTree)
    });

    //将所有菜单路由嵌套在一个总布局下
    const layoutRoute={
        path:'/',
        component: ()=> import('@/views/layout/index.vue'),
        children: allMenuRoutes,
        redirect: '/dashboard'
    }
    return [layoutRoute];
}