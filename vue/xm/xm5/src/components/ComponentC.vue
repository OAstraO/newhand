<template>
    <div class=''>
        <h1>C组件收到消息：{{ msg }}</h1>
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