function Person(fn,ln,dob){
    this.fn=fn;
    this.ln=ln;
    this.dob=new Date(dob)
}
Person.prototype.getBirthYear=function(){
    return this.dob.getFullYear();
}
Person.prototype.getFullName=function(){
    return `%{this.fn} ${this.ln}`;
}
class Person{
    constructor(fn,ln,dob){

    }
}
const p1=new Person('John','Doe','4-3-1999')
console.log(p1)