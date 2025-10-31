<template>
  <div>
    <nav class="py-2 bg-light border-bottom">
      <div class="container d-flex flex-wrap">
        <ul class="nav me-auto">
          <li
            class="nav-item"
            v-for="(item, index) in childRoutes"
            :key="index"
          >
            <router-link class="nav-link link-secondary px-2" :to="item.path">
              <div>{{item.meta.title}}</div>
            </router-link>
          </li>
           <li class="nav=item nav-link link-secondary px-2" @click="logOut">退出登录</li>
          <li class="nav=item nav-link link-secondary px-2" @click="logOut">退出登录</li>
        </ul>
      </div>
    </nav>
    <router-view></router-view>
  </div>
</template>

<script>
export default {
  data() {
    return {};
  },
  computed: {
    childRoutes(){
        return this.$router.getRoutes().filter((item)=>{
            return item.meta.isChildPage
        })
    }
  },
  watch: {},
  methods: {
    logOut(){
        let flag=confirm("确定要退出吗？")
        if(flag){
            if(localStorage.getItem("token")!=null){
                localStorage.removeItem("token");
            }
        if(sessionStorage.getItem("router")!=null){
            sessionStorage.removeItem("router");
            }
        this.$router.removeRoute("info")
        if(this.$router.hasRoute("admin")){
            this.$router.removeRoute("admin")
        }
        this.$router.push("/");
        }
    }
  },
  created() {},
  mounted() {},
  components: {},
};
</script>

<style scoped>
</style>