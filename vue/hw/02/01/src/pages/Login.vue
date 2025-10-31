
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
    </form>
  </main>
</template>

<script>
export default {
  data() {
    return {
        username:"",
        password:""
    };
  },
  computed: {},
  watch: {},
  methods: {
    login(){
        if(!this.username||this.password){
            alert("用户名和密码不能为空");
            return;
        }
        this.axios.post(
            'https://mock.apipost.net/mock/361db9f55002000/?apipost_id=1480d1b3f50005',{
                username:this.username,
                password:this.password
            }
        ).then((response)=>{
            if(response.data.data.code===200){
                localStorage.setItem("token",response.data.data.data.token)
                sessionStorage.setItem("router",JSON.stringify(response.data.data.data.router))
                this.$router.push("/mine")
            }else{
                let message=response.data.data.message
                alert(message)
            }
        }
        ).catch((error)=>{
            console.error("登陆失败",error)
            alert("登录请求失败，请重试")
        })
    }
  },
  created() {

  },
  mounted() {

  },
  components: {},
}
</script>

<style scoped>

</style>