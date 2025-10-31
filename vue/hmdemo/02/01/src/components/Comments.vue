<template>
<div>
  <!-- text-muted将文本颜色设置为灰色,text-primary（蓝色）、text-success（绿色） -->
  <div
    class="d-flex text-muted mb-3"
    v-for="(item, index) in messageList"
    v-bind:key="item.id"
    v-bind:id="item.id"
  >
  
    <div class="border-bottom col-md-12">
      <img
        class="me-2"
        width="24"
        height="24"
        v-bind:src="item.gender == 0 ? avatar_female : avatar_male"
      />
      <strong class="text-gray-dark" v-if="!item.unnamed">
        {{ item.name }}
      </strong>
      <strong class="text-gray-dark" v-else>匿名用户</strong>
      <p>{{ item.content }}</p>
      <div class="message_sup">
        <!-- 渲染时间 -->
        <small>{{parserTime(item.time)}}</small>
        <!-- parserTime(item.time) -->
        <!-- 点赞样式 -->
        <!-- 通过v-bind将supportActived样式绑定到页面中 -->
        <div
          v-bind:class="['support', { supportActived: item.has_sup }]"
          v-on:click="support(index)"
        >
          <!-- supportActived样式表示激活 -->
          <img src="../assets/img/support.png" alt="" />
          <span>{{ item.support }}</span>
        </div>
      </div>
    </div>
  </div>
</div>
</template>

<script>
export default {
  emits:['parentSupport'],
  props:['messageList','avatar_female','avatar_male'],
  methods: {
    //点赞
    support(index){
      //定义上传的新数据
      let newData={
        data:{
        "id":this.messageList[index].id,
        "name":this.messageList[index].name,
        "email":this.messageList[index].email,
        "content":this.messageList[index].content,
        "gender":this.messageList[index].gender,
        "support":this.messageList[index].support+1,
        "has_sup":true,
        "unnamed":this.messageList[index].unnamed
        },
        index:index
      }
      
      this.$emit('parentSupport',newData)
    },
    // 解析时间
    parserTime(time) {
      if (!time) {
        return;
      }
      let date = new Date(time);
      let Y = date.getFullYear() + "年";
      let M =
        (date.getMonth() + 1 < 10
          ? "0" + (date.getMonth() + 1)
          : date.getMonth() + 1) + "月";
      let D = date.getDate() + "日";
      return Y + M + D;
    },
  },
};
</script>

<style scoped>
.message_sup {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.support {
  cursor: pointer;
  display: flex;
  align-items: flex-start;
  height: 22px;
  overflow: hidden;
  margin: 10px;
}

.support span {
  margin-left: 5px;
}

.supportActived img {
  position: relative;
  top: -25px;
}
</style>