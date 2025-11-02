<template>
  <div class=''>
    <h1>注册页面</h1>
    <router-link to="/res/inner">注册国内用户</router-link>
    <router-link to="/res/outer">注册国外用户</router-link>
    <router-view></router-view>
    <!-- Username:<input type='text'/><br />
    password:<input type='password'/> <br /> 
    <button>登录</button>
    <button>取消</button>    -->
  </div>
</template>
<style scoped>
a{
  margin-right: 1em;
}
</style>