package cn.fvti.springboot33.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.UUID;

@Controller
public class UploadController {
    @RequestMapping("/upload")
    public String toUpload(){
        return "upload.html";
    }
    @RequestMapping("/uploadFile")
    public String uploadFile(MultipartFile uploadFile, Model model, HttpServletRequest request){
        String fileName=uploadFile.getOriginalFilename();
        System.out.println(fileName);
        fileName= UUID.randomUUID()+"_"+fileName;
        System.out.println("新文件名"+fileName);
        File folder=new File("d:/upfile/");
        if(!folder.exists()){
            folder.mkdirs();
        }
        try{
            uploadFile.transferTo(new File(folder,fileName));
        }catch(Exception e){
            e.printStackTrace();
        }
        model.addAttribute("fileName","/upfile/"+fileName);
        return "upload";
    }
}
