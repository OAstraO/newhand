// 路由配置文件
import { createRouter, createWebHistory } from "vue-router"
import Layout from '../views/Layout.vue'
import ArticleDetail from '../views/ArticleDetail.vue'
import Article from '../views/Article.vue'
import Collect from '../views/Collect.vue'
import Like from '../views/Like.vue'
import User from '../views/User.vue'
import Login from '../views/login.vue'
const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    // 路由表
    routes: [
        {
            path: '/', name: "main", component: Layout, redirect: '/article',
            children: [
                { path: 'article', name: 'article', component: Article },
                { path: 'collect', name: 'collect', component: Collect },
                { path: 'like', name: 'like', component: Like },
                {
                    path: 'user/:userName?/role?', name: 'user', component: User,
                    // to去哪，from从哪来，next放行
                    // 路由独享守卫
                    // local（永久性）和session（关闭会话就删掉）存储的区别
                    beforeEnter: (to, from, next) => {
                        if (to.path.includes('/user')) {
                            if (sessionStorage.getItem('token') != null) {
                                next()
                            } else {
                                alert('该模块只能由登录用户使用！')
                                next('/login')
                            }
                        }
                    }
                },
                {path:'/login',name:'login',component:Login}
            ]
        },
        { path: '/articleDetail/:id', name: 'detail', component: ArticleDetail },
    ]
});
export default router;