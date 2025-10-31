<script setup>
export default {
  data() {
    return {
      num: 0,
    }
  },
  methods: {
    add() {
      thid.num += 1;
    }
  },
  beforeCreate(){
    console.log('beforeCreate num:',)
  },
  created(){

  }
};
</script>

<template>
  <!-- <div class="f">
    @mouseenter='mouseEnter' @mouseleave='mouseLeave' @mouseover='mouseOver'
    @mouseout='mouseOut'
    <div class="s"></div>
  </div> -->
  <div>
    num:{{num}}
    <button @click="add">add</button>
  </div>
</template>

<style scoped>
.f {
  height: 500px;
  width: 500px;
  background-color: #975151;
}
.s {
  height: 300px;
  width: 300px;
  background-color: #3d7b67;
}
</style>
