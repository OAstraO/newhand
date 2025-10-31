package five_api;
import java.util.StringJoiner;
//测试
public class Objectdemo1 {
    public static void main(String[] args) throws CloneNotSupportedException {
        //1.创建对象
        int[] data = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 0};
        User u1 = new User(1, "zs", "123qwer", "gir111", data);

        //2.克隆对象
        /* 细节：方法在底层会帮我们创建一个对象，并把原对象中的数据拷贝过去
        书写细节：1.重写Object中的clone方法
        2.让javabean类实现Cloneable接口
        3.创建原对象并调用clone */

        User u2 = (User) u1.clone();

        //验证Object中的克隆是深克隆还是浅克隆
        int[]arr= u1.getData();
        arr[0]=100;

        System.out.println(u1);
        System.out.println(u2);//若为 浅克隆 则u2也会 跟着改变，反之不会

    }
}
/*Cloneable
若一个接口里无抽象方法 → 标记性接口
若Cloneable表示 被实现 = 当前类的对象可以被克隆
没被实现 = 不可被克隆
*/
class User implements Cloneable{
    private int id;//游戏角色
    private String username;//用户名
    private String password;//密码
    private String path;//游戏图片
    private int[]data;//游戏进度

    /*基本数据类型：存储真实的值
     引用数据类型：存储的是另一个空间的地址值*/

    //无参构造
    public User(){}
    //含参构造
    public User(int id,String username,String password,String path,int[]data){
        this.id=id;
        this.username=username;
        this.password=password;
        this.path=path;
        this.data=data;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getPath() {
        return path;
    }

    public int[] getData() {
        return data;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setData(int[] data) {
        this.data = data;
    }

    public String toString(){
        return "角色编号："+id+"，用户名："+"，密码："+password+"，游戏图片："+path+"，进度："+arrToString();
    }
    //重写toStirng方法（Object类下默认打印地址值）

    public String arrToString(){
        StringJoiner sj=new StringJoiner("，" , "[","]");//用StringJoiner进行拼接
        for (int i=0;i<data.length;i++){
            sj.add(data[i]+"");
        }
        return sj.toString();
        //把数组变成字符串
    }

    //浅克隆 → 深克隆，重写User方法
    @Override
    protected Object clone() throws CloneNotSupportedException {
        //调用父类中的clone方法
        //即=让java帮我们克隆一个对象，并把克隆之后的对象返回出去
        //return super.clone();//浅克隆
        //先把被克隆对象中的数组获取出来
        int[]data=this.data;
        // 创建新的数组
        int[]newData=new int[data.length];
        // 拷贝数组中的数据
        for(int i=0;i<data.length;i++){
            newData[i]=data[i];
        }
        // 调用父类中的方法克隆对象
        User u=(User)super.clone();
        // 因为父类中的克隆方法是浅克隆，替换克隆出来对象中的数组地址值
        u.data=newData;
        return u;
    }
}
