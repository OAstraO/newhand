package cn.fvti;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;
import java.io.InputStream;
import java.util.List;

public class MyBatisTest {
    @Test//表示可以运行，补语main
    public  void findCustomerById()throws Exception{
        //读取核心配置文件
        InputStream inputStream= Resources.getResourceAsStream("mybatis-config.xml");
        //生成一个会话
//        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);
        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);
        //得到 java与数据库的会话
        SqlSession sqlSession= sqlSessionFactory.openSession();
        //调用映射文件中定义好的查询动作，传递参数
        Customer customer=sqlSession.selectOne("findCustomerById",2);
        System.out.println(customer);
        sqlSession.close();
    }
    @Test//表示可以运行，补语main
    public  void findCustomerByName()throws Exception{
        //读取核心配置文件
        InputStream inputStream= Resources.getResourceAsStream("mybatis-config.xml");
        //生成一个会话
//        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);
        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);
        //得到 java与数据库的会话
        SqlSession sqlSession= sqlSessionFactory.openSession();
        //调用映射文件中定义好的查询动作，传递参数
        List<Customer> customers=sqlSession.selectList("findCustomerByName","j");
        for(Customer customer:customers)
            System.out.println(customer);
        sqlSession.close();//关闭会话
    }
    @Test//表示可以运行，补语main
    public  void addCustomer()throws Exception {
        //读取核心配置文件
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
        //生成一个会话
//        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //得到 java与数据库的会话
        SqlSession sqlSession = sqlSessionFactory.openSession();
        Customer customer=new Customer();
        customer.setUsername("YJ");
        customer.setJob("主席");
        customer.setPhone("19911991199");
        int rows=sqlSession.insert("addCustomer",customer);
        sqlSession.commit();
        if(rows>0) System.out.println("添加成功");
        else System.out.println("添加失败");
        sqlSession.close();
    }
    @Test//表示可以运行，补语main
    public  void updateCustomer()throws Exception {
        //读取核心配置文件
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
        //生成一个会话
//        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //得到 java与数据库的会话
        SqlSession sqlSession = sqlSessionFactory.openSession();
        Customer customer=new Customer();
        customer.setId(3);
        customer.setUsername("jq");
        customer.setJob("部长");
        customer.setPhone("19911991200");
        int rows=sqlSession.update("updateCustomer",customer);
        sqlSession.commit();
        if(rows>0) System.out.println("更新成功");
        else System.out.println("更新失败");
        sqlSession.close();//关闭
    }
    @Test//表示可以运行，补语main
    public  void deleteCustomer()throws Exception {
        //读取核心配置文件
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
        //生成一个会话
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //得到 java与数据库的会话
        SqlSession sqlSession = sqlSessionFactory.openSession();
        int rows=sqlSession.delete("deleteCustomer",2);
        sqlSession.commit();
        if(rows>0) System.out.println("删除成功");
        else System.out.println("删除失败");
        sqlSession.close();//关闭
    }
    @Test
    public void findCustomer() throws Exception{
        //读取核心配置文件
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
        //生成一个会话
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //得到 java与数据库的会话
        SqlSession sqlSession = sqlSessionFactory.openSession();
       // List<Customer> customersList=sqlSession.selectList("findCustomerByNameAndJob");
        Customer customer=new Customer();
        customer.setUsername("张三");
        customer.setJob("工人");
        List<Customer> customersList=sqlSession.selectList("findCustomerByNameAndJob2",customer);

        for(Customer c:customersList) System.out.println(c);
        sqlSession.close();
    }
}
