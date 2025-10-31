<template>
  <div class=''>
    <!-- 3.使用组件 -->
    <hello-world></hello-world>
    <HelloWorld></HelloWorld>
    <component :is="componentName"></component>
    <button @click="login">login</button>
    <button @click="registry">registry</button>
  </div>
</template>

<script>
// 1.导入组件
import HelloWorld from './components/HelloWorld.vue'
import Login from './components/Login.vue'
import Registry from './components/Registry.vue'


export default {
  data() {
    return {
      componentName:'Registry'
    };
  },
  computed: {},
  watch: {},
  methods: {
    login(){
      this.componentName="Login"
    },
    registry(){
      this.componentName='Registry'
    }
  },
  created() {

  },
  mounted() {

  },
  // 2.注册组件
  components: {
    HelloWorld,
    Login,
    Registry
  }
}
</script>

<style scoped>

</style>