import {createStore} from 'vuex'
import cart from './cart'
import user from './user'
const store=createStore({
    modules:{
        cart,
        user
    },
    // 相当于仓库中的data
    state:{
       
    },

    getters:{

    },
    
    mutations:{
        
    },
   
    actions:{
    }
})
// 导出
export default store