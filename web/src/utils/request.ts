import { ElMessage, ElMessageBox } from 'element-plus'
import router from '../router'
import axios from 'axios'
import { useUserStore } from '@/store/modules/user'
import { HttpCode } from '@/utils/constant'
import Cookies from "js-cookie";

const service = axios.create({
  baseURL: '',
  timeout: 5000,
  headers: { 'Content-Type': 'application/json;charset=utf-8' }
})

service.interceptors.request.use(
  (config) => {
      const userStore = useUserStore()
      const token = sessionStorage.getItem('accessToken') || userStore.getAccessToken() || Cookies.get('access_token')
    
    if (token) {
      config.headers.Authorization = 'Bearer ' + token
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)


service.interceptors.response.use(
  (response) => {
    const res = response.data

    if (response.request.responseType === 'blob' || response.request.responseType === 'arraybuffer') {
      return response
    }
    if (res.code === HttpCode.SUCCESS || res.code === HttpCode.OK) {
      return res
    }
    
    /*if (res.code === HttpCode.TOKEN_EXPIRED || res.code === HttpCode.TOKEN_INVALID ||
        res.code === HttpCode.TOKEN_MISSING || res.code === HttpCode.TOKEN_PARSE_ERROR) {
      const userStore = useUserStore()
      const token = sessionStorage.getItem('accessToken') || userStore.getAccessToken()
      if (token) {

        ElMessageBox.confirm(
          '登录已过期,是否重新登录?',
          '登录过期',
          { cancelButtonText: '取消', confirmButtonText: '重新登录', type: 'warning' }
        ).then(() => {
          router.push({ path: '/login' })
        }).catch(() => {
          ElMessage({
            type: 'info',
            message: '取消登录'
          })
        })
      }
      return Promise.reject(new Error(res.msg || '登录已过期'))
    }*/
    
    ElMessage({
      type: 'error',
      message: res.msg || '请求错误'
    })
    return Promise.reject(new Error(res.msg || '请求错误'))
  },
  (error) => {
    return Promise.reject(error)
  }
)

export default service
