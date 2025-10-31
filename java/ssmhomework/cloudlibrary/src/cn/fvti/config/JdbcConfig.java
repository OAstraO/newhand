//package cn.fvti.config;
//import com.alibaba.druid.pool.DruidDataSource;
//import javax.sql.DataSource;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.PropertySource;
//
//@PropertySource({"classpath:jdbc.properties"})
//public class JdbcConfig {
//    @Value("${jdbc.driverClassName}")
//    private String driver;
//    @Value("${jdbc.url}")
//    private String url;
//    @Value("${jdbc.username}")
//    private String userName;
//    @Value("${jdbc.password}")
//    private String password;
//
//    public JdbcConfig() {
//    }
//
//    @Bean({"dataSource"})
//    public DataSource getDataSource() {
//        DruidDataSource ds = new DruidDataSource();
//        ds.setDriverClassName(this.driver);
//        ds.setUrl(this.url);
//        ds.setUsername(this.userName);
//        ds.setPassword(this.password);
//        return ds;
//    }
//}
