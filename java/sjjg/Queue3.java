// 实现环形队列数据的存入和取出
// 环形队列数据的存入和取出
//1、代码分析
//2、修改代码：分别统计入队、出队的总次数。
// ===================================================
import java.io.*;
//引入 Java 的 I/O 类库，用于处理输入输出操作。
public class Queue3 {
    public static int front=-1,rear=-1,val;
//    定义静态整数类型变量 front，rear，val，分别用于表示队列的前端、后端和存储用户输入的值。
    public static int queue[] =new int[5];
//    定义一个长度为 5 的整型数组 queue，用于存储队列元素。
    public static int enqueueCount=0;//统计入队次数
    public static int dequeueCount=0;//统计出队次数
    public static void main(String args[]) throws IOException {
        String strM;
//        声明一个字符串类型变量 strM 用于存储用户输入的字符串
        BufferedReader keyin=new BufferedReader(new InputStreamReader(System.in));
//        创建一个用于读取用户输入的 BufferedReader 对象
        while(rear<5&&val!=-1) {
            System.out.print("请输入存入队列的值，要取出值请输入0。(结束输入-1)：");
            strM=keyin.readLine();
            val=Integer.parseInt(strM);
//            将输入的字符串转换为整数并赋值给 val 变量
            if(val==0) {
                if(front==rear) {
                    System.out.print("[队列已经空了]\n");
                    break;
                }
                front++;
//                前端指针向后移动一位
                if (front==5)
                    front=0;
//                如果前端指针到达队列末尾，则将其置为队列开头
                System.out.print("取出队列值["+queue[front]+"]\n");
                queue[front]=0;
//                清零取出的队列值
                dequeueCount++;//出队次数增加
            }
            else if(val!=-1&&rear<5) {
                if(rear+1==front||rear==4&&front<=0) {
                    System.out.print("[队列已经满了]\n");
                    break;
                }
                rear++;
                if(rear==5)
                    rear=0;
//                如果后端指针到达队列末尾，则将其置为队列开头

                queue[rear]=val;
//                存入用户输入的值到队列中
                enqueueCount++;//入队次数增加
            }
        }
        System.out.print("\n队列剩余数据：\n");
        if (front==rear)
            System.out.print("队列已空!!\n");
        else {
            while(front!=rear) {
                front++;
                if (front==5)
                    front=0;
                System.out.print("["+queue[front]+"]");
                //queue[front]=0;1
            }
        }
        // 输出入队出队次数
        System.out.print("\n入队次数: " + enqueueCount + "\n");
        System.out.print("出队次数: " + dequeueCount + "\n");
        System.out.print("\n");
    }
}
