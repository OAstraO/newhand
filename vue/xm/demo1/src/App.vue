<template>
  <div>
    <ToDoHeader @addList="addList" />
    <ToDoMain :filterList="filterList" @delList="delList" />
    <ToDoFooter :list="list" @changeStatus="changeStatus" />
  </div>
</template>

<script>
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
      status: 'all'
    };
  },
  computed: {
    filterList() {
      if (this.status == 'all'){
        return this.list
      }else if(this.status=='active'){
        return this.list.filter(item=>!item.done)
      }else{
        return this.list.filter(item=>item.done)
      }
    }
  },
  watch: {},
  methods: {
    addList(name) {
      let newList = { id: new Date().getTime(), name: name, done: false }
      this.list.unshift(newList)
    },
    delList(id){
      this.list=this.list.filter(item=>item.id!=id)
    },
    changeStatus(status){
      this.status=status
    }
  },
  created() {

  },
  mounted() {

  },
  components: {
    ToDoHeader,
    ToDoMain,
    ToDoFooter
  },
}




</script>
