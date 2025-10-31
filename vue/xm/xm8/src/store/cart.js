// 购物车有关的store
const state = {
    num: 8,
    price: 20,
    discount: 0.8
}
// getters相当于是仓库中的计算属性
const getters = {
    // 商品总价
    // 必须传入state！！
    totalPrice(state) {
        return state.num * state.price

    },
    // 商品折扣价
    discount(state, getters) {
        return getters.totalPrice * state.discount
    }
}
// mutations同步方法
// state,可以直接操作数据
// 第一个参数是mutations方法名
// 第二个参数是自定义参数
const mutations = {
    changeNum(state, n) {
        state.num += n
    },
    addAsync(state, n) {
        state.num += n
    }
}
// actions定义异步方法

// 需要调用munations方法去操作数据
// 第一个参数是context
const actions = {
    addAsync(context, n) {
        // context.commit('changeNum')
        setTimeout(() => {
            context.commit('changeNum', n)
        }, 2000)
    }
}
export default {
    namespaced:true,
    state,
    getters,
    mutations,
    actions
}
