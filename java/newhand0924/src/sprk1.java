import java.util.Scanner;
public class sprk1 {
    public static void main(String[] args) {
        //华为属性
        String xh = "华为";
        double size = 5.5;
        double price = 3688.88;
        String pz = "8 + 128g 全面刘海屏";
        //小米属性
        String xh1 = "小米";
        double size1 = 5.0;
        double price1 = 2988.88;
        String pz1 = "4 + 64g 全面屏";
        //打印
        System.out.println("品牌型号："+xh);
        System.out.println("尺寸:"+size);
        System.out.println("价格:"+price);
        System.out.println("配置:"+pz);
        System.out.println("请输入华为手机的库存:");
        Scanner sc1 = new Scanner(System.in);
        int kc = sc1.nextInt();
        double tp=kc*price;
        System.out.println("库存华为手机的总金额:"+ tp);

        System.out.println("品牌型号："+xh1);
        System.out.println("尺寸:"+size1);
        System.out.println("价格:"+price1);
        System.out.println("配置:"+pz1);
        System.out.println("请输入小米手机的库存:");
        Scanner sc2 = new Scanner(System.in);
        int kc1 = sc2.nextInt();
        double tp1=kc*price1;
        System.out.println("库存小米手机的总金额:"+ tp1);

        System.out.println("--------库存清单--------");
        System.out.println("品牌型号\t尺寸\t\t价格\t\t\t配置\t\t\t\t\t\t库存数量\t\t总价");
        System.out.println(xh+"\t\t"+size+"\t\t"+price+"\t\t"+pz+"\t\t"+kc+"\t\t\t"+tp);
        System.out.println(xh1+"\t\t"+size1+"\t\t"+price1+"\t\t"+pz1+"\t\t\t"+kc1+"\t\t\t"+tp1);

        System.out.println("------------------------");
        System.out.println("商品总库存:"+(kc+kc1));
        System.out.println("商品总金额:"+(tp+tp1)+"￥");
    }
}
