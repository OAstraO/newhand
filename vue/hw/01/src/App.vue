<template>
  <html lang="zh-CN">
    <head>
      <meta charset="utf-8" />
      <meta name="viewport" content="width=device-width, initial-scale=1" />
      <title>畅游福建-旅游论坛</title>
      <link rel="stylesheet" href="./assets/css/bootstrap.css" />
    </head>

    <body>
      <div class="con">
        <!-- 导航栏 -->
        <header class="d-flex flex-wrap align-items-center justify-content-center py-3 border-bottom">
          <ul class="nav col-12 col-md-auto mb-2 justify-content-center mb-md-0">
            <li>
              <router-link to="/messageboard" class="nav-link px-2 link-secondary">留言板</router-link>
            </li>
            <li>
              <router-link to="/articles" class="nav-link px-2 link-secondary">热点文章</router-link>
            </li>
          </ul>
          <ul class="nav nav-right">
            <router-link to="/mine" class="nav-link px-2 link-secondary">个人中心</router-link>
          </ul>
        </header>
        <!-- 路由视图 -->
        <router-view></router-view>

        <!-- 页面主容器 -->
        <div class="container">
          <main>
            <!-- 文章内容 -->
            <div class="py-5 text-center">
              <img class="d-block mx-auto" src="./assets/img/banner.png" />
              <!-- <p class="lead">
                {{ article }}
              </p> -->
              <p class="lead" v-text="article"></p>
            </div>

            <!-- 留言列表 -->
            <div class="py-5">
              <Title>留言列表</Title>
              <comments
                v-bind:messageList="messageList"
                v-bind:avatar_female="avatar_female"
                v-bind:avatar_male="avatar_male"
                v-on:parentSupport="support"
              ></comments>
              <!-- 留言列表渲染 -->
              <!-- 批量循环列表数据 -->
            </div>

            <!-- 发表留言 -->
            <div class="col-md-12">
              <Title>发表留言</Title>
              <!-- 表单 -->
              <form class="needs-validation">
                <div class="row g-3">
                  <!-- 姓名 -->
                  <div class="col-12">
                    <label for="name" class="form-label">姓名:</label>
                    <input
                      v-model="message.name"
                      type="text"
                      class="form-control"
                      id="name"
                      placeholder="您的姓名"
                    />
                  </div>
                  <!-- 邮箱 -->
                  <div class="col-12">
                    <label for="email" class="form-label">邮箱:</label>
                    <input
                      v-model="message.email"
                      type="email"
                      class="form-control"
                      id="email"
                      placeholder="name@email.com"
                    />
                  </div>
                  <!-- 性别 -->
                  <div class="col-12">
                    <div>
                      <p class="form-label">性别:</p>
                      <!-- 性别男选框 -->
                      <div>
                        <input
                          id="male"
                          name="gender"
                          type="radio"
                          class="form-check-input"
                          required
                          value="1"
                          v-model="message.gender"
                        />
                        <label class="form-check-label" for="male">男</label>
                      </div>
                      <!-- 性别女选框 -->
                      <div>
                        <input
                          id="female"
                          name="gender"
                          type="radio"
                          class="form-check-input"
                          required
                          value="0"
                          v-model="message.gender"
                        />
                        <label class="form-check-label" for="female">女</label>
                      </div>
                    </div>
                  </div>
                  <!-- 匿名评论 -->
                  <div class="col-12 py-2">
                    <div class="form-check form-switch">
                      <input
                        class="form-check-input"
                        type="checkbox"
                        role="switch"
                        id="unnamed-switch"
                        v-model="message.unnamed"
                      />
                      <label for="unnamed-switch">匿名评论</label>
                    </div>
                  </div>
                  <!-- 表单内容预览 -->
                  <div class="col-12 py-2">
                    <input
                      class="list-group-item list-group-item-action list-group-item-success form-control"
                      placeholder="姓名,男性,name@email.com"
                    />
                  </div>
                  <!-- 留言内容 -->
                  <div class="col-12">
                    <label class="form-label">留言内容:</label>
                    <textarea
                      class="form-control"
                      name=""
                      id=""
                      cols="30"
                      rows="5"
                      placeholder="请输入您要发表的内容"
                      v-model="message.content"
                    >
                    </textarea>
                  </div>
                  <!-- 提示框 -->
                  <div class="col-12 py-2">
                    <!-- <p class="list-group-item list-group-item-action list-group-item-warning"> -->
                    <p
                      v-bind:class="[
                        'list-group-item',
                        'list-group-item-action',
                        promptSty,
                      ]"
                    >
                      {{ promptMsg }}
                    </p>
                  </div>
                </div>
                <hr class="my-4" />
                <button
                  class="w-100 btn btn-success btn-lg"
                  type="submit"
                  v-on:click.prevent="submit"
                >
                  提交
                </button>
              </form>
            </div>
          </main>
        </div>

        <!-- 底部栏 -->
        <footer class="py-5 text-muted text-center text-small">
          <p>© 2020-2032</p>
        </footer>
      </div>
      <!-- 网页背景 -->
      <div class="top_banner">
        <img src="./assets/img/topbanner.png" alt="" />
      </div>
    </body>
  </html>
</template>

<script >
// 导入组件
import avatar_female from "./assets/img/female.png";
import avatar_male from "./assets/img/male.png";
import Comments from "./components/Comments.vue";
import Title from "./components/Title.vue";
export default {
  // 注册组件
  components: {
    // HelloWorld:HelloWorld.vue
    Comments: Comments,
    Title: Title,
  },
  data() {
    return {
      avatar_male,
      avatar_female,
      article:
        "福建省,简称“闽”,是中华人民共和国省级行政区。省会福州,位于中国东南沿海,东北与浙江省毗邻,西北与江西省接界,西南与广东省相连,东南隔台湾海峡与台湾省相望,陆地总面积12.4万平方千米 ",
      messageList: [],
      message: {
        id: "",
        name: "",
        email: "",
        content: "",
        gender: "1",
        // 点赞数量默认为0
        support: 0,
        // 默认此条信息未被点赞
        has_sup: false,
        unnamed: false,
        undefined: false,
      },
      promptMsg: "",
      promptSty: "",
      stu: [
        { name: "小明", isComplete: true },
        { name: "小红", isComplete: false },
        { name: "小绿", isComplete: true },
      ],
    };
  },
  created() {
    // 发起请求
    this.getComments().then((result) => {
      // console.log(result)
      if (result.status == 200) {
        this.messageList = result.data;
      }
    });
  },
  methods: {
    //点赞
    support(newData) {
      //调用新上传的数据
      this.postSupportState(newData).then((postResult) => {
        if (postResult.status == 200) {
          this.getSupportState(newData.data.id).then((getResult) => {
            if (getResult.status == 200) {
              this.messageList[newData.index] = getResult.data;
            }
          });
        }
      });
    },
    // 提交
    submit() {
      if (
        this.message.name.trim() == "" ||
        this.message.email.trim() == "" ||
        this.message.content.trim() == ""
      ) {
        alert("信息输入不全，请输入完整信息");
        return;
      }
      let messageInfo = {
        id: Date.now().toString,
        name: this.message.name,
        email: this.message.email,
        content: this.message.content,
        gender: this.message.gender,
        // support:this.message.support,
        support: 0,
        // has_sup:this.message.has_sup,
        // 点赞状态
        has_sup: false,
        unnamed: this.message.unnamed,
        time:Date.time()
      };
      // 上传数据至接口中
      this.postComments(messageInfo).then((postResult) => {
        if (postResult.status == 201) {
          this.message.id = "";
          this.message.name = "";
          this.message.email = "";
          this.message.content = "";
          this.message.gender = 0;
          this.message.support = 0;
          this.message.has_sup = false;
          this.message.unnamed = false;
          // 获取数据
          this.getComments().then((getResult) => {
            // 访问成功
            if (getResult.status == 200) {
              this.messageList = getResult.data;
              // 调用$nextTick进行页面的跳转
              this.$nextTick(() => {
                window.location.href = `#${messageInfo.id}`;
              });
            }
          });
        }
      });
      // this.messageList.push(messageInfo)
      // this.$nextTick(()=>{
      //   window.location.href=`#${messageInfo.id}`
      // })
    },
    // 请求评论数据
    getComments() {
      return this.axios.get("http://localhost:3000/messageList");
    },
    // 上传评论数据
    postComments(data) {
      return this.axios.post("http://localhost:3000/messageList", data);
    },
    // 点赞数据上传，为更新
    postSupportState(newData) {
      return this.axios.patch(
        "http://localhost:3000/messageList/" + newData.data.id,
        newData.data
      );
    },
    //获取点赞数据
    getSupportState(id) {
      return this.axios.get("http://localhost:3000/messageList/" + id);
    },
  },
  // 计算属性
  computed: {
    tip: {
      get() {
        if (this.message.name == "" && this.message.email == "") {
          return "";
        }
        let name = this.message.unnamed == true ? "匿名" : this.message.name;
        let gender = this.message.gender == 0 ? "女" : "男";
        // return this.message.name + "," + gender + "," + this.message.email;
        // return(name+","+gender+","+this.message.email)
        return `${name},${gender},${this.message.email}`;
      },
      set(newVal) {
        let arr = newVal.split(",");
        if (arr.length >= 3) {
          this.message.name = arr[0];
          this.message.email = arr[2];
          this.message.gender = arr[1] == "女" ? "0" : "1";
        } else {
        }
      },
    },
  },
  // 监听器
  watch: {
    "message.content": {
      handler: function (newVal, oldVal) {
        if (newVal.length <= 20) {
          this.promptMsg = "输入内容不少于20个字符";
          this.promptSty = "list-group-item-warning";
        } else if (newVal.length > 140) {
          this.promptMsg = "输入内容不超过140个字符";
          this.promptSty = "list-group-item-danger";
        } else {
          this.promptMsg = "您已输入" + newVal.length + "个字符";
          this.promptSty = "list-group-item-sucess";
        }
      },
      immediate: true,
    },
  },
};
</script>

<style >
@import "./assets/css/bootstrap.css";
</style>