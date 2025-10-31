package cn.fvti;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public class UserTest {
    @Test
    public void userFindBiIdTest(){
        String resources="mybatis-config.xml";
        Reader reader=null;
        try {
            reader= Resources.getResourceAsReader(resources);
        }catch (IOException e){
            e.printStackTrace();
        }
//        SqlSessionFactory sqlMapper=new SqlSessionFactoryBuilder().build(reader);
        SqlSessionFactory sqlMapper = new SqlSessionFactoryBuilder().build(reader);
        SqlSession session=sqlMapper.openSession();
        User user=session.selectOne("findById",1);
        System.out.println(user.getUname());
        session.close();
    }
@Test //打上一个注解，左边就会多出一个绿色的三角形，表示可以运行
public  void  addUser() throws  Exception{
    InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");//读取mybatis的核心配置文件
    SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);//生成一个会话工厂
    SqlSession sqlSession=sqlSessionFactory.openSession();//得到java与数据库的会话
    User user=new User();//生成一个顾客对象，用来存放准备添加的数据
    user.setUname("zxt");
    user.setUage(19);
    user.setUid(3);
    int rows=sqlSession.insert("addUser",user);//第一个参数就是映射文件CustomerMapper.xml中的动作名，第二个参数是第37行要添加的数据。 返回值0或1 -->
    sqlSession.commit();
    if (rows>0) System.out.println("添加成功");
    else System.out.println("添加失败");
    sqlSession.close();
}

    @Test //打上一个注解，左边就会多出一个绿色的三角形，表示可以运行
    public  void  updateCustomer() throws  Exception{
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");//读取mybatis的核心配置文件
        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);//生成一个会话工厂
        SqlSession sqlSession=sqlSessionFactory.openSession();//得到java与数据库的会话
        User user=new User();//生成一个顾客对象，用来存放准备添加的数据
        user.setUid(3);
        user.setUname("X_T");
        user.setUage(18);
        int rows=sqlSession.update("updateUsers",user);//第一个参数就是映射文件CustomerMapper.xml中的动作名，第二个参数是第37行要添加的数据。 返回值0或1 -->
        sqlSession.commit();
        if (rows>0) System.out.println("更新成功");
        else System.out.println("更新失败");
        sqlSession.close();
    }
    @Test //打上一个注解，左边就会多出一个绿色的三角形，表示可以运行
    public  void  deleteUser() throws  Exception{
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");//读取mybatis的核心配置文件
        SqlSessionFactory sqlSessionFactory=new SqlSessionFactoryBuilder().build(inputStream);//生成一个会话工厂
        SqlSession sqlSession=sqlSessionFactory.openSession();//得到java与数据库的会话
        int rows=sqlSession.delete("deleteUsers",1);//会话调用delete方法，参数第一个是映射文件中删除的动作名
        sqlSession.commit();
        if (rows>0) System.out.println("删除成功");
        else System.out.println("删除失败");
        sqlSession.close();

    }
}
