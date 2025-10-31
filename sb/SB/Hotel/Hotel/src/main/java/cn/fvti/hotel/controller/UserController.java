package cn.fvti.hotel.controller;
//import java.lang.Exception;
import cn.fvti.hotel.domain.User;
import cn.fvti.hotel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller//声明这里专门处理请求
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/users/input")
    public String toInput() throws Exception{
        return "user/input_user";
    }
    @PostMapping("/users")
    public String saveUser(User user)throws Exception{
        userService.createUser(user);
        return "redirect:/users";
    }
    @GetMapping("/users")
    public String loadUser(Model model)throws Exception{
        List<User> userList=userService.loadUsers();
        model.addAttribute("users",userList);
        return "user/list_user";
    }
    @GetMapping("/users/{userNo}")
    public String getUserByNo(@PathVariable String userNo,Model model)throws Exception{
        User user=userService.getUserByNo(userNo);
        model.addAttribute("user",user);
        return "user/update_user";
    }
    @PutMapping("/users/{userNo}")
    public String updateUser(User user)throws Exception{
        userService.updateUser(user);
        return "redirect:/users";
    }
    @DeleteMapping("/users/{userNo}")
    public String deleteUser(@PathVariable("userNo") String userNo){
        userService.deleteUser(userNo);
        return "redirect:/users";
    }
}
