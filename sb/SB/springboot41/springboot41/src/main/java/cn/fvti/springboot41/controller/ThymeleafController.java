package cn.fvti.springboot41.controller;

import cn.fvti.springboot41.pojo.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

//控制器
@Controller
public class ThymeleafController {
    //接口
    @RequestMapping("/first")
    //方法头
    public String tofirst(Model model){
        model.addAttribute("msg","第一个Thymeleaf页面");
        model.addAttribute("cj1","98");
        model.addAttribute("cj2","99");
        model.addAttribute("cj3","100");
        //方法体中进行跳转页面”first.html“
        return ("first.html");
    }
    @RequestMapping("/books")
    public String toBook(Model model){
        List<Book> bookList=new ArrayList<>();
        Book b1=new Book();
        b1.setId(6);
        b1.setName("西游记");
        b1.setAuthor("猪八戒");
        bookList.add(b1);
        model.addAttribute("books",bookList);

        Book b2=new Book();
        b2.setId(8);
        b2.setName("完美");
        b2.setAuthor("小猪");
        bookList.add(b2);
        model.addAttribute("books",bookList);

        Book b3=new Book();
        b3.setId(6);
        b3.setName("游记");
        b3.setAuthor("小八");
        bookList.add(b3);
        model.addAttribute("books",bookList);
        return "book.html";
    }
    @RequestMapping("/login")
    public String toLogin(Model model){
        model.addAttribute("msg1","版权所有：福州职业技术学院");
        model.addAttribute("currentYear", Calendar.getInstance().get(Calendar.YEAR));
        return "login.html";
    }
        @RequestMapping("/update")
        public String update(Book book){
            System.out.println(book+"绑定成功");
            return "update.html";
        }
        @RequestMapping("/update3/{id}/{name}/{author}")
        public String update3(Book book,Model model){
            System.out.println(book);
            //将要修改的书的信息保存到model中的update的变量中
            model.addAttribute("updatebook",book);
            return "update3.html";
        }
    }
