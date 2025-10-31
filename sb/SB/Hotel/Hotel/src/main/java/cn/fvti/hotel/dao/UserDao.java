package cn.fvti.hotel.dao;

import cn.fvti.hotel.domain.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserDao {
    User getUserByNo(String userNo);

    void saveUser(User user);

    List<User> loadUsers();

    int updateUser(User user);

    int deleteUser(String userNo);
    User selectByUserNo(String userNo);

}
