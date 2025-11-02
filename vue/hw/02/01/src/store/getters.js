// 将阅读量根据一定的换算规则转换成文章热度。
// 假设当阅读量小于500时,通过阅读量除以100后向上取整获得文章热度的星级个数,默认最低为一星
// 当阅读量超过500时,文章热度全部为五星我们通过 getters属性完成以上功能。创建【store/gettersjs】,定义热度转换属性hot
export default{
    hot(state){
        // 将阅读量除以100后通过Math.ceil函数进行向上取整
        const n=Math.ceil(state.overview.readNum/100)
        // 利用三元运算符进行判断,如果n<5,热度为n,如果n>=5,热度为5。
        return n<5?n:5
    }
}
