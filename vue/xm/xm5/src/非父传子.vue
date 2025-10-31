<template>
<!--  非父子组件通讯 -->
<!-- 一个发送，一个接受 -->
  <div class=''>
    <ComponentA />
    <ComponentB />
    <ComponentC />
  </div>
</template>

<script>
import ComponentA from './components/ComponentA.vue';
import ComponentB from './components/ComponentB.vue';
import ComponentC from './components/ComponentC.vue';
import Bus from './utils/EventBus'
export default {
 
  data() {
    return {
     
    };
  },
  computed: {},
  watch: {},
  methods: {

  },
  created() {

  },
  mounted() {

  },
  components: {
    ComponentA,
    ComponentB,
    ComponentC
  },
}
</script>

<style scoped></style>