package com.vpnshop.repository;

import com.vpnshop.entity.Subscription;
import com.vpnshop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    List<Subscription> findByUser(User user);
}
