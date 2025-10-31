package cn.fvti.springboot51.controller;

import cn.fvti.springboot51.dao.CommentDao;
import cn.fvti.springboot51.pojo.Comment;
import cn.fvti.springboot51.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.data.domain.ExampleMatcher.GenericPropertyMatchers.startsWith;

@RestController//返回字符串
public class CommentController {
    @Autowired
    private CommentService commentService;
    @RequestMapping("/findAll")
    public List<Comment> findAll(){
        return commentService.findAll();
    }
    @RequestMapping("/findAllByPage")
    public List<Comment>findAllByPage(){
        Pageable pageable= PageRequest.of(0,2);
        Page<Comment>commentPage=commentService.findAll(pageable);
        System.out.println("一共有记录数"+commentPage.getTotalElements());
        System.out.println("每页的记录数"+commentPage.getSize());
        System.out.println("总页数"+commentPage.getTotalPages());
        System.out.println("当前页"+commentPage.getNumber());
        System.out.println("当前页的记录数"+commentPage.getNumberOfElements());
        return commentPage.getContent();
    }
    @RequestMapping("/search")
    public  List<Comment>findCommentByAuthorContaining(String author){
        return commentService.findCommentByAuthorContaining(author);
    }
    @RequestMapping("/search2")
    public List<Comment> findCommentByAuthorContainingAndContentStartingWith(String author,String content){
        return  commentService.findCommentByAuthorContainingAndContentStartingWith(author,content);
    }
    @RequestMapping("/updateComment")
    public String updateComment(String author,Integer id){
        int i=commentService.updateComment(author, id);
        if(i>0)return "更新成功";
        else return "更新失败";
    }
    @RequestMapping("/insertComment")
    public String insertComment(Comment comment){
        Comment comment1=commentService.save(comment);
        System.out.println(comment1);
        if(comment1 != null)return "添加成功";
        else return "添加失败";
    }
    @RequestMapping("/deleteComment")
    public String deleteComment(Integer id){
        Integer i=commentService.deleteComent(id);
        if(i ==1)return "删除成功";
        else return "删除失败";
    }
    @RequestMapping("/findAllByExample")
    public List<Comment>findAllByExample(String author){
        Comment comment=new Comment();
        comment.setAuthor(author);
//        ExampleMatcher matcher=ExampleMatcher.matching().withMatcher("author",startsWith());
//        Example<Comment>example=Example.of(comment,matcher);
        Example<Comment>example=Example.of(comment);//精确查找，不用匹配器
        return commentService.findAll(example);
    }
    @RequestMapping("/findAllByExample2")
    public List<Comment>findAllByExample2(String content){//根据内容精确查找
        Comment comment=new Comment();
        comment.setContent(content);
        Example<Comment>example=Example.of(comment);//精确查找，不用匹配器
        return commentService.findAll(example);
    }
}
