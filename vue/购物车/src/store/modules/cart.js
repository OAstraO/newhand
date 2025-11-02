import axios from 'axios'
export default {
  namespaced: true,
  state () {
    return {
      // 购物车数据 [{}, {}]
      list: []
    }
  },
  mutations: {
    // 获取商品列表数据
    
    // 更新指定商品数量
    // obj: { id: xxx, newCount: xxx }
   
  },
  actions: {
    // 调用mutations中获取商品列表数据的方法
    // 请求方式：get
    // 请求地址：http://localhost:3000/cart
    
   
// 调用mutations中更新指定商品数量的方法
    // 请求方式：patch
    // 请求地址：http://localhost:3000/cart/:id值  表示修改的是哪个对象
    // 请求参数：
    // {
    //   name: '新值',  【可选】
    //   price: '新值', 【可选】
    //   count: '新值', 【可选】
    //   thumb: '新值'  【可选】
    // }
    async updateCountAsync (context, obj) {
      // 将修改更新同步到后台服务器
      
      // 将修改更新同步到 vuex
     
    }
  },
  getters: {
    // 商品总数量 累加count
    
    // 商品总价格 累加count * price
    
  }
}
