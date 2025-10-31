// 如果是普通用户进入，只能修改密码
// 管理员可以修改密码和管理用户
<template>
<div>
  <h3>欢迎{{this.$route.params.userName}},您的身份是{{this.$route.params.role}}</h3>
  <p>修改密码</p>
  <!-- 条件渲染指令v-if -->
  <p v-if="this.$route.params.role=='管理员'">管理用户</p>
</div>
</template>

<script>
export default {
  name: 'UserPage'
}
</script>