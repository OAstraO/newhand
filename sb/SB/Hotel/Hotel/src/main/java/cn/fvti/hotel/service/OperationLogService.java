package cn.fvti.hotel.service;

import cn.fvti.hotel.dao.OperationLogDao;
import cn.fvti.hotel.domain.OperationLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class OperationLogService {
    
    @Autowired
    private OperationLogDao operationLogDao;
    
    public void logOperation(String userNo, String userName, String operation, String details, String ipAddress) {
        OperationLog log = new OperationLog();
        log.setUserNo(userNo);
        log.setUserName(userName);
        log.setOperation(operation);
        log.setDetails(details);
        log.setOperationTime(new Date());
        log.setIpAddress(ipAddress);
        log.setModifiedObject(null);
        log.setModifiedField(null);
        log.setOldValue(null);
        log.setNewValue(null);
        
        operationLogDao.insert(log);
    }

    public void logModification(String userNo, String userName, String operation, String details, String ipAddress,
                              String modifiedObject, String modifiedField, String oldValue, String newValue) {
        OperationLog log = new OperationLog();
        log.setUserNo(userNo);
        log.setUserName(userName);
        log.setOperation(operation);
        log.setDetails(details);
        log.setOperationTime(new Date());
        log.setIpAddress(ipAddress);
        log.setModifiedObject(modifiedObject);
        log.setModifiedField(modifiedField);
        log.setOldValue(oldValue);
        log.setNewValue(newValue);
        
        operationLogDao.insert(log);
    }
    
    public List<OperationLog> getAllLogs() {
        return operationLogDao.findAll();
    }
    
    public List<OperationLog> getLogsByUser(String userNo) {
        return operationLogDao.findByUserNo(userNo);
    }
} 