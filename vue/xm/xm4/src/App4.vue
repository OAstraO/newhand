<template>
  <div class=''>
    <!-- 3.使用组件 -->
    <hello-world></hello-world>
    <HelloWorld></HelloWorld>
  </div>
</template>

<script>
// 1.导入组件
import HelloWorld from './components/HelloWorld.vue';

export default {
  data() {
    return {

    };
  },
  computed: {},
  watch: {},
  methods: {

  },
  created() {

  },
  mounted() {

  },
  // 2.注册组件
  components: {
    HelloWorld
  },
}
</script>

<style scoped>

</style>