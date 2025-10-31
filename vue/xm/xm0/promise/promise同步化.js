const { resolve } = require("path");

const p1=new Promise((resolve,reject)=>{
    setTimeout(()=>{
        console.log(3)
    },3000)
})

const p2=new Promise((resolve,reject)=>{
    setTimeout(()=>{
        resolve(2)
    },2000)
})
p2.then(data=>{
    console.log(data)
})