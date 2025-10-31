const fs=require('fs')
const { resolve } = require("path")
console.log(1)
setTimeout(()=>{
    console.log(2)
},2000)
console.log(3)

const p=new Promise((resolve,reject)=>{
    fs.readFile('./f11.md', function (err, data) {
        if (err) {
            return console.error(err);
        }else{
            console.log("异步读取f1: " + data.toString());
        }
     });
    
     fs.readFile('./f2.md', function (err, data) {
        if (err) {
            return console.error(err);
        }
        console.log("异步读取f2: " + data.toString());
     });
    
     fs.readFile('./f3.md', function (err, data) {
        if (err) {
            return console.error(err);
        }
        resolve("异步读取f3: " + data.toString());
     });
})
//若promise对象返回成功，执行then分支
//失败，执行catch分支
p.then(data => {
    console.log(data)
})
.catch(err => {
    console.log(err)
})