package com.travelmanagement.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerController {

    @GetMapping("/customer/dashboard")
    public String customerDashboard() {
        return "/WEB-INF/views/customer/dashboard.jsp";
    }

    @GetMapping("/customer/packages")
    public String viewPackages() {
        return "/WEB-INF/views/customer/packages.jsp";
    }

    @GetMapping("/customer/book")
    public String bookTour() {
        return "/WEB-INF/views/customer/bookTour.jsp";
    }

    @GetMapping("/customer/bookings")
    public String customerBookings() {
        return "/WEB-INF/views/customer/myBookings.jsp";
    }
}

