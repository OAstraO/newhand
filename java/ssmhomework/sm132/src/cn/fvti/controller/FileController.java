package cn.fvti.controller;

import org.apache.commons.io.FileUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.net.URLEncoder;
import java.util.List;
import java.util.UUID;

@Controller
public class FileController {
    @RequestMapping("/up")
//    数据绑定，通过名字来绑定
    public String handle(String username, List<MultipartFile> uploadfile, HttpServletRequest request){
        if(!uploadfile.isEmpty()&&uploadfile.size()>0){
            for(MultipartFile file:uploadfile){
                String originalFileName= file.getOriginalFilename();
                System.out.println(originalFileName+username);
                String dirpath=request.getServletContext().getRealPath("/upload/");
                File filePath=new File(dirpath);
                if(!filePath.exists()){
                    filePath.mkdirs();
                }
                String newFileName=username+'_'+ UUID.randomUUID()+"_"+originalFileName;
                System.out.println(username+newFileName);
                try{
//                    把上传的文件送入指定的目录
                    file.transferTo(new File(dirpath,newFileName));
                }catch (Exception e){
                    request.setAttribute("msg","上传失败");
                    return "up.jsp";
                }
            }
            request.setAttribute("msg","上传成功");
            return "up.jsp";
        }else{
            request.setAttribute("msg","上传失败");
            return "up.jsp";
        }
    }
    @RequestMapping("/download")
    public ResponseEntity<byte[]>fileDownload(HttpServletRequest request,String filename) throws Exception{
        String path=request.getServletContext().getRealPath("/down");//取得下载文件所在的目录
        File file=new File(path+File.separator+filename);//指向要下载的文件
        HttpHeaders httpHeaders=new HttpHeaders();//生成一个http包的头部
        httpHeaders.setContentDispositionFormData("attachment",getFileName(request,filename));//以附件的形式下载文件
        httpHeaders.setContentType(MediaType.APPLICATION_OCTET_STREAM);//以流的形式下载
        return new ResponseEntity<byte[]>(FileUtils.readFileToByteArray(file),httpHeaders, HttpStatus.OK);
    }
//    调用处理中文的文件名
    public String getFileName(HttpServletRequest request,String filename)throws Exception{
        String[]IEBrowserKeyWord={"MSIE","Trident","Edge"};//定义一个数组，里面放有浏览器的各种标志
        String userAgent= request.getHeader("User-Agent");//userAgent用户代理。得到客户端使用浏览器的类型
        for(String keyWord:IEBrowserKeyWord){
            if(userAgent.contains(keyWord)) {
                return URLEncoder.encode(filename,"UTF-8");
            }
        }
        return new String(filename.getBytes("UTF-8"),"ISO-8859-1");
    }
}
