<script >
// import imgSrc from './assets/img/g.jpg'
export default{
  data(){
    return{
        // imgSrc:'https://gd-hbimg.huaban.com/ab9a51fbd0ce52a90235732d607cd294364814851143a7-6f2oFm_fw1200webp',
        imgAlt:'我爱你,中国!',
        h1Color:'yellow',
        colorInterval:null
    }
  },
  method:{
    changeColor(){
        if(this.h1Color=='yellow'){
            this.h1Color='red'
        }else{
            this.h1Color='yellow'
        }
        // changeFlag(){
        //     // if( this.flag=true){
        //     //     this.flag=false
        //     // }
        //    this.flag=!this.flag
        // }
        
    },
    startAutoChange(){
        if(this.colorInterval){
            clearInterval(this.colorInterval);
        }
        this.colorInterval=setInterval(this.changeColor,100);
    }
  },
//   mounted(){
//     setInterval(this.changeColor,100);
//   },
  beforeDestory(){
    if(this.colorInterval){
        this.colorInterval
    }
  }
}
</script>

<template>
<!-- 导入图片测试代码 -->
 <!-- <img src="https://gd-hbimg.huaban.com/ab9a51fbd0ce52a90235732d607cd294364814851143a7-6f2oFm_fw1200webp" alt="我爱你,中国!"> -->

 <!-- <img :src="imgSrc" :alt="imgAlt"> -->
    <h1 
    :class="h1Color"  @click='changeColor'>
    国庆
    </h1>
</template>

<style>
.red{
    color: red;
}
.yellow{
    color:yellow;
}
</style>
