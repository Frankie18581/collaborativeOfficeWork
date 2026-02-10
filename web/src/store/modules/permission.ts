import {defineStore} from 'pinia'
import {ref,computed} from 'vue'
import { getUserFullPermissions,SystemItem,MenuItem } from '@/api/menu'
import { RouteRecordRaw } from 'vue-router'
import { constantRoutes } from '@/router'
import router from '@/router'
import { generateRoutesFromPermissions } from '@/utils/routeHelper'

interface PermissionState{
    routes:RouteRecordRaw[]; // 完整路由表（静态+动态）
    dynamicRoutes: RouteRecordRaw[]; // 仅动态生成的路由
    menuTree:any[]; // 完整的树形菜单
    isRoutesAdded:boolean;  // 防重复添加路由
}

export const usePermissionStore = defineStore('permission',{
    state:()=>({
        isRoutesAdded:false,
        menuTree:[] as any[],  // 存完整的菜单树
    }),
    actions:{
        async buildRoutesAction(){
            // 调用API获取用户权限菜单
            const res=await getUserFullPermissions();
            const systemList=res.data || [];
            // 将所有系统的菜单提取出来
            let allMenus:any[]=[];
            systemList.forEach(sys=>{
                if(sys.menuTree && sys.menuTree.length>0){
                    allMenus=[...allMenus,...sys.menuTree];
                }
            });
            // 生成路由配置
            const dynamicRoutes=generateRoutesFromPermissions(allMenus);
            // 将动态路由添加到layout
            dynamicRoutes.forEach(route=>{
                router.addRoute('Layout',route);
            });

            // 添加404页面
            router.addRoute({
                path:'/:pathMatch(.*)*',
                redirect:'/404'
            });

            this.isRoutesAdded=true;
            return systemList;
        },
    },
});
