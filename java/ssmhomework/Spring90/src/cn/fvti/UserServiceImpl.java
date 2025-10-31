package cn.fvti;

public class UserServiceImpl implements UserService{
    //声明属性
    UserDao userDao;
    public void setUserDao(UserDao userDao){
        this.userDao=userDao;
    }
    @Override
    public boolean login(String name, String password) {
        return userDao.login(name,password);
    }
}
