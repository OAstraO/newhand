<template>
  <div class="">
    <!-- 1.父组件自定义一个属性msg，像子组件传递msg -->
    <!-- 2.父组件需要监听子组件发起的事件，如果事件发生了，就要去处理事件 -->
    <comment :msg='msg' @addAgree="addAgree"></comment>
  </div>
</template>


<script>
import Comment from './components/Comment.vue'

export default {
  data() {
    return {
      msg: [
        {
          content: "今天酸菜鱼不错",
          author: "李四",
          time: "2020-12-01",
          agree: 100,
        },
        {
          content: "这家店环境很好",
          author: "陈五",
          time: "2020-12-01",
          agree: 100,
        },
        {
          content: "服务员非常热情",
          author: "小丽",
          time: "2020-12-01",
          agree: 90,
        },
        {
          content: "有点贵,分量偏少",
          author: "陈晓",
          time: "2020-12-01",
          agree: 99,
        },
      ],
    };
  },
  computed: {},
  watch: {},
  methods: {
    // 3.父组件根据子组件传递的数据进行修改自己的数据
    addAgree(index){
      this.msg[index].agree+=1
    }
  },
  created() {},
  mounted() {},
  components: {
    Comment
  },
};
</script>

<style scoped>

</style>