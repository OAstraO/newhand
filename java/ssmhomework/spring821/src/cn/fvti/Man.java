package cn.fvti;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("man")
public class Man {
    @Value("zxt")
    private String name;
    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void qq(){
        System.out.println(name+" chatting on qq");
    }
    public void vx(){
        System.out.println(name+" chatting on vx");
    }
}
