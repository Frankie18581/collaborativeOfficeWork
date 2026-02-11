import request from '@/utils/request'

// 保存草稿
export function saveDraft(data:any){
    return request({
        url:'/api/contract/draft',
        method:'POST',
        data:data
    })
}

// 根据ID获取合同详情
export function getContractDetail(id:number){
    return request({
        url:`/api/contract/${id}`,
        method:'GET'
    })
}

// 获取左侧模板树
export function getUserContemplates(scope:number,keyword?:string){
    return request({
        url:`/api/contract/template/userTemplates`,
        method:'GET',
        params:{
            scope,
            keyword
        }
    });
}

export function saveAsTemplate(data:any){
    return request({
        url:'/api/contract/template/saveAsTemplate',
        method:'POST',
        data:data
    });
}