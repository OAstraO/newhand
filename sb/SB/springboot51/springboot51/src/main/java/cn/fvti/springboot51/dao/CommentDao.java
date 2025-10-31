package cn.fvti.springboot51.dao;

import cn.fvti.springboot51.pojo.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CommentDao extends JpaRepository <Comment,Integer>{
    public List<Comment> findCommentByAuthorContaining(String author);
    public List<Comment> findCommentByAuthorContainingAndContentStartingWith(String author,String content);
    @Transactional//事务管理
    @Modifying//更新语句
    @Query("update t_comment  c set  c.author=?1 where c.id=?2")
    public int updateComment(String author,Integer id);
}
