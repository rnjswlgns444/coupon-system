package com.example.api.repository;

import com.example.api.domain.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponRepository extends JpaRepository<Coupon, Long> { //JpaRepository: SQL을 다뤄주는 직원
}
