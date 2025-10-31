<template>
  <div class=''>
    <!-- //映射前
    您一共购买了{{$store.state.num  }}件商品
    原价为:{{ $store.getters.totalPrice }},
    折扣价为:{{ $store.getters.discount }} -->
      您一共购买了{{ num  }}件商品
    原价为:{{  totalPrice }},
    折扣价为:{{  discount }}
  </div>
</template>

<script>
import mapGetters from 'vuex'
import mapState from 'vuex'
export default {
  data() {
    return {

    };
  },
  computed: {
    // ...mapState(['num']),
    // ...mapGetters(['totalPrice','discount'])
    // 映射cart模块中的num
     ...mapState('cart',['num']),
     ...mapState('user',['userName']),
    ...mapGetters('cart',['totalPrice','discount'])
  },
  watch: {},
  methods: {

  },
  created() {

  },
  mounted() {

  },
  components: {},
}
</script>

<style scoped>

</style>