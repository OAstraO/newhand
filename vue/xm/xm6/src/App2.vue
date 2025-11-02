<template>
    <div>
        <MyTable :list="list">
             <!-- default表示传值给匿名插槽,slotProp接收插槽传过来的对象 -->
          <template #default="slotProp">
            <div>
                <!-- {{slotProp}} -->
                <button @click="del(slotProp.id)">删除</button>
            </div>
          </template>
        </MyTable>

        <MyTable :list="list2">
             <template #default="slotProp">
            <div>
                <button  @click="edit(slotProp.id)">编辑</button>
            </div>
          </template>
        </MyTable>
    </div>
</template>
  
<script>
import MyTable from './components/MyTable.vue'
export default {
    data() {
        return {
            list: [
                { id: 1, name: '张小花', age: 18 },
                { id: 2, name: '孙大明', age: 19 },
                { id: 3, name: '刘德忠', age: 17 },
            ],
            list2: [
                { id: 1, name: '赵小云', age: 18 },
                { id: 2, name: '刘蓓蓓', age: 19 },
                { id: 3, name: '姜肖泰', age: 17 },
            ]
        }
    },
    methods: {
      del(id){
        // 留下的id不等于传的id
        this.list=this.list.filter(item=>item.id!=id)
     },
     edit(id){
        console.log(this.list2[id]);
     }
    },
    components: {
        MyTable
    }
}
</script>
  