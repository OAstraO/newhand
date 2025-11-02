import axios from 'axios'
// 管理购物车的数据状态，具体包括获取商品列表、更新商品数量、计算总数量和总价格等功能。
export default {
  // 通过 namespaced: true 使该模块可独立命名，避免和其他模块的名称冲突。
  namespaced: true,

  state() {
    return {
      // 购物车数据 [{}, {}]
      // 定义模块的状态，代表购物车中的商品，默认为空数组。
      list: []
    }
  },


  mutations: {
    // 直接操作数据
    // 获取商品列表数据
    // 直接修改状态 list，将服务器返回的新数据赋值给 list。
    getList(state, newList) {
      state.list = newList
    },
    // 更新指定商品数量
    // obj: { id: xxx, newCount: xxx }
    updateCount(state, obj) {
      // 通过接收的 obj 中的 id 查找 list 中对应商品的索引，然后更新该商品的 count。
      const index = state.list.findIndex(item => item.id == obj.id)
      state.list[index].count = obj.newCount
    }
  },


  actions: {
    // 数据请求一定是异步操作
    // 调用mutations中获取商品列表数据的方法
    // 请求方式：get
    // 请求地址：http://localhost:3000/cart
    // 异步操作的参数用context，不直接对数据state进行操作
    // 用commit进行调用
    // context 代表了 Vuex 的上下文，包含了 state、getters、mutations 和 actions。
    getList(context) {
      // 使用 axios 发起 GET 请求，向服务器请求购物车商品数据。当数据返回后，通过 context.commit 调用 mutation 方法 getList 更新状态。
      axios.get(`http://localhost:3000/cart`)
        .then(res => {
          context.commit('getList', res.data)
        })
    },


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

    // 可以修改后端数据，异步请求！！！为action方法
    // id为obj.id
    updateCount(context, obj) {
      // 将修改更新同步到后台服务器
      // 使用 axios 发起 PATCH 请求，向服务器更新指定商品的数量。
      // 请求 URL 中 ${obj.id} 动态拼接了商品 id，表示需要更新的商品。
      // 在数据更新后，调用 mutation updateCount 来更新状态。
      axios.patch(`http://localhost:3000/cart/${obj.id}`, {
        count: obj.newCount
      })
      // 将修改更新同步到 vuex
      context.commit('updateCount', obj)
    }

  },

  
  getters: {
    // 商品总数量 累加count
    totalCount(state) {
      // 使用 reduce 方法遍历 list 数组，累加每个商品的 count 返回总数量。
      return state.list.reduce((sum, item) => sum + item.count, 0)
    },
    // 商品总价格 累加count * price
    totalPrice(state) {
      // 同样使用 reduce 方法，遍历 list，计算每个商品的总价（count * price），返回总价格。
      return state.list.reduce((sum, item) => sum + item.count * item.price, 0)
    }
  }
}
