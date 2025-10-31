package cn.fvti.hotel.controller;

import cn.fvti.hotel.domain.OperationLog;
import cn.fvti.hotel.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/log")
public class LogController {
    
    @Autowired
    private OperationLogService operationLogService;
    
    @GetMapping
    public String showLogs(Model model, @RequestParam(required = false) String userNo) {
        List<OperationLog> logs;
        if (userNo != null && !userNo.isEmpty()) {
            logs = operationLogService.getLogsByUser(userNo);
        } else {
            logs = operationLogService.getAllLogs();
        }
        model.addAttribute("logs", logs);
        return "log.html";
    }
} 