//3、业务逻辑层，书籍实现类
package cn.fvti.service;

import cn.fvti.dao.BookDao;
import cn.fvti.entity.PageResult;
import cn.fvti.pojo.Book;
import cn.fvti.pojo.Record;
import cn.fvti.pojo.User;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;


//生成业务层对象，注入BookController的bean对象
@Service
@Transactional
public class BookServiceImpl implements BookService{
    @Autowired
    private BookDao bookDao;
    @Override
    public PageResult selectNewBooks(Integer pageNum, Integer pageSize) {
        System.out.println("测试语句，业务层接收到主页的查询新书请求");
        PageHelper.startPage(pageNum,pageSize);
        Page<Book> page=bookDao.selectNewBooks();
        return new PageResult(page.getTotal(),page.getResult());
    }

    @Override
     //根据id查询图书信息
    public Book findById(String id){
        System.out.println(id+"测试语句，要查询的图书id已经传到业务层");
        return bookDao.findById(id);
    }


     //借阅图书
    public Integer borrowBook(Book book) {
        //根据id查询出需要借阅的完整图书信息
        //book.getId()+"": 这部分代码表示将book对象的getId()方法返回的结果转换成了字符串。
        //通过调用+""，将ID转换为字符串，以便它可以被findById方法接受。
        Book b = this.findById(book.getId()+"");
        //DateFormat: 这是一个Java类，用于解析和格式化日期。
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        //设置当天为借阅时间
        book.setBorrowTime(dateFormat.format(new Date()));
        //设置所借阅的图书状态为借阅中
        book.setStatus("1");
        //将图书的价格设置在book对象中
        book.setPrice(b.getPrice());
        //将图书的上架设置在book对象中
        book.setUploadTime(b.getUploadTime());
        System.out.println(book+"测试语句，借阅的图书信息");
        return bookDao.editBook(book);
    }

    @Override
    public PageResult search(Book book, Integer pageNum, Integer pageSize) {
         //设置分页
        PageHelper.startPage(pageNum, pageSize);
        Page<Book> page=bookDao.searchBooks(book);
        return new PageResult(page.getTotal(),page.getResult());
    }
    //新增图书
    public Integer addBook(Book book) {
        DateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        book.setUploadTime(dateFormat.format(new Date()));
        return bookDao.addBook(book);
    }
    //编辑图书
    @Override
    public Integer editBook(Book book) {
        return bookDao.editBook(book);
    }
//查询用户当前借阅的图书
    @Override
    public PageResult searchBorrowed(Book book, User user, Integer pageNum, Integer pageSize){
         //分页
        PageHelper.startPage(pageNum,pageSize);
        Page<Book>page;
         //将当前用户放入查询中
        book.setBorrower(user.getName());
         //管理员
        if("ADMIN".equals(user.getRole())){
            page=bookDao.selectBorrowed(book);
            //普通用户
        }else{
            page=bookDao.selectMyBorrowed(book);
        }return new PageResult(page.getTotal(),page.getResult());
    }
    //归还图书
    @Override
    public boolean returnBook(String id,User user){
        //根据图书 id 查询出图书的完整信息
        Book book=this.findById(id);
        ///再次核验当前登录人员和图书借阅者是不是同一个人
        boolean rb=book.getBorrower().equals(user.getName());
        //如果是同一个人，允许归还
        if(rb){
            //将图书借阅状态修改为归还中
            book.setStatus("2");
            bookDao.editBook(book);
        }return rb;
    }
    @Autowired
    //注入RecordService对象
    private RecordService recordService;
    //归还确认
    @Override
    public Integer returnConfirm(String id){
        //根据图书 id 查询出图书的完整信息
        Book book=this.findById(id);
        //根据归还确认的图书信息，设置借阅记录
        Record record=this.setRecord(book);
        book.setStatus("0");
        book.setBorrower("");
        book.setBorrowTime("");
        book.setReturnTime("");
        Integer count=bookDao.editBook(book);
        //如果归还确认成功就新增借阅记录
        if(count==1){
            return  recordService.addRecord(record);
        }return 0;
//        return bookDao.editBook(book);
    }
    // 根据图书信息设置借阅记录的信息
    private  Record setRecord(Book book){
        Record record=new Record();
        record.setBookname(book.getName());
        record.setBookisbn(book.getIsbn());
        record.setBorrower(book.getBorrower());
        record.setBorrowTime(book.getBorrowTime());
        DateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        record.setRemandTime(dateFormat.format((new Date())));
        return  record;
    }
}
