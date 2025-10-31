package cn.fvti.controller;

import cn.fvti.entity.PageResult;
import cn.fvti.entity.Result;
import cn.fvti.pojo.User;
import cn.fvti.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

//4、Web表现层，用户控制类

@Controller
public class UserController {
    //logo
    @RequestMapping("/admin/main.jsp")
    public String  main(){
        return "main";
    }
    //首页
    @RequestMapping("/toMainPage")
    public String  toMainPage(){
        return "main";
    }
    //人员管理
    @RequestMapping("/user/search")
    public String  search(){
        return "user";
    }

    //2、自动注入userService业务层对象
    @Autowired
    private UserService userService;

    public UserController() {
    }

    /*用户登录*/
    @RequestMapping("/login")
//    1、user表单提交的数据
    public String login(User user, HttpServletRequest request){
        System.out.println(user+"测试用的，表明账号和密码已经绑定到了服务器的控制器层");
        try {
            User u=userService.login(user);
            /*
            用户账号和密码是否查询出用户信息
                是：将用户信息存入Session，并跳转到后台首页
                否：Request域中添加提示信息，并转发到登录页面
             */
            if(u!=null){
                //在会话对象中设置登录成功的标志
                request.getSession().setAttribute("USER_SESSION",u);
//                return "redirect:/WEB-INF/admin/main.jsp";
                return "main";
            }
            request.setAttribute("msg","用户名或密码错误");
//            return  "forward:/WEB-INF/admin/login.jsp";
            return "login";
        }catch(Exception e){
            e.printStackTrace();
            request.setAttribute("msg","系统错误");
//            return  "forward:/WEB-INF/admin/login.jsp";
            return "login";
        }
//        return  null;
    }

    /*
    注销登录
     */
    @RequestMapping("/logout")
    public String logout( HttpServletRequest request){
        try {
            HttpSession session = request.getSession();
            //销毁Session
            session.invalidate();
//            return  "forward:/WEB-INF/admin/login.jsp";
            return "login";
        }catch(Exception e){
            e.printStackTrace();
            request.setAttribute("msg","系统错误");
//            return  "forward:/WEB-INF/admin/login.jsp";
            return "login";
        }
    }

    //管理员添加用户
    @ResponseBody
    @RequestMapping({"/addUser"})
    public Result addUser(User user) {
        try {
            this.userService.addUser(user);
            return new Result(true, "新增成功!");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "新增失败!");
        }
    }

    //管理员删除用户
    @ResponseBody
    @RequestMapping({"/delUser"})
    public Result delUser(Integer id) {
        try {
            this.userService.delUser(id);
            return new Result(true, "弃用办理成功!");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "弃用办理失败!");
        }
    }

    //管理员修改用户
    @ResponseBody
    @RequestMapping({"/editUser"})
    public Result editUser(User user) {
        try {
            this.userService.editUser(user);
            return new Result(true, "修改成功!");
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(false, "修改失败!");
        }
    }


    //管理员搜索用户
    @RequestMapping({"/search"})
    public ModelAndView search(User user, Integer pageNum, Integer pageSize) {
        if (pageNum == null) {
            pageNum = 1;
        }
        if (pageSize == null) {
            pageSize = 10;
        }
        System.out.println("usercontroller显示不出来"+userService);
        System.out.println("usercontroller显示不出来"+this.userService);
//        PageResult pageResult=new PageResult();
        PageResult pageResult = this.userService.searchUsers(user, pageNum, pageSize);
        System.out.println("usercontroller显示不出来"+user);
        System.out.println("usercontroller显示不出来"+userService);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("user");
        modelAndView.addObject("pageResult",pageResult);
        modelAndView.addObject("search", user);
        modelAndView.addObject("pageNum", pageNum);
        modelAndView.addObject("gourl", "/user");
        return modelAndView;
    }

    @ResponseBody
    @RequestMapping({"/findById"})
    public User findById(Integer id) {
        return this.userService.findById(id);
    }

    @ResponseBody
    @RequestMapping({"/checkName"})
    public Result checkName(String name) {
        Integer count = this.userService.checkName(name);
        return count > 0 ? new Result(false, "名字重复!") : new Result(true, "名字可用!");
    }

    @ResponseBody
    @RequestMapping({"/checkEmail"})
    public Result checkEmail(String email) {
        Integer count = this.userService.checkEmail(email);
        return count > 0 ? new Result(false, "邮箱重复!") : new Result(true, "邮箱可用!");
    }
//    @GetMapping("/searchuser")
//    public Response searchBook(@RequestParam("keyword") String keyword){
//        if (keyword ==null || keyword.isEmpty()){
//        }
//        User user =userService.searchUsers(keyword);
//    }
}
