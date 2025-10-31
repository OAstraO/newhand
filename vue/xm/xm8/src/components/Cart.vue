<template>
    <div class=''>
        <h2>{{userName}}购物车</h2>
        单价：<input type="text" /><br/>
        数量：
        <button @click="changeNum(-1)">-</button>
        <input type="text" v-model="$store.state.num" />
        <button @click="changeNum(1)">+</button>
        <button @click="addAsync(10)">延时2秒后增加10件商品</button>
        <!-- 折扣：<input type="text" v-model="$store.state.discount"><br/> -->
        折扣：<input type="text" v-model="discount"><br/>
    </div>
</template>

<script>
import {mapState,mapActions,mapMutations} from 'vuex'
export default {
    data() {
        return {

        };
    },
    computed: {
        // 将store中的属性映射成自己的计算属性
        ...mapState('cart',['price','num','discount'])
    },
    watch: {},
    methods: {
        //  使用commit方法调用mutations方法
        // 第一个参数是mutations方法名，第二个才是自定义参数
        changeNum(n) {
            this.$store.commit('changeNum', n)
        },
        //通过dispatch方法调用actions方法
        // 第一个参数是actions方法名，第二个才是自定义参数
        addAsync(n) {
            this.$store.dispatch('addAsync',n)
        },
        //映射后,模块化前
        // ...mapMutations(['changeNum']),
        // ...mapActions(['addAsync']) 
            //映射后,模块化后
         ...mapMutations('cart',['changeNum']),
        ...mapActions('cart',['addAsync']) 
    },
    created() {

    },
    mounted() {

    },
    components: {},
}
</script>

<style scoped></style>