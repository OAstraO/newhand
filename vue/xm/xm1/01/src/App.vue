<script >
export default{
  data(){
    return{
      // msg:'hello'
      msg:'<p style="color=green">hello</p>'
    }},
    methods:{
      changeMsg(){
        this.msg='how are you';
      }
    }
  
}
</script>

<template>
  <div>
    <!-- <h1>{{msg}}</h1> -->
    <!-- <h1 v-text="msg"></h1> -->
    <!-- v-text不解析html -->
    <h1 v-html="msg"></h1>

    <button @click="changeMsg">click me</button>
  </div>
</template>

<style scoped>
</style>
