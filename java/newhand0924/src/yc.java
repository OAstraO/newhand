public class yc {
    public static void main(String[] args) throws Exception {
        //谁放在前面就执行谁
        try{
            int age = -7;
            printage(age);
        }catch (Exception b){
            System.out.println("又出现异常啦！");
        }


        try {
            int result = divide2(8, 0);
            System.out.println(result);
        } catch (Exception a) {
            System.out.println("不好意思，出现异常啦！");
            a.printStackTrace();
            //System.out.println(a.printStackTrace());
        }

    }

    public static int divide1(int x, int y) throws Exception {
        int result = x / y;
        return result;
    }

    public static int divide2(int x, int y) throws Exception {
        return divide1(x, y);
    }

    public static int printage(int age) throws Exception {
        if (age <0) {
            System.out.println("年龄出错啦！");
        }
        else {
            System.out.println("这个年龄为" + age );
        }
        return age;
    }
}