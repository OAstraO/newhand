<template>
    <div class=''>
        <button @click="getList()">getList</button>
        <button @click="getListById('88777624')">getListById</button>
        <button @click="addList()">addList</button>
        <button @click="updateListById('88777624')">updateList</button>
        <button @click="deleteListById('88777624')">deleteList</button>
    </div>
</template>

<script>
export default {
    data() {
        return {

        };
    },
    computed: {},
    watch: {},
    methods: {
        getList() {
            this.axios.get('http://localhost:3000/list')
                .then(res => {
                    console.log(res.data)
                })
                .catch(err => {
                    console.log(err)
                })
        },
        // 获取
        getListById(id) {
            this.axios.get(`http://localhost:3000/list/${id}`)
                .then(res => {
                    console.log(res.data)
                })
                .catch(err => {
                    console.log(err)
                })
        },
        // 添加
        addList() {
            let list = {
                "id": new Date().getTime().toString().substring(),
                "name": "电影票",
                "price": 30,
                "creator": "张三"
            }
            this.axios.post('http://localhost:3000/list', list)
                .then(res => {
                    console.log(res.data)
                })
                .catch(err => {
                    console.log(err)
                })
        },
        // 更新
        updateListById(id) {
            let newList = {
                "id": "1730173086463",
                "name": "电影票",
                "price": 20,
                "creator": "张三"
            }
            this.axios.put(`http://localhost:3000/list/${id}`,newList)
        },
        // 删除
        deleteListById(id){
            this.axios.delete(`http://localhost:3000/list/${id}`)
        }
    },
    created() {

    },
    mounted() {

    },
    components: {},
}
</script>

<style scoped></style>