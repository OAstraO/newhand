import axios from "axios"
export default{
    // 定义异步方法getState,更新文章阅读量
    // 第一个参数是和store具有相同属性和方法的context对象
    // 第二个参数是被选定阅读的文章
    getState(context,item){
        // 将当前被选定的文章的“阅读量”自增1
        item.readNum+=1
        // 通过axios更新后端服务器上这篇文章对应的数据
        // 更新操作,发起put请求
        axios.put("http://localhost:3000/articleList/"+item.id,item)
        .then(data=>{
            // 接收服务器返回,如果服务器返回的status为200,说明是请求数据能正常返回
            if(data.status===200){
                // 通过context.commit调用【mutations.js】中定义的store方法来更新state属性 overview
                context.commit('store',data.data)
            }
        })
    }
}