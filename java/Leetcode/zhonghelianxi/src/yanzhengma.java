/*需求:
定义方法实现随机产生一个5位的验证码
验证码格式:长度为5
前四位是大写字母或者小写字母
最后一位是数字*/

/*方法:
在以后如果我们要在一堆没有什么规律的数据中随机抽取
可以先把这些数据放到数组当中
再随机抽取一个索引*/
public class yanzhengma {
    public static void main(String[] args) {
        //定义数组长度
        char[]c1=new char[52];
        for(int i=0;i< c1.length;i++){
            //根据ASCII表放入小写字母
            //a=97(26个英文字母，索引为25)
            if (i<=25){
                c1[i]=(char)(97+i);
            }else{//A=65
                c1[i]=(char)(65+i-26);
            }

            //遍历所放入的原数据
            System.out.print(i+" ");
        }
        System.out.println("----------");
        //遍历所放入的小写字母
        for(int i=0;i< c1.length;i++){
            System.out.print(c1[i]);
        }

    }
}
