<script >
export default{
    data(){
        return{
            // flag:false
            numFather:0,
             numSon:0,

        }
    },
    methods:{
        // showMag(){
        //     alert('hello')
        // },
        // mouseEnter(){
        //     this.flag=true
        // },
        // mouseLeave(){
        //     this.flag=false
        // },
        // changeColor(){
        //     this.flag=!this.flag
        // }
        addFather(){
            this.numFather++
        },
        addSon(){
            this.numSon++
        },
    }
}
</script>

<template>
    <div > 
        <!-- <button @click="showMag" 
        @mouseenter="changeColor">click
        </button> -->
        <!-- <button @click="showMag" 
        @mouseenter="mouseEnter"
        @mouseleave="mouseLeave"
        :class="{yellow:flag}"
        >click
        </button> -->
         <!-- <button @click="showMag" 
        @mouseenter="changeColor"
        @mouseleave="changeColor"
        :class="{yellow:flag}">click
        </button> -->
         <!-- 修饰符.self只接受自己，阻止冒泡排序 -->
         <!-- <div class="father" @click.self="addFather"></div> -->
        <!-- <div class="father" @click="addFather"> -->
            <!-- <div class="son" @click="addSon"></div> -->
            <!-- 修饰符.stop阻止冒泡排序 -->
            <!-- <div class="son" @click.stop="addSon"></div> -->
             <!-- 修饰符.once限定自己只被触发一次，不阻止冒泡排序 -->
            <!-- <div class="son" @click.once="addSon"></div> -->
        <!-- </div> -->
        <!-- numFather:{{numFather}}<br/>
        numSon:{{numSon}}<br/> -->

        <!-- <a href="http://www.baidu.com" @click="login">百度</a> -->
        <!-- 修饰符.prevent可以阻止默认跳转事件发生 -->
        <a href="http://www.baidu.com" @click.prevent="login">百度</a>
    </div>
</template>

<style scoped>
/* .yellow{
    background-color: yellow;
    } */
    .father{
        width: 500px;
        height: 500px;
        background-color: #e44949;

    }
    .son{
        width: 200px;
        height: 200px;
        background-color: #49e496;
    }
</style>
