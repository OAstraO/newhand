package cn.fvti;

public class car {
//    private Engine engine=new Engine();
//    private Tire tire=new Tire();
      private Engine engine;
       private Tire tire;
    //无参构造
    public car() {
        super();
    }
    //有参构造
    public car(Engine engine, Tire tire) {
        this.engine = engine;
        this.tire = tire;
    }
//构造特征：方法名和类名一样
    public Engine getEngine() {
        return engine;
    }

    public Tire getTire() {
        return tire;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void setTire(Tire tire) {
        this.tire = tire;
    }

    public void run(){
        engine.fire();
        tire.roll();
        System.out.println("3.汽车开动了");
    }

}
