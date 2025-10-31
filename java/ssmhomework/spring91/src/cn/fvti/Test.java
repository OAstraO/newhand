package cn.fvti;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Iterator;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        ApplicationContext applicationContext=new ClassPathXmlApplicationContext("spring-config.xml");
//        建完表要注释，避免反复建表
//        JdbcTemplate jdbcTemplate=(JdbcTemplate) applicationContext.getBean("jdbcTemplate");
//        jdbcTemplate.execute("create table account(id int primary key auto_increment,username varchar(50),balance double)");
//        System.out.println("账号表account创建成功");


/*        AccountDao accountDao=(AccountDao) applicationContext.getBean("accountDao");
//        准备一个账号，用来添加到数据库
        Account account=new Account();
//        要把xxx添加到数据库中
        account.setUsername("zxt");
//        银行开户100w
        account.setBalance(1000000.00);
        int num=accountDao.addAccount(account);
        if(num>0) System.out.println("成功添加到表中，共"+num+"行");
        else System.out.println("添加数据失败");*/

//        ————————————————下面是修改的语句——————————————————————
        /*AccountDao accountDao=(AccountDao) applicationContext.getBean("accountDao");
        Account account=new Account();
        account.setId(7);
        account.setUsername("xxx");
        account.setBalance(1000666.90);
        int num=accountDao.updateAccount(account);
        if(num>0)System.out.println("成功更新表中数据，共"+num+"行");
        else System.out.println("更新数据失败");*/
        //        ————————————————下面是修改的语句——————————————————————
        /*AccountDao accountDao = (AccountDao)applicationContext.getBean("accountDao");
        int num = accountDao.deleteAccount(2);
        if (num > 0)  System.out.println("成功删除表中数据，共" + num + "行");
         else  System.out.println("删除数据失败");*/
        //        ————————————————下面是修改的语句——————————————————————
        /*AccountDao accountDao = (AccountDao)applicationContext.getBean("accountDao");
        Account account = accountDao.findAccountById(3);
        System.out.println(account);*/
        //        ————————————————下面是修改的语句——————————————————————
//        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
       /*AccountDao accountDao = (AccountDao)applicationContext.getBean("accountDao");
        List<Account> accountList = accountDao.findAllAccount();
        for(Account a:accountList)System.out.println(a);*/

        AccountDao accountDao = (AccountDao)applicationContext.getBean("accountDao");
        accountDao.transfer("xxx","zxt",666.0);
        System.out.println("转账成功");

        }
    }
