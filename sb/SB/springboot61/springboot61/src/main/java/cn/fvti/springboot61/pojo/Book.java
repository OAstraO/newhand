package cn.fvti.springboot61.pojo;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.io.Serializable;

@Entity(name = "book")//与库中表book映射
//将缓存对象序列化
public class Book implements Serializable {//实体类
    @Id//主键
    @GeneratedValue(strategy = GenerationType.IDENTITY)//自动生成，括号中指明 生成策略，mysql用的IDENTITY
    private Integer id;//属性名与表中的列名一样，类型也一样
    private String name;
    private String writer;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWriter() {
        return writer;
    }

    public void setWriter(String writer) {
        this.writer = writer;
    }
}
