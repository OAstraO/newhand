<template>
    <div class=''>
        <h1>B组件收到消息：{{ msg }}</h1>
    </div>
</template>

<script>
import Bus from '../utils/EventBus'
export default {
    data() {
        return {
            msg: ''
        };
    },
    computed: {},
    watch: {},
    methods: {

    },
    created() {
        // 监听sendMsg事件（订阅消息），一旦接收到msg，就保存起来
        Bus.on('sendMsg', msg => {
            this.msg = msg
        })
    },
    mounted() {

    },
    beforeMount() {
        Bus.off('sendMsg', msg => {
            this.msg = msg
        })
    },
    components: {},
}
</script>

<style scoped></style>