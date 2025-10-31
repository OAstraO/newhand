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
        }
      }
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
    }