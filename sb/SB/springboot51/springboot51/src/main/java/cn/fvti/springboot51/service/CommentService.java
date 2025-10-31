package cn.fvti.springboot51.service;

import cn.fvti.springboot51.dao.CommentDao;
import cn.fvti.springboot51.pojo.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {
    @Autowired//自动注入
    private CommentDao commentDao;//把dao层的对象自动注入到这里，使用我们业务层具备了访问dao层的能力
    public List<Comment>findAll(){
        return commentDao.findAll();
    }
    public Page<Comment>findAll(Pageable pageable){
        return  commentDao.findAll(pageable);
    }
    public  List<Comment>findCommentByAuthorContaining(String author){
        return commentDao.findCommentByAuthorContaining(author);
    }
    public List<Comment> findCommentByAuthorContainingAndContentStartingWith(String author,String content){
        return  commentDao.findCommentByAuthorContainingAndContentStartingWith(author,content);
    }
    public int updateComment(String author,Integer id){
        return commentDao.updateComment(author,id);
    }
    public Comment save(Comment comment){
        return commentDao.save(comment);
    }
    public int deleteComent(Integer id){//根据id删除
        try{
            commentDao.deleteById(id);//调用dao层中自带的删除方法
        }catch (Exception e){
            return 0;//失败返回0
        }return 1;//成功返回1
    }
    public List<Comment> findAll(Example<Comment>example){
        return commentDao.findAll(example);
    }
}
