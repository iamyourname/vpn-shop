package com.vpnshop.controller;

import com.vpnshop.entity.*;
import com.vpnshop.repository.PlanRepository;
import com.vpnshop.repository.UserRepository;
import com.vpnshop.repository.SubscriptionRepository;
import com.vpnshop.security.JwtUtil;
import com.vpnshop.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {
    private final JwtUtil jwtUtil;
    private final UserRepository userRepo;
    private final PlanRepository planRepo;
    private final SubscriptionService subscriptionService;
    private final OpenVpnService openVpnService;
    private final PaymentService paymentService;
    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionController(JwtUtil jwtUtil, UserRepository userRepo, PlanRepository planRepo,
                                  SubscriptionService subscriptionService, OpenVpnService openVpnService,
                                  PaymentService paymentService, SubscriptionRepository subscriptionRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepo = userRepo;
        this.planRepo = planRepo;
        this.subscriptionService = subscriptionService;
        this.openVpnService = openVpnService;
        this.paymentService = paymentService;
        this.subscriptionRepository = subscriptionRepository;
    }

    @PostMapping("/create/{planId}")
    public ResponseEntity<?> createSubscription(@RequestHeader("Authorization") String auth,
                                                @PathVariable Long planId) {
        String token = auth.replace("Bearer ", "");
        String email = jwtUtil.getSubject(token);
        User user = userRepo.findByEmail(email).orElseThrow();
        Plan plan = planRepo.findById(planId).orElseThrow();

        String paymentSession = paymentService.createPaymentSession(user.getEmail(), plan.getName(), plan.getPrice().doubleValue());
        boolean paid = paymentService.verifyPayment(paymentSession);

        if (paid) {
            Subscription s = subscriptionService.createSubscription(user, plan);
            return ResponseEntity.ok(s);
        } else {
            return ResponseEntity.status(402).body("Payment required");
        }
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<?> downloadOvpn(@RequestHeader("Authorization") String auth,
                                          @PathVariable Long id) {
        String token = auth.replace("Bearer ", "");
        String email = jwtUtil.getSubject(token);
        User user = userRepo.findByEmail(email).orElseThrow();
        Optional<Subscription> opt = subscriptionRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Subscription s = opt.get();
        if (!s.getUser().getId().equals(user.getId())) return ResponseEntity.status(403).build();
        String ovpn = openVpnService.generateClientOvpn("vpn.example.com", s.getClientToken());
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename="client.ovpn"")
                .body(ovpn);
    }
}
