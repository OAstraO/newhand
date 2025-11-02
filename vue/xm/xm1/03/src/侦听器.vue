<script >
  export default{
  data(){
    // return{
    //   firstName:'',
    //   lastName:'',
    //   fullName:''
    stu:{
        name:'zs',
        age:18
    }
    }
  },
  watch:{
    // firstName(){
    //     this.fullName=this.firstName+'-'+this.lastName
    // },
    // lastName(){
    //     this.lastName=this.firstName+'-'+this.lastName
    // },
    // fullName(newVal,oldVal){
    //      let arr=newVal.split('-')
    //     this.firstName=arr[0] || ''
    //     this.lastName=arr[1] || ''
    // }
    stu:{
        handler(){
            console.log('学生信息被修改！')
        }
    }
  }
}
</script>

<template>
  <div>
      <!-- firstName:<input type="text" v-model="firstName" /><br>
      lastName:<input type="text" v-model="lastName" /><br> --> 
      <!-- fullName:{{fullName}}<br> -->
       <!-- fullName:<input type="text" v-model="fullName"/><br> --> 
       stuName:<input type="text" v-model="stu.name" />
       stuAge:<input type="text" v-model="stu.age" />

  </div>
</template>

<style >
</style>
