import { createApp } from 'vue'
// import './style.css'
import App from './App.vue'
// 导入axios和vue-axios
import axios from 'axios'
import VueAxios from 'vue-axios'
// 导入路由
import router from './router'
const app=createApp(App)
// 注册axios和vue-axios
app.use(VueAxios,axios)
app.mount('#app')
app.use(router)
// createApp(App).mount('#app')
// 请求拦截器
// axios.interceptors.request.use(function(config){
// // config.header存放请求体的头文件
// // config.data存放请求体中需要发送的数据
//     if(config.data){
//         config.data.time=Date.now()
//     }
//     return config
// },function(err){
//     // 失败拦截
//     console.log(err)
// })

