import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import axios from 'axios'
import VueAxios from 'vue-axios'
import router from './router/index'
// axios.interceptors.response.use(res=> {
//     //成功拦截器,使用return返回原数据中data下的result
//     return res.data.result
// }, function (err) {
//     //失败拦截
//     console.log(err)
// })
const app=createApp(App)
app.use(VueAxios,axios)
app.use(router)
app.mount('#app')
