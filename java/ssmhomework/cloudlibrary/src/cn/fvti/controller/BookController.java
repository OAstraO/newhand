package cn.fvti.controller;
import cn.fvti.entity.PageResult;
import cn.fvti.entity.Result;
import cn.fvti.pojo.Book;
import cn.fvti.pojo.User;
import cn.fvti.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
//4、Web表现层，书籍控制类

//1.是一个控制器
@Controller
@RequestMapping("/book")
public class BookController {
    //注入BookService对象
    @Autowired
    private BookService bookService;
    //查询最新上架的图书
    @RequestMapping("/selectNewbooks")
    public ModelAndView selectNewbooks(){
        System.out.println("测试语句，主页的请求发送到了控制器");
        //第一页
        int pageNum=1;
        //每页显示五条
        int pageSize=5;
        //PageResult 通常是一个自定义的类，用于封装分页查询后的结果
        //这行代码调用了 bookService 对象的 selectNewBooks 方法，并传入了 pageNum（通常表示页码）和 pageSize（通常表示每页显示的记录数量）这两个参数。
        // bookService 服务层（在分层架构中，处于业务逻辑处理的层级）的对象，用于封装和处理与图书相关的业务逻辑操作，
        // 比如从数据库中查询图书信息等。selectNewBooks 用于查询新的图书信息，返回的结果被赋值给了 PageResult 类型的变量 pageResult。
        PageResult pageResult= bookService.selectNewBooks(pageNum,pageSize);
        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("books_new");
        modelAndView.addObject("pageResult",pageResult);
        return modelAndView;
    }
        //根据id找书
   @ResponseBody
   @RequestMapping("/findById")
    public Result<Book> findById(String id){
//        System.out.println("测试，查看借阅书时是否绑定到控制器层");
        try{
            Book book=bookService.findById(id);
            if(book==null){
                return new Result(false,"查询图书失败");
            }
            return new Result(true,"查询图书成功",book);
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false,"查询图书失败");
        }
//        return  null;

    }
    @ResponseBody
    @RequestMapping("/borrowBook")
    public Result borrowBook(Book book, HttpSession session){
        String pname=((User)session.getAttribute("USER_SESSION")).getName();
        book.setBorrower(pname);
//        System.out.println(pname+"测试语句，借阅人");
//        return null;
        try{
            Integer count=bookService.borrowBook(book);
            if(count != 1){
                return new Result(false,"借阅图书失败");
            }
            return new Result(true,"借阅图书成功，请到行政中心领书");
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false,"借阅图书失败");
        }
    }
    @RequestMapping("/search")
    public ModelAndView search(Book book, Integer pageNum, Integer pageSize, HttpServletRequest request){
        if(pageNum == null){
            pageNum=1;
        }
        if (pageSize == null){
            pageSize=10;
        }
        PageResult pageResult= bookService.search(book,pageNum,pageSize);
        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("books");
        modelAndView.addObject("pageResult",pageResult);
        modelAndView.addObject("search",book);
        modelAndView.addObject("pageNum",pageNum);
        modelAndView.addObject("gourl",request.getRequestURI());
        return modelAndView;
    }

    //    新增图书
    @ResponseBody
    @RequestMapping("/addBook")
    public Result addBook(Book book){
        try{
            Integer count=bookService.addBook(book);
            if(count != 1){
                return new Result(false,"新增图书失败");
            }
            return new Result(true,"新增图书成功");
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false,"新增图书失败");
        }
    }

    //    编辑图书
    @ResponseBody
    @RequestMapping("/editBook")
    public Result editBook(Book book){
        try{
            Integer count=bookService.editBook(book);
            if(count != 1){
                return new Result(false," 编辑图书失败");
            }
            return new Result(true," 编辑图书成功");
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false," 编辑图书失败");
        }
    }
//查询
    @RequestMapping("/searchBorrowed")
    public ModelAndView searchBorrowed(Book book,Integer pageNum, Integer pageSize,HttpServletRequest request){
        if(pageNum == null){
            pageNum=1;
        }
        if (pageSize == null){
            pageSize=10;
        }
//        获取当前用户
        User user=(User) request.getSession().getAttribute("USER_SESSION");
        PageResult pageResult=bookService.searchBorrowed(book,user,pageNum,pageSize);
        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("book_borrowed");
        modelAndView.addObject("pageResult",pageResult);
        modelAndView.addObject("search",book);
        modelAndView.addObject("pageNum",pageNum);
        modelAndView.addObject("gourl",request.getRequestURI());
        return modelAndView;
    }
//    还书
    @ResponseBody
    @RequestMapping("/returnBook")
    public Result returnBook(String id,HttpSession session){
        //获取当前登录的用户信息
        User user =(User) session.getAttribute("USER_SESSION");
        try{
            boolean flag=bookService.returnBook(id,user);
            if(!flag){
                return new Result(false,"  还书失败！");
            }
            return new Result(true,"  还书成功,请到行政中心还书！");
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false,"  还书失败!");
        }
    }
    @ResponseBody
    @RequestMapping("/returnConfirm")
    public Result returnConfirm(String id){
        try{
            Integer count=bookService.returnConfirm(id);
            if(count!=1){
                return new Result(false,"  确认失败！");
            }
            return new Result(true,"  确认成功！");
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false,"  确认失败!");
        }
    }
}
