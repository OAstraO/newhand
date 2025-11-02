<template>
  <div class="app-container">
    <!-- Header 区域 -->
    <cart-header></cart-header>

    <!-- 商品 Item 项组件 -->
    <!-- v-for列表渲染 -->
    <!-- 父传子:item="item" -->
    <!-- :item="item" 将每个商品数据传递给子组件 cart-item，供其使用。 -->
    <cart-item v-for="item in list" :key="item.id" :item="item"></cart-item>

    <!-- Foote 区域 -->
    <cart-footer></cart-footer>
  </div>
</template>

<script>
// 通过 import 语句引入三个子组件，分别为 Header、Footer 和商品项组件。
import CartHeader from './components/cart-header.vue'
import CartFooter from './components/cart-footer.vue'
import CartItem from './components/cart-item.vue'

import { mapActions, mapState } from 'vuex'

export default {
  name: 'App',
  created () {
    // 数据获取：在组件的生命周期中（created 钩子），通过调用 Vuex 的 getList 方法，异步请求购物车数据。
    // 进行调用才能拿到数据
    this.getList()
  },
  // 映射完直接使用
  // 数据展示：一旦数据获取完成，list 被更新，模板会自动渲染商品列表 (cart-item 组件)。
  computed: {
    ...mapState('cart', ['list'])
  },
  methods:{
    ...mapActions('cart',['getList'])
  },
  components: {
    CartHeader,
    CartFooter,
    CartItem
  }
}
</script>

<style lang="less" scoped>
.app-container {
  padding: 50px 0;
  font-size: 14px;
}
</style>