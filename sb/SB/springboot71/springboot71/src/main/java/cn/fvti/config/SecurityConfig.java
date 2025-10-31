package cn.fvti.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
//@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {//认证
    //@Bean//生成对象
    public UserDetailsService users(){
        BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
        UserDetails user= User.builder()
                .username("紧紧")
                .password(encoder.encode("123456"))
                .roles("common")
                .build();
        UserDetails user2=User.builder()
                .username("晨曦")
                .password(encoder.encode("654321"))
                .roles("common","vip")
                .build();
        return new InMemoryUserDetailsManager(user,user2);

    }@Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();

    }
    @Bean
    public UserDetailsManager users(@Autowired(required = false) DataSource dataSource) {
        BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
        String userSQL ="SELECT username,password, valid from t_customer where username = ?";
        String authoritySQL="SELECT c.username,a.authority FROM t_customer c,t_authority a,t_customer_authority ca where ca.customer_id=c.id and ca.authority_id=a.id and c.username=? ";
        JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
        users.setUsersByUsernameQuery(userSQL);
        users.setAuthoritiesByUsernameQuery(authoritySQL);
        return users;
    }
}
