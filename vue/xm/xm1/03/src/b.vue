<script >
  export default{
  data(){
    return{
      firstName:'',
      lastName:''
    }
  },
  computed:{
      // fullName(){
      // return this.firstName+'-'+this.lastName
      // }
    fullName:{
      get(){
          return this.firstName+'-'+this.lastName
      },
      set(newVal){
        let arr=newVal.split('-')
        this.firstName=arr[0] || ''
        this.lastName=arr[1] || ''
      }
    }
  }
}
</script>

<template>
  <div>
      firstName:<input type="text" v-model="firstName" /><br>
      lastName:<input type="text" v-model="lastName" /><br>
      <!-- fullName:{{fullName}}<br> -->
       fullName:<input type="text" v-model="fullName"/><br>

  </div>
</template>

<style >
</style>
