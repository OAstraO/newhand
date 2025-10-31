<template>
  <div>
    <!-- 子传父 -->
    <ToDoHeader @addList="addList"/>
    <!-- 父传子 -->
    <ToDoMain :filterList="filterList"  @delList="delList"/>
    <ToDoFooter :list="list" @changeStatus="changeStatus"/>
  </div>
</template>

<script>
// 引入
import ToDoHeader from './components/ToDoHeader.vue'
import ToDoMain from './components/ToDoMain.vue'
import ToDoFooter from './components/ToDoFooter.vue'
export default {
  data() {
    return {
      // done属性标识是否完成该事项
      list: [
      { id: 1, name: '晨练', done: false, },
      { id: 2, name: '练书法', done: true, }
     ],
    // status标识需要查看的事项状态
    status:"all"
    };
  },
  computed: {
    // 根据status过滤后的list
    // 数组的过滤函数
    filterList(){
      if(this.status=='active'){
        // false
        return this.list.filter(item=>! item.done)
      }else if(this.status=='completed'){
        // true
        return this.list.filter(item=>item.done)
      }else{
        // all
        return this.list
      }
    },
    todoCount(){
      return this.list.filter(item=>!item.done).length
    }
  },
  watch: {},
  // 增加
  methods: {
    addList(listName){
      let newList={ id: new Date().getTime(), name:listName,done:false}
      this.list.unshift(newList)
    },
    delList(delId){
      this.list=this.list.filter(item=>item.id !=delId)
    },
    changeStatus(status){
      this.status=status
    }
  },
  created() {

  },
  mounted() {

  },
  // 注册
  components: {
    ToDoFooter,
    ToDoHeader,
    ToDoMain
  }
}
</script>