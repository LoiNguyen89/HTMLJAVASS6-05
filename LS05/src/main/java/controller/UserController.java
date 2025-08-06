package controller;

import entity.User;
import service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class UserController {

    private final UserService userService = new UserService();

    @GetMapping("/")
    public ModelAndView showUserList() {
        List<User> users = userService.getAllUsers();
        ModelAndView mav = new ModelAndView("userList");
        mav.addObject("userList", users);
        return mav;
    }
}
