# Vue 3 + Vite

This template should help get you started developing with Vue 3 in Vite. The template uses Vue 3 `<script setup>` SFCs, check out the [script setup docs](https://v3.vuejs.org/api/sfc-script-setup.html#sfc-script-setup) to learn more.

Learn more about IDE Support for Vue in the [Vue Docs Scaling up Guide](https://vuejs.org/guide/scaling-up/tooling.html#ide-support).

购物车完整版
1、先大致描绘出整个页面，再获取数据
    一整个页面App.vue由三个组件构成，写在components下面(cart-header.vue, cart-item.vue, cart-footer.vue)在每个组件中的script中的export default写名字进行导出

    cart-header.vue无变动，是死的
    
    cart-item.vue里面包含了各种商品,价格,数量

    cart-footer.vue最后显示出最终价格

