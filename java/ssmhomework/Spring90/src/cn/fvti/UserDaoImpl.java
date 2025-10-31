package cn.fvti;

public class UserDaoImpl implements UserDao{
    @Override
    public boolean login(String name, String password) {
        if(name.equals("zxt")&&password.equals("123456")){
            return  true;
        }
        return false;
    }
}
