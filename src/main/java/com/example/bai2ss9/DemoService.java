package com.example.bai2ss9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void checkDiscountCode(String code, String userId) {
        if (code.equals("VIP")) {
            logger.info("Ap dung thanh cong cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            logger.warn("Ma giam gia da het han: {}", code);
        } else {
            logger.error("Loi mat ket noi DB khi check ma: {}", code);
        }
    }
}
