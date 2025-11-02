
<template>
  <main class='w-50 m-auto'>
    <form>
        <div style="text-align:center">
            <img class="mb-3 mt-3" src="../assets/img/lock.svg" alt="" width="80">
            <h1 class="h4 mb-4">用户登录</h1>
        </div>
        <div class="mb-4">
            <input v-model="username" type="text" class="form-control active" id="name" placeholder="请输入用户名" required="">
        </div>
        <div class="mb-4">
            <input v-model="password" type="password" class="form-control" placeholder="请输入密码">
        </div>
        <button v-on:click.prevent="login" class="w-100 btn-primary" type="submit">登录</button>
        <p v-if="errorMessage" class="error">{{errorMessage}}</p>
    </form>
  </main>
</template>

<script>
export default {
  data() {
    return {
        // 初始值为空
        username:"",
        password:"",
        errorMessade:""
    };
  },
  computed: {},
  watch: {},
  methods: {
     login() {
      if (this.username === 'admin' && this.password === '123456') {
        localStorage.setItem('username', this.username);
        localStorage.setItem('isAdmin', 'true');
        this.$router.push({ name: 'mine' }); // 登录成功重定向
      } else if (this.username === 'user' && this.password === '123456') {
        localStorage.setItem('username', this.username);
        localStorage.setItem('isAdmin', 'false');
        this.$router.push({ name: 'mine' }); // 登录成功重定向
      } else {
        this.errorMessage = '用户名或密码错误。';
      }
    }
    //  login() {
    //   const isValidUser = this.username === 'user' && this.password === '123456' || this.username === 'admin' && this.password === '123456';
    //   if (isValidUser) {
    //     // 身份认证通过，将其信息存储在本地存储中
    //     localStorage.setItem('username', this.username);
    //     localStorage.setItem('isAdmin', this.username === 'admin');
    //     this.$router.push({ name: 'home' });
    //   } else {
    //     // 身份认证失败，显示错误提示
    //     this.error = '用户名或密码错误';
    //   }
    // }

      // // 用params传参
      // login(){
      //   if(this.username==='admin'&&this.password==='123456'){
      //       // this.role="管理员"
      //       this.$router.push('./mine.vue')
      //   } else if(this.username==='user'&&this.password==='123456'){
      //       // this.role="普通用户"
      //       this.$router.push('./minesss.vue')
      //   }else{
      //       alert('登录失败')
      //   }
      // }




    // login(){
    //     this.axios.post(
    //         'https://mock.apipost.net/mock/361db9f55002000/?apipost_id=1480d1b3f50005',{
    //             username:this.username,
    //             password:this.password
    //         }
    //     ).then((response)=>{
    //         if(response.data.data.code===200){
    //             localStorage.setItem("token",response.data.data.data.token)
    //             sessionStorage.setItem("router",JSON.stringify(response.data.data.data.router))
    //             this.$router.push("/mine")
    //         }else{
    //             let message=response.data.data.message
    //             alert(message)
    //         }
    //     }
    //     )
    // }
  },
  created() {

  },
  mounted() {

  },
  components: {},
}
</script>

<style scoped>
.error {
  color: red;
}
</style>