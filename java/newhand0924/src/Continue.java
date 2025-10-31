public class Continue {
    public static void main(String[] args){
        //逢7必过
        //使用for循环遍历1-100的数
        for(int a=1;a<=100;a++){
            //判断数中是否含7（个位/十位）或是为7的倍数（对7取模余数为0）
            //逻辑运算符包含三种：&&：与，并且;||:或，或者;!:非，表否定
            if(a%10==7||a/10%10==7||a%7==0){
                continue;//跳过所有含7和7的倍数的数
            }System.out.println(a);
        }
        System.out.println("______________________________");

        //循环嵌套案例
       //按班级获取所有同学（3个班级，每班5个同学）
        //先用for循环遍历每个班级
        for(int m=1;m<=3;m++){
            for(int n=1;n<=5;n++){
                System.out.println("正在获取第" +m+"个班级的第" +n+"个同学");
            }
            System.out.println();
        }
        System.out.println("___________________________");
    }
}
