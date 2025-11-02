<template>
  <div class='container my-5 whitebg'>
    <div class="row p-4 pt-lg-5 pb-lg-5 align-items-center rounded-3 border
                shadow-lg">
        <div class="col-lg-12 p-3 p-lg-5 pt-lg-3">
            <h1 class="display-6 ,mb-4 fw-bold lh-1">
                {{articleInfo.title}}
            </h1>
            <p class="lead" style="line-height:1.8" v-html="articleInfo.content">
            </p>
            <div class="d-grid gap-2 d-md-flex justify-content-end mb-4 mb-lg-3">
                <button type="button" class="btn btn-success btn-lg px-4" v-on:click="back">返回</button>
            </div>
        </div>           
    </div>
  </div>
</template>

<script>
import{mapState,mapGetters} from 'vuex';
export default {
  data() {  
    return {
      articleInfo:{}
    };
  },
  computed: {},
  watch: {},
  methods: {
    back(){
        this.$router.go(-1)
    },
    getArticle(){
      // params传参
        this.axios.get('http://localhost:3000/article/'+this.$route.params.id)
        .then((response=>{
            if(response.status===200){
                this.articleInfo=response.data
            }
        })
      )
    }
  },
  created() {
    this.getArticle()
  },
  mounted() {

  },
  components: {},
}
</script>

<style scoped>
.lead{
    text-indent: 2em;
}
</style>