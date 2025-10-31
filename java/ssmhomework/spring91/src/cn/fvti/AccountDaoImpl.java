package cn.fvti;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class AccountDaoImpl implements AccountDao{
    private JdbcTemplate jdbcTemplate;
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }
    @Override
    public int addAccount(Account account) {
        int num=jdbcTemplate.update("insert into account(username,balance)values (?,?)",
                new Object[]{account.getUsername(),account.getBalance()});
//        注意不要漏掉返回值，其表明添加了几行
        return num;
    }

    @Override
    public int updateAccount(Account account) {
//        有几个？就有几个数据
        int num=jdbcTemplate.update("update account set username=?,balance=?where id=?",
                new Object[]{account.getUsername(),account.getBalance(),account.getId()});
        return num;
    }

    @Override
    public int deleteAccount(int id) {
     /*   String sql = "delete from account where id = ? ";
        int num = this.jdbcTemplate.update(sql, new Object[]{id});*/
        int num = jdbcTemplate.update("delete from account where id = ? ",id);
        return num;
    }

    @Override
    public Account findAccountById(int id) {
        /*String sql = "select * from account where id = ?";
        RowMapper<Account> rowMapper = new BeanPropertyRowMapper(Account.class);
        return (Account)this.jdbcTemplate.queryForObject(sql, rowMapper, new Object[]{id});*/
        RowMapper<Account> rowMapper = new BeanPropertyRowMapper<Account>(Account.class);
        Account account=jdbcTemplate.queryForObject("select * from account where id = ?",rowMapper,id);
        return account;
    }

    @Override
    public List<Account> findAllAccount() {
        /*String sql = "select * from account";
        RowMapper<Account> rowMapper = new BeanPropertyRowMapper(Account.class);
        return this.jdbcTemplate.query(sql, rowMapper);*/
        RowMapper<Account> rowMapper = new BeanPropertyRowMapper<Account>(Account.class);
        List<Account> accounts=jdbcTemplate.query("select * from account ",rowMapper);
        return accounts;
    }

    @Override
    @Transactional//用注解方式进行事务管理，要么都执行，要么不执行
    public void transfer(String outUser, String inUser, Double money) {
//        转出
        jdbcTemplate.update("update account set balance=balance-? where username=?",money,outUser);
//        编写异常
        int i = 1 / 0;
//        转入
        jdbcTemplate.update("update account set balance=balance+? where username=?",money,inUser);
    }
}
