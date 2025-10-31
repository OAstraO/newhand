package com.company;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        ArrayList list=new ArrayList();
        list.add(new cat("lm"));
        list.add(new cat("tm"));
        list.add(new cat("dd"));
//        list.get(i)：获取当前索引 i 的对象。
//        (cat)：将获取的对象强制转换为 cat 类型，因为 ArrayList 存储的是一种通用的对象类型。
//        c.show()：调用 cat 类中名为 show 的方法，具体功能取决于 cat 类的实现。
        for(int i=0; i<list.size();i++){
            cat c=(cat)list.get(i);
            c.show();
        }
    }
}
class cat{
    private String name;
    public cat(String name){
        this.name=name;
    }
    public void show(){
        System.out.println(name);
    }

}