<template>
  <div class=''>
    <ul>
     <!--3.子组件正常使用父组件传递过来的  -->
      <li v-for="(item, index) in msg" :key="index">
        <p>{{ item.content }}</p>
        {{ item.author }},{{ item.time }},<span @click="addAgree(index)">👍</span>{{ item.agree }}
      </li>
    </ul>
  </div>
</template>

<script>
export default {
 // 2.子组件使用同名的props属性进行接受
  props:['msg'],
  data() {
    return {

    };
  },
  computed: {},
  watch: {},
  methods: {
    // 1.子组件通过$emit发起一个自定义事件addAgree,并向父组件传递数据index
    addAgree(index){
      this.$emit('addAgree',index)
    }
  },
  created() {

  },
  mounted() {

  },
  components: {},
}
</script>

<style scoped>
li{
    list-style: none;
}
li:nth-child(2n+1){
    background-color:aqua ;
}
</style>