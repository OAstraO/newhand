<template>
    <div class=''>
        <h1>A组件</h1>
        <button @click="sendMsg">发送消息</button>
        <ComponentA1 />
    </div>
</template>

<script>
import ComponentA1 from './ComponentA1.vue'
import Bus from '../utils/EventBus'
export default {
    data() {
        return {
            msg: 'How are you!'
        };
    },
    computed: {},
    watch: {},
    methods: {
        sendMsg() {
            // 触发sendMsg事件，发布消息
            Bus.emit('sendMsg', this.msg)
        }
    },
    created() {

    },
    mounted() {

    },
    components: { ComponentA1 },
}
</script>

<style scoped></style>