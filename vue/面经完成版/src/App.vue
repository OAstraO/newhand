    <!-- 当前路由所对应的组件 -->
 <!-- keep-alive是 Vue 提供的一个内置组件,用于缓存不活动的组件，以提高性能。 -->
        <!-- :include="['LayoutPage']"指定了需要被缓存的组件名称 -->
                <!-- 动态渲染组件 -->
<template>
  <div class="h5-wrapper">
    <router-view v-slot="{ Component }">
      <keep-alive :include="['LayoutPage']">
        <component :is="Component" />
      </keep-alive>
    </router-view>
  </div>
</template>

<script>
export default {
  name: 'h5-wrapper'
}
</script>

<style>
body{
  margin: 0;
  padding: 0;
}
</style>
<style lang="less" scoped>
.h5-wrapper {
  .content {
    margin-bottom: 51px;
  }
  .tabbar {
    position: fixed;
    left: 0;
    bottom: 0;
    width: 100%;
    height: 50px;
    line-height: 50px;
    text-align: center;
    display: flex;
    background: #fff;
    border-top: 1px solid #e4e4e4;
    a {
      flex: 1;
      text-decoration: none;
      font-size: 14px;
      color: #333;
      -webkit-tap-highlight-color: transparent;
      &.router-link-active {
        color: #fa0;
      }
    }
  }
}
</style>