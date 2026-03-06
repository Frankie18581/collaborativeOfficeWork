import request from '@/utils/request'

export interface Result<T=any>{
    code:number;
    msg:string;
    data:T;
}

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
export function getUserConTemplates(scope:number,keyword?:string){
    return request({
        url:`/api/contract/template/userTemplates`,
        method:'GET',
        params:{
            scope,
            keyword
        }
    });
}

// 保存为模板
export function saveAsTemplate(data:any){
    return request({
        url:'/api/contract/template/saveAsTemplate',
        method:'POST',
        data:data
    });
}

// 提交合同给审批
export function submitApproval(contractId:number){
    return request({
        url:`/api/contract/approve/submit/${contractId}`,
        method:'POST'
    });
}

// 获取待审批列表
export function getPendingList(){
    return request({
        url:'/api/contract/approve/pending/list',
        method:'GET'
    });
}

// 获取审批合同详情
export function getApprovalContractDetail(contractId:number){
    return request({
        url:`/api/contract/approve/detail/${contractId}`,
        method:'GET'
    });
}

// 提交审批结果
export function submitApproveResult(data:any){
    return request({
        url:'/api/contract/approve/result',
        method:'POST',
        data:data
    });
}

// 根据检索条件，获取合同内容
export function getContractList(data:any):Promise<Result>{
    return request({
        url:'/api/contract/search',
        method:'GET',
        params:data
    })
}