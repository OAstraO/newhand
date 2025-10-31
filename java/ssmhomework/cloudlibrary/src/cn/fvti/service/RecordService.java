//3、业务逻辑层，记录接口
package cn.fvti.service;

import cn.fvti.entity.PageResult;
import cn.fvti.pojo.Record;
import cn.fvti.pojo.User;

public interface RecordService {
    //新增借阅记录
    Integer addRecord(Record record);
    //查询借阅记录
    PageResult searchRecord(Record record, User user,Integer pageNum,Integer pageSize);

}
