public class DoWhileTest {
    public static void main(String[] args){
        int i=3;
        int averagehot=2000;
        int applehot=106;
        do{
            int sx=averagehot-applehot*i;
            System.out.println("吃掉"+i+"个苹果后，成年人每天能量的剩余量"+sx);
            i++;
        }while(i<=3);

    }
}
