package com.example.api.repository;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

@Repository //spring에게 DB 담당 클래스라는 것을 알려줌. => Spring이 이걸 보고 자동으로 객체를 생성해서 관리
public class CouponCountRepository {

    private final RedisTemplate<String, String> redisTemplate;

    //< key, value>
    public CouponCountRepository(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public  Long increment() {
        return redisTemplate        // redis 담당 직원을 부름
                .opsForValue()      // 단순 값 저장소로 이동
                .increment("coupon_count"); // coupon_count라는 key의 value를 1 증가시킴.
    }
}
