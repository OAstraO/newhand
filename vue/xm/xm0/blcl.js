let s={
    mz:'zs',
    age:19,
    zz:'fj',
    hobby:'football'
}
// console.log(s.age,s.mz)
let{mz,age,zz,hobby}=s
console.log(mz,age,zz,hobby)
let a=[1,4,6]
let b=[3,0,9]
let c=[...a,...b]
console.log(c)
// function sum(a1,b1){
//     return a1+b1
// }

// let sum=(p,q)=>p+q
// console.log(sum(2,9))
let arr=[2,7,1,4,6]
let sum=0
arr.forEach(value => {
    sum+=value
});
console.log(sum)

function Student(name,age1){
    console.log(this)
    this.name=name
    this.age1=age1
}
let Student1=new Student('zs',18)
let{name,age1}=Student1
console.log(name,age1)


let ss={n:"zz"}
function printName1(){
     console.log(this)
    console.log(this.n)
}