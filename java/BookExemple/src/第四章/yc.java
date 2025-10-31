package 第四章;
//4.7异常
// 4.7.1什么是异常
// 4.7.2try...catch和finally
// 4.7.3throws关键字
// 声明抛出异常的语法格式 修饰符 返回值类型 方法名(参数1,参数2......)throws 异常类1,异常类2......{//方法体}
// 4.7.4编译时异常与运行时异常
// 4.7.5自定义异常
public class yc {
    public static void main(String[] args) {
       /* //ArithmeticException算数异常，0不能被除
        //int result=divide(4,0);
        int result=divide(4,1);
        System.out.println(result);
        System.out.println("------------------------");
        //谁放在前面就执行谁
        // 4.7.2try...catch和finally（二者至少出现一个）异常捕获
        try {
            int result1=divide(4,0);
            System.out.println(result1);
           // printage(age);
        } catch (Exception b) {
            System.out.println("捕获的异常信息为："+b.getMessage());
        }
        System.out.println("程序继续向下执行。。。");
        System.out.println("---------");
        //用try catch finally
        try {
            int result2=divide(8,0);
            System.out.println(result2);
            // printage(age);
        } catch (Exception e) {
            System.out.println("捕获的异常信息为："+e.getMessage());
            return;
        }finally {
            System.out.println("进入finally代码块");
        }
        System.out.println("程序继续向下执行。");
        System.out.println("------------------------");*/

        // 4.7.3throws关键字对其进行捕获
        try {
            int r=divide(4,2);
            System.out.println(r);
        }catch (Exception e){
            e.printStackTrace();
        }
        //要定义一个try catch语句用于捕获异常
        int r1=divide(4,-2);
        System.out.println(r1);
    }
    public static int divide(int x,int y){
        // 4.7.5自定义异常
        /*if (y < 0) {
            throw new DivideByminusException("除数是负数");}*/
        //出现异常，要用throa关键字抛出自定义异常
        int result=x/y;
        return result;
    }



    // 4.7.3throws关键字
    public static int d(int x,int y) throws Exception{
        //必须对其进行捕获或声明以便抛出
        int r=x/y;
        return r;
    }


    // 4.7.5自定义异常
    public class DivideByminusException extends Exception{
        public DivideByminusException(){
            super();
        }
        public DivideByminusException (String message){
            super(message);
        }
    }
}
