package com.expensetracker.expensetrackerbackend.controller;

import com.expensetracker.expensetrackerbackend.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/{userId}")
    public Map<String, Object> getDashboard(@PathVariable Long userId) {
        return dashboardService.getDashboardSummary(userId);
    }
}
