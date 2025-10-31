package cn.fvti.springboot52.dao;
import cn.fvti.springboot52.pojo.Article;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Repository;

@Repository//生成dao对象 @Component通用的生成对象
public interface ArticleMapper extends BaseMapper <Article>{
    int deleteById(Article article);//dao层接口继承BaseMapper,其自带增删改查。

}
