<script>
  export default{
    data(){
      return{
        userName:'',
        sex:'',
        hobby:[],
        a:2,
        b:3,
        c:5
      }
    },
    methods:{
      add(){
        this.c=this.b+this.a
      }
    }
  }
</script>

<template>
  userName:<input type="text" v-model.lazy="userName" />,<br/>
  sex:
  <input type="radio" v-model="sex" value="male"/>男
  <input type="radio" v-model="sex" value="female"/>女 <br/>
  hobby:
  <input type="checkbox" v-model="hobby" value="sport">运动
  <input type="checkbox" v-model="hobby" value="music">听音乐
  <input type="checkbox" v-model="hobby" value="food">美食<br/>
  class:
  <select name="" id="" v-model="userName">
  <option value="1">1班</option>
  <option value="2">2班</option>
  <option value="3">3班</option>
  </select><br/>
  <input type="text" v-model.number="a"/>+
  <input type="text" v-model.number="b"/><button @click="add">=</button>
  <input type="text" v-model.number="c"/>


</template>

<style >
</style>
