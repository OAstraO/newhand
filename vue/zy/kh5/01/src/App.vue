<script >
import "./assets/css/bootstrap.css";
import avatar_male from "./assets/img/male.png";
import avatar_female from "./assets/img/female.png";
import { computed } from "vue";
export default {
  data() {
    return {
      avatar_male,
      avatar_female,
      article:
      "福建省，简称“闽”，是中华人民共和国省级行政区。省会福州，位于中国东南沿海，东北与浙江省毗邻，西北与江西省接界，西南与广东省相连，东南隔台湾海峡与台湾省相望，陆地总面积12.4万平方千米 ",
      messageList: [],
      message: {
        id: "",
        name: "",
        email: "",
        content: "",
        gender: "1",
        // 点赞数量默认为0
        support:0,
        // 默认此条信息未被点赞
        has_sup:false,
        unnamed:false,
        undefined:false
      },
      promptMsg: "",
      promptSty: "",
      stu:[
         {name:"小明",isComplete:true},
         {name:"小红",isComplete:false},
        {name:"小绿",isComplete:true}
      ]
       
      
    };
  },
  created(){
    this.getComments().then(result=>{
      if(result.status==200){
        this.messageList=result.data
      }
    })
  },
  computed: {
    tip: {
      get() {
        if (this.message.name == "" && this.message.email == "") {
          return;
        }
        let name=this.message.unnamed==true?"匿名":this.message.name
        let gender = this.message.gender == 0 ? "女" : "男";
        // return this.message.name + "," + gender + "," + this.message.email;
        return(name+","+gender+","+this.message.email)
      },
      set(newVal) {
        let arr = newVal.split(",");
        this.message.name = arr[0];
        this.message.email = arr[2];
        this.message.gender = arr[1] == "女" ? "0" : "1";
      },
    },
  },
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
  methods:{
    support(index){
      // 每次单击后，点赞状态激活
      // this.messageList[index].has_sup=true
      // 点赞数量自增
      // this.messageList[index].support+=1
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
    
      this.postSupportState(newData).then(postResult=>{
        if(postResult.status==200){
          this.getSupportState(newData).then(getResult=>{
            if(getResult.status==200){
              this.messageList[index]=getResult.data
            }
          })
        }
      })
    },
    submit(){
      if(this.message.name.trim()==""||this.message.email.trim()==""||this.message.content.trim()=="")
      {
        alert("信息输入不全，请输入完整信息")
        return
      }
      let messageInfo={
        id:Date.now(),
        name:this.message.name,
        email:this.message.email,
        content:this.message.content,
        gender:this.message.gender,
        // support:this.message.support,
        support:0,
        // has_sup:this.message.has_sup,
        has_sup:false,
        unnamed:this.message.unnamed,
      }
      this.postComment(messageInfo).then(postResult=>{
        if(postResult.status==201){
          this.message.id=""
          this.message.name=""
          this.message.email=""
          this.message.content=""
          this.message.gender=0
          this.message.support=0
          this.message.has_sup=false
          this.message.unnamed=false
          this.getComments().then(getResult=>{
            if(getResul.status==200){
              this.messageList=getResult.data
              this.$nextTick(()=>{
                window.location.href=`#${messageInfo.id}`
              })
            }
          })
        }
      })
      // this.messageList.push(messageInfo)
      // this.$nextTick(()=>{
      //   window.location.href=`#${messageInfo.id}`
      // })
    },
    getComments(){
      return this.axios.get("http://localhost:3000/messageList")
    },
    postComments(data){
      return this.axios.post('http://localhost:3000/messageList',data)
    },
    postSupportState(newData){
      this.axios.put("http://localhost:3000/messageList/"+newData.data.id,newData.data)
    },
    getSupportState(id){
      return this.axios.get("http://localhost:3000/messageList/"+id)
    }
  }
};
</script>

<template>
  <div class="con">
    <!-- 导航栏 -->
    <header
      class="d-flex flex-wrap align-items-center justify-content-center py-3 border-bottom"
    >
      <ul class="nav col-12 col-md-auto mb-2 justify-content-center mb-md-0">
        <li>
          <a href="#" class="nav-link px-2 link-secondary">留言板</a>
        </li>
        <li>
          <a href="#" class="nav-link px-2 link-secondary">热点文章</a>
        </li>
      </ul>
    </header>

    <!-- 页面主容器 -->
    <div class="container">
      <main>
        <!-- 文章内容 -->
        <div class="py-5 text-center">
          <img class="d-block mx-auto" src="./assets/img/banner.png" />
          <!-- <p class="lead mx-auto" style="max-width: 980px; line-height: 2">
            福建省，简称“闽”，是中华人民共和国省级行政区。省会福州，位于中国东南沿海，东北与浙江省毗邻，西北与江西省接界，西南与广东省相连，东南隔台湾海峡与台湾省相望，陆地总面积12.4万平方千米 
          </p> -->
          <!-- <p class="lead">
            {{article}}
          </p> -->
          <p class="lead" v-text="article"></p>
        </div>

        <!-- 留言列表 -->
        <div class="py-5">
          <h2 class="pt-2 pb-3 title">
            <div class="line"></div>
            <span> 留言列表 </span>
          </h2>

          <!-- 批量循环列表数据 -->
          <div class="d-flex text-muted mb-3"
            v-for="(item,index) in messageList"
            :key="item.id"
            :id="item.id">
            <div class="border-bottom col-md-12">
              <!-- 通过v-bind绑定gender属性 -->
              <!-- <img:src="avatar_female"alt=""width="24"height="24"/> -->
              <!-- <img
                :src="messageList[0].gender == 0 ? avatar_female : avatar_male"
                width="24"
                height="24"
              /> -->
               <img class="me-2" width="24"  height="24"
                v-bind:src="item.gender==0?avatar_female:avatar_male"
              />
              <!-- <strong class="text-gray-dark">李小萌</strong> -->
              <strong class="text-gray-dark" 
              v-if="!item.unnamed">
                {{ item.name }}
                </strong>
                <strong class="text-gray-dark" v-else>匿名用户</strong>
              <!-- <p>
                绝少有地方能像福州的三坊七巷一样，随便一脚踏下去，你的脚印就必然和某一位风云人物的足迹重合。
              </p> -->
              <p>{{ item.content }}</p>
              <div class="message_sup">
                <!-- 点赞样式 -->
                <small></small>
                <!-- <small>2020年6月5日</small> -->
                <!-- <div class="support" v-on:click="support(0)"> -->
                  <!-- supportActived样式表示激活 -->
                  <!-- <img src="./assets/img/support.png" alt="" />
                  <span>108</span> -->
               
                <!-- 通过v-bind将supportActived样式绑定到页面中 -->
                <div v-bind:class="['support',{supportActived:item.has_sup}]"
                  v-on:click="support(index)">
                  <!-- 点赞符号 -->
                  
                <img src="./assets/img/support.png" alt="" />
                <!-- 点赞数 -->
                  <span>{{item.support}}</span>
                </div>
              </div>
            </div>
          </div>

        </div>

        <!-- 发表留言 -->
        <div class="col-md-12">
          <h2 class="pt-2 pb-3 title">
            <div class="line"></div>
            <span> 发表留言 </span>
          </h2>
          <form class="needs-validation">
            <div class="row g-3">
              <div class="col-12">
                <label for="name" class="form-label">姓名:</label>
                <!-- <input type="text" class="form-control" id="name" placeholder="您的姓名" required /> -->
                <input
                  v-model="message.name"
                  type="text"
                  class="form-control"
                  id="name"
                />
              </div>
              <!-- 邮箱 -->
              <div class="col-12">
                <label for="email" class="form-label">邮箱:</label>
                <!-- <input type="email" class="form-control" id="email" placeholder="name@email.com" required /> -->
                <input
                  v-model="message.email"
                  type="email"
                  class="form-control"
                  id="email"
                />
              </div>
              <!-- 性别 -->
              <div class="col-12">
                <div>
                  <p class="form-label">性别:</p>
                  <!-- <div class="form-check">
                    <input id="male" name="gender" type="radio" class="form-check-input" required /> 
                    <label class="form-check-label" for="male">男</label>
                  </div> -->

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
                  <!-- <div class="form-check">
                    <input id="female" name="gender" type="radio" class="form-check-input"  />
                    <label class="form-check-label" for="female">女</label>
                  </div> -->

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
              <!-- 信息预览框 -->
              <div class="col-12 py-2">
                <input
                  class="list-group-item list-group-item-action list-group-item-success form-control"
                  placeholder="姓名,男性,name@email.com"
                  v-model="tip"
                />
               
              </div>
              <!-- 留言内容 -->
              <div class="col-12">
                <label class="form-label">留言内容:</label>
                <!-- <textarea class="form-control" name="" id="" cols="30" rows="5" placeholder="请输入您要发表的内容" > </textarea> -->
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
              <!-- 内容字数预览框 -->
              <div class="col-12 py-2">
                <!-- <p class="list-group-item list-group-item-action list-group-item-warning" > -->
                <p v-bind:class="['list-group-item', 'list-group-item-action',promptSty]" >
                  {{ promptMsg }}
                </p>
              </div>
            </div>
            <hr class="my-4" />
            <!-- 提交按钮 -->
            <button class="w-100 btn btn-success btn-lg" type="submit"
              v-on:click.prevent="submit">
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
  <!-- 网页背景 -->
  <!-- <div class="top_banner">
        <img src="./assets/img/topbanner.png" alt="">
    </div> -->
    <!-- 渲染 -->
    </div>
</template>

<style>
  @import "./assets/css/bootstrap.css";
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
