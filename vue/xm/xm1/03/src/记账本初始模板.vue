
<script>
/**
* 接口文档地址：
* https://www.apifox.cn/apidoc/shared-24459455-ebb1-4fdc-8df8-0aff8dc317a8/api-53371058
* 
* 功能需求：
* 1. 基本渲染
*    (1) 立刻发送请求获取数据 created
*    (2) 拿到数据，存到data的响应式数据中
*    (3) 结合数据，进行渲染 v-for
*    (4) 消费统计 => 计算属性
* 2. 添加功能
* 3. 删除功能
* 4. 饼图渲染
*/
import HelloWorld from './components/HelloWorld.vue'
import "bootstrap/dist/css/bootstrap.min.css"
import "bootstrap/dist/js/bootstrap"
export default {
  data() {
    return {
      list: [
        {
          "id": 88764809,
          "name": "自行车",
          "price": 123,
          "creator": "张三"
        },
        {
          "id": 88764808,
          "name": "阿松大",
          "price": 123,
          "creator": "张三"
        },
        {
          "id": 88764805,
          "name": "阿斯顿",
          "price": 123,
          "creator": "张三"
        },
        {
          "id": 88764684,
          "name": "吃饭",
          "price": 600,
          "creator": "张三"
        },
        {
          "id": 88764683,
          "name": "帽子",
          "price": 90,
          "creator": "张三"
        },
        {
          "id": 88764682,
          "name": "裤子",
          "price": 100,
          "creator": "张三"
        },
        {
          "id": 88763376,
          "name": "牙刷",
          "price": 18,
          "creator": "张三"
        }
      ],

    }
  },


}


</script>

<template>
  <div id="app">
    <div class="contain">
      <!-- 左侧列表 -->
      <div class="list-box">

        <!-- 添加资产 -->
        <form class="my-form">
          <input type="text" class="form-control" placeholder="消费名称" />
          <input type="text" class="form-control" placeholder="消费价格" />
          <button type="button" class="btn btn-primary">添加账单</button>
        </form>

        <table class="table table-hover">
          <thead>
            <tr>
              <th>编号</th>
              <th>消费名称</th>
              <th>消费价格</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr>
              <td>1</td>
              <td>帽子</td>
              <td>99.00</td>
              <td><a href="javascript:;">删除</a></td>
            </tr>
            <tr>
              <td>2</td>
              <td>大衣</td>
              <td class="red">199.00</td>
              <td><a href="javascript:;">删除</a></td>
            </tr>
          </tbody>
          <tfoot>
            <tr>
              <td colspan="4">消费总计： 298.00</td>
            </tr>
          </tfoot>
        </table>
      </div>

      <!-- 右侧图表 -->
      <div class="echarts-box" id="main"></div>
    </div>
  </div>
</template>

<style scoped>
.red {
  color: red !important;
}

.search {
  width: 300px;
  margin: 20px 0;
}

.my-form {
  display: flex;
  margin: 20px 0;
}

.my-form input {
  flex: 1;
  margin-right: 20px;
}

.table> :not(:first-child) {
  border-top: none;
}

.contain {
  display: flex;
  padding: 10px;
}

.list-box {
  flex: 1;
  padding: 0 30px;
}

.list-box a {
  text-decoration: none;
}

.echarts-box {
  width: 600px;
  height: 400px;
  padding: 30px;
  margin: 0 auto;
  border: 1px solid #ccc;
}

tfoot {
  font-weight: bold;
}

@media screen and (max-width: 1000px) {
  .contain {
    flex-wrap: wrap;
  }

  .list-box {
    width: 100%;
  }

  .echarts-box {
    margin-top: 30px;
  }
}
</style>
