package com.example.api.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CouponCreateProducer {

    private final KafkaTemplate<String, Long> kafkaTemplate;

    public CouponCreateProducer(KafkaTemplate<String, Long> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    //토픽에 유저의 아이디를 전달하기 때문에 유저의 아이디를 매개변수로 가지는 메소드를 하나 생성
    public void create(Long userId) {
        kafkaTemplate.send("coupon_create", userId);    //coupon-create 토픽에 userId 전송.
    }
}
