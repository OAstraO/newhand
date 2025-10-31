package cn.fvti.springboot53.demos.web.controller;

import cn.fvti.springboot53.demos.web.dao.PersonDao;
import cn.fvti.springboot53.pojo.Address;
import cn.fvti.springboot53.pojo.Family;
import cn.fvti.springboot53.pojo.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController//控制器，返回json数据
public class PersonController {
    @Autowired//自动注入
    private PersonDao personDao;
    @RequestMapping ("/save")
    public Person save(){
        Person person1=new Person("曹","孟德");
        Person person2=new Person("刘","玄德");
        Address address=new Address("安徽","中国");
        person1.setAddress(address);//设置曹操的地址
        List<Family>familyList=new ArrayList<>();
        Family dad=new Family("父亲","曹嵩");
        Family mom=new Family("母亲","邹氏");
        familyList.add(dad);
        familyList.add(mom);
        person1.setFamilyList(familyList);//设置曹操的父母亲
        Person save1=personDao.save(person1);//将曹操这个对象person1映射到redis库中
        Person save2=personDao.save(person2);//将刘备这个对象person2保存到redis中
        System.out.println(save1);
        System.out.println(save2);
        return save1;
    }
    @RequestMapping("findAll")
    public Iterable<Person> findAll(){
        return personDao.findAll();//调用dao层自带的方法
    }
    @RequestMapping("findByCity")
    public List<Person> findByCity(){
        return personDao.findByAddress_City("安徽");//调用dao层自带的方法
    }
    @RequestMapping("findByUserName")
    public List<Person> findByUserName(){
        return personDao.findByFamilyList_username("邹氏");//调用dao层自带的方法
    }
    @RequestMapping("findByFirstnameAndLastname")
    public List<Person> findByFirstnameAndLastname(String firstname,String lastname){
        return personDao.findByFirstnameAndLastname(firstname,lastname);//调用dao层自带的方法
    }
    @RequestMapping("update")
    public Person update(){
        Person person=personDao.findByFirstnameAndLastname("刘","玄德").get(0);//可能有重复，选第一个
        person.setAddress(new Address("河北","中国"));
        List<Family>familyList=new ArrayList<>();//生成家庭成员集合
        familyList.add(new Family("哥哥","刘大呗"));
        familyList.add(new Family("弟弟","刘小呗"));
        person.setFamilyList(familyList);//给刘备设置家庭成员
        Person personUpdate=personDao.save(person);
        return personUpdate;
    }
    @RequestMapping("delete")
    public String delete(String firstname,String lastname){
        try{
            Person person=personDao.findByFirstnameAndLastname(firstname,lastname).get(0);//根据姓名查找，删除第一个
            personDao.delete(person);
        }catch (Exception e) {
            return "删除失败";
        }return "删除成功";
    }

}
