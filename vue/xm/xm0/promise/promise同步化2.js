let a;
// async 声明创建一个绑定到给定名称的新异步函数
async function print(){
    const p1 = new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve((a = 1));
        }, 3000);
    });
    const p2= new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve((a = 2));
        }, 2000);
    });
    // await 操作符用于等待一个 Promise 兑现并获取它兑现之后的值
    const data1=await p1    
    const data2=await p2
    console.log(data1,data2)
}
print()



