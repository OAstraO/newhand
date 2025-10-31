package cn.fvti.hotel.service;

import cn.fvti.hotel.dao.UserDao;
import cn.fvti.hotel.domain.User;
import cn.fvti.hotel.exception.ApplicationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//业务层实现类
@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserDao userDao;
    //@Override
    //public User getUserByNo(String userNo) {
//        return userDao.getUserByNo(userNo);
//    }
    @Override
    public User checkUser(String userNo, String userPwd) {

        User user = userDao.getUserByNo(userNo);
        System.out.println(user);
        if(user==null)
            throw new ApplicationException("不存在这样的用户，请检查!");
        else if(!user.getUserPwd().equals(userPwd))
            throw new ApplicationException("用户存在，但密码不正确，请检查!");

        return user;

    }

    @Override
    public void createUser(User user) {
        userDao.saveUser(user);
    }

    @Override
    public List<User> loadUsers() {
        return userDao.loadUsers();
    }

    @Override
    public User getUserByNo(String userNo) {
        return userDao.getUserByNo(userNo);
    }

    @Override
    public int updateUser(User user) {
        return userDao.updateUser(user);
    }

    @Override
    public int deleteUser(String userNo) {
        return userDao.deleteUser(userNo);
    }
    @Override
    public boolean isUserNoExists(String userNo) {
        return userDao.selectByUserNo(userNo) != null;
    }

}