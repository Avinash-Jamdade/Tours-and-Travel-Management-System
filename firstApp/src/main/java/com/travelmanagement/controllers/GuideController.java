package com.travelmanagement.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GuideController {

    @GetMapping("/guide/dashboard")
    public String guideDashboard() {
        return "/WEB-INF/views/guide/dashboard.jsp";
    }

    @GetMapping("/guide/assignedTours")
    public String guideAssignedTours() {
        return "/WEB-INF/views/guide/assignedTours.jsp";
    }

    @GetMapping("/guide/updateItinerary")
    public String guideUpdateItinerary() {
        return "/WEB-INF/views/guide/updateItinerary.jsp";
    }

    @GetMapping("/guide/schedule")
    public String guideSchedule() {
        return "/WEB-INF/views/guide/schedule.jsp";
    }
}
