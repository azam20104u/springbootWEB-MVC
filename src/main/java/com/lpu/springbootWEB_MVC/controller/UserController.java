package com.lpu.springbootWEB_MVC.controller;

import com.lpu.springbootWEB_MVC.model.UserModel;
import com.lpu.springbootWEB_MVC.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class UserController {

    @Autowired
    private UserService service;
    @RequestMapping("/")
    public String home(){
        return "index";
    }
    @GetMapping("/regjsp")
    public String registratinPage(){
        return "reg";
    }
    @GetMapping("/logjsp")
    public String loginPage(){
        return "log";
    }
    @PostMapping("/registration")
    public String registration(@ModelAttribute UserModel model){
        service.save(model);
        return "success";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute UserModel model){
        UserModel dto =service.loginValidation(model);
        if (dto!=null){
            return "success";
        }
        return "failed";
    }
}
