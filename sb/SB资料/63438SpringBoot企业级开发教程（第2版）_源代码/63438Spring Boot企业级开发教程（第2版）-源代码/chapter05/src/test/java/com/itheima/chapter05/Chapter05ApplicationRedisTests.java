package com.itheima.chapter05;

import com.itheima.chapter05.dao.UserRepository;
import com.itheima.chapter05.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.*;
import java.util.List;
import java.util.Map;
import java.util.Set;
@SpringBootTest
class Chapter05ApplicationRedisTests {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Test
    void saveTest() {
        User user = new User(1,"zhangsan");
        userRepository.save(user);
        User u = userRepository.findById(1).get();
        System.out.println(u);
    }
    @Test
    void stringTest() {
        //存入String数据
        stringRedisTemplate.boundValueOps("name").set("lisi");
        // 获取String数据
        String name = stringRedisTemplate.boundValueOps("name").get();
        System.out.println("name = " + name);
    }
    @Test
    void listTest() {
        //绑定映射List类型数据的Key
        BoundListOperations<String, String> hobby = stringRedisTemplate.boundListOps("hobby");
        //在绑定的键中添加值
        hobby.leftPush("swim");
        hobby.leftPush("travel");
        //获取绑定键中的值
        List<String> hbs = hobby.range(0, -1);
        System.out.println(hbs);
    }
    @Test
    void setTest() {
        //绑定映射Set类型数据的Key
        BoundSetOperations<String, String> subject = stringRedisTemplate.boundSetOps("subject");
        //添加元素
        subject.add("Chinese");
        subject.add("English");
        //获取
        Set<String> members = subject.members();
        System.out.println(members);
    }
    @Test
    void hashTest() {
        //绑定映射List类型数据的Key
        BoundHashOperations<String, Object, Object> role = stringRedisTemplate.boundHashOps("role");
        //添加元素
        role.put("admin","wangwu");
        role.put("user","zhaoliu");
        Map<Object, Object> entries = role.entries();
        System.out.println(entries);
    }
}