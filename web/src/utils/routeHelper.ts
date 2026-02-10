import { SystemItem, type MenuItem } from "@/api/menu";
import { RouteRecordRaw } from "vue-router";

// 组件动态批量导入
const modules=import.meta.glob('@/views/**/*.vue');

/**
 * 将菜单树转成路由数组
 */
export function generateRoutesFromPermissions(menus:MenuItem[]):RouteRecordRaw[]{
    const routes:RouteRecordRaw[]=[];
    // 递归 遍历菜单树
        for(const menu of menus){
            // 忽略没有路由路径和隐藏的菜单
            if(menu.isHidden || !menu.routePath){
                if(menu.children && menu.children.length>0){
                    routes.push(...generateRoutesFromPermissions(menu.children));
                }
                continue;
            }
            const componentPath=`/src/views${menu.routePath}/index.vue`;
            let componentLoader;
            if(modules[componentPath]){
                componentLoader=modules[componentPath];
            }else{
                console.warn(`[路由生成]未找到组件：${componentPath}`);
                componentLoader=()=>import('@/views/error/building.vue');
            }

            const route:RouteRecordRaw={
                path:menu.routePath,
                name:menu.routePath.replace(/\//g,'')+'_'+menu.id,
                component:componentLoader,
                meta:{
                    title:menu.title,
                    icon:menu.iconKey,
                    keepAlive:true  // 缓存
                },
                children:[]
            };

            routes.push(route);
            // 处理子菜单
            if(menu.children && menu.children.length>0){
                routes.push(...generateRoutesFromPermissions(menu.children));
            }
        }
    return routes;
}