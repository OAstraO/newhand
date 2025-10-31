package cn.fvti;

public class ManualEngine implements Engine {

    @Override
    public void fire() {
        System.out.println("1.手动发动机点火了");
    }
}
