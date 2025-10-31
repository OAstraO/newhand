<template>
  <div class=''>
    <h1>登录页面</h1>
    Username:<input type='text' v-model="userName" /><br />
    password:<input type='password' v-model="password" /> <br />
    <button @click="login()">登录</button>
    <button>取消</button>
  </div>
</template>
<script>
export default {
  data() {
    return {
      userName: '',
      password: '',
      role: ''
    }
  },
  methods: { 

    login() {
      this.axios.post('http://capi.aihyzh.com:8000/user/login/', {
        username: this.userName,
        password: this.password
      })
        .then(res => {
          // console.log(res)
          if (res.data.code == 200) {
            window.sessionStorage.setItem('token', res.data.data)
            this.$router.push('/')
          }else if(this.userName=='guest'){
            this.$router.push('/')
          }
          else{
            alert(res.data.msg)
            this.$router.push('/login')
          }
        })
        .catch((err) => {
          console.log(err)
        })
    }
  }

}
</script>