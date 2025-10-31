package cn.fvti.springboot33.controller;



import org.apache.commons.io.FileUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.net.URLEncoder;

@Controller
public class DownloadController {
    @RequestMapping("/download")
    public String toDownload(){
        return "download.html";
    }
    @RequestMapping("/downfile")
    public ResponseEntity<byte[]>downfile(String filename,HttpServletRequest request)throws Exception{//filename接收超链接地址传入的参数
        System.out.println("要下载的文件是："+filename);//测试
        String dirPath="d:/downfile";
        File file=new File(dirPath+File.separator+filename);//所要下载的
        filename=getFileName(request, filename);
        HttpHeaders httpHeaders=new HttpHeaders();//生成http协议包的头部
        httpHeaders.setContentDispositionFormData("attachment",filename);//以附件的形式下载，不要直接打开
        httpHeaders.setContentType(MediaType.APPLICATION_OCTET_STREAM);//设置以流的形式下载
        try{
            return new ResponseEntity<>(FileUtils.readFileToByteArray(file),httpHeaders, HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            //把错误的信息转成字节数组，返回浏览器
            return new ResponseEntity<byte[]>(e.getMessage().getBytes(),HttpStatus.EXPECTATION_FAILED);
        }

    }
    private String getFileName(HttpServletRequest request,String filename)throws Exception{
        String[] IEBrowserKeyhWords={"MSIE","Trident","Edge"};
        String userAgent=request.getHeader("User-Agent");
        for(String keyWords:IEBrowserKeyhWords){
            //循环取出关键词
            if(userAgent.contains(keyWords)){
                //如果浏览器包含微软关键词
                return URLEncoder.encode(filename,"UTF-8").replace("+","");
            }
        }
        return new String(filename.getBytes("UTF-8"),"ISO-8859-1");
    }
}
