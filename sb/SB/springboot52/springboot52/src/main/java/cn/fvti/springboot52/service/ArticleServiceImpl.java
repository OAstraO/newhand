package cn.fvti.springboot52.service;

import cn.fvti.springboot52.dao.ArticleMapper;
import cn.fvti.springboot52.pojo.Article;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service//生成业务层对象
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article>implements ArticleService {

}
