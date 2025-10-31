package cn.fvti;
import org.springframework.stereotype.Component;
@Component("taiji")
public class Taiji implements Option{
    @Override
    public void play(){
        System.out.println("1.同学们在打太极");
    }
}
