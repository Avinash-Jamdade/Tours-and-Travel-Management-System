package com.travelmanagement.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/")
    public String home() {
        return "/WEB-INF/views/login.jsp";
    }

    @GetMapping("/login")
    public String login() {
        return "/WEB-INF/views/login.jsp";
    }
}
