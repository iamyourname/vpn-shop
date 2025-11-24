package com.vpnshop.service;

import com.vpnshop.entity.Plan;
import com.vpnshop.entity.Subscription;
import com.vpnshop.entity.User;
import com.vpnshop.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subRepo;

    public SubscriptionService(SubscriptionRepository subRepo) {
        this.subRepo = subRepo;
    }

    public Subscription createSubscription(User user, Plan plan) {
        Subscription s = Subscription.builder()
                .user(user)
                .plan(plan)
                .startedAt(Instant.now())
                .expiresAt(Instant.now().plus(plan.getDurationDays(), ChronoUnit.DAYS))
                .status("ACTIVE")
                .clientToken(UUID.randomUUID().toString().replace("-", ""))
                .build();
        return subRepo.save(s);
    }
}
