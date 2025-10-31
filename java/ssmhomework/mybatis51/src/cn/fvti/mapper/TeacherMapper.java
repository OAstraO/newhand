package cn.fvti.mapper;
//使用接口注释器
import cn.fvti.pojo.Teacher;
import org.apache.ibatis.annotations.*;

public interface TeacherMapper {
//    接口映射器，替换xml映射器
    @Select("select*from teacher where id=#{id}")
    Teacher findTeacherById(int id);
//    相当于 <select id="findTeacherById" result="Teacher" parameterType="Integer"/>
    @Insert("insert into teacher(name,age,sex,teacher_id) values(#{name},#{age},#{sex},#{teacher_id})")
    int addTeacher(Teacher teacher);
    @Update("update teacher set name=#{name},age=#{age} where id=#{id}")
    int updateTeacher(Teacher teacher);
    @Delete("delete from teacher where id=#{id}")
    int deleteTeacher(int id);
    @Select("select*from teacher where id=#{param01} and name=#{param02}")
    Teacher findteacherByIdAndName(@Param("param01")int id,@Param("param02")String name);

}
