package com.itheima.chapter06.service;

import com.itheima.chapter06.entity.Book;
public interface BookService {
    public Book findById(Integer id);
    public Book updateById(Integer id,String name);
    public void delById(Integer id);
}
