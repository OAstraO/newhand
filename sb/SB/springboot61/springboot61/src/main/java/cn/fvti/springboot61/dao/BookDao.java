package cn.fvti.springboot61.dao;

import cn.fvti.springboot61.pojo.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

//定义一个dao层的接口，它继承JpaRepository接口，该父类自带增删改查的方法
//两个参数：一个实体类，一个是主键的类型
public interface BookDao extends JpaRepository<Book,Integer> {
    @Transactional//事务管理
    @Modifying//更新
    @Query("update  book b set b.writer=?1 where b.id=?2")//给book起别名b。1表示第一个参数，给吧。writer赋值
    public int updateBook(String writer,Integer id);

}
