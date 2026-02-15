package com.nadella.beacukai.controller;

import com.nadella.beacukai.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalImpor", dashboardService.totalImpor());
        model.addAttribute("totalEkspor", dashboardService.totalEkspor());
        model.addAttribute("jalurHijau", dashboardService.jalurHijau());
        model.addAttribute("jalurKuning", dashboardService.jalurKuning());
        model.addAttribute("jalurMerah", dashboardService.jalurMerah());

        return "dashboard";
    }
}
