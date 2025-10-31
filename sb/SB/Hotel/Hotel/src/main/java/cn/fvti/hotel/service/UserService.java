package cn.fvti.hotel.service;
import cn.fvti.hotel.domain.User;

import java.util.List;

public interface UserService {
    User checkUser(String userNo,String userPwd);
    void  createUser(User user);

    List<User> loadUsers();

    User getUserByNo(String userNo);

    int updateUser(User user);

    int deleteUser(String userNo);

    boolean isUserNoExists(String userNo);
}

