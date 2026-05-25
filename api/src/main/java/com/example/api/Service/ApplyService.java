package com.example.api.Service;

import com.example.api.domain.Coupon;
import com.example.api.producer.CouponCreateProducer;
import com.example.api.repository.CouponCountRepository;
import com.example.api.repository.CouponRepository;
import org.springframework.stereotype.Service;

@Service    // 비지니스 로직을 담당하는 서비스임을 알려줌.
public class ApplyService {

    private final CouponRepository couponRepository; //쿠폰 ApplyService는 쿠폰에 대한 crud가 가능해야 하므로 CouponRespoitory 생성.

    private final CouponCountRepository couponCountRepository;

    private final CouponCreateProducer couponCreateProducer;

    public ApplyService(CouponRepository couponRepository, CouponCountRepository couponCountRepository, CouponCreateProducer couponCreateProducer) {
        this.couponRepository = couponRepository;
        this.couponCountRepository = couponCountRepository;
        this.couponCreateProducer = couponCreateProducer;
    }


    public void apply(Long userId) {
        //long count = couponRepository.count(); => mysql에서 쿠폰을 가져오는 로직을 바로 아래 코드로 대체
        Long count = couponCountRepository.increment();


        if (count >100) {      //쿠폰 생성이 100개를 넘어가면 발급 중지.
            return;
        }

        //couponRepository.save(new Coupon(userId));  // 아닌 경우 쿠폰 새로 생성. => kafka 사용하게 되면서 직접 쿠폰을 생성하는 로직 삭제.
        couponCreateProducer.create(userId);
    }
}
