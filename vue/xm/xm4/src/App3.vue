<template>
  <div class="">
    <button @click="login">login</button>
    <button @click="getBanner">getBanner</button>
    <button @click="getCurri">getCurri</button>
  </div>
</template>

<script>
export default {
  data() {
    return {};
  },
  computed: {},
  watch: {},
  methods: {
    login() {
      this.axios
        .post("http://capi.aihyzh.com:8000/user/login/", {
          username: "mike",
          password: "123456",
        })
        .then((res) => {
          console.log(res);
          window.sessionStorage.setItem("token", res.data.data);
        })
        .catch((err) => {
          console.log(err);
        });
    },
    getBanner() {
      this.axios
        .get('/banner/get/')
        .then((res) => {console.log(res)})
        .catch((err) => {console.log(err)});
    },
    getCurri() {
        // axios.interceptors.request.use(
    //     function (config) {
    //       let token=window.sessionStorage.getItem('token')
    //       config.headers.Authorization= `Bearer${token}`
    //     //   config.headers.token = window.sessionStorage.getItem("token");
    //       return config;
    //     },
    //     function (err) {
    //       console.log(err);
    //     }
    //   );
      this.axios
        .get('http://capi.aihyzh.com:8000/curri/')
        .then((res) => console.log(res))
        .catch((err) => console.log(err));
    },
  },
};
</script>

<style>
</style>