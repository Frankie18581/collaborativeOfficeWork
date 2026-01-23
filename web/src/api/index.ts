import request from '@/utils/request'
const BASE_URL = import.meta.env.VITE_APP_BASIS_BASE_URL || '/api/education'

export function getById(id: number) {
  return request({
    url: `${BASE_URL}/user/findUserById/${id}`,
    method: 'get'
  })
}
