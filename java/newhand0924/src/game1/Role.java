package game1;
import java.util.Random;

//创建角色,定义名字和血量
//定义方法
public class Role {
    //属性
    private String name;
    private int blood;
    private char gender;
    private String face;

    //长相随机，定义数组
    String[]boyface={"风流俊雅","气宇轩昂","相貌英俊","五官端正","相貌平平","一塌糊涂","面目狰狞"};
    String[]girlface={"美奂绝伦","沉鱼落雁","亭亭玉立","五官端正","相貌平平","相貌简陋","惨不忍睹"};

    //attack攻击描述
    String[]attacks_desc={
            "%s使出一招[背心订],转到对方后面，一掌向%s背心拍去",
            "%s使出了一招[游龙],抓向%s",
            "%s大喝一声，锤向%s"
    };
    //受伤描述
    String[]injureds_desc={
            "结果%s退了半步，毫发无损",
            "结果给%s造成一处於伤",
            "结果一击命中,%s弯下腰",
            "结果%s痛苦地闷哼一声",
            "结果%s摇摇晃晃",
            "结果%s脸色惨白",
            "结果%s口吐鲜血",
            "结果%s倒了下去"
    };

    //构造方法
    //无参构造
    public Role() {
    }
    //含参构造
    public Role(String name, int blood,char gender) {
        this.name = name;
        this.blood = blood;
        this.gender=gender;

        //随机长相
        setFace(gender);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setblood(int blood) {
        this.blood = blood;
    }
    public char getGender(){
        return gender;
    }
    public void setGender(char gender){
        this.gender=gender;
    }
    public String getFace(){
        return  face;
    }
    public void setFace(char gender) {
        Random r = new Random();

//长相随机
        if (gender == '男') {
            int index = r.nextInt(boyface.length);
            this.face=boyface[index];
        } else if (gender == '女') {
            int index = r.nextInt(girlface.length);
            this.face=girlface[index];
        } else {
            this.face = "面目狰狞";
        }
    }

    //定义一个方法用于攻击别人
    public void attack(Role role) {

        Random r = new Random();
        int index=r.nextInt(attacks_desc.length);
        String KungFu=attacks_desc[index];

        //输出一个攻击效果
        System.out.printf(KungFu,this.getName(),role.getName());
        System.out.println();

        //造成伤害在1-20之间
        int hurt = r.nextInt(20) + 1;

        //挨揍人的剩余血量
        int remainBoold=role.getBlood()-hurt;

        //对剩余血量做一个验证，如果为负数了，就修改为0
        remainBoold=remainBoold<0?0:remainBoold;

        //修改一下挨揍的人的血量
        role.setblood(remainBoold);

        //受伤情况
        if(remainBoold>90){
            System.out.printf(injureds_desc[0],role.getName());
        }else if(remainBoold>80&&remainBoold<=90){
            System.out.printf(injureds_desc[1],role.getName());
        }else if(remainBoold>70&&remainBoold<=80){
            System.out.printf(injureds_desc[2],role.getName());
        }else if(remainBoold>60&&remainBoold<=70){
            System.out.printf(injureds_desc[3],role.getName());
        }
        else if(remainBoold>40&&remainBoold<=60){
            System.out.printf(injureds_desc[4],role.getName());
        } else if(remainBoold>20&&remainBoold<=40){
            System.out.printf(injureds_desc[5],role.getName());
        }
        else if(remainBoold>10&&remainBoold<=20){
            System.out.printf(injureds_desc[6],role.getName());
        } else {
            System.out.printf(injureds_desc[7],role.getName());
        }
        System.out.println();

        //this表示方法的调用者
        System.out.println(this.getName()+"举起拳头打了"+role.getName()+"一下，"
                +"造成了"+hurt+"点伤害，"+role.getName()+"还剩下了"+remainBoold+"点血");

    }
    public void showRoleInfo(){
        System.out.print("姓名为："+getName());
        System.out.print("血量为："+getBlood());
        System.out.print("性别为："+getGender());
        System.out.print("长相为："+getFace());

    }
}


//测试
class test{
    public static void main(String[] args) {
        //创建角色
        Role r1=new Role("A",100,'女');
        Role r2=new Role("B",100,'男');
        //展示角色
        r1.showRoleInfo();
        System.out.println();
        r2.showRoleInfo();
        System.out.println();
        System.out.println("--------------");
        //开始格斗，回合制游戏
        while(true){
            //r1开始攻击r2
            r1.attack(r2);
            //判断r2的剩余血量
            if(r2.getBlood()==0){
                System.out.println(r1.getName()+"ko了"+r2.getName());
                break;
            }
            //r2开始攻击r1
            r2.attack(r1);
            //判断r1的剩余血量
            if(r1.getBlood()==0){
                System.out.println(r2.getName()+"ko了"+r1.getName());
                break;
            }
        }

    }
}
