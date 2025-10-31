<template>
  <div class="footer-container">
    <!-- 中间的合计 -->
    <div>
      <!-- 将 Vue 计算属性插入到 HTML 中，这些数据会自动从 Vuex 的 state 中获取。 -->
      <span>共 {{ totalCount }} 件商品，合计：</span>
      <span class="price">￥{{totalPrice  }}</span>
    </div>
    <!-- 右侧结算按钮 -->
    <button class="btn btn-success btn-settle">结算</button>
  </div>
</template>


<script>
// 使用 mapGetters 将 Vuex 的 cart 模块中的 totalCount 和 totalPrice 映射到组件的计算属性。
import { mapGetters } from 'vuex'
export default {
  name: 'CartFooter',
  // 将获取到的值作为组件的计算属性使用。因此，任何对 Vuex 状态的改变都会自动更新组件中的显示数据。
  computed: {
   ...mapGetters('cart',['totalCount','totalPrice'])
  }
}
</script>

<style lang="less" scoped>
.footer-container {
  background-color: white;
  height: 50px;
  border-top: 1px solid #f8f8f8;
  display: flex;
  justify-content: flex-end;
  align-items: center;
  padding: 0 10px;
  position: fixed;
  bottom: 0;
  left: 0;
  width: 100%;
  z-index: 999;
}

.price {
  color: red;
  font-size: 13px;
  font-weight: bold;
  margin-right: 10px;
}

.btn-settle {
  height: 30px;
  min-width: 80px;
  margin-right: 20px;
  border-radius: 20px;
  background: #42b983;
  border: none;
  color: white;
}
</style>
