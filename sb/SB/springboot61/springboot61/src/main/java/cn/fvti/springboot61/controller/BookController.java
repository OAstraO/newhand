package cn.fvti.springboot61.controller;

import cn.fvti.springboot61.pojo.Book;
import cn.fvti.springboot61.service.BookService;
import cn.fvti.springboot61.service.BookService2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//声明为控制器，并且返回json数据
public class BookController {
    @Autowired//自动注入业务层
    private BookService2 bookService;
    @RequestMapping("/{id}")//定义一个Restful风格的接口
    public Book findById(@PathVariable("id")Integer id){
        Book book=bookService.findById(id);//调用业务层对象中刚定义的查询方法，得到查询结果
        return book;
    }
    @RequestMapping("/insert/{name}/{writer}")//定义一个Restful风格的接口
    public Book insertbook(Book book){
        return bookService.insertBook(book);
    }

    @RequestMapping("/update/{id}/{writer}")
    public Book updateBook(@PathVariable("id")Integer id,@PathVariable("writer")String writer){
        Book book=bookService.findById(id);
        book.setWriter(writer);
        return bookService.updateBook(book);
    }
    @RequestMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id")Integer id){
        int i=bookService.deleteBook(id);
        if (i>0){
            return "删除成功";
        }
        else {
            return "删除失败";

        }
    }//删掉返回成功or失败的消息，没有书了

}
