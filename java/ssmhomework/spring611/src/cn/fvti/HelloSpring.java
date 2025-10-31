package cn.fvti;

public class HelloSpring {
    private String username;

    public void setUsername(String username) {
        //setter注入值
        this.username = username;
    }
    //方法
    public  void show(){
        System.out.println(username+"欢迎");
    }
}

