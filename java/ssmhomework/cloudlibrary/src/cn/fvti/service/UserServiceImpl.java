//3、业务逻辑层，用户实现类
package cn.fvti.service;

import cn.fvti.dao.UserDao;
import cn.fvti.entity.PageResult;
import cn.fvti.pojo.User;
import cn.fvti.service.UserService;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

//生成业务层对象
@Service
public class UserServiceImpl implements UserService{
    //注入用户接口
    @Autowired
    private UserDao userDao;
    public UserServiceImpl() {
    }

     //通过User的用户账号和用户密码查询用户信息
    //用户登录登录
    @Override
    public User login(User user) {
        System.out.println(user+"测试用，表明账号和密码绑定到业务层");
        User u=userDao.login(user);
        System.out.println(u+"测试用，从数据库中查询的结果");
        return u;
    }

    //新增用户
    @Override
    public void addUser(User user) {
        user.setStatus("0");
        userDao.addUser(user);
    }


    //根据id删除用户
    @Override
    public void delUser(Integer id) {
        User user = this.findById(id);
        user.setId(id);
        user.setStatus("1");
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        user.setDeparturedate(dateFormat.format(new Date()));
        this.userDao.editUser(user);
    }


    //编辑用户信息
    @Override
    public void editUser(User user) {
        this.userDao.editUser(user);
    }


    //搜索用户
    @Override
    public PageResult searchUsers(User user, Integer pageNum, Integer pageSize) {
        // 使用分页插件:
        PageHelper.startPage(pageNum, pageSize);
        Page<User> page =  this.userDao.searchUsers(user);
        return new PageResult(page.getTotal(),page.getResult());
    }


    //根据用户id查询用户信息
    @Override
    public User findById(Integer id) {
        return this.userDao.findById(id);
    }


    //检查用户名是否已经存在
    @Override
    public Integer checkName(String name) {
        return this.userDao.checkName(name);
    }


    //检查用户邮箱是否存储
    @Override
    public Integer checkEmail(String email) {
        return this.userDao.checkEmail(email);
    }
}
