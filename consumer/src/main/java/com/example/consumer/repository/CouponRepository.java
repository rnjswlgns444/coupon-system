package com.example.consumer.repository;

import com.example.consumer.domain.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponRepository extends JpaRepository<Coupon, Long> { //JpaRepository: SQL을 다뤄주는 직원
}
