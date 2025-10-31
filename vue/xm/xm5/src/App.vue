// 插槽，渲染对话框子组件
// 注释里面不能再有注释
<template>
  <div class=''>
    <popup>
        <h2>确认要删除吗？</h2>
    </popup>
    <computer>
        <template #cpu>
            <div>
                Intel i7 cpu
            </div>
        </template>
        <template #hard-disk>
            <div>
                三星2T硬盘
            </div>
        </template>
    </computer>
  </div>
</template>

<script>
import Popup from './components/Popup.vue'
import Computer from './components/Computer.vue'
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
    Popup:Popup,
    Computer
  },
}
</script>

<style scoped>

</style>