import { createApp } from 'vue'
// import './style.css'
import App from './App.vue'

// createApp(App).mount('#app')

//导入axios和vue-axios
import axios from 'axios'
import VueAxios from 'vue-axios'

//注册axios和vue-axios，注册必须在渲染之前完成
const app=createApp(App)
app.use(VueAxios,axios)
app.mount('#app')

axios.defaults.baseURL="http://capi.aihyzh.com:8000"
axios.interceptors.request.use(config=>{
config.headers.Authorization= 'Bearer'+window.sessionStorage.getItem
return config;
},err=>{console.log(err)})