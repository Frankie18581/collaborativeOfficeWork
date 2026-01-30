import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import '@wangeditor/editor/dist/css/style.css'
import {createPinia} from 'pinia' //修改：添加

const app = createApp(App)
const pinia=createPinia() //修改：添加

app.use(pinia) //修改：添加
app.use(router)

app.mount('#app')