import request from '@/utils/request'

// 获取待办列表
export function getTodoList() {
  return request({
    url: '/api/todo/list',
    method: 'get'
  })
}

// 新增待办
export function addTodo(data:any) {
  return request({
    url: '/api/todo/add',
    method: 'post',
    data: data
  })
}