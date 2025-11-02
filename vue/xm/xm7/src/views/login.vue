<template>
  <div class="">
    <h1>登录页面</h1>
    Username:<input type="text" v-model="userName"/><br />
    password:<input type="password" v-model="password"/> <br />
    <button @click="login()">登录</button>
    <button>取消</button>
  </div>
</template>

<script>
export default {
  data() {
    return {
      // 初始值为空
      userName:"",
      password:"",
      role:''
    };
  },
  computed: {},
  watch: {},
  methods: {
    login(){
      if(this.username=='admin'){
        this.role='管理员'
      }else{
        this.role='普通用户'
      }
      this.axios.post('http://capi.aihyzh.com:8000/user/login/',{
        username:this.username,
        password:this.password
      })
      // .then(res=>console.log(data))
      .then(res=>{
        if(res.data.code==200){
          sessionStorage.setItem('token',res.data.data)
          // 取变量的值要用反引号!!
          this.$router.push(`/usr/${this.username}/${this.role}`)
        }else if(res.data.code!=200){
          alert("账号密码错误")
        }
      })
     
    }


    // 用query传参
    //  login(){
    // //  let userName=this.userName
    // //   let password=this.password
    //   if(this.userName==='admin'&&this.password==='123'){
    //     this.$router.push({
    //       path:'/main',
    //       query:{
    //         userName:this.userName,
    //         role:'管理员',
    //       }}

    //     )
    //   }else if(this.userName==='user'&&this.password==='123'){
    //     this.$router.push({
    //       path:'/main',
    //       query:{
    //         userName:this.userName,
    //         role:'普通用户',
    //       }
    //     })
    //   }
    //   else{
    //     alert('登录失败！')
    //   }
    // }
    
    
    // login(){
    //   if(this.userName==='admin'&&this.password==='123'){
    //     this.role='管理员'
    //     this.$router.push(`/main/${this.userName}/${this.role}`)
    //   }else if(this.userName==='user'&&this.password==='123'){
    //     this.role='普通用户'
    //     this.$router.push(`/main/${this.userName}/${this.role}`)
    //   }else if(this.userName==='test'&&this.password==='123'){
    //     this.$router.push(`/main/${this.userName}`)
    //   }
    //   else{
    //     alert('登录失败！')
    //   }
    // }
    // 用params传参

  },
  created() {

  },
  mounted() {

  },
  components: {},
}
</script>

