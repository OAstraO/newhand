package 第五章;

import java.io.IOException;

//Runtime类可以获取当前Java虚拟机处理器的个数、空闲内存量、最大可用内存量和内存总量的信息
public class runtimedemo1 {
    public static void main(String[] args) throws IOException, InterruptedException {
        Runtime rt=Runtime.getRuntime();//获取
        System.out.println("处理器的个数： "+rt.availableProcessors());
        System.out.println("空闲内存量： "+rt.freeMemory()/1024/1024+"M");
        System.out.println("最大可用内存量: "+rt.maxMemory()/1024/1024+"M");
        System.out.println("内存总量: "+rt.totalMemory()/1024/1024+"M");
        //调用exec（）方法
        Process process=rt.exec("notepad.exe");//打开记事本
        Thread.sleep(3000);//程序休眠3s
        process.destroy();//杀掉进程
    }
}
