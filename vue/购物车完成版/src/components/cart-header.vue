<template>
  <div class="header-container">购物车案例</div>
</template>

<script>
export default {
  name: 'CartHeader'
}
</script>

// 使用 scoped 确保这些样式只对当前组件有效，避免与其他组件样式冲突。
<style lang="less" scoped>
.header-container {
  height: 50px;
  // 文本垂直居中，使得文本在指定高度内上下居中。
  line-height: 50px;
  font-size: 16px;
  background-color: #42b983;
  // 文本水平居中对齐。
  text-align: center;
  // 文本颜色设为白色，与背景形成对比。
  color: white;
  // 使头部固定于页面顶部，不论用户滚动页面，视图都能保持可见。
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  // 确保该头部在页面中是最上层的元素，让其不被其他元素遮挡。
  z-index: 999;
}
</style>
