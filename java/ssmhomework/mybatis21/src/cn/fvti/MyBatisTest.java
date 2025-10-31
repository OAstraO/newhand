package cn.fvti;

import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

public class MyBatisTest {
    @Test
    public void findStudent() throws Exception{
        //直接获取会话
        SqlSession sqlSession=MybatisUtils.getSession();
        //调用映射文件中的findStudent
        List<Student> studentList=sqlSession.selectList("findStudent");
        //因为返回值为多个学生对象，所以用集合List保存
        for(Student s:studentList)
            System.out.println(s);
        sqlSession.close();
    }
}
