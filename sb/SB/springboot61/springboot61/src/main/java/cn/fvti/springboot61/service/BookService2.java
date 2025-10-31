package cn.fvti.springboot61.service;

import cn.fvti.springboot61.dao.BookDao;
import cn.fvti.springboot61.pojo.Book;
import org.aopalliance.intercept.Interceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class BookService2 {
    @Autowired
    private BookDao bookDao;
    @Autowired
    private RedisTemplate redisTemplate;//手工操作redis
    public Book findById(Integer id){
        Object object=redisTemplate.opsForValue().get("book_"+id);
        if(object !=null){
            return (Book) object;
        }else {
            Optional<Book> optionalBook=bookDao.findById(id);
            if(optionalBook.isPresent()){
                Book book=optionalBook.get();
                redisTemplate.opsForValue().set("book_"+id,book,1, TimeUnit.DAYS
                );
                return book;
            }else {//库中也无
                return null;
            }
        }
    }
    public Book insertBook(Book book){
        Book book1=bookDao.save(book);
        redisTemplate.opsForValue().set("book_"+book.getId(),book1);
        return book1;
    }
    public Book updateBook(Book book){
        int i=bookDao.updateBook(book.getWriter(),book.getId());
        redisTemplate.opsForValue().set("book_"+book.getId(),book);
        return book;
    }
    public int deleteBook(Integer id){
        try {
            bookDao.deleteById(id);
        }catch (Exception e){
            return 0;
        }
        redisTemplate.delete("book_"+id);
        return 1;
    }
}
