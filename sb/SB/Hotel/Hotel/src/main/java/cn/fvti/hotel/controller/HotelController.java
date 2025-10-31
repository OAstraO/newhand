package cn.fvti.hotel.controller;

import cn.fvti.hotel.config.VersionInfo;
import cn.fvti.hotel.domain.Hotel;
import cn.fvti.hotel.exception.ApplicationException;
import cn.fvti.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.List;

@Controller
public class HotelController {
    @Autowired
    private HotelService hotelService;

    @GetMapping("/hotels/input")
    public String toInput(Model model) throws Exception{
        model.addAttribute("foot", VersionInfo.buildFooterStr());
        System.out.println("hotel test now!!!");
        return "hotel/input_hotel";

    }
    @GetMapping("/hotels")
    public String loadHotels(Model model, HttpSession session, @RequestParam(value="hasError",defaultValue="no",required=true) String hasError) throws Exception{

        if(hasError.equals("no"))
            session.removeAttribute("alertMsg");
        System.out.println(session.getAttribute("alertMsg"));
        List<Hotel> hotelList = hotelService.loadHotels();

        model.addAttribute("hotelList", hotelList); //保存到模型，其实就是保存到请求范围

        return "hotel/list_hotel";

    }
    @PostMapping("/hotels")
    public String saveHotel(Hotel hotel,@RequestParam("hotelpic") MultipartFile file) throws Exception{

        hotel.setHotelPic(file.getBytes());
        System.out.println(hotel);

        try{
            hotelService.createHotel(hotel);
        }catch(ApplicationException e){
            System.out.println(e.getMessage());
        }

        return "redirect:/hotels";
    }
    @GetMapping("/hotels/{hotelId}/pic")
    public String getHotelPic(@PathVariable int hotelId, HttpServletRequest req, HttpServletResponse resp) throws Exception{

        byte[] hotelPic = hotelService.getHotelPicById(hotelId);

        //没有从数据库中读取到分店的图片，使用默认图片
        if(hotelPic==null || hotelPic.length==0){

            String defaultPicPath = System.getProperty("user.dir")+"/src/main/resources/static/pics/no-pic.jpg"; //真实磁盘路径和网页路径之间的差异。
            FileInputStream fis =new FileInputStream(defaultPicPath);
            hotelPic=new byte[fis.available()];
            fis.read(hotelPic);
        }

        resp.setContentType("image/jpeg");
        OutputStream oos = resp.getOutputStream();
        //设置MIME类型
        oos.write(hotelPic);
        oos.flush();
        oos.close();

        return null;

    }
    @GetMapping("/hotels/{hotelId}")
    public String getHotelById(@PathVariable int hotelId, Model model) throws Exception{

        Hotel hotel = hotelService.getHotelById(hotelId);

        model.addAttribute("hotel", hotel);

        return "hotel/update_hotel";

    }
    @PostMapping("/hotels/{hotelId}")
    public String updateHotel(Hotel hotel, @PathVariable int hotelId,@RequestParam("hotelpic") MultipartFile file) throws Exception{

        hotel.setHotelId(hotelId);

        if(file.getSize()>0)
            hotel.setHotelPic(file.getBytes());
        else
            hotel.setHotelPic(hotelService.getHotelPicById(hotelId));


        hotelService.updateHotel(hotel);

        return "redirect:/hotels";

    }
    @DeleteMapping("/hotels/{hotelId}")
    public String removeHotel(@PathVariable int hotelId, HttpSession session) throws Exception{
        try{System.out.println(hotelId);
            hotelService.removeHotel(hotelId);

        }catch(ApplicationException e){
            session.setAttribute("alertMsg", e.getMessage());
            return "redirect:/hotels?hasError=yes";
        }

        return "redirect:/hotels";
    }


}
