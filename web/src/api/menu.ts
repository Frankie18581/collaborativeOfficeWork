import request from '@/utils/request'

const BASE_URL = `${import.meta.env.VITE_APP_BASE_URL}`
/**
 * 统一后端返回格式
 */
export interface ApiResponse<T> {
    code: number;
    message: string;
    data: T; // 对应实际的数据数组
}

/**
 * 菜单项接口定义
 */
export interface MenuItem{
    id: number;
    parentId:number;
    title:string;
    type:number;
    routePath:string | null;
    iconKey:string;
    sort:number;
    isHidden:boolean;
    children:MenuItem[];
}

/**
 * 系统目录接口定义
 */
export interface SystemItem{
    id:number;
    name:string;
    code:string;
    sort:number;
    menuTree:MenuItem[];
}


//根据用户id获取有权限的目录
export function getUserFullPermissions():
Promise<ApiResponse<SystemItem[]>>{
    return request({
        // /system/menu/userPermissions
        url: BASE_URL + '/system/menu/userPermissions',
        method: 'get'
    })
}