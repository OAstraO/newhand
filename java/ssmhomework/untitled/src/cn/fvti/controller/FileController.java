package cn.fvti.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class FileController {
    @RequestMapping("/up")
//    数据绑定，通过名字来绑定
    public String handle(String username, List<MultipartFile> uploadfile, HttpServletRequest request){
        if(!uploadfile.isEmpty()&&uploadfile.size()>0){
            for(MultipartFile file:uploadfile){
                String originalFileName= file.getOriginalFilename();
                System.out.println(originalFileName+username);
            }
        }
        return  null;
    }
}
