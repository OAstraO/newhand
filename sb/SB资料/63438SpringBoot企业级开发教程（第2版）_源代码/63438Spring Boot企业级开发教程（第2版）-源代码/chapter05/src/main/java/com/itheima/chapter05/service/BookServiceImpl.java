package com.itheima.chapter05.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.chapter05.dao.BookMapper;
import com.itheima.chapter05.entity.EBook;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, EBook> implements BookService {
}
