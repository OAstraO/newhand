package com.itheima.chapter05.dao;


import com.itheima.chapter05.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepository extends CrudRepository<User,Integer> {
}
