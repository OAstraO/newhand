package cn.fvti.test;

import cn.fvti.poji.Header;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

public class AsociateTest {
    @Test
    public void findHeader(){
        SqlSession session= MybatisUtils.getSession();
        Header header=session.selectOne("findHeaderById",2);
        System.out.println(header);
        session.close();
    }
    @Test
    public void findHeader2(){
        SqlSession session= MybatisUtils.getSession();
        Header header=session.selectOne("findHeaderById2",3);
        System.out.println(header);
        session.close();
    }
}
