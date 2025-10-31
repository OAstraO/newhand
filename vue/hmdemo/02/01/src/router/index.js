// 路由配置文件
import {  createWebHistory,createRouter } from "vue-router"
// 导入Articles组件
import Articles from '../pages/Articles.vue'
// 导入MessageBoard组件
import MessageBoard from '../pages/MessageBoard.vue'
import List from "../components/List.vue"
import Grid from "../components/Grid.vue"
import SingleArticle from "../components/SingleArticle.vue"
import Login from '../pages/Login.vue'
import Mine from '../pages/Mine.vue'
import Undefined from '../components/404.vue'


// 制定路由规则
const routes=[
    {path:"/mine",redirect:"/login"},
    // 访问articles路径，分配articles组件进行展示
    {path:"/articles",name:"热点文章",component:Articles,
        children:[
            {path:"/articles",redirect:"/articles/list"},
            {path:"list",name:"推荐好文",component:List},
            {path:"grid",name:"热门景点",component:Grid},
        ],meta:{title:"热点文章"},
    },
    {path:"/article",name:"文章列表",component:Articles},
    {path:"/article/:id",name:"文章详情",component:SingleArticle},
    // 访问messageboard路径，分配messageboard组件进行展示
    {path:"/messageboard",name:"留言板",component:MessageBoard},
    // 导入个人中心界面相关路由
    {path:"/mine",name:"mine",component:Mine,meta:{requiresAuth:true}},
    {path:"/login",name:"login",component:Login,meta:{title:"个人登录"}},
    {path:"/404",name:"404",component:Undefined,meta:{title:"404"}},
    {path:"/:pathMatch(.*)",redirect:"/404"},

    
];
// 使用工厂函数创建路由
const router=createRouter({
    linkActiveClass:"link-dark",
    history:createWebHistory(),
    routes:routes,
})
// 全局导航守卫
router.beforeEach((to, from, next) => {
  const isAuthenticated = localStorage.getItem('username') !== null;
  if (to.matched.some(record => record.meta.requiresAuth) && !isAuthenticated) {
    // 强制停留在登录界面
    next({ name: 'login' });
  } else {
    next();
  }
});
// 导出路由
export default router;
