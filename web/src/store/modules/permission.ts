import {defineStore} from 'pinia'
import {ref,computed} from 'vue'
import { getUserFullPermissions,SystemItem,MenuItem } from '@/api/menu'

export const usePermissionStore=defineStore('permission',()=>{
    // state
    //后端返回的全量权限树
    const allPermissions=ref<SystemItem[]>([])
    //当前选中的系统的ID
    const activeSystemId=ref<number | null>(null)

    //getters
    //根据activeSystemId，实时过滤当前系统下的菜单树
    const sidebarMenus=computed<MenuItem[]>(()=>{
        if(!activeSystemId.value || allPermissions.value.length===0){
            return []
        }
        const currentSystem=allPermissions.value.find((system:SystemItem)=>system.id===activeSystemId.value)
        return currentSystem?currentSystem.menuTree:[]
    })

    //获取当前选中的系统信息
    const activeSystem=computed<SystemItem | undefined>(()=>{
        if(!activeSystemId.value) return undefined;
        return allPermissions.value.find((system:SystemItem)=>system.id===activeSystemId.value);
    })

    //Actions
    //调用API获取用户权限，并填充state中
    async function fetchUserPermissions(){
        //调用API
        const res=await getUserFullPermissions() as any;  // todo:在request.ts中提取出data
        console.log('获取后端数据：',allPermissions.value);
        allPermissions.value=res.data || []
        //默认选中第一个系统
        if(!activeSystemId.value && allPermissions.value.length>0){
            activeSystemId.value=allPermissions.value[0].id
            console.log('当前激活的系统ID:',activeSystemId.value);
        }
        return allPermissions.value
    }

    //设置当前选中的系统
    function setActiveSystem(systemId:number){
        if(activeSystemId.value!==systemId){
            activeSystemId.value=systemId
        }
    }

    //清空权限数据
    function clearPermissions(){
        allPermissions.value=[]
        activeSystemId.value=null
    }

    //将state getters actions 暴露出去
    return{
        allPermissions,
        activeSystemId,
        sidebarMenus,
        activeSystem,
        fetchUserPermissions,
        setActiveSystem,
        clearPermissions
    }
})