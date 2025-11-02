<template>
  <div class="h5-wrapper">
    <div class="content">
     <router-view></router-view>
    </div>
    <nav class="tabbar">
      <router-link to="/article">面经</router-link>
      <router-link to="/collect">收藏</router-link>
      <router-link to="/like">喜欢</router-link>
      <router-link to="/user" v-if="flag">我的</router-link>      
    </nav>
  </div>
</template>

<script>
export default {
  // 组件的名称，用于调试和组件标签。
  name: 'LayoutPage',
  data(){
    return{
      // 控制是否显示“我的”导航链接。
      flag:true
    }
  },
  created() {
    // 组件创建时的生命周期钩子，用于在组件实例创建完成后立即执行的代码。
    // 在这里，它检查是否存在 ，如果存在，则将设置为 。
    if(sessionStorage.getItem('token')){
      this.flag=true
    }
  },
  activated(){
    // 组件被激活时（即进入视图）的钩子，可以用于重新获取数据或执行其他逻辑。
    console.log('activated');
  },
  deactivated() {
    // 组件被停用时（即离开视图）的钩子，可以用于清理资源或执行其他清理逻辑。
    console.log('deactived')
  },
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
    }
  }
}
</style>