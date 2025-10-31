// 对话框子组件
<template>
  <div class='app'>
    <header>信息确认框</header>
    <!-- 预留一个位置，父组件没传入值就启用默认值 -->
    <main><slot></slot></main>
    <footer>
        <button>确定</button>
        <button>取消</button>
    </footer>
  </div>
</template>

<script>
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
  components: {},
}
</script>

<style scoped>
.app{
    width: 500px;
    height: 145px;
    border: 2px solid black;
    margin: 50px auto;
}
header{
    height: 50px;
    background-color: yellow;
}
footer{
    height: 20px;
}

</style>