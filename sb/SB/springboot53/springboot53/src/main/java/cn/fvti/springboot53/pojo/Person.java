package cn.fvti.springboot53.pojo;


import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;

import java.util.List;

//将person类传递到redis中
@RedisHash("person")//与库中的person相映射
public class Person {
    @Id//主键
    private String id;
    @Indexed//在redis库中建index索引
    private String firstname;//姓
    @Indexed//在redis库中进行建index索引
    private String lastname;//名
    private Address address;//家庭住址
    private List<Family> familyList;//家庭成员

    public Person() {//构造方法：方法名与类名一样
        super();
    }

    public Person(String firstname, String lastname) {//两个参数的构造方法
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Family> getFamilyList() {
        return familyList;
    }

    public void setFamilyList(List<Family> familyList) {
        this.familyList = familyList;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id='" + id + '\'' +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", address=" + address +
                ", familyList=" + familyList +
                '}';
    }
}
