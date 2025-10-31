package cn.fvti.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;

@Repository
public class CreateUser {
    @Autowired(required = false)
    private DataSource dataSource;
    public String insertUserTodb(UserDetails user){
        JdbcUserDetailsManager users=new JdbcUserDetailsManager(dataSource);
        users.setCreateUserSql("insert into t_customer(username,password,valid)values(?,?,?)");
        users.setCreateAuthoritySql("insert into t_customer_authority(customer_id,authority_id) values("+
                "(select id from t_customer where username=?),(select id from t_authority where authority=?))");
        try{
            users.createUser(user);
        }catch (Exception e){
            return "添加出错";
        }return "添加成功";
    }
}
