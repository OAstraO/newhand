/*1）设计接口Phone代表传统手机，在接口中定义receiveMessages()和call()抽象方法。
        2）设计接口SmartPhone代表智能手机，在接口中定义faceTime()方法，并使用extends关键字继承Phone接口，使其具有Phone接口的所有功能。
        3）设计类MIPhone表示小米手机，类中定义useMIUI()方法，并实现SmartPhone接口的所有方法。
        4）编写测试类Example11，测试类中对MIPhone进行实例化，并访问小米手机具有的各种功能。*/
//设计接口Phone代表传统手机
interface Phone{
    //在接口中定义receiveMessages()和call()抽象方法。
    void receiveMessages();
    void call();
}
//设计接口SmartPhone代表智能手机,使用extends关键字继承Phone接口，使其具有Phone接口的所有功能。
interface SmartPhone extends Phone{
    //在接口中定义faceTime()方法
    void faceTime();
}
//设计类MIPhone表示小米手机，实现SmartPhone接口的所有方法。
class MIPhone implements SmartPhone{
    public void receiveMessages() {
        System.out.println("接收短息");
    }
    public void call() {
        System.out.println("语音通话");
    }
    public void faceTime() {
        System.out.println("视频通话");
    }
    //类中定义useMIUI()方法
    public void useMIUI() {
        System.out.println("使用MIUI");
    }
}
//编写测试类Example11，测试类中对MIPhone进行实例化，并访问小米手机具有的各种功能。
public class jkjc {
    public static void main(String[] args) {
        MIPhone miPhone = new MIPhone();
        miPhone.receiveMessages();
        miPhone.call();
        miPhone.faceTime();
        miPhone.useMIUI();
    }
}
