package cn.fvti;

import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component("course")
//相当于<bean id="course" class="cn.fvti.Course"/>
public class Course {
    @Resource(name = "taiji")
    //相当于<property name="op" ref="taiji"/>
    private Option op;
    @Resource(name = "ssm")
    //相当于<property name="re" ref="ssm"/>
    private Require re;
    public void select(){
        op.play();
        re.study();
        System.out.println("3.同学们选修了两门课，一门选修课，一门必修课");
    }
}
