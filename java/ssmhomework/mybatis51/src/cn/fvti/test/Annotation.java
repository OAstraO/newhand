package cn.fvti.test;

import cn.fvti.mapper.TeacherMapper;
import cn.fvti.pojo.Teacher;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

public class Annotation {
    @Test
    public void findTeacher(){
        SqlSession session=MybatisUtils.getSession();
        TeacherMapper teacherMapper=session.getMapper(TeacherMapper.class);
        Teacher teacher=teacherMapper.findTeacherById(1);
        System.out.println(teacher);
        session.close();
    }
    @Test
    public void insertTeacher(){
        SqlSession session=MybatisUtils.getSession();
        TeacherMapper teacherMapper=session.getMapper(TeacherMapper.class);
        Teacher teacher=new Teacher();
        teacher.setName("X_T");
        teacher.setAge(30);
        teacher.setSex("女");
        teacher.setTeacher_id("20231204");
        int result=teacherMapper.addTeacher(teacher);
        session.commit();
        if(result>0)System.out.println("添加成功");
        else System.out.println("添加失败");
    }
    @Test
    public void updateTeacher(){
        SqlSession session=MybatisUtils.getSession();
        TeacherMapper teacherMapper=session.getMapper(TeacherMapper.class);
        Teacher teacher=new Teacher();
        teacher.setName("XT");
        teacher.setAge(29);
        teacher.setId(2);
        int result=teacherMapper.updateTeacher(teacher);
        session.commit();
        if(result>0)System.out.println("更新成功");
        else System.out.println("更新失败");
    }
    @Test
    public void deleteTeacher(){
        SqlSession session=MybatisUtils.getSession();
        TeacherMapper teacherMapper=session.getMapper(TeacherMapper.class);
        int result=teacherMapper.deleteTeacher(5);
        session.commit();
        if(result>0)System.out.println("删除成功");
        else System.out.println("删除失败");
    }
    @Test
    public void findteacherByIdAndName(){
        SqlSession session=MybatisUtils.getSession();
        TeacherMapper teacherMapper=session.getMapper(TeacherMapper.class);
        Teacher teacher=teacherMapper.findteacherByIdAndName(1,"张三");
        System.out.println(teacher);
        session.close();
    }
}
