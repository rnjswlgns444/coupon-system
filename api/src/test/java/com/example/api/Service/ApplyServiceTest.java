package com.example.api.Service;

import com.example.api.repository.CouponRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest //테스트할 때 spirng 서버를 통째로 실행
class ApplyServiceTest {

    @Autowired  // Spring이 알아서 객체를 생성해줌.
    private ApplyService applyService;

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @BeforeEach // 각 테스트 실행 전마다 호출됨
    public void setUp() {
        couponRepository.deleteAll();           // MySQL 쿠폰 데이터 초기화
        redisTemplate.delete("coupon_count");   // Redis coupon_count 키 초기화
    }

//    @Test
//    public void 한번만응모() {
//        applyService.apply(1L); //'L' Long으로 변환.
//
//        long count = couponRepository.count();
//
//        assertThat(count).isEqualTo(1);
//    }

    @Test
    public void 여러명응모() throws InterruptedException {
        int threadCount = 1000;
        ExecutorService executorService = Executors.newFixedThreadPool(32); // 병렬 작업을 간단하게 할 수 있도록 도와주는 Java API 서비스.
        CountDownLatch latch = new CountDownLatch(threadCount); //다른 스레드에서 수행하는 작업을 기다렸다가 동시에 실행해주는 클래스.

        for (int i = 0; i < threadCount; i++) {
            long userId = i;
            executorService.submit(() -> {
                try {
                    applyService.apply(userId);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();      //멈추고 대기 - countDown() 호출 전까지 절대 안넘어감.

        Thread.sleep(10000);    // 쿠폰이 100개가 생성이 안되고 일부만 생성되는 오류에서 100개가 생성은 되는지 확인하기 위해 사용

        long count = couponRepository.count();

        assertThat(count).isEqualTo(100);   /*count와 100가 같은지 비교.
                                                     * 즉 쿠폰 발생 개수가 100개가 맞는지 확인.
                                                     */
    }
}