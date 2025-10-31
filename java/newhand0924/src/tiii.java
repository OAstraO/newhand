public class tiii {
    public static void main(String[] args) {
        for(int i=1,s=0;i<=4;i++){
            if(i%3==0){
                return;
            }s+=i;
            System.out.println(s);
        }
        System.out.println("------------");
        int t=0;
        for(int o=0;o<=10;o++)
            o+=2;
        System.out.println(t);
    }
}
