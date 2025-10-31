package cn.fvti.hotel.controller;

import cn.fvti.hotel.config.VersionInfo;
import cn.fvti.hotel.domain.Hotel;
import cn.fvti.hotel.domain.Room;
import cn.fvti.hotel.exception.ApplicationException;
import cn.fvti.hotel.service.HotelService;
import cn.fvti.hotel.service.RoomService; // 导入 RoomService
import cn.fvti.hotel.utils.Page;
import cn.fvti.hotel.utils.RoomQueryHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
//声明这里专门处理请求

public class RoomController {
    @Autowired
//  自动分配
    private HotelService hotelService;

    @Autowired
    private RoomService roomService;

    @GetMapping("/rooms/input")
    public String toInput(Model model) throws Exception {
        List<Hotel> hotelList = hotelService.loadHotels();// 列出所有酒店列表
        model.addAttribute("hotelList", hotelList);// 把酒店列表给表单用，后端传递给前端
        return "room/input_room";// 访问/rooms/input时，返回一张“登记新房间”的表格
    }

    @PostMapping("/rooms")//交表
    public String saveRoom(Room room, Model model) throws Exception {
        try {
            roomService.createRoom(room);// 把房间信息录入系统
        } catch (ApplicationException e) {
            model.addAttribute("errMsg", e.getMessage()); // 告诉客人哪里错
            model.addAttribute("room", room);
            List<Hotel> hotelList = hotelService.loadHotels();
            model.addAttribute("hotelList", hotelList);
            return "room/input_room"; // 让客人重填
        }
        return "redirect:/rooms";// 成功后带客人看所有房间列表
    }

    @GetMapping("/rooms")
    public String loadRooms(RoomQueryHelper helper, Model model, Page page) throws Exception{

        System.out.println(helper);
        //先将这一行注释，下一步去掉注释（第5步去掉）
        page = roomService.loadPagedRooms(helper, page);// 按条件查房间
        model.addAttribute("page", page);// 把房间列表给页面显示

        List<Hotel> hotelList = hotelService.loadHotels();
        model.addAttribute("hotelList", hotelList);
        model.addAttribute("foot", VersionInfo.buildFooterStr());

        return "room/list_room";// 显示房间列表页面

    }

    @GetMapping("/rooms/{roomId}")
    public String preUpdateRoom(@PathVariable int roomId, Model model) throws Exception{

        Room room = roomService.getRoomById(roomId);// 按房间号查旧信息
        List<Hotel> hotelList = hotelService.loadHotels();

        model.addAttribute("hotelList", hotelList);
        model.addAttribute("room", room);// 把旧信息给修改表
        model.addAttribute("foot", VersionInfo.buildFooterStr());
        return "room/update_room";// 给客人一张预填旧信息的修改表
    }
    @PostMapping("/rooms/{roomId}")
    public String updateRoom(Room room,@PathVariable int roomId,Model model) throws Exception{

        room.setRoomId(roomId);

        try{
            roomService.updateRoom(room);// 把修改的信息存入系统
        }catch(ApplicationException e){// 出错了，处理错误
            model.addAttribute("errMsg", e.getMessage());// 告诉客人“哪里错了”
            model.addAttribute("room", room);// 把填了一半的表还给客人
            List<Hotel> hotelList = hotelService.loadHotels(); // 拿酒店列表
            model.addAttribute("hotelList", hotelList);
            return "room/update_room";// 让客人重新修改
        }

        return "redirect:/rooms";
    }
    @DeleteMapping("/rooms/{roomId}")
    public String removeRoom(@PathVariable int roomId) throws Exception{

        roomService.removeRoom(roomId);

        return "redirect:/rooms";
    }
}