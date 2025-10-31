<template>
  <div class="offset-1">
    文章作者：<input type="text" v-model="this.$store.state.overview.author" />
    <button @click="view">提交</button>
  </div>
</template>

<script>
export default {
  data() {
    return {
      articleList: [],
    };
  },
  computed: {},
  watch: {},
  methods: {
    getArticle() {
      this.axios.get("http://localhost:3000/articleList/")
      .then((response) => {
        if (response.status == 200) {
          // 获取接口数据，存入数组中
          this.articleList = response.data;
          this.$store.state.overview.author = this.articleList[0].author;
        }
      });
    },
    view() {
      this.$router.push("/viewState");
    },
  },
  created() {
    this.getArticle();
  },
  mounted() {},
  components: {},
};
</script>

<style scoped>
.absolute{
    position:absolute;
}
</style>