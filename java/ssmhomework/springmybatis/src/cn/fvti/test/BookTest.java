package cn.fvti.test;
import cn.fvti.mapper.BookMapper;
import org.junit.Test;
import cn.fvti.pojo.Book;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BookTest {
    //    @Test
//    public void findBookById(){
//        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
//        BookMapper bookMapper=(BookMapper) applicationContext.getBean("mapperFactoryBean");
//        Book book=bookMapper.findBookById(3);
//        System.out.println(book);
//    }
    @Test
    public void FindBookByID2() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("spring-config.xml");
        BookMapper bookMapper = (BookMapper) applicationContext.getBean("bookMapper");
        Book book = bookMapper.findBookById(1);
        System.out.println(book);
    }
}
