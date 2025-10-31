public class lj {
    public static void main (String[]args){
//逻辑运算符包含三种：&&：与，并且;||:或，或者;!:非，表否定
        System.out.println(true&&true);
        System.out.println(true&&false);
        System.out.println(false&&false);
        //可知&&若含一个false则其结果为false
        System.out.println("_______________");
        System.out.println(true||true);
        System.out.println(true||false);
        System.out.println(false||false);
        //可知||若含一个true则其结果为true
        System.out.println("_______________");
        System.out.println(!true);
        System.out.println(!false);
        //可知！得到的是与之相反的结果

    }
}
