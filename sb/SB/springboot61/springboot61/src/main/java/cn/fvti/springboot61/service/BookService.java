package cn.fvti.springboot61.service;

import cn.fvti.springboot61.dao.BookDao;
import cn.fvti.springboot61.pojo.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;
//在缓存中开启空间book，用于存放缓存的数据
@CacheConfig(cacheNames = "book")
@Service
public class BookService {
    @Autowired
    private BookDao bookDao;
    //对下面的方法进行缓存配置，将查询出来的结果保存到缓存的空间中，起名为id
    @Cacheable(key = "#id")
    public Book findById(Integer id){
        Optional<Book> optionalBook=bookDao.findById(id);
        if (optionalBook.isPresent()){
            return optionalBook.get();
        }return  null;
    }
    @CachePut(key="#book.id")
    public  Book insertBook (Book book){
        Book bookInsert =bookDao.save(book);
        return bookInsert;
    }
    @CachePut(key="#book.id")
    public  Book updateBook(Book book){
        bookDao.updateBook(book.getWriter(), book.getId());
        return book;
    }
    @CacheEvict(key = "#id")
    public int deletBook(Integer id){
        try{
            bookDao.deleteById(id);
        }catch (Exception e){
            return 0;
        }return 1;
    }
}
