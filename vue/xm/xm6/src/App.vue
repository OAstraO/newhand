<template>
  <div class="">
    <router-link to="/login">
      <button>登录</button>
    </router-link>
    <router-link to="/res">
      <button>注册</button>
    </router-link>
    <!-- 路由跳转的页面组件使用的容器 -->
    <router-view></router-view>
  </div>
</template>

<script>
export default {
  data() {
    return {};
  },
  computed: {},
  watch: {},
  methods: {},
  created() {},
  mounted() {},
  components: {},
};
</script>

<style scoped>
/* 背景色不具有继承性，没法传递给子元素 */
.active button{
  background-color: yellow;
}
</style>