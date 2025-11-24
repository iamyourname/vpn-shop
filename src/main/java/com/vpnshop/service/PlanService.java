package com.vpnshop.service;

import com.vpnshop.entity.Plan;
import com.vpnshop.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {
    private final PlanRepository repo;
    public PlanService(PlanRepository repo) { this.repo = repo; }
    public List<Plan> list() { return repo.findAll(); }
}
