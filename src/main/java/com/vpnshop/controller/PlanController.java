package com.vpnshop.controller;

import com.vpnshop.entity.Plan;
import com.vpnshop.service.PlanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlanController {
    private final PlanService service;
    public PlanController(PlanService service) { this.service = service; }

    @GetMapping
    public List<Plan> list() {
        return service.list();
    }
}
