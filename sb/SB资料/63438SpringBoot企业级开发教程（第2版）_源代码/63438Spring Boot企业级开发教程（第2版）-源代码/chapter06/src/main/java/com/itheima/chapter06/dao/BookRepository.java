package com.itheima.chapter06.dao;

import com.itheima.chapter06.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface BookRepository extends JpaRepository<Book,Integer> {
}
