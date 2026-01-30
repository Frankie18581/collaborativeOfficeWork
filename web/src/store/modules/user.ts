// src/store/modules/user.ts
import { defineStore } from 'pinia'
import { ref } from 'vue'
import Cookies from 'js-cookie' 

export const useUserStore = defineStore('user', () => {
  // 状态
  const token = ref(Cookies.get('access_token') || '')
  const userInfo = ref({})

  // Action: 获取 Token 
  const getAccessToken = () => {
    return token.value
  }

  // Action: 设置 Token 登录成功后调用
  const setToken = (newToken: string) => {
    token.value = newToken
    Cookies.set('access_token', newToken)
  }

  // Action: 登出
  const logout = () => {
    token.value = ''
    userInfo.value = {}
    Cookies.remove('access_token')
  }

  return {
    token,
    userInfo,
    getAccessToken,
    setToken,
    logout
  }
})