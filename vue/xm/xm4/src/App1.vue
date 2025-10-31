<script >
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
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap/dist/js/bootstrap";

export default {
  data() {
    return {
      name: "",
      price: "",
      list: [],
    };
  },
  computed: {
    totalPrice() {
      let sum = 0;
      this.list.forEach((value) => {
        sum += value.price;
      });
      return sum.toFixed(2);
    },
  },
  watch: {},
  methods: {
    // 用get来代替重复的部分代码
    getList() {
      this.axios
        .get("https://applet-base-api-t.itheima.net/bill", {
          params: {
            creator: "zxt",
          },
        })
        .then((res) => {
          console.log(res);
          this.list = res.data.data;
        })
        .catch((err) => {
          console.log(err);
        });
    },
    // 在后台进行添加数据，成功后，前端需要再次发送get请求刷新数据
    addList() {
      this.axios
        .post("https://applet-base-api-t.itheima.net/bill", {
          creator: "zxt",
          name: this.name,
          pricre: this.price,
        })
        .then((res) => {
          console.log(res);
          // this.list=res.data.data
          this.getList();
        })
        .catch((err) => {
          console.log(err);
        });
    },
    // 反引号里面可以包裹变量，需要使用${变量}
    // 删除现在后端进行，删除完，前端需要再次发送get请求刷新数据
    delList(id) {
      this.axios
        .delete(`https://applet-base-api-t.itheima.net/bill/${id}`)
        .then((res) => {
          console.log(res);
          // this.list=res.data.data
          this.getList();
        })
        .catch((err) => {
          console.log(err);
        });
    },
  },
  created() {
    this.getList();
  },
  mounted() {},
  components: {},
};
</script>

<template>
  <div id="app">
    <div class="contain">
      <!-- 左侧列表 -->
      <div class="list-box">
        <!-- 添加资产 -->
        <form class="my-form">
          <input type="text" class="form-control" placeholder="消费名称" v-model="name"/>
          <input type="text" class="form-control" placeholder="消费价格" v-model.number="price"/>
          <button type="button" class="btn btn-primary" @click="addList">添加账单</button>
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
            <tr v-for="(item, index) in list" :key="index">
              <td>{{ item.id }}</td>
              <td>{{ item.name }}</td>
              <td>{{ item.price }}</td>
              <td><a href="javascript:;" @click="delList(item.id)">删除</a></td>
            </tr>
          </tbody>
          <tfoot>
            <tr>
              <td colspan="4">消费总计：{{ totalPrice }}</td>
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

.table > :not(:first-child) {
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