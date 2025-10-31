package cn.fvti;
import java.util.List;
public interface AccountDao {
//    定义一个接口 dao中 d数据库 a访问 o对象，可见这个接口的作用是让类Account与表account映射
//    定义一个抽象方法，用来添加Account到库中
    public int addAccount(Account account);
    //    定义一个更新的抽象方法
    public int updateAccount(Account account);
    //    定义一个删除的抽象方法····
    public int deleteAccount(int id);
    //    定义一个查询的抽象方法
    public Account findAccountById(int id);
    //    定义一个查询所有的抽象方法
    public List<Account> findAllAccount();
    //    定义一个转账的抽象方法
     public void transfer(String outUser, String inUser, Double money);
}
