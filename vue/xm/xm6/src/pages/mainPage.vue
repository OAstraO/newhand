<template>
  <div class=''>
    <!-- query传参 -->
    <h1>欢迎{{this.$route.query.userName}}进入主页，您的身份是：{{this.$route.query.role}}</h1>
    <!-- params传参 -->
     <!-- <h1>欢迎{{this.$route.params.userName}}进入主页，
      您的角色是{{ this.$route.params.role?this.$route.params.role:'游客' }}</h1> -->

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
    console.log(this.$route);
  },
  mounted() {

  },
  components: {},
}
</script>

<style scoped>

</style>