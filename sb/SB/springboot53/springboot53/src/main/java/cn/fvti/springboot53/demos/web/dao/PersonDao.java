package cn.fvti.springboot53.demos.web.dao;

import cn.fvti.springboot53.pojo.Person;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

//dao层接口继承CrudRepository，其自带增删改查的方法
public interface PersonDao extends CrudRepository<Person,String> {//注入两个参数，实体类的名字与主键的类型
    List<Person>findByAddress_City(String city);
    List<Person>findByFamilyList_username(String username);
    List<Person>findByFirstnameAndLastname(String firstname,String lastname);
}
