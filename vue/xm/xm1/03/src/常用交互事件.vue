<script>
export default {
    data() {
        return {
            flag: false
        }
    },
    methods: {
        // 鼠标进入父元素任何区域都可以触发
        mouseEnter() {
            console.log('mouseEnter!')
        },
        mouseLeave() {
            console.log('mouseLeave')
        },
        // 通过子元素冒泡触发事件
        mouseOver() {
            console.log('mouseOver!')
        },
        mouseOut() {
            console.log('mouseOut')
        },
        keyPress(e) {
            // console.log('keyPress')
            console.log('input:', e.key)
        },
        focus() {
            this.flag = true
        },
        blur(){
            this.flag=false
        },
        submit(){
            // 表单提交之前要做的数据验证操作写在这里
            alert('表单提交了！')
        },
        reset(){
            alert('表单复位了！')
        }
    }
}
</script>
<template>
    <div>
        <!-- <div class="father"
        @mouseenter="mouseEnter"
        @mouseleave="mouseLeave"
        @mouseover="mouseOver"
        @mouseout="mouseOut">
            <div class="son"></div>
        </div> -->
        <!-- <input type="text" @keypress="keyPress($event)" /> -->
        <form action="" @submit="submit" @reset="reset">
            <input type="text"
             @focus="focus" @blur="blur" 
             :class="{ yellow: flag }">
             <input type="submit" />
             <input type="reset" />
        </form>
    </div>
</template>
<style scoped>
.yellow {
    background-color: yellow;
}

.father {
    width: 500px;
    height: 500px;
    background-color: pink;
    display: flex;
    justify-content: center;
    align-items: center;
}

.son {
    width: 300px;
    height: 300px;
    background-color: aqua;
}
</style>