public class sjjg2 {
    public static void main(String[]args){
        //打印1-10
        for(int q=1;q<=10;q++){
            System.out.print(q+" ");
        }
        System.out.println();
        System.out.println("______________________________________");
        //打印10行1-10
        for(int w=1;w<=10;w++){
            for(int q=1;q<=10;q++){
                System.out.print(q+" ");
            }
            System.out.println();

        }
        System.out.println("______________________________________");
        //打印10个1
        //打印0-9
        for(int q=0;q<10;q++){
            System.out.print(1+" ");
        }
        System.out.println();
        System.out.println("______________________________________");
        //打印1-9各一行，每行10个
        for(int p=1;p<10;p++){
            for(int q=0;q<10;q++){
                System.out.print(p+" ");
            }
            System.out.println();
        }
        System.out.println("______________________________________");
        //打印10-99,每10个数一行
        for(int p=1;p<10;p++){
            for(int q=0;q<10;q++){
                System.out.print(Integer.toString(p)+Integer.toString(q)+" ");
            }
            //数字拼接最简单的方法
            // 1.用Integer.toString()进行转化
            // 2.a+“”+b
            // 3.用StringBuilder
            // 4.用String.format进行格式化
            System.out.println();
        }
        System.out.println("______________________________________");
        //99乘法表
        for (int i=1;i<=9;i++){
            for (int j=1;j<=i;j++){
                //用相应公式进行拼接
                System.out.print(j+"x"+i+"="+i*j+" ");
            }
            System.out.println();
            System.out.println("______________________________________");
        }
    }
}
