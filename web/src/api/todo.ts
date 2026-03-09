import request from '@/utils/request'
const BASE_URL = `${import.meta.env.VITE_APP_BASE_URL}`

// 获取待办列表
export function getTodoList() {
  return request({
    url: BASE_URL + '/todo/list',
    method: 'get'
  })
}

// 新增待办
export function addTodo(data:any) {
  return request({
    url: BASE_URL + '/todo/add',
    method: 'post',
    data: data
  })
}