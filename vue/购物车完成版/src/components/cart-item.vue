<template>
  <div class="goods-container">
    <!-- 左侧图片区域 -->
    <div class="left">
      <!-- :src="item.thumb" 绑定了商品缩略图的 URL，这是通过传入的 item prop 获取的数据。 -->
      <img :src="item.thumb" class="avatar" alt="">
    </div>
    <!-- 右侧商品区域 -->
    <div class="right">
      <!-- 标题 -->
      <div class="title">{{ item.name }}</div>
      <div class="info">
        <!-- 单价 -->
        <span class="price">￥{{ item.price }}</span>
        <div class="btns">
          <!-- 按钮区域 -->
          <button class="btn btn-light" @click="btnClick(-1)">-</button>
          <span class="count">{{ item.count }}</span>
          <button class="btn btn-light" @click="btnClick(1)">+</button>
          <!-- （web！！！）点完先修改后端的值（写在methods里面），再刷新前端 -->
        </div>
      </div>
    </div>
  </div>
</template>

<script>
// 使用 mapActions 来映射 Vuex 模块 cart 中的 updateCount 方法到组件的 methods，以便在组件中调用更新商品数量。
import {mapActions} from 'vuex'
export default {
  name: 'CartItem',
  methods: {
    ...mapActions('cart',['updateCount']),
    // 先修改后端，再用后端数据刷新本地数据
    // btnClick(step) 方法用于处理增减数量的逻辑：
    btnClick (step) {
      // 根据点击的按钮，计算新数量。
     const newCount=this.item.count+step
     const id=this.item.id
    //  确保新数量大于等于 1，若小于 1 则返回，避免将数量设置为负值或零。
     if(newCount<1)return
    //  创建一个对象 obj，包含商品 id 和 newCount，以便向 Vuex 提交。
     let obj={id,newCount}
    //  调用 this.updateCount(obj) 方法，将数据更新请求发送给 Vuex。
     this.updateCount(obj)
    }
  },
  // props接收父传子的内容
  // 使用 props: ['item'] 声明组件接受 item 作为属性，item 应包含商品的所有必要信息（如名称、价格、数量、缩略图等）。
  props: ['item']
}
</script>

<style lang="less" scoped>
.goods-container {
  display: flex;
  padding: 10px;
  + .goods-container {
    border-top: 1px solid #f8f8f8;
  }
  .left {
    .avatar {
      width: 100px;
      height: 100px;
    }
    margin-right: 10px;
  }
  .right {
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    flex: 1;
    .title {
      font-weight: bold;
    }
    .info {
      display: flex;
      justify-content: space-between;
      align-items: center;
      .price {
        color: red;
        font-weight: bold;
      }
      .btns {
        .count {
          display: inline-block;
          width: 30px;
          text-align: center;
        }
      }
    }
  }
}

.custom-control-label::before,
.custom-control-label::after {
  top: 3.6rem;
}
</style>
