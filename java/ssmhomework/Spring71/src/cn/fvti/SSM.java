package cn.fvti;
import org.springframework.stereotype.Component;
@Component("ssm")
public class SSM implements Require{
    @Override
    public void study() {
        System.out.println("2.同学们在学习SSM框架应用开发");
    }
}
