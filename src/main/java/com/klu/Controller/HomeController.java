package com.klu.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.klu.model.User;

@Controller
public class HomeController {

    @GetMapping("/home")
    @ResponseBody
    public String home() {
        return "welcome to the spring MVC demo";
    }

    @GetMapping("/user/{id}")
    @ResponseBody
    public User getUser(@PathVariable int id) {
        return new User(id,"VIJAY");
    }
}