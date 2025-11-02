import { createRouter, createWebHistory } from "vue-router"
import Layout from '../views/Layout.vue'
import Article from '../views/Article.vue'
import Collect from '../views/Collect.vue'
import Like from '../views/Like.vue'
import User from '../views/User.vue'
import ArticleDetail from '../views/ArticleDetail.vue'
import Login from '../views/Login.vue'
const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    // 路由表
    routes: [
        { path: '/login', name: 'login', component: Login },
        {
            path: '/', name: 'main', component: Layout, redirect: '/article',
            children: [
                { path: 'article', name: 'article', component: Article },
                { path: 'collect', name: 'collect', component: Collect },
                { path: 'like', name: 'like', component: Like },
                {
                    path: 'user', name: 'user', component: User,
                    beforeEnter:(from, to, next)=> {
                        if (sessionStorage.getItem('token')) {
                            next()
                        } else {
                            alert('请先登录')
                            next('/login')
                        }
                    }
                },
            ]
        },
        { path: '/articleDetail/:id', name: 'articleDetail', component: ArticleDetail }
    ]
});

export default router;