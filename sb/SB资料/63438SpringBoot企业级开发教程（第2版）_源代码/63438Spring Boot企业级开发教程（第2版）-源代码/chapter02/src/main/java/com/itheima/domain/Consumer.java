package com.itheima.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Component
@ConfigurationProperties(prefix = "consumer")
public class Consumer {
//   @Value("${consumer.username}")
    private String username;
//   @Value("${consumer.age}")
    private  int age;

//  @Value("#{'${consumer.hobby}'.split(',')}")
    private  String[] hobby;
//   @Value("${consumer.subject}")
    private List subject;
/*    @Value("#{${consumer.order}}")
    private Map order;*/


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String[] getHobby() {
        return hobby;
    }

    public void setHobby(String[] hobby) {
        this.hobby = hobby;
    }

    public List getSubject() {
        return subject;
    }

    public void setSubject(List subject) {
        this.subject = subject;
    }

/*    public Map getOrder() {
        return order;
    }

    public void setOrder(Map order) {
        this.order = order;
    }*/

/*    public Consumer(String username, int age, String[] hobby, List subject, HashMap order) {
        this.username = username;
        this.age = age;
        this.hobby = hobby;
        this.subject = subject;
        this.order = order;
    }*/
    @Override
    public String toString() {
        return "Consumer{" +
                "username='" + username + '\'' +
                ", age=" + age +
                ", hobby=" + Arrays.toString(hobby) +
                ", subject=" + subject +
                '}';
    }

/*    @Override
    public String toString() {
        return "Consumer{" +
                "username='" + username + '\'' +
                ", age=" + age +
                ", hobby=" + Arrays.toString(hobby) +
                ", subject=" + subject +
                ", order=" + order +
                '}';
    }*/
}
