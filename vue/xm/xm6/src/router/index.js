// 路由配置文件
import { createRouter, createWebHistory } from "vue-router"
// 导入res组件
import res from '../pages/res.vue'
// 导入login组件
import login from '../pages/login.vue'
import inner from '../pages/inner.vue'
import outer from '../pages/outer.vue'
import mainPage from '../pages/mainPage.vue'

const router = createRouter({
    linkActiveClass:'active',
    // 表示路由模式为history模式
    history: createWebHistory(import.meta.env.BASE_URL),
    // 路由表
    routes: [
        {path:'/',redirect:'/login'},
        // 访问login路径，分配login组件进行展示
        {path:'/login',name:"login",component:login},
        // 访问res路径，分配res组件进行展示,嵌套路由！！
        {path:'/res',name:'res',component:res,
            children:[
                // {path:'/',redirect:'/login'},
                {path:'inner',component:inner},
                {path:'outer',component:outer}]
        },
        // query传参
        {path:'/main',name:'main',component:mainPage},
        // 每一个路由都是一个对象
        //  params传参
        // 这里配置了两个参数，参数名前要加冒号
        // 如果这个参数是可选参数，参数名后加？
        // {path:'/main/:userName/:role?',name:'main',component:mainPage}
    ]
});
export default router;