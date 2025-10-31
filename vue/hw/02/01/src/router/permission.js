// 路由守卫
import router from './index.js';
// 动态路由规划
const dynamicRoutes=[
    {
        path:"info",
        name:"info",
        component:()=>import('../components/Info.vue'),
        meta:{
            isChildPage:true,
            title:"个人信息"
        }
    },
    {
        path:"admin",
        name:"admin",
        component:()=>import('../components/Admin.vue'),
        meta:{
            isChildPage:true,
            title:"管理中心"
        }
    }
]
// 路由前置守卫判断登录权限
router.beforeEach((to,from,next)=>{
// 获取离线存储token
const token=localStorage.getItem('token')
const rules=JSON.parse(sessionStorage.getItem('router'))
if(token){
    const routerRules=dynamicRoutes.filter(item=>rules.includes(item.name))
    routerRules.forEach(item=>{
        router.addRoute("mine",item)
    })
    next()
    return
}   
    else{
        // 不存在token，访问个人中心则被强制跳转登录页
        if(to.name=="mine"){
        next({name:"login"})
        return
        }
        // 除个人中心以外的页面被放行
        else{
        next()
        return
        }
    }
})
// 路由后置守卫修改页面标题
router.afterEach(to=>{
    document.title=to.meta.title
})
export default router

    