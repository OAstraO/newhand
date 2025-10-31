<script >
export default {
  data() {
    return{
        show:false,
        score:78

    }
    
  }
  // methods:{
  //    showMsg(){
  //       alert('hello')
  //   },
   
  //   changeColor(){
  //       this.flag=!this.flag
  //   }
  // }
  
}
</script>  
<template>
    <div>
      <!-- <div id="d1" v-if="show"></div>
      <div id="d2" v-else></div> -->
      score:<input type="text" v-model="score" /> <br/>
      grade:
      <span v-if="score >=90">A</span>
      <span v-else-if="score>=80">B</span>
      <span v-else-if="score>=60">C</span>
      <span v-else>D</span>
    </div>
</template>

<style scoped>
#d1{
width: 300px;
height: 300px;
background-color: yellow;
}
#d2{
width: 300px;
height: 300px;
background-color: pink;
}
</style>
