let a;
const p1 = new Promise((resolve, reject) => {
    setTimeout(() => {
        resolve((a = 1));
    }, 3000);
});
// 链式解决方案
p1.then(value => {
    console.log(value)
     const p2= new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve((a = 2));
        }, 2000);
    });
    return p2
}).then(value => {
    console.log(value)
})
