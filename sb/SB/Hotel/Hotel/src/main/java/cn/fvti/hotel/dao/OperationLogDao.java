package cn.fvti.hotel.dao;

import cn.fvti.hotel.domain.OperationLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperationLogDao {
    /**
     * 插入操作日志（只插入表中存在的字段）
     */
    @Insert("INSERT INTO operation_log (user_no, user_name, operation, details, operation_time, ip_address) " +
            "VALUES (#{userNo}, #{userName}, #{operation}, #{details}, #{operationTime}, #{ipAddress})")
    void insert(OperationLog log);

    @Select("SELECT * FROM operation_log ORDER BY operation_time DESC")
    List<OperationLog> findAll();

    @Select("SELECT * FROM operation_log WHERE user_no = #{userNo} ORDER BY operation_time DESC")
    List<OperationLog> findByUserNo(String userNo);
}