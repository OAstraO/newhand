package com.itheima.chapter05;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.itheima.chapter05.dao.BookMapper;
import com.itheima.chapter05.entity.EBook;
import com.itheima.chapter05.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
@SpringBootTest
class Chapter05ApplicationMPTests {
    @Autowired
    private BookMapper bookMapper;
    @Autowired
    private BookService bookService;
    private  void booksInfo(){
        List<EBook> ebooks = bookMapper.selectList(null);
        for (EBook ebook : ebooks) {
            System.out.println(ebook);
        }
    }
    @Test
    void saveEBook() {
        EBook ebook=new EBook(null,"人间词话","王国维","四川文艺出版社","1");
        //新增图书信息
        bookMapper.insert(ebook);
        booksInfo();
    }

    @Test
    void findEBook() {
        QueryWrapper<EBook> wrapper = new QueryWrapper<>();
        wrapper.eq("status",1).like("name","词");
        //根据图书状态和图书名称查找对应的图书
        List<EBook> eBooks = bookMapper.selectList(wrapper);
        for (EBook ebook : eBooks) {
            System.out.println(ebook);
        }
    }
    @Test
    void editEBook() {
        System.out.println("--------图书修改前--------");
        booksInfo();
        EBook ebook = bookService.getById(4);
        ebook.setName("楚辞");
        ebook.setPress("中华书局");
        //根据图书编号修改图书
        bookService.updateById(ebook);
        System.out.println("--------图书修改后--------");
        booksInfo();
    }
    @Test
    void delEBook() {
        //根据图书编号删除图书信息
        bookService.removeById(4);
        booksInfo();
    }
}
