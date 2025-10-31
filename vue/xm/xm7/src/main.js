import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
// 导入路由
import router from './router/index'
//导入axios和vue-axios
import axios from 'axios'
import VueAxios from 'vue-axios'
//注册axios和vue-axios，注册必须在渲染之前完成，确保只有一个createApp
const app=createApp(App)
// 先use再mount，用use将导入的包激活
app.use(router)
// 顺序不要颠倒！！
app.use(VueAxios,axios)
app.mount('#app')
