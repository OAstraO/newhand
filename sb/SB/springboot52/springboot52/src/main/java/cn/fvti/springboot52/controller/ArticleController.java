package cn.fvti.springboot52.controller;

import cn.fvti.springboot52.dao.ArticleMapper;
import cn.fvti.springboot52.pojo.Article;
import cn.fvti.springboot52.service.ArticleService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController//控制器
public class ArticleController {
    @Autowired//自动注入
    private ArticleMapper articleMapper;//dao层未生成对象就会爆红
    @Autowired//自动注入
    private ArticleService articleService;//dao层未生成对象就会爆红
    @RequestMapping("/article")
    public List<Article>articleList(){
        return articleMapper.selectList(null);
    }
    @RequestMapping("/findArticle")
    public List<Article>articleList2(Integer id){
        QueryWrapper<Article> wrapper=new QueryWrapper<>();//生成查询条件的对象
        wrapper.eq("id",id);//对查询的条件进行设置,根据id查找
        return articleMapper.selectList(wrapper);
    }
    @RequestMapping("findArticleByTitle")
    public List<Article>find1(String title){
        QueryWrapper<Article> wrapper=new QueryWrapper<>();//生成查询条件的对象
        wrapper.like("title",title);//对查询的条件进行设置,根据title模糊查找
        return articleMapper.selectList(wrapper);
    }
    @RequestMapping("findArticleByContent")
    public List<Article>find2(String content){
        QueryWrapper<Article> wrapper=new QueryWrapper<>();//生成查询条件的对象
        wrapper.like("content",content);//对查询的条件进行设置,根据title模糊查找
        return articleMapper.selectList(wrapper);
    }
    @RequestMapping("insert")
    public String insert1(Article article){
        int i=articleMapper.insert(article);
        if(i>0)return "添加成功";
        else  return "添加失败";
    }
    //调用ArticleService进行插入
    @RequestMapping("insert2")
    public String insert2(Article article){
        boolean i=articleService.save(article);
        if(i)return "添加成功";
        else  return "添加失败";
    }
    @RequestMapping("update")
    public String update(Article article){
        boolean i=articleService.updateById(article);
        if(i)return "更改成功";
        else  return "更改失败";
    }
    @RequestMapping("update2")
    public String update2(Article article){
        int i=articleMapper.updateById(article);
        if(i>0)return "更改成功";
        else  return "更改失败";
    }
//    @RequestMapping("delete")
//    public String delete(Article article){
//        int i=articleMapper.deleteById(article);
//        if(i>0)return "删除成功";
//        else  return "删除失败";
//    }
    @RequestMapping("delete")
    public String delete2(Integer id){
        boolean i=articleService.removeById(id);
        if(i)return "删除成功";
        else  return "删除失败";
    }
}
