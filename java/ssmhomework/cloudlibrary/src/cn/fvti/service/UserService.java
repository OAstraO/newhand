//3、业务逻辑层，用户接口
package cn.fvti.service;

import cn.fvti.entity.PageResult;
import cn.fvti.pojo.User;

public interface UserService {
    //通过User的用户账号和用户密码查询用户信息
    User login(User user);
    //添加用户
    void addUser(User user);
    //根据用户id办理用户删除
    void delUser(Integer id);
    //编辑用户信息
    void editUser(User user);
    //搜索用户
    PageResult searchUsers(User user, Integer pageNum, Integer pageSize);
    //根据id查询用户信息
    User findById(Integer id);
//    User findById(Integer user);
    Integer checkName(String name);
//    Integer checkName(String user);
    Integer checkEmail(String email);
//    Integer checkEmail(String user);

}
