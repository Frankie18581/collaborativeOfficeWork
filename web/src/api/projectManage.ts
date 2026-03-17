import request from '@/utils/request';

const BASE_URL = `${import.meta.env.VITE_APP_BASE_URL}`

/**
 * 根据条件筛选首页的代办任务
 * GET /project/task
 */
export function getProjectManageTaskBySearch(params:any){
    return request({
        url:BASE_URL + '/project/task',
        method:'GET',
        params:params
    })
}

/**
 * 获取用户最近一个月的动态
 * get /project/activities
 */
export function getMyActivities(){
    return request({
        url:BASE_URL + '/project/activities',
        method:'GET',

    })
}

/**
 * 获取用户的所有关注任务
 * get /project/followTask
 */
export function getUserTaskFollow(){
    return request({
        url:BASE_URL + '/project/followTask',
        method:'GET'
    })
}

/**
 * 获取用户所有的工作空间
 * get /project/getWorkspace
 */
export function getUserWorkSpace(){
    return request({
        url:BASE_URL + '/project/getWorkspace',
        method:'GET',
    })
}
