//3、业务逻辑层，记录实现类
package cn.fvti.service;
import cn.fvti.dao.RecordDao;
import cn.fvti.entity.PageResult;
import cn.fvti.pojo.Record;
import cn.fvti.pojo.User;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RecordServiceImpl implements RecordService {
    @Autowired
    private RecordDao recordDao;
    //新增借阅记录
    @Override
    public Integer addRecord(Record record){
        return recordDao.addRecord(record);
    }
    //查询借阅记录
    @Override
    public PageResult searchRecord(Record record, User user, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        if(!"ADMIN".equals(user.getRole())){
            record.setBorrower(user.getName());
        }
        Page<Record>page=recordDao.searchRecords(record);
        return new PageResult(page.getTotal(),page.getResult());
    }
}
