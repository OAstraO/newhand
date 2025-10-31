// 路由配置文件
import { createWebHistory,createRouter} from "vue-router"
// 导入articles组件
import Articles from '../pages/articles.vue'
// 导入messageboard组件
import MessageBoard from '../pages/messageboard.vue'
// 制定路由规则
const routes=[
    // 访问articles路径，分配articles组件进行展示
    {path:"/articles",name:"热点文章",component:Articles,},
    // 访问messageboard路径，分配messageboard组件进行展示
    {path:"/messageboard",name:"留言板",component:MessageBoard,},
];
// 使用工厂函数创建路由
const router=createRouter({
    linkActiveClass:"link-dark",
    history:createWebHistory(),
    routes:routes,
})
// 导出路由
export default router;