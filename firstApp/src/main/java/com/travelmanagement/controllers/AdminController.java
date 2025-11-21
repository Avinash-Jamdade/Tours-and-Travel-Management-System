package com.travelmanagement.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "/WEB-INF/views/admin/dashboard.jsp";
    }

    @GetMapping("/admin/packages")
    public String adminPackages() {
        return "/WEB-INF/views/admin/packages.jsp";
    }

    @GetMapping("/admin/bookings")
    public String adminBookings() {
        return "/WEB-INF/views/admin/bookings.jsp";
    }

    @GetMapping("/admin/users")
    public String adminUsers() {
        return "/WEB-INF/views/admin/users.jsp";
    }
}

